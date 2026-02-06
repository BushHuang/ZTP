package com.xuehai.service.control.permission;

import android.content.Context;
import android.content.Intent;
import com.xuehai.service.Utilities;
import com.xuehai.service.control.ControlBroadcastReceiver;
import com.xuehai.service.control.loader.DataLoader;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007J \u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0007J\b\u0010\f\u001a\u00020\nH\u0007J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\u0010"}, d2 = {"Lcom/xuehai/service/control/permission/AppModulePermission;", "", "()V", "getAppPermissions", "", "", "context", "Landroid/content/Context;", "packageName", "hasPermission", "", "moduleKey", "isPlatformSupport", "notifyDataChanged", "", "syncAppPermissions", "business_release"}, k = 1, mv = {1, 1, 15})
public final class AppModulePermission {
    public static final AppModulePermission INSTANCE = new AppModulePermission();

    private AppModulePermission() {
    }

    @JvmStatic
    public static final List<String> getAppPermissions(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        if (!isPlatformSupport()) {
            return CollectionsKt.emptyList();
        }
        String strLoadAppModulePermission = DataLoader.INSTANCE.getInstance().loadAppModulePermission(context, packageName);
        return strLoadAppModulePermission == null || strLoadAppModulePermission.length() == 0 ? CollectionsKt.emptyList() : StringsKt.split$default((CharSequence) strLoadAppModulePermission, new String[]{","}, false, 0, 6, (Object) null);
    }

    @JvmStatic
    public static final boolean hasPermission(Context context, String packageName, String moduleKey) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        Intrinsics.checkParameterIsNotNull(moduleKey, "moduleKey");
        if (isPlatformSupport()) {
            return getAppPermissions(context, packageName).contains(moduleKey);
        }
        return true;
    }

    @JvmStatic
    public static final boolean isPlatformSupport() {
        return Utilities.INSTANCE.isPlatformSupportV2();
    }

    @JvmStatic
    public static final void notifyDataChanged(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        ControlBroadcastReceiver.INSTANCE.notifyPermissionDataChanged$business_release(context, packageName);
    }

    @JvmStatic
    public static final void syncAppPermissions(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        context.sendBroadcast(new Intent("com.xuehai.control.action.app_permission"));
    }
}
