package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import java.util.Collections;

class PermissionDelegateImplBase implements PermissionDelegate {
    PermissionDelegateImplBase() {
    }

    static Intent getApplicationDetailsIntent(Context context) {
        return PermissionIntentManager.getApplicationDetailsIntent(context);
    }

    private static Intent getVpnPermissionIntent(Context context) {
        Intent intentPrepare = VpnService.prepare(context);
        return !PermissionUtils.areActivityIntent(context, intentPrepare) ? PermissionIntentManager.getApplicationDetailsIntent(context) : intentPrepare;
    }

    private static boolean isGrantedVpnPermission(Context context) {
        return VpnService.prepare(context) == null;
    }

    @Override
    public Intent getPermissionSettingIntent(Context context, String str) {
        return PermissionUtils.equalsPermission(str, "android.permission.BIND_VPN_SERVICE") ? getVpnPermissionIntent(context) : PermissionIntentManager.getApplicationDetailsIntent(context, Collections.singletonList(str));
    }

    @Override
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (PermissionUtils.equalsPermission(str, "android.permission.BIND_VPN_SERVICE")) {
        }
        return false;
    }

    @Override
    public boolean isGrantedPermission(Context context, String str) {
        if (PermissionUtils.equalsPermission(str, "android.permission.BIND_VPN_SERVICE")) {
            return isGrantedVpnPermission(context);
        }
        return true;
    }

    @Override
    public boolean recheckPermissionResult(Context context, String str, boolean z) {
        return (!PermissionApi.isSpecialPermission(str) && PermissionHelper.findAndroidVersionByPermission(str) <= AndroidVersion.getAndroidVersionCode()) ? z : isGrantedPermission(context, str);
    }
}
