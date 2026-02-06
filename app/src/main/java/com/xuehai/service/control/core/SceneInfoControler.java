package com.xuehai.service.control.core;

import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xh.xhcore.common.util.MMKVUtil;
import com.xh.xhcore.common.util.XmJsonUtil;
import com.xuehai.provider.core.db.CPVDUserData;
import com.xuehai.provider.core.dto.CPVDUser;
import com.xuehai.service.control.SceneInfo;
import com.xuehai.service.log.ServiceLog;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Deprecated
public class SceneInfoControler {
    public static final String ACTION_CLEAR_SCENE_CACHE = "com.xuehai.control.action_clear_scene_cache";
    public static final String ACTION_START_SCENE_CONTROL = "com.xuehai.control.action.start_scene_control";
    public static final String ACTION_STOP_SCENE_CONTROL = "com.xuehai.control.action.stop_scene_control";
    public static final String CIPHERTEXT = "ciphertext";
    public static final String FORCE_CLOSE = "force_close";
    public static final String PACKAGE_NAME = "package_name";
    public static final String SCENE_CONTROL_CONFIG_FILE_NAME = "sceneControl.ini";
    private static final String TAG = "SceneInfoManager";
    private static volatile List<SceneInfo> sceneInfos;

    public static SceneInfo checkSceneControl(String str, long j) {
        ServiceLog.d("SceneInfoManager", "检查情景管控 : " + str + ",time=" + j);
        for (SceneInfo sceneInfo : getSceneInfos()) {
            if (sceneInfo.isInScene(str, j)) {
                ServiceLog.d("SceneInfoManager", "受到情景管控 : " + sceneInfo.toString());
                return sceneInfo;
            }
        }
        return null;
    }

    public static List<SceneInfo> getSceneControlInfos() {
        List<SceneInfo> sceneInfos2 = getSceneInfos();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(sceneInfos2);
        return arrayList;
    }

    public static String getSceneControlKey(long j) {
        return "scene_control_key_" + j;
    }

    public static String getSceneControlPath(int i, long j) {
        return Environment.getExternalStorageDirectory().getAbsolutePath() + "/xuehai/config/" + i + File.separator + j + "/sceneControl.ini";
    }

    private static List<SceneInfo> getSceneInfos() {
        ServiceLog.d("SceneInfoManager", "getSceneInfos");
        if (sceneInfos == null) {
            sceneInfos = readSceneControlInfos();
        }
        ServiceLog.d("SceneInfoManager", "return sceneInfos=" + new Gson().toJson(sceneInfos));
        return sceneInfos;
    }

    public static SceneInfo isUsedSceneApp(String str, long j) {
        ServiceLog.d("SceneInfoManager", "检查是否是情景管控需要使用的应用 : " + str);
        for (SceneInfo sceneInfo : getSceneInfos()) {
            if (sceneInfo.isUsed(str, j)) {
                ServiceLog.d("SceneInfoManager", "情景管控使用中的应用 : " + sceneInfo.toString());
                return sceneInfo;
            }
        }
        return null;
    }

    public static List<SceneInfo> readSceneControlInfos() {
        String sceneControlJson = readSceneControlJson();
        ServiceLog.d("SceneInfoManager", "读取情景管控数据:" + sceneControlJson);
        List<SceneInfo> jsonToList = XmJsonUtil.parseJsonToList(sceneControlJson, new TypeToken<List<SceneInfo>>() {
        }.getType());
        return jsonToList == null ? new ArrayList() : jsonToList;
    }

    public static String readSceneControlJson() {
        CPVDUser user = CPVDUserData.getUser(XhBaseApplication.mContext);
        if (user == null) {
            ServiceLog.d("SceneInfoManager", "readSceneControlJson:cpvdUser==null");
            return null;
        }
        String sceneControlPath = getSceneControlPath(user.getEnvironment(), user.getSchoolId());
        String string = MMKVUtil.getString(sceneControlPath, getSceneControlKey(user.getUserId()), "");
        ServiceLog.d("SceneInfoManager", "readSceneControlJson==>CPVDUser:userId=" + user.getUserId() + ",schoolId=" + user.getSchoolId() + ",getEnvironment=" + user.getEnvironment() + "result=" + string + ",sceneControlPath" + sceneControlPath);
        return string;
    }

    public static void refreshSceneInfosCache() {
        sceneInfos = null;
    }

    public static void sendClearCacheBroadcast() {
        ServiceLog.d("SceneInfoManager", "发送清除情景管控缓存广播。");
        XhBaseApplication.mContext.sendBroadcast(new Intent("com.xuehai.control.action_clear_scene_cache"));
    }

    public static void startSceneControl(Context context, String str) {
        ServiceLog.d("SceneInfoManager", "应用主动开启情景管控");
        Intent intent = new Intent("com.xuehai.control.action.start_scene_control");
        intent.putExtra("ciphertext", str);
        intent.putExtra("package_name", context.getPackageName());
        context.sendBroadcast(intent);
    }

    public static void stopSceneControl(Context context, String str, boolean z) {
        ServiceLog.d("SceneInfoManager", "应用主动关闭情景管控");
        Intent intent = new Intent("com.xuehai.control.action.stop_scene_control");
        intent.putExtra("ciphertext", str);
        intent.putExtra("package_name", context.getPackageName());
        intent.putExtra("force_close", z);
        context.sendBroadcast(intent);
    }

    public static void writeSceneControlInfos(String str) {
        if (str.equals(readSceneControlJson())) {
            ServiceLog.d("SceneInfoManager", "情景管控无变动，无需存储。");
            return;
        }
        CPVDUser user = CPVDUserData.getUser(XhBaseApplication.mContext);
        if (user == null) {
            ServiceLog.d("SceneInfoManager", "writeSceneControlInfos:cpvdUser==null");
            return;
        }
        String sceneControlPath = getSceneControlPath(user.getEnvironment(), user.getSchoolId());
        ServiceLog.d("SceneInfoManager", "writeSceneControlInfos==>CPVDUser:userId=" + user.getUserId() + ",schoolId=" + user.getSchoolId() + ",getEnvironment=" + user.getEnvironment() + "sceneJson=" + str + ",sceneControlPath" + sceneControlPath);
        MMKVUtil.put(sceneControlPath, getSceneControlKey(user.getUserId()), str);
        sendClearCacheBroadcast();
    }
}
