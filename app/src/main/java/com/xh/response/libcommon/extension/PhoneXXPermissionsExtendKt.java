package com.xh.response.libcommon.extension;

import android.app.Activity;
import android.content.Context;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004\u001a*\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004\u001a@\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004\u001aD\u0010\f\u001a\u00020\u0001*\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004¨\u0006\u0014"}, d2 = {"phoneCameraPermission", "", "Landroid/app/Activity;", "onDeniedT", "Lkotlin/Function0;", "onGrantedT", "phoneFilePermission", "phonePermissionAll", "permissionInfo", "", "permissions", "", "phoneRequestAll", "Lcom/hjq/permissions/XXPermissions;", "context", "Landroid/content/Context;", "useDefDenied", "", "onGranted", "onDenied", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class PhoneXXPermissionsExtendKt {
    public static final void phoneCameraPermission(Activity activity, Function0<Unit> function0, Function0<Unit> function02) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(function02, "onGrantedT");
        phonePermissionAll(activity, "相机", CollectionsKt.arrayListOf("android.permission.CAMERA"), function0, function02);
    }

    public static void phoneCameraPermission$default(Activity activity, Function0 function0, Function0 function02, int i, Object obj) throws NoSuchMethodException, SecurityException {
        if ((i & 1) != 0) {
            function0 = null;
        }
        phoneCameraPermission(activity, function0, function02);
    }

    public static final void phoneFilePermission(Activity activity, Function0<Unit> function0, Function0<Unit> function02) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(function02, "onGrantedT");
        phonePermissionAll(activity, "文件读写", CollectionsKt.arrayListOf("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"), function0, function02);
    }

    public static void phoneFilePermission$default(Activity activity, Function0 function0, Function0 function02, int i, Object obj) throws NoSuchMethodException, SecurityException {
        if ((i & 1) != 0) {
            function0 = null;
        }
        phoneFilePermission(activity, function0, function02);
    }

    public static final void phonePermissionAll(Activity activity, String str, List<String> list, Function0<Unit> function0, Function0<Unit> function02) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(str, "permissionInfo");
        Intrinsics.checkNotNullParameter(list, "permissions");
        Intrinsics.checkNotNullParameter(function02, "onGrantedT");
        Activity activity2 = activity;
        XXPermissions xXPermissionsPermission = XXPermissions.with(activity2).permission(list);
        Intrinsics.checkNotNullExpressionValue(xXPermissionsPermission, "with(this)\n        .permission(permissions)");
        phoneRequestAll$default(xXPermissionsPermission, str, activity2, false, function02, function0, 4, null);
    }

    public static void phonePermissionAll$default(Activity activity, String str, List list, Function0 function0, Function0 function02, int i, Object obj) throws NoSuchMethodException, SecurityException {
        if ((i & 4) != 0) {
            function0 = null;
        }
        phonePermissionAll(activity, str, list, function0, function02);
    }

    public static final void phoneRequestAll(XXPermissions xXPermissions, final String str, final Context context, final boolean z, final Function0<Unit> function0, final Function0<Unit> function02) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(xXPermissions, "<this>");
        Intrinsics.checkNotNullParameter(str, "permissionInfo");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "onGranted");
        xXPermissions.request(new OnPermissionCallback() {
            @Override
            public void onDenied(List<String> permissions, boolean never) {
                OnPermissionCallback.CC.$default$onDenied(this, permissions, never);
                Function0<Unit> function03 = function02;
                if (function03 != null) {
                    function03.invoke();
                }
                if (z) {
                    if (never) {
                        ToastExtendKt.toast$default(Intrinsics.stringPlus("被永久拒绝授权，请手动授予", str), false, 1, (Object) null);
                        XXPermissions.startPermissionActivity(context, permissions);
                        return;
                    }
                    ToastExtendKt.toast$default("获取" + str + "权限失败", false, 1, (Object) null);
                }
            }

            @Override
            public void onGranted(List<String> permissions, boolean all) {
                if (all) {
                    function0.invoke();
                }
            }
        });
    }

    public static void phoneRequestAll$default(XXPermissions xXPermissions, String str, Context context, boolean z, Function0 function0, Function0 function02, int i, Object obj) throws NoSuchMethodException, SecurityException {
        boolean z2 = (i & 4) != 0 ? true : z;
        if ((i & 16) != 0) {
            function02 = null;
        }
        phoneRequestAll(xXPermissions, str, context, z2, function0, function02);
    }
}
