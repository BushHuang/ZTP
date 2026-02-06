package com.xuehai.service.control;

import android.content.Context;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xuehai.service.ServerConfig;
import com.xuehai.service.control.ControlDialog;
import com.xuehai.service.control.ForbidTime;
import com.xuehai.service.control.loader.DataLoader;
import com.xuehai.service.control.scene.SceneControlManager;
import com.xuehai.service.control.time.TimeControlManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Deprecated
public class ControlServer {
    private static final int FORWARD_MIN = 5;
    private static volatile ControlServer server;
    private final ControlService controlService = new ControlService(ServerConfig.getConfig().controlServiceConfig());

    public static ControlServer getInstance() {
        if (server == null) {
            synchronized (ControlServer.class) {
                if (server == null) {
                    server = new ControlServer();
                }
            }
        }
        return server;
    }

    public boolean checkControlAndShow(Context context, String str, ControlDialog.ControlCallBack controlCallBack) {
        ControlSwitch controlSwitch = new ControlSwitch();
        controlSwitch.setLongTime(true);
        controlSwitch.setNightForbid(true);
        controlSwitch.setScene(true);
        return checkCustomControlAndShow(context, str, controlSwitch, controlCallBack);
    }

    public boolean checkCustomControlAndShow(Context context, String str, ControlSwitch controlSwitch, ControlDialog.ControlCallBack controlCallBack) {
        ControlDialog customControlDialog = getCustomControlDialog(context, str, controlSwitch, true, controlCallBack);
        if (customControlDialog == null) {
            return false;
        }
        customControlDialog.show();
        return true;
    }

    public boolean checkLongForbidsAndShow(Context context, String str, ControlDialog.ControlCallBack controlCallBack) {
        ControlSwitch controlSwitch = new ControlSwitch();
        controlSwitch.setLongTime(true);
        controlSwitch.setNightForbid(false);
        controlSwitch.setScene(false);
        return checkCustomControlAndShow(context, str, controlSwitch, controlCallBack);
    }

    public boolean checkNightForbidsAndShow(Context context, ControlDialog.ControlCallBack controlCallBack) {
        ControlSwitch controlSwitch = new ControlSwitch();
        controlSwitch.setLongTime(false);
        controlSwitch.setNightForbid(true);
        controlSwitch.setScene(false);
        return checkCustomControlAndShow(context, context.getPackageName(), controlSwitch, controlCallBack);
    }

    public boolean checkSceneControlAndShow(Context context, String str, ControlDialog.ControlCallBack controlCallBack) {
        ControlSwitch controlSwitch = new ControlSwitch();
        controlSwitch.setLongTime(false);
        controlSwitch.setNightForbid(false);
        controlSwitch.setScene(true);
        return checkCustomControlAndShow(context, str, controlSwitch, controlCallBack);
    }

    public ControlDialog getControlDialog(Context context, String str, boolean z, ControlDialog.ControlCallBack controlCallBack) {
        return getCustomControlDialog(context, str, new ControlSwitch(), z, controlCallBack);
    }

    public ControlService getControlService() {
        return this.controlService;
    }

    public ForbidTime.LongTime getCurLongForbidData(Context context, String str, boolean z) {
        LongTimeControl longTimeControlData = TimeControlManager.getLongTimeControlData(context, str);
        if (longTimeControlData == null) {
            return null;
        }
        if (!z && longTimeControlData.isInForward(System.currentTimeMillis(), 5)) {
            return null;
        }
        ForbidTime.LongTime longTime = new ForbidTime.LongTime();
        longTime.setBeginTime(longTimeControlData.getBeginTime());
        longTime.setEndTime(longTimeControlData.getEndTime());
        return longTime;
    }

    public ControlDialog getCustomControlDialog(Context context, String str, ControlSwitch controlSwitch, boolean z, ControlDialog.ControlCallBack controlCallBack) {
        ControlReq controlReq = new ControlReq(context, str);
        controlReq.copy(controlSwitch);
        return ControlManager.createControlDialog(controlReq, z ? 5 : 0, controlCallBack);
    }

    public ForbidTime getForbidTime(Context context) {
        ForbidTime forbidTime = new ForbidTime();
        forbidTime.setCurfew(getNightForbids(context));
        ForbidTime.LongTime curLongForbidData = getCurLongForbidData(context, context.getPackageName(), true);
        if (curLongForbidData != null) {
            forbidTime.setPeriods(Collections.singletonList(curLongForbidData));
        }
        return forbidTime;
    }

    public ControlDialog getLongForbidsDialog(Context context, String str, boolean z, ControlDialog.ControlCallBack controlCallBack) {
        ControlSwitch controlSwitch = new ControlSwitch();
        controlSwitch.setLongTime(true);
        controlSwitch.setNightForbid(false);
        controlSwitch.setScene(false);
        return getCustomControlDialog(context, str, controlSwitch, z, controlCallBack);
    }

    public ForbidTime.NightForbid getNightForbids(Context context) {
        NightControl nightControlData = TimeControlManager.getNightControlData(context, context.getPackageName());
        if (nightControlData == null) {
            return ForbidTime.NightForbid.getDefaultNightForbid();
        }
        ForbidTime.NightForbid nightForbid = new ForbidTime.NightForbid();
        nightForbid.setBeginTime(nightControlData.getBeginTime());
        nightForbid.setEndTime(nightControlData.getEndTime());
        return nightForbid;
    }

    public ControlDialog getNightForbidsDialog(Context context, boolean z, ControlDialog.ControlCallBack controlCallBack) {
        ControlSwitch controlSwitch = new ControlSwitch();
        controlSwitch.setLongTime(false);
        controlSwitch.setNightForbid(true);
        return getCustomControlDialog(context, context.getPackageName(), controlSwitch, z, controlCallBack);
    }

    public ControlDialog getSceneControlDialog(Context context, String str, ControlDialog.ControlCallBack controlCallBack) {
        ControlSwitch controlSwitch = new ControlSwitch();
        controlSwitch.setLongTime(false);
        controlSwitch.setNightForbid(false);
        controlSwitch.setScene(true);
        return getCustomControlDialog(context, str, controlSwitch, true, controlCallBack);
    }

    public List<SceneInfo> getSceneInfos(Context context) {
        SceneControl sceneControlData = SceneControlManager.getSceneControlData(context, context.getPackageName());
        if (sceneControlData == null) {
            return new ArrayList();
        }
        SceneInfo sceneInfo = new SceneInfo();
        sceneInfo.setStartAt(sceneControlData.getBeginTime());
        sceneInfo.setEndAt(sceneControlData.getEndTime());
        sceneInfo.setMessage(sceneControlData.getMessage());
        return Collections.singletonList(sceneInfo);
    }

    public void reqControlData(Context context, long j, long j2, XHRequestCallBack.HttpCallBack<ForbidTime> httpCallBack) {
        DataLoader.getInstance().syncControlData(context, j, j2, httpCallBack);
    }

    @Deprecated
    public void startControl(Context context, long j, long j2) {
        reqControlData(context, j, j2, null);
    }
}
