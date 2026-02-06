package com.xuehai.launcher.data.util;

import android.content.Context;
import android.content.Intent;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.app.AppStart;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.zaze.utils.ZCommand;
import com.zaze.utils.date.DateUtil;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/data/util/SettingsHelper;", "", "()V", "openDateSettings", "", "context", "Landroid/content/Context;", "openSettingsView", "intent", "Landroid/content/Intent;", "openSystemSettings", "", "openWifiSettings", "updateSystemTime", "dateTimeStr", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SettingsHelper {
    public static final SettingsHelper INSTANCE = new SettingsHelper();

    private SettingsHelper() {
    }

    @JvmStatic
    public static final void openWifiSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SettingsHelper settingsHelper = INSTANCE;
        Intent intent = new Intent();
        intent.setAction("android.settings.WIFI_SETTINGS");
        Unit unit = Unit.INSTANCE;
        settingsHelper.openSettingsView(context, intent);
    }

    public final void openDateSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setAction("android.settings.DATE_SETTINGS");
        Unit unit = Unit.INSTANCE;
        openSettingsView(context, intent);
    }

    public final void openSettingsView(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Throwable unused) {
        }
    }

    public final boolean openSystemSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ApplicationManager.startAppLikeLauncher(context, new AppStart("设置", "com.android.settings", 0, null, 0, null, null, 124, null), true);
    }

    public final void updateSystemTime(String dateTimeStr) {
        Date dateStringToDate$default = DateUtil.stringToDate$default(dateTimeStr == null ? "" : dateTimeStr, "yyyy-MM-dd HH:mm:ss", null, 4, null);
        if (dateStringToDate$default == null) {
            MyLog.i("[Lc]::Http", "未获取到服务器时间, 不处理");
            return;
        }
        if (Math.abs(System.currentTimeMillis() - dateStringToDate$default.getTime()) <= 240000) {
            MyLog.i("[Lc]::Http", "当前时间和服务器时间匹配, 不处理");
            return;
        }
        MyLog.saveAppErrorLog("本地时间和服务器时间不匹配 服务器时间: " + dateTimeStr);
        if (!ZCommand.isRoot()) {
            MyLog.saveAppErrorLog("设备未Root, 不同步时间！");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("date -s ");
        TimeZone timeZone = TimeZone.getDefault();
        Intrinsics.checkNotNullExpressionValue(timeZone, "getDefault()");
        sb.append(DateUtil.dateToString(dateStringToDate$default, "yyyyMMdd.HHmmss", timeZone));
        if (ZCommand.execRootCmdForRes(sb.toString()).isSuccess()) {
            MyLog.i("[Lc]::Http", "同步时间成功");
        } else {
            MyLog.i("[Lc]::Http", "同步时间失败");
        }
    }
}
