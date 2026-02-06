package com.hjq.permissions;

import android.app.Activity;
import java.util.List;

public interface OnPermissionInterceptor {

    public final class CC {
        public static void $default$deniedPermissionRequest(OnPermissionInterceptor onPermissionInterceptor, Activity activity, List list, List list2, boolean z, OnPermissionCallback onPermissionCallback) {
            if (onPermissionCallback == null) {
                return;
            }
            onPermissionCallback.onDenied(list2, z);
        }

        public static void $default$finishPermissionRequest(OnPermissionInterceptor onPermissionInterceptor, Activity activity, List list, boolean z, OnPermissionCallback onPermissionCallback) {
        }

        public static void $default$grantedPermissionRequest(OnPermissionInterceptor onPermissionInterceptor, Activity activity, List list, List list2, boolean z, OnPermissionCallback onPermissionCallback) {
            if (onPermissionCallback == null) {
                return;
            }
            onPermissionCallback.onGranted(list2, z);
        }
    }

    void deniedPermissionRequest(Activity activity, List<String> list, List<String> list2, boolean z, OnPermissionCallback onPermissionCallback);

    void finishPermissionRequest(Activity activity, List<String> list, boolean z, OnPermissionCallback onPermissionCallback);

    void grantedPermissionRequest(Activity activity, List<String> list, List<String> list2, boolean z, OnPermissionCallback onPermissionCallback);

    void launchPermissionRequest(Activity activity, List<String> list, OnPermissionCallback onPermissionCallback);
}
