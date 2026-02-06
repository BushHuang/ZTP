package com.xuehai.service.control;

import android.content.Context;
import com.xuehai.service.control.ControlDialog;
import com.xuehai.service.control.scene.SceneControlManager;
import com.xuehai.service.control.time.TimeControlManager;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J8\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J&\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010J\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¨\u0006\u0017"}, d2 = {"Lcom/xuehai/service/control/ControlManager;", "", "()V", "checkControlStatus", "", "req", "Lcom/xuehai/service/control/ControlReq;", "createControlDialog", "Lcom/xuehai/service/control/ControlDialog;", "context", "Landroid/content/Context;", "packageName", "", "forwardTipMinute", "", "timeControl", "Lcom/xuehai/service/control/TimeControl;", "controlCallBack", "Lcom/xuehai/service/control/ControlDialog$ControlCallBack;", "findClosedControl", "one", "two", "getControlData", "business_release"}, k = 1, mv = {1, 1, 15})
public final class ControlManager {
    public static final ControlManager INSTANCE = new ControlManager();

    private ControlManager() {
    }

    @JvmStatic
    public static final boolean checkControlStatus(ControlReq req) {
        Intrinsics.checkParameterIsNotNull(req, "req");
        Context context = req.getContext();
        String packageName = req.getPackageName();
        boolean zIsEnable$default = req.getNeedSceneControl() ? ControlDataKt.isEnable$default(SceneControlManager.getSceneControlData(context, packageName), 0L, 1, null) : false;
        if (zIsEnable$default) {
            return true;
        }
        if (req.getNeedLongTimeControl()) {
            zIsEnable$default = ControlDataKt.isEnable$default(TimeControlManager.getLongTimeControlData(context, packageName), 0L, 1, null);
        }
        if (zIsEnable$default) {
            return true;
        }
        return req.getNeedNightControl() ? ControlDataKt.isEnable$default(TimeControlManager.getNightControlData(context, packageName), 0L, 1, null) : zIsEnable$default;
    }

    @JvmStatic
    public static final ControlDialog createControlDialog(Context context, String packageName, int forwardTipMinute, TimeControl timeControl, ControlDialog.ControlCallBack controlCallBack) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        if (timeControl instanceof SceneControl) {
            return SceneControlManager.getSceneControlDialog(context, (SceneControl) timeControl, controlCallBack);
        }
        if (timeControl instanceof LongTimeControl) {
            return TimeControlManager.INSTANCE.getLongTimeControlDialog(context, packageName, forwardTipMinute, (LongTimeControl) timeControl, controlCallBack);
        }
        if (timeControl instanceof NightControl) {
            return TimeControlManager.getNightControlDialog(context, forwardTipMinute, (NightControl) timeControl, controlCallBack);
        }
        return null;
    }

    @JvmStatic
    public static final ControlDialog createControlDialog(Context context, String str, TimeControl timeControl, ControlDialog.ControlCallBack controlCallBack) {
        return createControlDialog$default(context, str, 0, timeControl, controlCallBack, 4, null);
    }

    @JvmStatic
    public static final ControlDialog createControlDialog(ControlReq req, int forwardTipMinute, ControlDialog.ControlCallBack controlCallBack) {
        Intrinsics.checkParameterIsNotNull(req, "req");
        return createControlDialog(req.getContext(), req.getPackageName(), forwardTipMinute, getControlData(req, forwardTipMinute), controlCallBack);
    }

    @JvmStatic
    public static final ControlDialog createControlDialog(ControlReq controlReq, ControlDialog.ControlCallBack controlCallBack) {
        return createControlDialog$default(controlReq, 0, controlCallBack, 2, null);
    }

    public static ControlDialog createControlDialog$default(Context context, String str, int i, TimeControl timeControl, ControlDialog.ControlCallBack controlCallBack, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 5;
        }
        return createControlDialog(context, str, i, timeControl, controlCallBack);
    }

    public static ControlDialog createControlDialog$default(ControlReq controlReq, int i, ControlDialog.ControlCallBack controlCallBack, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 5;
        }
        return createControlDialog(controlReq, i, controlCallBack);
    }

    @JvmStatic
    public static final TimeControl getControlData(ControlReq req, int forwardTipMinute) {
        Intrinsics.checkParameterIsNotNull(req, "req");
        Context context = req.getContext();
        String packageName = req.getPackageName();
        SceneControl sceneControlData = (SceneControl) null;
        if (req.getNeedSceneControl()) {
            sceneControlData = SceneControlManager.getSceneControlData(context, packageName);
        }
        if (ControlDataKt.isEnable$default(sceneControlData, 0L, 1, null)) {
            return sceneControlData;
        }
        NightControl nightControlData = (NightControl) null;
        if (req.getNeedNightControl()) {
            nightControlData = TimeControlManager.getNightControlData(context, packageName);
        }
        if (nightControlData != null && ControlDataKt.isEnable$default(nightControlData, 0L, 1, null)) {
            return nightControlData;
        }
        LongTimeControl longTimeControlData = (TimeControl) null;
        if (req.getNeedLongTimeControl()) {
            longTimeControlData = TimeControlManager.getLongTimeControlData(context, packageName);
        }
        TimeControl timeControl = longTimeControlData;
        if (timeControl != null && ControlDataKt.isEnable$default(timeControl, 0L, 1, null)) {
            return timeControl;
        }
        if (nightControlData != null && TimeControl.isInForward$default(nightControlData, 0L, forwardTipMinute, 1, null)) {
            return nightControlData;
        }
        if (timeControl != null && TimeControl.isInForward$default(timeControl, 0L, forwardTipMinute, 1, null)) {
            return timeControl;
        }
        ControlManager controlManager = INSTANCE;
        return controlManager.findClosedControl(controlManager.findClosedControl(sceneControlData, nightControlData), timeControl);
    }

    public static TimeControl getControlData$default(ControlReq controlReq, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 5;
        }
        return getControlData(controlReq, i);
    }

    public final TimeControl findClosedControl(TimeControl one, TimeControl two) {
        return (one != null ? one.getBeginTime() : 0L) <= (two != null ? two.getBeginTime() : 0L) ? one : two;
    }
}
