package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;

class PermissionDelegateImplV29 extends PermissionDelegateImplV28 {
    PermissionDelegateImplV29() {
    }

    private boolean isGrantedReadStoragePermission(Context context) {
        return (!AndroidVersion.isAndroid13() || AndroidVersion.getTargetSdkVersionCode(context) < 33) ? (!AndroidVersion.isAndroid11() || AndroidVersion.getTargetSdkVersionCode(context) < 30) ? PermissionUtils.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") : PermissionUtils.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") || isGrantedPermission(context, "android.permission.MANAGE_EXTERNAL_STORAGE") : PermissionUtils.checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES") || isGrantedPermission(context, "android.permission.MANAGE_EXTERNAL_STORAGE");
    }

    @Override
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (PermissionUtils.equalsPermission(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            if (AndroidVersion.isAndroid6()) {
                return !AndroidVersion.isAndroid10() ? (PermissionUtils.checkSelfPermission(activity, "android.permission.ACCESS_FINE_LOCATION") || PermissionUtils.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_FINE_LOCATION")) ? false : true : !PermissionUtils.checkSelfPermission(activity, "android.permission.ACCESS_FINE_LOCATION") ? !PermissionUtils.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_FINE_LOCATION") : (PermissionUtils.checkSelfPermission(activity, str) || PermissionUtils.shouldShowRequestPermissionRationale(activity, str)) ? false : true;
            }
            return false;
        }
        if (!PermissionUtils.equalsPermission(str, "android.permission.ACCESS_MEDIA_LOCATION")) {
            return PermissionUtils.equalsPermission(str, "android.permission.ACTIVITY_RECOGNITION") ? (!AndroidVersion.isAndroid10() || PermissionUtils.checkSelfPermission(activity, str) || PermissionUtils.shouldShowRequestPermissionRationale(activity, str)) ? false : true : super.isDoNotAskAgainPermission(activity, str);
        }
        if (AndroidVersion.isAndroid6()) {
            return !AndroidVersion.isAndroid10() ? (PermissionUtils.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE") || PermissionUtils.shouldShowRequestPermissionRationale(activity, "android.permission.READ_EXTERNAL_STORAGE")) ? false : true : (!isGrantedReadStoragePermission(activity) || PermissionUtils.checkSelfPermission(activity, str) || PermissionUtils.shouldShowRequestPermissionRationale(activity, str)) ? false : true;
        }
        return false;
    }

    @Override
    public boolean isGrantedPermission(Context context, String str) {
        if (PermissionUtils.equalsPermission(str, "android.permission.ACCESS_MEDIA_LOCATION")) {
            if (AndroidVersion.isAndroid6()) {
                return !AndroidVersion.isAndroid10() ? PermissionUtils.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") : isGrantedReadStoragePermission(context) && PermissionUtils.checkSelfPermission(context, "android.permission.ACCESS_MEDIA_LOCATION");
            }
            return true;
        }
        if (PermissionUtils.equalsPermission(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            if (AndroidVersion.isAndroid6()) {
                return !AndroidVersion.isAndroid10() ? PermissionUtils.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") : PermissionUtils.checkSelfPermission(context, str);
            }
            return true;
        }
        if (!PermissionUtils.equalsPermission(str, "android.permission.ACTIVITY_RECOGNITION")) {
            return super.isGrantedPermission(context, str);
        }
        if (AndroidVersion.isAndroid10()) {
            return PermissionUtils.checkSelfPermission(context, str);
        }
        return true;
    }
}
