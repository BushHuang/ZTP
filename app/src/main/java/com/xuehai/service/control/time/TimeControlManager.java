package com.xuehai.service.control.time;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.xuehai.service.control.ControlBroadcastReceiver;
import com.xuehai.service.control.ControlDataKt;
import com.xuehai.service.control.ControlDialog;
import com.xuehai.service.control.ControlDialogManager;
import com.xuehai.service.control.LongTimeControl;
import com.xuehai.service.control.ModuleControl;
import com.xuehai.service.control.NightControl;
import com.xuehai.service.control.TimeControl;
import com.xuehai.service.control.loader.DataLoader;
import com.xuehai.service.date.DateUtil;
import com.xuehai.service.lib.R;
import com.xuehai.service.utils.ServiceUtil;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0007J,\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ6\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ \u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0007J.\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J,\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/xuehai/service/control/time/TimeControlManager;", "", "()V", "TAG", "", "getLongTimeControlData", "Lcom/xuehai/service/control/LongTimeControl;", "context", "Landroid/content/Context;", "packageName", "getLongTimeControlDialog", "Lcom/xuehai/service/control/ControlDialog;", "forwardTipMinute", "", "controlCallBack", "Lcom/xuehai/service/control/ControlDialog$ControlCallBack;", "longTime", "getModuleControlData", "Lcom/xuehai/service/control/ModuleControl;", "module", "getNightControlData", "Lcom/xuehai/service/control/NightControl;", "getNightControlDialog", "nightControl", "notifyTimeControlChanged", "", "controlType", "business_release"}, k = 1, mv = {1, 1, 15})
public final class TimeControlManager {
    public static final TimeControlManager INSTANCE = new TimeControlManager();
    private static final String TAG = "TimeControlManager";

    private TimeControlManager() {
    }

    @JvmStatic
    public static final LongTimeControl getLongTimeControlData(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        return DataLoader.INSTANCE.getInstance().loadLongTimeControl(context, packageName);
    }

