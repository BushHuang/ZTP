package com.hjq.permissions;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.provider.Settings;

class PermissionDelegateImplV23 extends PermissionDelegateImplV21 {
    PermissionDelegateImplV23() {
    }

    private static Intent getIgnoreBatteryPermissionIntent(Context context) {
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        intent.setData(PermissionUtils.getPackageNameUri(context));
        if (!PermissionUtils.areActivityIntent(context, intent)) {
            intent = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
        }
        return !PermissionUtils.areActivityIntent(context, intent) ? getApplicationDetailsIntent(context) : intent;
    }

    private static Intent getNotDisturbPermissionIntent(Context context) {
        Intent intent;
        if (AndroidVersion.isAndroid10()) {
            intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS");
            intent.setData(PermissionUtils.getPackageNameUri(context));
            if (PhoneRomUtils.isHarmonyOs() || PhoneRomUtils.isMagicOs()) {
                intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
            }
        } else {
            intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
        }
        return !PermissionUtils.areActivityIntent(context, intent) ? getApplicationDetailsIntent(context) : intent;
    }

    private static Intent getSettingPermissionIntent(Context context) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(PermissionUtils.getPackageNameUri(context));
        return !PermissionUtils.areActivityIntent(context, intent) ? getApplicationDetailsIntent(context) : intent;
    }

    private static boolean isGrantedIgnoreBatteryPermission(Context context) {
        return ((PowerManager) context.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(context.getPackageName());
    }

    private static boolean isGrantedNotDisturbPermission(Context context) {
        return ((NotificationManager) context.getSystemService(NotificationManager.class)).isNotificationPolicyAccessGranted();
    }

    private static boolean isGrantedSettingPermission(Context context) {
        return Settings.System.canWrite(context);
    }

    @Override
    public Intent getPermissionSettingIntent(Context context, String str) {
        return PermissionUtils.equalsPermission(str, "com.android.permission.GET_INSTALLED_APPS") ? GetInstalledAppsPermissionCompat.getPermissionIntent(context) : PermissionUtils.equalsPermission(str, "android.permission.SYSTEM_ALERT_WINDOW") ? WindowPermissionCompat.getPermissionIntent(context) : PermissionUtils.equalsPermission(str, "android.permission.WRITE_SETTINGS") ? !AndroidVersion.isAndroid6() ? getApplicationDetailsIntent(context) : getSettingPermissionIntent(context) : PermissionUtils.equalsPermission(str, "android.permission.ACCESS_NOTIFICATION_POLICY") ? !AndroidVersion.isAndroid6() ? getApplicationDetailsIntent(context) : getNotDisturbPermissionIntent(context) : PermissionUtils.equalsPermission(str, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS") ? !AndroidVersion.isAndroid6() ? getApplicationDetailsIntent(context) : getIgnoreBatteryPermissionIntent(context) : super.getPermissionSettingIntent(context, str);
    }

    @Override
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (!PermissionHelper.isSpecialPermission(str)) {
            return PermissionUtils.equalsPermission(str, "com.android.permission.GET_INSTALLED_APPS") ? GetInstalledAppsPermissionCompat.isDoNotAskAgainPermission(activity) : (!AndroidVersion.isAndroid6() || PermissionUtils.checkSelfPermission(activity, str) || PermissionUtils.shouldShowRequestPermissionRationale(activity, str)) ? false : true;
        }
        if (PermissionUtils.containsPermission(new String[]{"android.permission.SYSTEM_ALERT_WINDOW", "android.permission.WRITE_SETTINGS", "android.permission.ACCESS_NOTIFICATION_POLICY", "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}, str)) {
            return false;
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override
    public boolean isGrantedPermission(Context context, String str) {
        if (!PermissionHelper.isSpecialPermission(str)) {
            if (PermissionUtils.equalsPermission(str, "com.android.permission.GET_INSTALLED_APPS")) {
                return GetInstalledAppsPermissionCompat.isGrantedPermission(context);
            }
            if (AndroidVersion.isAndroid6()) {
                return PermissionUtils.checkSelfPermission(context, str);
            }
            return true;
        }
        if (PermissionUtils.equalsPermission(str, "android.permission.SYSTEM_ALERT_WINDOW")) {
            return WindowPermissionCompat.isGrantedPermission(context);
        }
        if (PermissionUtils.equalsPermission(str, "android.permission.WRITE_SETTINGS")) {
            if (AndroidVersion.isAndroid6()) {
                return isGrantedSettingPermission(context);
            }
            return true;
        }
        if (PermissionUtils.equalsPermission(str, "android.permission.ACCESS_NOTIFICATION_POLICY")) {
            if (AndroidVersion.isAndroid6()) {
                return isGrantedNotDisturbPermission(context);
            }
            return true;
        }
        if (!PermissionUtils.equalsPermission(str, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS")) {
            return super.isGrantedPermission(context, str);
        }
        if (AndroidVersion.isAndroid6()) {
            return isGrantedIgnoreBatteryPermission(context);
        }
        return true;
    }

    @Override
    public boolean recheckPermissionResult(Context context, String str, boolean z) {
        return PermissionUtils.equalsPermission(str, "com.android.permission.GET_INSTALLED_APPS") ? isGrantedPermission(context, str) : super.recheckPermissionResult(context, str, z);
    }
}
