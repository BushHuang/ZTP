package com.xuehai.launcher.common.ext;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.OnPermissionPageCallback;
import com.hjq.permissions.XXPermissions;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\u0007\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\u0007\u001a\u00020\u0004*\u00020\u0002\u001a\n\u0010\b\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\b\u001a\u00020\u0004*\u00020\u0002\u001a\n\u0010\t\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\t\u001a\u00020\u0004*\u00020\u0002\u001a\u0018\u0010\n\u001a\u00020\u0004*\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u001a\u0018\u0010\n\u001a\u00020\u0004*\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u001aq\u0010\u000e\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u000f\u001a\u00020\r2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00042%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017\u001aq\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\r2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00042%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017\u001ak\u0010\u0019\u001a\u00020\u0001*\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172%\b\u0002\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017\u001a?\u0010\u001e\u001a\u00020\u0001*\u00020\u00052%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017\u001a?\u0010\u001f\u001a\u00020\u0001*\u00020\u00052%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017\u001a?\u0010 \u001a\u00020\u0001*\u00020\u00022%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017¨\u0006!"}, d2 = {"clearApplicationUserData", "", "Landroid/content/Context;", "hasCameraPermission", "", "Landroid/app/Activity;", "hasFilePermission", "hasFloatWindowPermission", "hasInstallPackagesPermission", "hasWriteSettingsPermission", "isGrantedPermission", "permissions", "", "", "onRequestAllPermissions", "permissionInfo", "useDefDenied", "onDeniedT", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "doNotAskAgain", "onGrantedT", "Lkotlin/Function0;", "autoApplyPermissions", "requestAllPermissions", "Lcom/hjq/permissions/XXPermissions;", "context", "onGranted", "onDenied", "requestCameraPermission", "requestFilePermission", "requestInstallPackagesPermission", "common_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class XXPermissionsExtKt {
    public static final void clearApplicationUserData(Context context) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM1512constructorimpl = Result.m1512constructorimpl(activityManager != null ? Boolean.valueOf(activityManager.clearApplicationUserData()) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
            if (thM1515exceptionOrNullimpl != null) {
                thM1515exceptionOrNullimpl.printStackTrace();
            }
        }
    }

    public static final boolean hasCameraPermission(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return isGrantedPermission(activity, (List<String>) CollectionsKt.listOf("android.permission.CAMERA"));
    }

    public static final boolean hasFilePermission(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return isGrantedPermission(activity, (List<String>) CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}));
    }

    public static final boolean hasFloatWindowPermission(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return isGrantedPermission(activity, (List<String>) CollectionsKt.listOf("android.permission.SYSTEM_ALERT_WINDOW"));
    }

    public static final boolean hasFloatWindowPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return isGrantedPermission(context, (List<String>) CollectionsKt.listOf("android.permission.SYSTEM_ALERT_WINDOW"));
    }

    public static final boolean hasInstallPackagesPermission(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return hasInstallPackagesPermission((Context) activity);
    }

    public static final boolean hasInstallPackagesPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return isGrantedPermission(context, (List<String>) CollectionsKt.listOf("android.permission.REQUEST_INSTALL_PACKAGES"));
    }

    public static final boolean hasWriteSettingsPermission(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return isGrantedPermission(activity, (List<String>) CollectionsKt.listOf("android.permission.WRITE_SETTINGS"));
    }

    public static final boolean hasWriteSettingsPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return isGrantedPermission(context, (List<String>) CollectionsKt.listOf("android.permission.WRITE_SETTINGS"));
    }

    public static final boolean isGrantedPermission(Activity activity, List<String> list) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(list, "permissions");
        return isGrantedPermission((Context) activity, list);
    }

    public static final boolean isGrantedPermission(Context context, List<String> list) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(list, "permissions");
        if (list.isEmpty()) {
            return true;
        }
        return XXPermissions.isGranted(context, list);
    }

    public static final void onRequestAllPermissions(Activity activity, String str, List<String> list, boolean z, Function1<? super Boolean, Unit> function1, Function0<Unit> function0, Function0<Unit> function02) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(str, "permissionInfo");
        Intrinsics.checkNotNullParameter(list, "permissions");
        Intrinsics.checkNotNullParameter(function0, "onGrantedT");
        onRequestAllPermissions((Context) activity, str, list, z, function1, function0, function02);
    }

    public static final void onRequestAllPermissions(Context context, String str, List<String> list, boolean z, Function1<? super Boolean, Unit> function1, Function0<Unit> function0, Function0<Unit> function02) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "permissionInfo");
        Intrinsics.checkNotNullParameter(list, "permissions");
        Intrinsics.checkNotNullParameter(function0, "onGrantedT");
        if (list.isEmpty()) {
            function0.invoke();
            return;
        }
        XXPermissions xXPermissionsPermission = XXPermissions.with(context).permission(list);
        Intrinsics.checkNotNullExpressionValue(xXPermissionsPermission, "with(this)\n        .permission(permissions)");
        requestAllPermissions(xXPermissionsPermission, str, context, z, function0, function1, function02);
    }

    public static void onRequestAllPermissions$default(Activity activity, String str, List list, boolean z, Function1 function1, Function0 function0, Function0 function02, int i, Object obj) throws NoSuchMethodException, SecurityException {
        onRequestAllPermissions(activity, str, (List<String>) list, (i & 4) != 0 ? true : z, (Function1<? super Boolean, Unit>) ((i & 8) != 0 ? null : function1), (Function0<Unit>) function0, (Function0<Unit>) ((i & 32) != 0 ? null : function02));
    }

    public static void onRequestAllPermissions$default(Context context, String str, List list, boolean z, Function1 function1, Function0 function0, Function0 function02, int i, Object obj) throws NoSuchMethodException, SecurityException {
        onRequestAllPermissions(context, str, (List<String>) list, (i & 4) != 0 ? true : z, (Function1<? super Boolean, Unit>) ((i & 8) != 0 ? null : function1), (Function0<Unit>) function0, (Function0<Unit>) ((i & 32) != 0 ? null : function02));
    }

    public static final void requestAllPermissions(XXPermissions xXPermissions, final String str, final Context context, final boolean z, final Function0<Unit> function0, final Function1<? super Boolean, Unit> function1, final Function0<Unit> function02) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(xXPermissions, "<this>");
        Intrinsics.checkNotNullParameter(str, "permissionInfo");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "onGranted");
        xXPermissions.request(new OnPermissionCallback() {
            @Override
            public void onDenied(List<String> permissions, boolean doNotAskAgain) {
                Object objM1512constructorimpl;
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                OnPermissionCallback.CC.$default$onDenied(this, permissions, doNotAskAgain);
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(doNotAskAgain));
                }
                if (z) {
                    Unit unit = null;
                    if (!doNotAskAgain) {
                        ToastExtKt.toast$default("获取" + str + "权限失败", false, 1, (Object) null);
                        Function0<Unit> function03 = function02;
                        if (function03 != null) {
                            function03.invoke();
                            return;
                        }
                        return;
                    }
                    ToastExtKt.toast$default("被永久拒绝授权，请手动授予" + str + "权限", false, 1, (Object) null);
                    Context context2 = context;
                    Function0<Unit> function04 = function02;
                    final Function0<Unit> function05 = function0;
                    final Function1<Boolean, Unit> function13 = function1;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        if (ClientConfig.INSTANCE.isStudentClient() && BaseApplication.INSTANCE.getInstance().getDeviceSupportCompat().isDeviceSupport()) {
                            XXPermissionsExtKt.clearApplicationUserData(context2);
                            if (function04 != null) {
                                function04.invoke();
                                unit = Unit.INSTANCE;
                            }
                        } else {
                            if ((context2 instanceof Activity) && permissions.size() == 1) {
                                XXPermissions.startPermissionActivity((Activity) context2, permissions, new OnPermissionPageCallback() {
                                    @Override
                                    public void onDenied() {
                                        OnPermissionPageCallback.CC.$default$onDenied(this);
                                        Function1<Boolean, Unit> function14 = function13;
                                        if (function14 != null) {
                                            function14.invoke(false);
                                        }
                                    }

                                    @Override
                                    public void onGranted() {
                                        function05.invoke();
                                    }
                                });
                            } else {
                                XXPermissions.startPermissionActivity(context2, permissions);
                            }
                            unit = Unit.INSTANCE;
                        }
                        objM1512constructorimpl = Result.m1512constructorimpl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                    }
                    Context context3 = context;
                    Function0<Unit> function06 = function02;
                    Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
                    if (thM1515exceptionOrNullimpl != null) {
                        thM1515exceptionOrNullimpl.printStackTrace();
                        XXPermissionsExtKt.clearApplicationUserData(context3);
                        if (function06 != null) {
                            function06.invoke();
                        }
                    }
                }
            }

            @Override
            public void onGranted(List<String> permissions, boolean allGranted) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                if (allGranted) {
                    function0.invoke();
                }
            }
        });
    }

    public static final void requestCameraPermission(Activity activity, Function1<? super Boolean, Unit> function1, Function0<Unit> function0) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(function0, "onGrantedT");
        onRequestAllPermissions$default(activity, "相机", (List) CollectionsKt.arrayListOf("android.permission.CAMERA"), true, (Function1) function1, (Function0) function0, (Function0) null, 32, (Object) null);
    }

    public static void requestCameraPermission$default(Activity activity, Function1 function1, Function0 function0, int i, Object obj) throws NoSuchMethodException, SecurityException {
        if ((i & 1) != 0) {
            function1 = null;
        }
        requestCameraPermission(activity, function1, function0);
    }

    public static final void requestFilePermission(Activity activity, Function1<? super Boolean, Unit> function1, Function0<Unit> function0) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(function0, "onGrantedT");
        onRequestAllPermissions$default(activity, "文件读写", (List) CollectionsKt.arrayListOf("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"), true, (Function1) function1, (Function0) function0, (Function0) null, 32, (Object) null);
    }

    public static void requestFilePermission$default(Activity activity, Function1 function1, Function0 function0, int i, Object obj) throws NoSuchMethodException, SecurityException {
        if ((i & 1) != 0) {
            function1 = null;
        }
        requestFilePermission(activity, function1, function0);
    }

    public static final void requestInstallPackagesPermission(Context context, Function1<? super Boolean, Unit> function1, Function0<Unit> function0) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(function0, "onGrantedT");
        onRequestAllPermissions$default(context, "安装应用程序权限", (List) CollectionsKt.arrayListOf("android.permission.REQUEST_INSTALL_PACKAGES"), false, (Function1) function1, (Function0) function0, (Function0) null, 32, (Object) null);
    }

    public static void requestInstallPackagesPermission$default(Context context, Function1 function1, Function0 function0, int i, Object obj) throws NoSuchMethodException, SecurityException {
        if ((i & 1) != 0) {
            function1 = null;
        }
        requestInstallPackagesPermission(context, function1, function0);
    }
}
