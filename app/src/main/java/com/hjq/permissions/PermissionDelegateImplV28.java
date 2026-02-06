package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;

class PermissionDelegateImplV28 extends PermissionDelegateImplV26 {
    PermissionDelegateImplV28() {
    }

    @Override
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        return PermissionUtils.equalsPermission(str, "android.permission.ACCEPT_HANDOVER") ? (!AndroidVersion.isAndroid9() || PermissionUtils.checkSelfPermission(activity, str) || PermissionUtils.shouldShowRequestPermissionRationale(activity, str)) ? false : true : super.isDoNotAskAgainPermission(activity, str);
    }

    @Override
    public boolean isGrantedPermission(Context context, String str) {
        if (!PermissionUtils.equalsPermission(str, "android.permission.ACCEPT_HANDOVER")) {
            return super.isGrantedPermission(context, str);
        }
        if (AndroidVersion.isAndroid9()) {
            return PermissionUtils.checkSelfPermission(context, str);
        }
        return true;
    }
}
