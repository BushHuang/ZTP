package com.xuehai.launcher.common.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Process;
import androidx.core.content.FileProvider;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.component.MyLog;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\nH\u0007J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\nH\u0007¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/common/util/SystemUtil;", "", "()V", "getBatteryPercent", "Lcom/xuehai/launcher/common/util/BatteryStatus;", "context", "Landroid/content/Context;", "batteryInfoIntent", "Landroid/content/Intent;", "getCurProcessName", "", "installApp", "", "apkFilePath", "startActivityForResult", "intent", "requestCode", "", "uninstallApp", "packageName", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SystemUtil {
    public static final SystemUtil INSTANCE = new SystemUtil();

    private SystemUtil() {
    }

    @JvmStatic
    public static final void installApp(Context context, String apkFilePath) {
        Uri uriFromFile;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apkFilePath, "apkFilePath");
        File file = new File(apkFilePath);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.addCategory("android.intent.category.DEFAULT");
        if (Build.VERSION.SDK_INT >= 24) {
            uriFromFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileProvider", file);
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "getUriForFile(context, \"…ame}.fileProvider\", file)");
            intent.addFlags(1);
        } else {
            uriFromFile = Uri.fromFile(file);
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(file)");
        }
        intent.setDataAndType(uriFromFile, "application/vnd.android.package-archive");
        startActivityForResult(intent, 2);
    }

    @JvmStatic
    private static final void startActivityForResult(Intent intent, int requestCode) {
        Activity topActivity = BaseApplication.INSTANCE.getInstance().getTopActivity();
        if (topActivity == null || topActivity.isFinishing()) {
            BaseApplication.INSTANCE.getInstance().startActivity(intent);
        } else {
            topActivity.startActivityForResult(intent, requestCode);
        }
    }

    @JvmStatic
    public static final void uninstallApp(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.DELETE");
        intent.setData(Uri.parse("package:" + packageName));
        intent.setFlags(268435456);
        startActivityForResult(intent, 2);
    }

    public final BatteryStatus getBatteryPercent(Context context) {
        BatteryStatus batteryPercent;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 21) {
            Object systemService = context.getSystemService("batterymanager");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.os.BatteryManager");
            }
            BatteryManager batteryManager = (BatteryManager) systemService;
            batteryPercent = new BatteryStatus(batteryManager.getIntProperty(4), batteryManager.getIntProperty(2) != 0);
        } else {
            batteryPercent = getBatteryPercent(context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")));
        }
        MyLog.i("[Lc]::", "Battery Status : " + batteryPercent);
        return batteryPercent;
    }

    public final BatteryStatus getBatteryPercent(Intent batteryInfoIntent) {
        BatteryStatus batteryStatus;
        try {
            if (batteryInfoIntent != null) {
                int intExtra = batteryInfoIntent.getIntExtra("level", 0);
                batteryStatus = new BatteryStatus((intExtra * 100) / batteryInfoIntent.getIntExtra("scale", 100), batteryInfoIntent.getIntExtra("plugged", -1) != 0);
            } else {
                batteryStatus = new BatteryStatus(100, false);
            }
            return batteryStatus;
        } catch (Exception unused) {
            return new BatteryStatus(0, false);
        }
    }

    public final String getCurProcessName(Context context) {
        if (context == null) {
            return null;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        List<ActivityManager.RunningAppProcessInfo> list = runningAppProcesses;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == Process.myPid()) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }
}
