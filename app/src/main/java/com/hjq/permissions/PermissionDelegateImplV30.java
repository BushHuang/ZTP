package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Environment;

class PermissionDelegateImplV30 extends PermissionDelegateImplV29 {
    PermissionDelegateImplV30() {
    }

    private static Intent getManageStoragePermissionIntent(Context context) {
        Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
        intent.setData(PermissionUtils.getPackageNameUri(context));
        if (!PermissionUtils.areActivityIntent(context, intent)) {
            intent = new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
        }
        return !PermissionUtils.areActivityIntent(context, intent) ? getApplicationDetailsIntent(context) : intent;
    }

    private static boolean isGrantedManageStoragePermission() {
        return Environment.isExternalStorageManager();
    }

    private static boolean isUseDeprecationExternalStorage() {
        return Environment.isExternalStorageLegacy();
    }

    @Override
    public Intent getPermissionSettingIntent(Context context, String str) {
        return PermissionUtils.equalsPermission(str, "android.permission.MANAGE_EXTERNAL_STORAGE") ? !AndroidVersion.isAndroid11() ? getApplicationDetailsIntent(context) : getManageStoragePermissionIntent(context) : super.getPermissionSettingIntent(context, str);
    }

    @Override
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (PermissionUtils.equalsPermission(str, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
            return false;
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override
    public boolean isGrantedPermission(Context context, String str) {
        if (!PermissionUtils.equalsPermission(str, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
            return super.isGrantedPermission(context, str);
        }
        if (AndroidVersion.isAndroid6()) {
            return !AndroidVersion.isAndroid11() ? (!AndroidVersion.isAndroid10() || isUseDeprecationExternalStorage()) && PermissionUtils.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") && PermissionUtils.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") : isGrantedManageStoragePermission();
        }
        return true;
    }
}
