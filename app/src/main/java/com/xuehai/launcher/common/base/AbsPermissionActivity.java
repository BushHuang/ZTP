package com.xuehai.launcher.common.base;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.ext.XXPermissionsExtKt;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.widget.dialog.CustomDialogFragment;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.manager.PermissionManager;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\b\u0010\u0016\u001a\u00020\u0012H\u0016J\"\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\u001c\u001a\u00020\u0010H\u0002J\b\u0010\u001d\u001a\u00020\u0010H\u0016J\u0012\u0010\u001e\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010!\u001a\u00020\u0010H\u0016J\b\u0010\"\u001a\u00020\u0010H\u0002J\b\u0010#\u001a\u00020\u0010H\u0002J\b\u0010$\u001a\u00020\u0010H\u0002J\b\u0010%\u001a\u00020\u0010H\u0002J\b\u0010&\u001a\u00020\u0010H\u0016J\u0010\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0005H\u0016R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/xuehai/launcher/common/base/AbsPermissionActivity;", "Lcom/xuehai/launcher/common/base/AbsLogActivity;", "()V", "permissions", "", "", "getPermissions", "()Ljava/util/List;", "permissions$delegate", "Lkotlin/Lazy;", "startSettingRequest", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "startSpecialSettingRequest", "afterPermissionGranted", "", "applyRuntimePermissions", "", "beforePermissionGranted", "checkSpecialPermissionDeniedAndShowDialog", "getPermissionsToRequest", "hasSpecialPermission", "onActivityResult", "requestCode", "", "resultCode", "data", "onPermissionComplete", "onPermissionDenied", "onPostCreate", "savedInstanceState", "Landroid/os/Bundle;", "onSomePermanentlyDenied", "openAppSettings", "openInstallAppSetting", "openSettingFloatWindow", "openWriteSetting", "setupPermission", "showSpecialPermissionDeniedDialog", "permission", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AbsPermissionActivity extends AbsLogActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy permissions = LazyKt.lazy(new Function0<List<? extends String>>() {
        {
            super(0);
        }

        @Override
        public final List<? extends String> invoke() {
            return this.this$0.getPermissionsToRequest();
        }
    });
    private final ActivityResultLauncher<Intent> startSettingRequest;
    private final ActivityResultLauncher<Intent> startSpecialSettingRequest;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.common.base.AbsPermissionActivity$setupPermission$1", f = "AbsPermissionActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbsPermissionActivity.this.new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws NoSuchMethodException, SecurityException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AbsPermissionActivity absPermissionActivity = AbsPermissionActivity.this;
            if (!XXPermissionsExtKt.isGrantedPermission((Activity) absPermissionActivity, (List<String>) absPermissionActivity.getPermissions())) {
                AbsPermissionActivity.this.beforePermissionGranted();
                List permissions = AbsPermissionActivity.this.getPermissions();
                final AbsPermissionActivity absPermissionActivity2 = AbsPermissionActivity.this;
                Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        if (z) {
                            absPermissionActivity2.onSomePermanentlyDenied();
                        } else {
                            absPermissionActivity2.onPermissionDenied();
                        }
                    }
                };
                final AbsPermissionActivity absPermissionActivity3 = AbsPermissionActivity.this;
                Function0<Unit> function0 = new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        if (absPermissionActivity3.hasSpecialPermission()) {
                            absPermissionActivity3.afterPermissionGranted();
                        }
                    }
                };
                final AbsPermissionActivity absPermissionActivity4 = AbsPermissionActivity.this;
                XXPermissionsExtKt.onRequestAllPermissions((Activity) absPermissionActivity2, "获取权限", (List<String>) permissions, false, (Function1<? super Boolean, Unit>) function1, function0, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        if (absPermissionActivity4.applyRuntimePermissions()) {
                            return;
                        }
                        XXPermissionsExtKt.clearApplicationUserData(absPermissionActivity4);
                    }
                });
            } else if (AbsPermissionActivity.this.hasSpecialPermission()) {
                AbsPermissionActivity.this.afterPermissionGranted();
            }
            return Unit.INSTANCE;
        }
    }

    public AbsPermissionActivity() {
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() {
            @Override
            public final void onActivityResult(Object obj) {
                AbsPermissionActivity.m501startSettingRequest$lambda0(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…ssionComplete()\n        }");
        this.startSettingRequest = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() {
            @Override
            public final void onActivityResult(Object obj) {
                AbsPermissionActivity.m502startSpecialSettingRequest$lambda1(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResul…AndShowDialog()\n        }");
        this.startSpecialSettingRequest = activityResultLauncherRegisterForActivityResult2;
    }

    private final boolean applyRuntimePermissions() {
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 4096);
            if (packageInfo == null) {
                return false;
            }
            ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
            String packageName = getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "this.packageName");
            String[] strArr = packageInfo.requestedPermissions;
            Intrinsics.checkNotNullExpressionValue(strArr, "packageInfo.requestedPermissions");
            return applicationPolicyProxy.applyRuntimePermissions(packageName, CollectionsKt.listOf(Arrays.copyOf(strArr, strArr.length)));
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    private final void checkSpecialPermissionDeniedAndShowDialog() {
        if (hasSpecialPermission()) {
            onPermissionComplete();
        }
    }

    private final List<String> getPermissions() {
        return (List) this.permissions.getValue();
    }

    private final void onPermissionComplete() {
        if (XXPermissionsExtKt.isGrantedPermission((Activity) this, getPermissions())) {
            afterPermissionGranted();
        } else {
            setupPermission();
        }
    }

    private final void openAppSettings() {
        Object objM1512constructorimpl;
        if (SessionData.isStudentLauncher() && DeviceSupportCompat.INSTANCE.isDeviceSupport()) {
            if (applyRuntimePermissions()) {
                return;
            }
            XXPermissionsExtKt.clearApplicationUserData(this);
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + getPackageName()));
            this.startSettingRequest.launch(intent);
            objM1512constructorimpl = Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl != null) {
            thM1515exceptionOrNullimpl.printStackTrace();
            XXPermissionsExtKt.clearApplicationUserData(this);
        }
    }

    private final void openInstallAppSetting() throws NoSuchMethodException, SecurityException {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (Build.VERSION.SDK_INT >= 26) {
                Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                intent.setData(Uri.parse("package:" + getPackageName()));
                this.startSpecialSettingRequest.launch(intent);
            }
            objM1512constructorimpl = Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl) != null) {
            XXPermissionsExtKt.onRequestAllPermissions$default((Activity) this, "安装应用权限", (List) CollectionsKt.arrayListOf("android.permission.REQUEST_INSTALL_PACKAGES"), false, (Function1) new Function1<Boolean, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    this.this$0.checkSpecialPermissionDeniedAndShowDialog();
                }
            }, (Function0) new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    this.this$0.checkSpecialPermissionDeniedAndShowDialog();
                }
            }, (Function0) null, 32, (Object) null);
        }
    }

    private final void openSettingFloatWindow() throws NoSuchMethodException, SecurityException {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (Build.VERSION.SDK_INT >= 26) {
                this.startSpecialSettingRequest.launch(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION"));
            } else if (Build.VERSION.SDK_INT >= 23) {
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                intent.setData(Uri.parse("package:" + getPackageName()));
                this.startSpecialSettingRequest.launch(intent);
            }
            objM1512constructorimpl = Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl) != null) {
            XXPermissionsExtKt.onRequestAllPermissions$default((Activity) this, "悬浮窗权限", (List) CollectionsKt.arrayListOf("android.permission.SYSTEM_ALERT_WINDOW"), false, (Function1) new Function1<Boolean, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    this.this$0.checkSpecialPermissionDeniedAndShowDialog();
                }
            }, (Function0) new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    this.this$0.checkSpecialPermissionDeniedAndShowDialog();
                }
            }, (Function0) null, 32, (Object) null);
        }
    }

    private final void openWriteSetting() throws NoSuchMethodException, SecurityException {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (Build.VERSION.SDK_INT >= 23) {
                Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                intent.setData(Uri.parse("package:" + getPackageName()));
                this.startSpecialSettingRequest.launch(intent);
            }
            objM1512constructorimpl = Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl) != null) {
            XXPermissionsExtKt.onRequestAllPermissions$default((Activity) this, "更改系统设置权限", (List) CollectionsKt.arrayListOf("android.permission.WRITE_SETTINGS"), false, (Function1) new Function1<Boolean, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    this.this$0.checkSpecialPermissionDeniedAndShowDialog();
                }
            }, (Function0) new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    this.this$0.checkSpecialPermissionDeniedAndShowDialog();
                }
            }, (Function0) null, 32, (Object) null);
        }
    }

    private static final void m501startSettingRequest$lambda0(AbsPermissionActivity absPermissionActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(absPermissionActivity, "this$0");
        absPermissionActivity.onPermissionComplete();
    }

    private static final void m502startSpecialSettingRequest$lambda1(AbsPermissionActivity absPermissionActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(absPermissionActivity, "this$0");
        absPermissionActivity.checkSpecialPermissionDeniedAndShowDialog();
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public void afterPermissionGranted() {
    }

    public void beforePermissionGranted() {
    }

    public List<String> getPermissionsToRequest() {
        return CollectionsKt.arrayListOf("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_PHONE_STATE", "android.permission.CAMERA");
    }

    public boolean hasSpecialPermission() {
        if (SessionData.isStudentLauncher() && DeviceSupportCompat.INSTANCE.isDeviceSupport()) {
            return true;
        }
        AbsPermissionActivity absPermissionActivity = this;
        if (!XXPermissionsExtKt.hasFloatWindowPermission((Activity) absPermissionActivity)) {
            showSpecialPermissionDeniedDialog("android.permission.SYSTEM_ALERT_WINDOW");
        } else {
            if (XXPermissionsExtKt.hasWriteSettingsPermission((Activity) absPermissionActivity)) {
                return true;
            }
            showSpecialPermissionDeniedDialog("android.permission.WRITE_SETTINGS");
        }
        return false;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1025) {
            setupPermission();
        }
    }

    public void onPermissionDenied() {
        setupPermission();
    }

    @Override
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setupPermission();
    }

    public void onSomePermanentlyDenied() {
        DialogProvider.Builder builderNegative = DialogProvider.Builder.message$default(new DialogProvider.Builder(), "如果没有「" + PermissionManager.INSTANCE.getPermissionNames(getPermissions()) + "」相关权限，此应用可能无法正常工作。", 0, 2, null).negative("取消", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                this.this$0.finish();
            }
        });
        if (ClientConfig.INSTANCE.isStudentClient()) {
            builderNegative.positive("重置权限", new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    if (AbsPermissionActivity.this.applyRuntimePermissions()) {
                        return;
                    }
                    XXPermissionsExtKt.clearApplicationUserData(AbsPermissionActivity.this);
                }
            });
        } else {
            DialogProvider.Builder.positive$default(builderNegative, null, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    AbsPermissionActivity.this.openAppSettings();
                }
            }, 1, null);
        }
        CustomDialogFragment customDialogFragmentBuild$default = DialogProvider.Builder.build$default(builderNegative, null, 1, null);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        customDialogFragmentBuild$default.show(supportFragmentManager);
    }

    public void setupPermission() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new AnonymousClass1(null));
    }

    public void showSpecialPermissionDeniedDialog(final String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        String permissionNames = PermissionManager.INSTANCE.getPermissionNames(CollectionsKt.listOf(permission));
        if (permissionNames.length() == 0) {
            return;
        }
        CustomDialogFragment customDialogFragmentBuild$default = DialogProvider.Builder.build$default(DialogProvider.Builder.positive$default(new DialogProvider.Builder().message("请开启智通平台「" + permissionNames + "」的权限，如果没有开启相关权限，此应用可能无法正常工作。", 8388611).negative("取消", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                AbsPermissionActivity.this.finish();
            }
        }), null, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) throws NoSuchMethodException, SecurityException {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) throws NoSuchMethodException, SecurityException {
                Intrinsics.checkNotNullParameter(view, "it");
                String str = permission;
                int iHashCode = str.hashCode();
                if (iHashCode != -2078357533) {
                    if (iHashCode != -1561629405) {
                        if (iHashCode == 1777263169 && str.equals("android.permission.REQUEST_INSTALL_PACKAGES")) {
                            this.openInstallAppSetting();
                            return;
                        }
                    } else if (str.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                        this.openSettingFloatWindow();
                        return;
                    }
                } else if (str.equals("android.permission.WRITE_SETTINGS")) {
                    this.openWriteSetting();
                    return;
                }
                this.openAppSettings();
            }
        }, 1, null), null, 1, null);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        customDialogFragmentBuild$default.show(supportFragmentManager);
    }
}
