package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

class PermissionDelegateImplV18 extends PermissionDelegateImplBase {
    PermissionDelegateImplV18() {
    }

    @Override
    public Intent getPermissionSettingIntent(Context context, String str) {
        return PermissionUtils.equalsPermission(str, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE") ? NotificationListenerPermissionCompat.getPermissionIntent(context) : super.getPermissionSettingIntent(context, str);
    }

    @Override
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (PermissionUtils.equalsPermission(str, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")) {
            return false;
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override
    public boolean isGrantedPermission(Context context, String str) {
        return PermissionUtils.equalsPermission(str, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE") ? NotificationListenerPermissionCompat.isGrantedPermission(context) : super.isGrantedPermission(context, str);
    }
}
