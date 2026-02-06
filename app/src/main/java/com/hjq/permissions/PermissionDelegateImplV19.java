package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

class PermissionDelegateImplV19 extends PermissionDelegateImplV18 {
    PermissionDelegateImplV19() {
    }

    @Override
    public Intent getPermissionSettingIntent(Context context, String str) {
        return PermissionUtils.equalsPermission(str, "android.permission.NOTIFICATION_SERVICE") ? NotificationPermissionCompat.getPermissionIntent(context) : super.getPermissionSettingIntent(context, str);
    }

    @Override
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (PermissionUtils.equalsPermission(str, "android.permission.NOTIFICATION_SERVICE")) {
            return false;
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override
    public boolean isGrantedPermission(Context context, String str) {
        return PermissionUtils.equalsPermission(str, "android.permission.NOTIFICATION_SERVICE") ? NotificationPermissionCompat.isGrantedPermission(context) : super.isGrantedPermission(context, str);
    }
}
