package com.hjq.permissions;

public interface OnPermissionPageCallback {

    public final class CC {
        public static void $default$onDenied(OnPermissionPageCallback onPermissionPageCallback) {
        }
    }

    void onDenied();

    void onGranted();
}
