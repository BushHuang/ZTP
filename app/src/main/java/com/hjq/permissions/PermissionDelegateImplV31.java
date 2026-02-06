package com.hjq.permissions;

import android.app.Activity;
import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;

class PermissionDelegateImplV31 extends PermissionDelegateImplV30 {
    PermissionDelegateImplV31() {
    }

    private static Intent getAlarmPermissionIntent(Context context) {
        Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
        intent.setData(PermissionUtils.getPackageNameUri(context));
        return !PermissionUtils.areActivityIntent(context, intent) ? getApplicationDetailsIntent(context) : intent;
    }

    private static boolean isGrantedAlarmPermission(Context context) {
        return ((AlarmManager) context.getSystemService(AlarmManager.class)).canScheduleExactAlarms();
    }

    @Override
    public Intent getPermissionSettingIntent(Context context, String str) {
        return PermissionUtils.equalsPermission(str, "android.permission.SCHEDULE_EXACT_ALARM") ? !AndroidVersion.isAndroid12() ? getApplicationDetailsIntent(context) : getAlarmPermissionIntent(context) : super.getPermissionSettingIntent(context, str);
    }

    @Override
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (PermissionUtils.equalsPermission(str, "android.permission.SCHEDULE_EXACT_ALARM")) {
            return false;
        }
        if (!PermissionUtils.equalsPermission(str, "android.permission.BLUETOOTH_SCAN")) {
            return PermissionUtils.containsPermission(new String[]{"android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE"}, str) ? (!AndroidVersion.isAndroid12() || PermissionUtils.checkSelfPermission(activity, str) || PermissionUtils.shouldShowRequestPermissionRationale(activity, str)) ? false : true : (PermissionUtils.equalsPermission(str, "android.permission.ACCESS_BACKGROUND_LOCATION") && AndroidVersion.isAndroid6() && AndroidVersion.getTargetSdkVersionCode(activity) >= 31) ? (PermissionUtils.checkSelfPermission(activity, "android.permission.ACCESS_FINE_LOCATION") || PermissionUtils.checkSelfPermission(activity, "android.permission.ACCESS_COARSE_LOCATION")) ? (PermissionUtils.checkSelfPermission(activity, str) || PermissionUtils.shouldShowRequestPermissionRationale(activity, str)) ? false : true : (PermissionUtils.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_FINE_LOCATION") || PermissionUtils.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_COARSE_LOCATION")) ? false : true : super.isDoNotAskAgainPermission(activity, str);
        }
        if (AndroidVersion.isAndroid6()) {
            return !AndroidVersion.isAndroid12() ? (PermissionUtils.checkSelfPermission(activity, "android.permission.ACCESS_FINE_LOCATION") || PermissionUtils.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_FINE_LOCATION")) ? false : true : (PermissionUtils.checkSelfPermission(activity, str) || PermissionUtils.shouldShowRequestPermissionRationale(activity, str)) ? false : true;
        }
        return false;
    }

    @Override
    public boolean isGrantedPermission(Context context, String str) {
        if (PermissionUtils.equalsPermission(str, "android.permission.SCHEDULE_EXACT_ALARM")) {
            if (AndroidVersion.isAndroid12()) {
                return isGrantedAlarmPermission(context);
            }
            return true;
        }
        if (PermissionUtils.equalsPermission(str, "android.permission.BLUETOOTH_SCAN")) {
            if (AndroidVersion.isAndroid6()) {
                return !AndroidVersion.isAndroid12() ? PermissionUtils.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") : PermissionUtils.checkSelfPermission(context, str);
            }
            return true;
        }
        if (!PermissionUtils.containsPermission(new String[]{"android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE"}, str)) {
            return super.isGrantedPermission(context, str);
        }
        if (AndroidVersion.isAndroid12()) {
            return PermissionUtils.checkSelfPermission(context, str);
        }
        return true;
    }
}
