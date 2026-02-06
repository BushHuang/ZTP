package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

class PermissionDelegateImplV21 extends PermissionDelegateImplV19 {
    PermissionDelegateImplV21() {
    }

    private static Intent getPackagePermissionIntent(Context context) {
        Intent intent = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
        if (AndroidVersion.isAndroid10()) {
            intent.setData(PermissionUtils.getPackageNameUri(context));
        }
        return !PermissionUtils.areActivityIntent(context, intent) ? getApplicationDetailsIntent(context) : intent;
    }

    private static boolean isGrantedPackagePermission(Context context) {
        return PermissionUtils.checkOpNoThrow(context, "android:get_usage_stats");
    }

    @Override
    public Intent getPermissionSettingIntent(Context context, String str) {
        return PermissionUtils.equalsPermission(str, "android.permission.PACKAGE_USAGE_STATS") ? !AndroidVersion.isAndroid5() ? getApplicationDetailsIntent(context) : getPackagePermissionIntent(context) : super.getPermissionSettingIntent(context, str);
    }

    @Override
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (PermissionUtils.equalsPermission(str, "android.permission.PACKAGE_USAGE_STATS")) {
            return false;
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override
    public boolean isGrantedPermission(Context context, String str) {
        if (!PermissionUtils.equalsPermission(str, "android.permission.PACKAGE_USAGE_STATS")) {
            return super.isGrantedPermission(context, str);
        }
        if (AndroidVersion.isAndroid5()) {
            return isGrantedPackagePermission(context);
        }
        return true;
    }
}
