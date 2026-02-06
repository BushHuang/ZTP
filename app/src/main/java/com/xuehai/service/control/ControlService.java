package com.xuehai.service.control;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.xh.xhcore.common.config.XmConfig;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xh.xhcore.common.http.strategy.xh.request.XHRequestOkHttpProxy;
import com.xh.xhcore.common.util.XmJsonUtil;
import com.xuehai.service.BaseService;
import com.xuehai.service.ServiceConfig;
import com.xuehai.service.ServiceError;
import com.xuehai.service.ServiceStatus;
import com.xuehai.service.ServiceUrl;
import com.xuehai.service.control.ControlDialog;
import com.xuehai.service.control.ForbidTime;
import com.xuehai.service.control.core.SceneInfoControler;
import com.xuehai.service.date.DateUtil;
import com.xuehai.service.lib.R;
import com.xuehai.service.utils.ServiceUtil;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class ControlService extends BaseService {
    private static final String TAG = "ControlService";
    private static ForbidTime forbidTime;
    private WeakReference<ControlDialog> controlDialogWeakReference;

    public ControlService(ServiceConfig serviceConfig) {
        super(serviceConfig);
        updateServiceStatus(new ServiceStatus(0, getServiceType(), true, ""));
    }

    private static String getConfigKey(long j, long j2) {
        return "control_key_" + j + "_" + j2;
    }

    private void initDefaultIfNull() {
        if (forbidTime == null) {
            Log.i("ControlService", "本地缓存管控信息为空, 并且未获取到服务端管控信息，使用默认管控");
            ForbidTime forbidTime2 = new ForbidTime();
            forbidTime = forbidTime2;
            forbidTime2.setCurfew(ForbidTime.NightForbid.getDefaultNightForbid());
            forbidTime.setPeriods(ForbidTime.LongTime.getDefaultLongTime());
        }
    }

    private ControlDialog resetDialog(Context context, ControlDialog.ControlCallBack controlCallBack) {
        WeakReference<ControlDialog> weakReference = this.controlDialogWeakReference;
        ControlDialog controlDialog = weakReference != null ? weakReference.get() : null;
        if (controlDialog != null && controlDialog.isShowing()) {
            Context context2 = controlDialog.getContext();
            if ((context2 instanceof Activity) && !((Activity) context2).isFinishing()) {
                controlDialog.dismiss();
            }
        }
        ControlDialog controlDialog2 = new ControlDialog(context, controlCallBack);
        this.controlDialogWeakReference = new WeakReference<>(controlDialog2);
        return controlDialog2;
    }

    public static void saveControlData(long j, long j2, String str) {
        Log.i("ControlService", String.format("保存管控数据(%s:%s)! : %s", Long.valueOf(j), Long.valueOf(j2), str));
        XmConfig.getControlConfig().setProperty(getConfigKey(j, j2), str);
    }

    public static void syncControlData(long j, long j2) {
        forbidTime = (ForbidTime) XmJsonUtil.parseJson(XmConfig.getControlConfig().getProperty(getConfigKey(j, j2)), ForbidTime.class);
        Log.i("ControlService", "从本地文件中同步管控数据到内存 : " + forbidTime);
    }

    public boolean checkControlAndShow(Context context, String str, ControlDialog.ControlCallBack controlCallBack) {
        ControlDialog controlDialog = getControlDialog(context, str, true, controlCallBack);
        if (controlDialog == null) {
            return false;
        }
        controlDialog.show();
        return true;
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
        ControlDialog longForbidsDialog = getLongForbidsDialog(context, str, true, controlCallBack);
        if (longForbidsDialog == null) {
            return false;
        }
        longForbidsDialog.show();
        return true;
    }

    public boolean checkNightForbidsAndShow(Context context, ControlDialog.ControlCallBack controlCallBack) {
        ControlDialog nightForbidsDialog = getNightForbidsDialog(context, true, controlCallBack);
        if (nightForbidsDialog == null) {
            return false;
        }
        nightForbidsDialog.show();
        return true;
    }

    public boolean checkSceneControlAndShow(Context context, String str, ControlDialog.ControlCallBack controlCallBack) {
        ControlDialog sceneControlDialog = getSceneControlDialog(context, str, controlCallBack);
        if (sceneControlDialog == null) {
            return false;
        }
        sceneControlDialog.show();
        return true;
    }

    public ControlDialog getControlDialog(Context context, String str, boolean z, ControlDialog.ControlCallBack controlCallBack) {
        if (SceneInfoControler.isUsedSceneApp(str, System.currentTimeMillis()) != null) {
            return null;
        }
        ControlDialog sceneControlDialog = getSceneControlDialog(context, str, controlCallBack);
        if (sceneControlDialog != null) {
            return sceneControlDialog;
        }
        ControlDialog nightForbidsDialog = getNightForbidsDialog(context, z, controlCallBack);
        if (nightForbidsDialog != null && !nightForbidsDialog.isForward()) {
            return nightForbidsDialog;
        }
        ControlDialog longForbidsDialog = getLongForbidsDialog(context, str, z, controlCallBack);
        return ((longForbidsDialog == null || longForbidsDialog.isForward()) && nightForbidsDialog != null) ? nightForbidsDialog : longForbidsDialog;
    }

    public ControlDialog getCustomControlDialog(Context context, String str, ControlSwitch controlSwitch, boolean z, ControlDialog.ControlCallBack controlCallBack) {
        if (controlSwitch.isScene()) {
            if (SceneInfoControler.isUsedSceneApp(str, System.currentTimeMillis()) != null) {
                return null;
            }
            ControlDialog sceneControlDialog = getSceneControlDialog(context, str, controlCallBack);
            if (sceneControlDialog != null) {
                return sceneControlDialog;
            }
        }
        ControlDialog nightForbidsDialog = controlSwitch.isNightForbid() ? getNightForbidsDialog(context, z, controlCallBack) : null;
        if (nightForbidsDialog != null && !nightForbidsDialog.isForward()) {
            return nightForbidsDialog;
        }
        ControlDialog longForbidsDialog = controlSwitch.isLongTime() ? getLongForbidsDialog(context, str, z, controlCallBack) : null;
        return ((longForbidsDialog == null || longForbidsDialog.isForward()) && nightForbidsDialog != null) ? nightForbidsDialog : longForbidsDialog;
    }

    public ForbidTime getForbidTime() {
        initDefaultIfNull();
        return forbidTime;
    }

    public ForbidTime.LongTime getLongForbidData(String str, long j, boolean z) {
        Log.i("ControlService", "查询课时管控时间段");
        List<ForbidTime.LongTime> periods = getForbidTime().getPeriods();
        if (periods != null && !periods.isEmpty()) {
            ForbidTime.LongTime longTime = null;
            for (ForbidTime.LongTime longTime2 : periods) {
                if (str.equalsIgnoreCase(longTime2.getPackageName())) {
                    long beginTime = longTime2.getBeginTime();
                    if (j > beginTime && j < longTime2.getEndTime()) {
                        Log.i("ControlService", "存在长期管控: " + longTime2.toString());
                        return longTime2;
                    }
                    if (z && beginTime > j && (longTime == null || beginTime < longTime.getBeginTime())) {
                        longTime = longTime2;
                    }
                }
            }
            if (longTime == null) {
                return null;
            }
            int forwardMinute = longTime.getForwardMinute(j);
            if (z && forwardMinute > 0) {
                Log.i("ControlService", "存在需要提前提醒段管控时段: " + longTime.toString());
                return longTime;
            }
        }
        return null;
    }

    public ControlDialog getLongForbidsDialog(Context context, String str, long j, boolean z, ControlDialog.ControlCallBack controlCallBack) {
        Log.i("ControlService", "检查课时管控");
        ForbidTime.LongTime longForbidData = getLongForbidData(str, j, z);
        if (longForbidData == null) {
            return null;
        }
        ControlDialog controlDialogResetDialog = resetDialog(context, controlCallBack);
        if (j >= longForbidData.getBeginTime()) {
            if (TextUtils.isEmpty(ServiceUtil.getAppName(context, str))) {
                return null;
            }
            controlDialogResetDialog.setImageView(R.mipmap.pic_time).setTitle("合理安排时间").setContent(String.format(Locale.getDefault(), "您所在的班级%s-%s限制使用【%s】,请合理安排学习时间!", DateUtil.timeMillisToString(longForbidData.getBeginTime(), "HH:mm"), DateUtil.timeMillisToString(longForbidData.getEndTime(), "HH:mm"), ServiceUtil.getAppName(context, str))).setCancelBtn("我知道了").setForward(false);
            return controlDialogResetDialog;
        }
        if (z) {
            int forwardMinute = longForbidData.getForwardMinute(j);
            if (z && forwardMinute > 0) {
                controlDialogResetDialog.setImageView(R.mipmap.pic_count_down_time).setTitle(forwardMinute + "分钟后限制使用").setContent("该应用于" + forwardMinute + "分钟后限制使用,请合理安排学习时间!").setSureBtn("我知道了").setCancelBtn("退出应用").setForward(true);
                return controlDialogResetDialog;
            }
        }
        return null;
    }

    public ControlDialog getLongForbidsDialog(Context context, String str, boolean z, ControlDialog.ControlCallBack controlCallBack) {
        return getLongForbidsDialog(context, str, System.currentTimeMillis(), z, controlCallBack);
    }

    public ForbidTime.NightForbid getNightForbids() {
        long beginTime;
        long endTime;
        ForbidTime.NightForbid curfew = getForbidTime().getCurfew();
        if (curfew != null) {
            beginTime = curfew.getBeginTime();
            endTime = curfew.getEndTime();
        } else {
            beginTime = 0;
            endTime = 0;
        }
        if (curfew == null || beginTime == 0 || endTime == 0) {
            Log.i("ControlService", "没有获取到服务端夜禁时间, 使用本地默认 22:30 - 6:00");
            curfew = ForbidTime.NightForbid.getDefaultNightForbid();
        }
        Log.i("ControlService", "返回夜禁数据 : " + curfew);
        return curfew;
    }

    public ControlDialog getNightForbidsDialog(Context context, long j, boolean z, ControlDialog.ControlCallBack controlCallBack) {
        ForbidTime.NightForbid nightForbids = getNightForbids();
        ControlDialog controlDialogResetDialog = resetDialog(context, controlCallBack);
        if (nightForbids.isInCurfew(j)) {
            controlDialogResetDialog.setImageView(R.mipmap.pic_night).setTitle("注意休息").setContent(String.format(Locale.getDefault(), "%s-次日%s为应用夜禁时间,请合理安排时间，注意休息!", DateUtil.timeMillisToString(nightForbids.getFormatBeginTime(), "HH:mm"), DateUtil.timeMillisToString(nightForbids.getFormatEndTime(), "HH:mm"))).setCancelBtn("我知道了").setForward(false);
            return controlDialogResetDialog;
        }
        int forwardMinute = nightForbids.getForwardMinute(j);
        if (!z || forwardMinute <= 0) {
            return null;
        }
        controlDialogResetDialog.setImageView(R.mipmap.pic_count_down_time).setTitle(forwardMinute + "分钟后限制使用").setContent("亲爱的同学，该应用于" + forwardMinute + "分钟后进入夜禁时间，请合理安排时间，注意休息！").setSureBtn("我知道了").setCancelBtn("退出应用").setForward(true);
        return controlDialogResetDialog;
    }

    public ControlDialog getNightForbidsDialog(Context context, boolean z, ControlDialog.ControlCallBack controlCallBack) {
        return getNightForbidsDialog(context, System.currentTimeMillis(), z, controlCallBack);
    }

    public ControlDialog getSceneControlDialog(final Context context, final String str, final ControlDialog.ControlCallBack controlCallBack) {
        Log.i("ControlService", "检查情景管控");
        SceneInfo sceneInfoCheckSceneControl = SceneInfoControler.checkSceneControl(str, System.currentTimeMillis());
        if (sceneInfoCheckSceneControl == null) {
            return null;
        }
        ControlDialog imageView = resetDialog(context, new ControlDialog.ControlCallBack() {
            @Override
            public void onExit() {
                if (controlCallBack != null) {
                    context.getPackageManager().getLaunchIntentForPackage(str);
                    controlCallBack.onExit();
                }
            }

            @Override
            public void onSure() {
            }
        }).setImageView(R.mipmap.pic_time);
        imageView.setContent(sceneInfoCheckSceneControl.getMessage()).setIsBlur(true).setCancelBtn("我知道了");
        return imageView;
    }

    public List<SceneInfo> getSceneInfos() {
        return SceneInfoControler.getSceneControlInfos();
    }

    public void reqControlData(Context context, final long j, final long j2, final XHRequestCallBack.HttpCallBack<ForbidTime> httpCallBack) {
        if (forbidTime == null) {
            syncControlData(j, j2);
        }
        HashMap map = new HashMap();
        map.put("schoolId", String.valueOf(j));
        map.put("userId", String.valueOf(j2));
        final ServiceUrl serviceUrl = getServiceUrl(0);
        String strBuildGetRequest = ServiceUtil.buildGetRequest(serviceUrl.getMicroUrl("/api/v1/forbidden/detail"), map);
        if (!TextUtils.isEmpty(strBuildGetRequest)) {
            ((XHRequestOkHttpProxy) get(strBuildGetRequest).setCallback(new XHRequestCallBack.HttpCallBack<String>() {
                @Override
                public void failed(int i, String str) {
                    Log.e("ControlService", "加载管控数据失败!" + str + " - " + i);
                    serviceUrl.nextMicro();
                    XHRequestCallBack.HttpCallBack httpCallBack2 = httpCallBack;
                    if (httpCallBack2 != null) {
                        httpCallBack2.failed(i, str);
                    }
                }

                @Override
                public void success(String str) {
                    Log.i("ControlService", "加载管控数据 : " + str);
                    ForbidTime forbidTime2 = (ForbidTime) XmJsonUtil.parseJson(str, ForbidTime.class);
                    if (forbidTime2 == null) {
                        Log.e("ControlService", "管控数据解析失败!");
                        XHRequestCallBack.HttpCallBack httpCallBack2 = httpCallBack;
                        if (httpCallBack2 != null) {
                            httpCallBack2.failed(-1, "管控数据解析失败");
                            return;
                        }
                        return;
                    }
                    ControlService.saveControlData(j, j2, str);
                    ControlService.syncControlData(j, j2);
                    XHRequestCallBack.HttpCallBack httpCallBack3 = httpCallBack;
                    if (httpCallBack3 != null) {
                        httpCallBack3.success(forbidTime2);
                    }
                }
            })).request();
            SyncService.start(context, j, j2);
        } else if (httpCallBack != null) {
            httpCallBack.failed(ServiceError.NO_SERVER_URL.getErrorCode(), ServiceError.NO_SERVER_URL.getErrorMsg());
        }
    }
}