    public static ControlDialog getLongTimeControlDialog$default(TimeControlManager timeControlManager, Context context, String str, int i, ControlDialog.ControlCallBack controlCallBack, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 5;
        }
        return timeControlManager.getLongTimeControlDialog(context, str, i, controlCallBack);
    }

    @JvmStatic
    public static final NightControl getNightControlData(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        return DataLoader.INSTANCE.getInstance().loadNightControl(context, packageName);
    }

    @JvmStatic
    public static final ControlDialog getNightControlDialog(Context context, int forwardTipMinute, NightControl nightControl, ControlDialog.ControlCallBack controlCallBack) {
        int forwardMinute$default;
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (nightControl == null) {
            return null;
        }
        ControlDialog controlDialogResetDialog = ControlDialogManager.INSTANCE.resetDialog(context, controlCallBack);
        if (ControlDataKt.isEnable$default(nightControl, 0L, 1, null)) {
            ControlDialog title = controlDialogResetDialog.setImageView(R.mipmap.pic_night).setTitle("注意休息");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
            String str = String.format(locale, "%s-次日%s为应用夜禁时间,请合理安排时间，注意休息!", Arrays.copyOf(new Object[]{DateUtil.timeMillisToString(nightControl.getFormatBeginTime(), "HH:mm"), DateUtil.timeMillisToString(nightControl.getFormatEndTime(), "HH:mm")}, 2));
            Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(locale, format, *args)");
            ControlDialog cancelBtn = title.setContent(str).setCancelBtn("我知道了");
            Intrinsics.checkExpressionValueIsNotNull(cancelBtn, "controlDialog.setImageVi…    .setCancelBtn(\"我知道了\")");
            cancelBtn.setForward(false);
            return controlDialogResetDialog;
        }
        if (forwardTipMinute <= 0 || 1 > (forwardMinute$default = TimeControl.getForwardMinute$default(nightControl, 0L, forwardTipMinute, 1, null)) || forwardTipMinute < forwardMinute$default) {
            return null;
        }
        ControlDialog cancelBtn2 = controlDialogResetDialog.setImageView(R.mipmap.pic_count_down_time).setTitle(String.valueOf(forwardMinute$default) + "分钟后限制使用").setContent("亲爱的同学，该应用于" + forwardMinute$default + "分钟后进入夜禁时间，请合理安排时间，注意休息！").setSureBtn("我知道了").setCancelBtn("退出应用");
        Intrinsics.checkExpressionValueIsNotNull(cancelBtn2, "controlDialog.setImageVi…    .setCancelBtn(\"退出应用\")");
        cancelBtn2.setForward(true);
        return controlDialogResetDialog;
    }

    @JvmStatic
    public static final ControlDialog getNightControlDialog(Context context, String packageName, int forwardTipMinute, ControlDialog.ControlCallBack controlCallBack) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        return getNightControlDialog(context, forwardTipMinute, getNightControlData(context, packageName), controlCallBack);
    }

    @JvmStatic
    public static final void notifyTimeControlChanged(Context context, String controlType, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(controlType, "controlType");
        ControlBroadcastReceiver.INSTANCE.notifyControlDataChanged$business_release(context, controlType, packageName);
    }

    public static void notifyTimeControlChanged$default(Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = (String) null;
        }
        notifyTimeControlChanged(context, str, str2);
    }

    public final ControlDialog getLongTimeControlDialog(Context context, String packageName, int forwardTipMinute, ControlDialog.ControlCallBack controlCallBack) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        return getLongTimeControlDialog(context, packageName, forwardTipMinute, getLongTimeControlData(context, packageName), controlCallBack);
    }

    public final ControlDialog getLongTimeControlDialog(Context context, String packageName, int forwardTipMinute, LongTimeControl longTime, ControlDialog.ControlCallBack controlCallBack) {
        int forwardMinute;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        Log.i("TimeControlManager", "检查课时管控");
        if (longTime == null) {
            return null;
        }
        ControlDialog controlDialogResetDialog = ControlDialogManager.INSTANCE.resetDialog(context, controlCallBack);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (ControlDataKt.isEnable$default(longTime, 0L, 1, null)) {
            if (TextUtils.isEmpty(ServiceUtil.getAppName(context, packageName))) {
                return null;
            }
            ControlDialog title = controlDialogResetDialog.setImageView(R.mipmap.pic_time).setTitle("合理安排时间");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
            String str = String.format(locale, "您所在的班级%s-%s限制使用【%s】,请合理安排学习时间!", Arrays.copyOf(new Object[]{DateUtil.timeMillisToString(longTime.getBeginTime(), "HH:mm"), DateUtil.timeMillisToString(longTime.getEndTime(), "HH:mm"), ServiceUtil.getAppName(context, packageName)}, 3));
            Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(locale, format, *args)");
            ControlDialog cancelBtn = title.setContent(str).setCancelBtn("我知道了");
            Intrinsics.checkExpressionValueIsNotNull(cancelBtn, "controlDialog.setImageVi…   ).setCancelBtn(\"我知道了\")");
            cancelBtn.setForward(false);
            return controlDialogResetDialog;
        }
        if (forwardTipMinute <= 0 || 1 > (forwardMinute = longTime.getForwardMinute(jCurrentTimeMillis, forwardTipMinute)) || forwardTipMinute < forwardMinute) {
            return null;
        }
        ControlDialog cancelBtn2 = controlDialogResetDialog.setImageView(R.mipmap.pic_count_down_time).setTitle(String.valueOf(forwardMinute) + "分钟后限制使用").setContent("该应用于" + forwardMinute + "分钟后限制使用,请合理安排学习时间!").setSureBtn("我知道了").setCancelBtn("退出应用");
        Intrinsics.checkExpressionValueIsNotNull(cancelBtn2, "controlDialog.setImageVi…    .setCancelBtn(\"退出应用\")");
        cancelBtn2.setForward(true);
        return controlDialogResetDialog;
    }

    public final ModuleControl getModuleControlData(Context context, String packageName, String module) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        Intrinsics.checkParameterIsNotNull(module, "module");
        return DataLoader.INSTANCE.getInstance().loadModuleControl(context, packageName, module);
    }
}
