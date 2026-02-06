package com.xuehai.launcher.control.scene;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.xh.xhcore.common.util.JsonUtil;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.utils.LauncherAesUtil;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.scene.SceneControlManager;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.service.control.SceneInfo;
import com.xuehai.service.control.core.SceneInfoControler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class SceneControlManager {
    private static final Object LOCK = new Object();
    private static final Object LOCK2 = new Object();
    private static final BroadcastReceiver broadcastReceiver = new AnonymousClass1();

    static class AnonymousClass1 extends BroadcastReceiver {
        AnonymousClass1() {
        }

        static void lambda$onReceive$0(Intent intent) {
            if ("com.xuehai.control.action.start_scene_control".equals(intent.getAction())) {
                SceneControlManager.receiverStartSceneControl(intent);
            } else if ("com.xuehai.control.action.stop_scene_control".equals(intent.getAction())) {
                SceneControlManager.receiverStopSceneControl(intent);
            }
        }

        @Override
        public void onReceive(Context context, final Intent intent) {
            ThreadPlugins.runInMultiThread(new Runnable() {
                @Override
                public final void run() {
                    SceneControlManager.AnonymousClass1.lambda$onReceive$0(intent);
                }
            });
        }
    }

    private static SceneInfo checkSceneControl(String str, long j) {
        return SceneInfoControler.checkSceneControl(str, j);
    }

    private static void deleteSceneInfo(SceneInfo sceneInfo, String str) {
        MyLog.d("yunzuoye-exam-control", "deleteSceneInfo: packageName " + str + " , sceneInfo=" + new Gson().toJson(sceneInfo));
        List<SceneInfo> sceneControlInfos = SceneInfoControler.getSceneControlInfos();
        for (SceneInfo sceneInfo2 : sceneControlInfos) {
            if (sceneInfo.getSceneId() == sceneInfo2.getSceneId()) {
                MyLog.d("yunzuoye-exam-control", "sceneInfo.getSceneId() == info.getSceneId(),id=" + sceneInfo2.getSceneId());
                sceneInfo2.setDeleted(1);
                sceneInfo2.setUpdateAt(Long.MAX_VALUE);
                String jsonString = JsonUtil.toJsonString(sceneControlInfos);
                MyLog.d("yunzuoye-exam-control", "writeSceneControlInfos=" + jsonString);
                writeSceneControlInfos(jsonString);
                return;
            }
        }
        sceneInfo.setDeleted(1);
        sceneInfo.setUpdateAt(Long.MAX_VALUE);
        sceneControlInfos.add(sceneInfo);
        writeSceneControlInfos(JsonUtil.toJsonString(sceneControlInfos));
        MyLog.d("yunzuoye-exam-control", "强制停止管控成功，sceneId = " + sceneInfo.getSceneId() + ", packageName = " + str);
    }

    public static SceneInfo getSceneInfoControlInfo(String str) {
        return checkSceneControl(str, System.currentTimeMillis());
    }

    private static void receiverStartSceneControl(Intent intent) {
        String stringExtra = intent.getStringExtra("ciphertext");
        String stringExtra2 = intent.getStringExtra("package_name");
        if (TextUtils.isEmpty(stringExtra2)) {
            return;
        }
        MyLog.d("[Lc]::Debug", "收到开启情景管控广播：packageName = " + stringExtra2 + ", ciphertext = " + stringExtra);
        try {
            SceneInfo sceneInfo = (SceneInfo) JsonUtil.parseObject(LauncherAesUtil.decrypt(stringExtra), SceneInfo.class);
            if (sceneInfo != null && updateSceneInfo(sceneInfo)) {
                MyLog.d("[Lc]::Debug", "开启情景管控成功,管控信息 = " + sceneInfo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        reqSceneControlData();
    }

    private static void receiverStopSceneControl(Intent intent) {
        String stringExtra = intent.getStringExtra("ciphertext");
        String stringExtra2 = intent.getStringExtra("package_name");
        boolean booleanExtra = intent.getBooleanExtra("force_close", false);
        if (TextUtils.isEmpty(stringExtra2)) {
            return;
        }
        MyLog.d("yunzuoye-exam-control", "收到关闭情景管控广播：packageName = " + stringExtra2 + ", ciphertext = " + stringExtra + " , force = " + booleanExtra);
        if (stringExtra == null) {
            removeCurrentSceneControl(stringExtra2);
            reqSceneControlData();
            return;
        }
        SceneInfo sceneInfo = null;
        try {
            sceneInfo = (SceneInfo) JsonUtil.parseObject(LauncherAesUtil.decrypt(stringExtra), SceneInfo.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (sceneInfo == null) {
            reqSceneControlData();
            return;
        }
        if (!booleanExtra) {
            removeSceneInfo(sceneInfo, stringExtra2);
            reqSceneControlData();
        } else {
            synchronized (LOCK) {
                deleteSceneInfo(sceneInfo, stringExtra2);
            }
        }
    }

    public static void registerSceneBroadCast(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.xuehai.control.action.start_scene_control");
        intentFilter.addAction("com.xuehai.control.action.stop_scene_control");
        context.registerReceiver(broadcastReceiver, intentFilter);
    }

    private static boolean removeCurrentSceneControl(String str) {
        SceneInfo next;
        List<SceneInfo> sceneControlInfos = SceneInfoControler.getSceneControlInfos();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<SceneInfo> it = sceneControlInfos.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.isValid() && next.getPackageNames() != null && next.getPackageNames().size() > 0 && str.equals(next.getPackageNames().get(0)) && jCurrentTimeMillis >= next.getStartAt() && jCurrentTimeMillis <= next.getEndAt()) {
                break;
            }
        }
        if (next == null) {
            MyLog.d("[Lc]::Debug", "关闭情景管控失败：packageName = " + str);
            return false;
        }
        sceneControlInfos.remove(next);
        writeSceneControlInfos(JsonUtil.toJsonString(sceneControlInfos));
        MyLog.d("[Lc]::Debug", "关闭情景管控成功：packageName = " + str);
        return true;
    }

    private static boolean removeSceneInfo(SceneInfo sceneInfo, String str) {
        List<SceneInfo> sceneControlInfos = SceneInfoControler.getSceneControlInfos();
        SceneInfo sceneInfo2 = null;
        for (SceneInfo sceneInfo3 : sceneControlInfos) {
            if (sceneInfo3.isValid() && sceneInfo3.getSceneId() == sceneInfo.getSceneId() && sceneInfo3.getUpdateAt() <= sceneInfo.getUpdateAt()) {
                sceneInfo2 = sceneInfo3;
            }
        }
        if (sceneInfo2 == null) {
            MyLog.d("[Lc]::Debug", "关闭指定情景管控失败：packageName = " + str);
            return false;
        }
        sceneControlInfos.remove(sceneInfo2);
        writeSceneControlInfos(JsonUtil.toJsonString(sceneControlInfos));
        MyLog.d("[Lc]::Debug", "关闭指定情景管控成功：packageName = " + str);
        return true;
    }

    private static void reqSceneControlData() {
        new ControlRepository().reqSceneControlDetail(SessionData.getUserId()).subscribe(new MyObserver());
    }

    public static void updateSceneControlData(List<SceneInfo> list) {
        MyLog.d("yunzuoye-exam-control", "updateSceneControlData");
        List<SceneInfo> sceneControlInfos = SceneInfoControler.getSceneControlInfos();
        MyLog.d("yunzuoye-exam-control", "本地sceneControlInfos=" + new Gson().toJson(sceneControlInfos) + "，远程remoteSceneInfos=" + new Gson().toJson(list));
        HashMap map = new HashMap();
        for (SceneInfo sceneInfo : sceneControlInfos) {
            map.put(Long.valueOf(sceneInfo.getSceneId()), sceneInfo);
        }
        for (SceneInfo sceneInfo2 : list) {
            SceneInfo sceneInfo3 = (SceneInfo) map.get(Long.valueOf(sceneInfo2.getSceneId()));
            if (sceneInfo3 == null || sceneInfo2.getUpdateAt() > sceneInfo3.getUpdateAt()) {
                map.put(Long.valueOf(sceneInfo2.getSceneId()), sceneInfo2);
            }
        }
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (SceneInfo sceneInfo4 : map.values()) {
            if (sceneInfo4.getEndAt() >= jCurrentTimeMillis) {
                arrayList.add(sceneInfo4);
            }
        }
        String jsonString = JsonUtil.toJsonString(arrayList);
        MyLog.d("yunzuoye-exam-control", "当前时间currentTime = " + jCurrentTimeMillis + "写入infos=" + jsonString);
        writeSceneControlInfos(jsonString);
    }

    private static boolean updateSceneInfo(SceneInfo sceneInfo) {
        List<SceneInfo> sceneControlInfos = SceneInfoControler.getSceneControlInfos();
        if (sceneControlInfos.contains(sceneInfo)) {
            return true;
        }
        SceneInfo sceneInfo2 = null;
        for (SceneInfo sceneInfo3 : sceneControlInfos) {
            if (sceneInfo.getSceneId() == sceneInfo3.getSceneId()) {
                if (sceneInfo.getUpdateAt() <= sceneInfo3.getUpdateAt()) {
                    return false;
                }
                sceneInfo2 = sceneInfo3;
            }
        }
        if (sceneInfo2 != null) {
            sceneControlInfos.remove(sceneInfo2);
        }
        sceneControlInfos.add(sceneInfo);
        String jsonString = JsonUtil.toJsonString(sceneControlInfos);
        if (jsonString == null) {
            return false;
        }
        writeSceneControlInfos(jsonString);
        return true;
    }

    public static void writeSceneControlInfos(String str) {
        synchronized (LOCK2) {
            SceneInfoControler.writeSceneControlInfos(str);
            SceneInfoControler.refreshSceneInfosCache();
        }
    }
}
