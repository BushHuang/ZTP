package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

class PermissionDelegateImplV26 extends PermissionDelegateImplV23 {
    PermissionDelegateImplV26() {
    }

    private static Intent getInstallPermissionIntent(Context context) {
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        intent.setData(PermissionUtils.getPackageNameUri(context));
        return !PermissionUtils.areActivityIntent(context, intent) ? getApplicationDetailsIntent(context) : intent;
    }

    private static Intent getPictureInPicturePermissionIntent(Context context) {
        Intent intent = new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS");
        intent.setData(PermissionUtils.getPackageNameUri(context));
        return !PermissionUtils.areActivityIntent(context, intent) ? getApplicationDetailsIntent(context) : intent;
    }

    private static boolean isGrantedInstallPermission(Context context) {
        return context.getPackageManager().canRequestPackageInstalls();
    }

    private static boolean isGrantedPictureInPicturePermission(Context context) {
        return PermissionUtils.checkOpNoThrow(context, "android:picture_in_picture");
    }

    @Override
    public Intent getPermissionSettingIntent(Context context, String str) {
        return PermissionUtils.equalsPermission(str, "android.permission.REQUEST_INSTALL_PACKAGES") ? !AndroidVersion.isAndroid8() ? getApplicationDetailsIntent(context) : getInstallPermissionIntent(context) : PermissionUtils.equalsPermission(str, "android.permission.PICTURE_IN_PICTURE") ? !AndroidVersion.isAndroid8() ? getApplicationDetailsIntent(context) : getPictureInPicturePermissionIntent(context) : super.getPermissionSettingIntent(context, str);
    }

    @Override
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (PermissionUtils.equalsPermission(str, "android.permission.REQUEST_INSTALL_PACKAGES") || PermissionUtils.equalsPermission(str, "android.permission.PICTURE_IN_PICTURE")) {
            return false;
        }
        if (!PermissionUtils.equalsPermission(str, "android.permission.READ_PHONE_NUMBERS")) {
            return PermissionUtils.equalsPermission(str, "android.permission.ANSWER_PHONE_CALLS") ? (!AndroidVersion.isAndroid8() || PermissionUtils.checkSelfPermission(activity, str) || PermissionUtils.shouldShowRequestPermissionRationale(activity, str)) ? false : true : super.isDoNotAskAgainPermission(activity, str);
        }
        if (AndroidVersion.isAndroid6()) {
            return !AndroidVersion.isAndroid8() ? (PermissionUtils.checkSelfPermission(activity, "android.permission.READ_PHONE_STATE") || PermissionUtils.shouldShowRequestPermissionRationale(activity, "android.permission.READ_PHONE_STATE")) ? false : true : (PermissionUtils.checkSelfPermission(activity, str) || PermissionUtils.shouldShowRequestPermissionRationale(activity, str)) ? false : true;
        }
        return false;
    }

    @Override
    public boolean isGrantedPermission(Context context, String str) {
        if (PermissionUtils.equalsPermission(str, "android.permission.REQUEST_INSTALL_PACKAGES")) {
            if (AndroidVersion.isAndroid8()) {
                return isGrantedInstallPermission(context);
            }
            return true;
        }
        if (PermissionUtils.equalsPermission(str, "android.permission.PICTURE_IN_PICTURE")) {
            if (AndroidVersion.isAndroid8()) {
                return isGrantedPictureInPicturePermission(context);
            }
            return true;
        }
        if (PermissionUtils.equalsPermission(str, "android.permission.READ_PHONE_NUMBERS")) {
            if (AndroidVersion.isAndroid6()) {
                return !AndroidVersion.isAndroid8() ? PermissionUtils.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") : PermissionUtils.checkSelfPermission(context, str);
            }
            return true;
        }
        if (!PermissionUtils.equalsPermission(str, "android.permission.ANSWER_PHONE_CALLS")) {
            return super.isGrantedPermission(context, str);
        }
        if (AndroidVersion.isAndroid8()) {
            return PermissionUtils.checkSelfPermission(context, str);
        }
        return true;
    }
}
