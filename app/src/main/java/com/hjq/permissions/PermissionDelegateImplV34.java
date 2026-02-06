package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;

class PermissionDelegateImplV34 extends PermissionDelegateImplV33 {
    PermissionDelegateImplV34() {
    }

    @Override
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        return PermissionUtils.equalsPermission(str, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") ? (!AndroidVersion.isAndroid14() || PermissionUtils.checkSelfPermission(activity, str) || PermissionUtils.shouldShowRequestPermissionRationale(activity, str)) ? false : true : super.isDoNotAskAgainPermission(activity, str);
    }

    @Override
    public boolean isGrantedPermission(Context context, String str) {
        if (!PermissionUtils.equalsPermission(str, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            return super.isGrantedPermission(context, str);
        }
        if (AndroidVersion.isAndroid14()) {
            return PermissionUtils.checkSelfPermission(context, str);
        }
        return true;
    }

    @Override
    public boolean recheckPermissionResult(Context context, String str, boolean z) {
        return (AndroidVersion.isAndroid14() && PermissionUtils.containsPermission(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, str)) ? isGrantedPermission(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") : super.recheckPermissionResult(context, str, z);
    }
}
