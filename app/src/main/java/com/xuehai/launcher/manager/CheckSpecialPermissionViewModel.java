package com.xuehai.launcher.manager;

import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.ext.XXPermissionsExtKt;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.plugins.LooperTask;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.manager.CheckSpecialPermissionViewModel;
import com.xuehai.launcher.manager.CheckSpecialPermissionViewModel.SettingSafeGuard;
import com.xuehai.system.mdm.MdmRouter;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\f0\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0006\u0010\u0015\u001a\u00020\fJ\u0006\u0010\u0016\u001a\u00020\fJ\u0006\u0010\u0017\u001a\u00020\fJ$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\f0\u0010R\u001f\u0010\u0005\u001a\u00060\u0006R\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/manager/CheckSpecialPermissionViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "settingSafeGuard", "Lcom/xuehai/launcher/manager/CheckSpecialPermissionViewModel$SettingSafeGuard;", "getSettingSafeGuard", "()Lcom/xuehai/launcher/manager/CheckSpecialPermissionViewModel$SettingSafeGuard;", "settingSafeGuard$delegate", "Lkotlin/Lazy;", "forceRequestFloatWindowPermission", "", "context", "Landroid/content/Context;", "requestPermissionBlocker", "Lkotlin/Function1;", "Landroid/content/Intent;", "getIntent", "packageName", "", "onDenied", "onGrantComplete", "stop", "supportCheckFloatWindowPermission", "", "Companion", "SettingSafeGuard", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CheckSpecialPermissionViewModel extends AbsAndroidViewModel {

    public static final Companion INSTANCE = new Companion(null);

    private final Lazy settingSafeGuard;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/manager/CheckSpecialPermissionViewModel$Companion;", "", "()V", "checkFloatWindowPermission", "", "context", "Landroid/content/Context;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean checkFloatWindowPermission(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return !SessionData.isStudentLauncher() || !DeviceSupportCompat.INSTANCE.isDeviceSupport() || DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice() || XXPermissionsExtKt.hasFloatWindowPermission(context) || LauncherSPUtil.isCheckFloatWindowPermissionState();
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\u0006H\u0014J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0006H\u0014J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0002J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0002J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0002J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0002J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0011H\u0002J\b\u0010\u001e\u001a\u00020\u0004H\u0002J\u0006\u0010\u001f\u001a\u00020\u000eJ\u0010\u0010 \u001a\u00020\u000e2\b\b\u0002\u0010!\u001a\u00020\u0004J\b\u0010\"\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/xuehai/launcher/manager/CheckSpecialPermissionViewModel$SettingSafeGuard;", "Lcom/xuehai/launcher/data/util/plugins/LooperTask;", "(Lcom/xuehai/launcher/manager/CheckSpecialPermissionViewModel;)V", "hasPermissionActivity", "", "interval", "", "maxStayingMills", "monitoring", "stayInMills", "times", "", "calculateNextTimeMills", "check", "", "disableSettingsDeferred", "getTopActivityName", "", "context", "Landroid/content/Context;", "initialDelay", "isBack", "pkg", "activity", "isOverlaySettingsActivity", "isUnSafeActivity", "maybeUnsafeActivity", "run", "showTips", "msg", "skipCheck", "start", "stop", "shouldDisableSettings", "toSafeMode", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class SettingSafeGuard extends LooperTask {
        private boolean hasPermissionActivity;
        private boolean monitoring;
        private long stayInMills;
        private int times;
        private final long maxStayingMills = 60000;
        private long interval = 60;

        public SettingSafeGuard() {
        }

        private final void check() throws SecurityException {
            String topAppPackageName = PolicyManager.getApplicationPolicyProxy().getTopAppPackageName();
            String topActivityName = getTopActivityName(CheckSpecialPermissionViewModel.this.getApplication());
            if (System.currentTimeMillis() - this.stayInMills > this.maxStayingMills) {
                MyLog.i("[Lc]::", "安全检查护卫，超时");
                showTips(CheckSpecialPermissionViewModel.this.getString(R.string.zty_initial_safe_check_timeout, Long.valueOf(this.maxStayingMills / 1000)));
                stop$default(this, false, 1, null);
                return;
            }
            if (!this.hasPermissionActivity) {
                if (isOverlaySettingsActivity(topAppPackageName, topActivityName)) {
                    MyLog.i("[Lc]::", "安全检查护卫，打开权限申请页面");
                    showTips(CheckSpecialPermissionViewModel.this.getString(R.string.zty_initial_safe_check_prompt, Long.valueOf(this.maxStayingMills / 1000)));
                    this.hasPermissionActivity = true;
                    ThreadPlugins.runInUIThread$default(new Runnable() {
                        @Override
                        public final void run() {
                            CheckSpecialPermissionViewModel.SettingSafeGuard.m1041check$lambda2(this.f$0);
                        }
                    }, 0L, 2, null);
                    return;
                }
                return;
            }
            if (isBack(topAppPackageName, topActivityName)) {
                MyLog.i("[Lc]::", "安全检查护卫, 退出：" + topAppPackageName + '/' + topActivityName);
                stop$default(this, false, 1, null);
                return;
            }
            if (!isUnSafeActivity(topAppPackageName, topActivityName)) {
                if (maybeUnsafeActivity(topAppPackageName, topActivityName)) {
                    MyLog.i("[Lc]::", "安全检查护卫, 检测到打开不安全页面：" + topAppPackageName + '/' + topActivityName);
                    showTips(CheckSpecialPermissionViewModel.this.getString(R.string.zty_initial_safe_check_prompt, Long.valueOf(this.maxStayingMills / ((long) 1000))));
                    stop$default(this, false, 1, null);
                    return;
                }
                return;
            }
            this.times++;
            stop$default(this, false, 1, null);
            MyLog.w("[Lc]::Debug", "安全检查护卫，失败，打开设备管理器页面, times=" + this.times);
            if (this.times <= 3) {
                showTips(CheckSpecialPermissionViewModel.this.getString(R.string.zty_initial_safe_check_failed));
            } else {
                MyLog.w("[Lc]::Debug", "安全检查护卫，失败，强制前往安全页");
                toSafeMode();
            }
        }

        private static final void m1041check$lambda2(SettingSafeGuard settingSafeGuard) {
            Intrinsics.checkNotNullParameter(settingSafeGuard, "this$0");
            TaskPlugins.addLooperTask(settingSafeGuard);
        }

        private final void disableSettingsDeferred() {
            PolicyManager.INSTANCE.disableSetting();
            PolicyManager.getRestrictionPolicyProxy().wipeRecentTasks();
            if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
                return;
            }
            ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
            applicationPolicyProxy.stopApp("com.android.settings");
            applicationPolicyProxy.stopApp("com.samsung.android.permissioncontroller");
            applicationPolicyProxy.stopApp("com.samsung.android.forest");
        }

        private final String getTopActivityName(Context context) throws SecurityException {
            ComponentName componentName;
            Object systemService = context.getSystemService("activity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) systemService).getRunningTasks(1);
            Intrinsics.checkNotNullExpressionValue(runningTasks, "activityManager.getRunningTasks(1)");
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) CollectionsKt.firstOrNull((List) runningTasks);
            String className = (runningTaskInfo == null || (componentName = runningTaskInfo.topActivity) == null) ? null : componentName.getClassName();
            return className == null ? "" : className;
        }

        private final boolean isBack(String pkg, String activity) {
            return Intrinsics.areEqual(activity, "com.xuehai.launcher.user.login.LoginActivity") || Intrinsics.areEqual(activity, "com.xuehai.launcher.user.login.WeChatLoginBindInfoActivity") || Intrinsics.areEqual(pkg, ClientConfig.INSTANCE.getPackageName());
        }

        private final boolean isOverlaySettingsActivity(String pkg, String activity) {
            if (Intrinsics.areEqual(pkg, "com.android.settings")) {
                return true;
            }
            String str = Build.MODEL;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1398169867:
                        break;
                    case -1398168751:
                        break;
                    case -1398165961:
                        break;
                    case -393558099:
                        break;
                    case -393472570:
                        break;
                }
            }
            if (DeviceSupportCompat.INSTANCE.isLenovoSupportDevice()) {
                return Intrinsics.areEqual(activity, "com.android.settings.Settings$OverlaySettingsActivity");
            }
            return true;
        }

        private final boolean isUnSafeActivity(String pkg, String activity) {
            return Intrinsics.areEqual(activity, "com.android.settings.DeviceAdminAdd");
        }

        private final boolean maybeUnsafeActivity(String pkg, String activity) {
            return !isOverlaySettingsActivity(pkg, activity);
        }

        private final void showTips(final String msg) {
            final CheckSpecialPermissionViewModel checkSpecialPermissionViewModel = CheckSpecialPermissionViewModel.this;
            ThreadPlugins.runInUIThread$default(new Runnable() {
                @Override
                public final void run() {
                    CheckSpecialPermissionViewModel.SettingSafeGuard.m1043showTips$lambda3(checkSpecialPermissionViewModel, msg);
                }
            }, 0L, 2, null);
        }

        private static final void m1043showTips$lambda3(CheckSpecialPermissionViewModel checkSpecialPermissionViewModel, String str) {
            Intrinsics.checkNotNullParameter(checkSpecialPermissionViewModel, "this$0");
            Intrinsics.checkNotNullParameter(str, "$msg");
            checkSpecialPermissionViewModel.toastMessage(str);
        }

        private final boolean skipCheck() {
            if (ClientConfig.INSTANCE.isTeacherClient()) {
                return true;
            }
            return DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice();
        }

        private static final void m1044start$lambda0(SettingSafeGuard settingSafeGuard) {
            Intrinsics.checkNotNullParameter(settingSafeGuard, "this$0");
            TaskPlugins.addLooperTask(settingSafeGuard);
        }

        public static void stop$default(SettingSafeGuard settingSafeGuard, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            settingSafeGuard.stop(z);
        }

        private static final void m1045stop$lambda1(SettingSafeGuard settingSafeGuard) {
            Intrinsics.checkNotNullParameter(settingSafeGuard, "this$0");
            TaskPlugins.removeLooperTask(settingSafeGuard);
        }

        private final void toSafeMode() {
            new MdmRouter().initSafeView(CheckSpecialPermissionViewModel.this.getApplication());
        }

        @Override
        protected long calculateNextTimeMills() {
            return this.interval - (System.currentTimeMillis() % this.interval);
        }

        @Override
        protected long initialDelay() {
            return 0L;
        }

        @Override
        public void run() {
            try {
                check();
            } catch (Throwable th) {
                MyLog.e("[Lc]::", "安全检查护卫，异常", th);
                stop(false);
            }
        }

        public final void start() {
            if (this.monitoring || skipCheck()) {
                return;
            }
            MyLog.i("[Lc]::", "安全检查护卫， 启用设置，开始监听顶部应用变化");
            this.monitoring = true;
            this.hasPermissionActivity = false;
            this.stayInMills = System.currentTimeMillis();
            showTips(CheckSpecialPermissionViewModel.this.getString(R.string.zty_initial_safe_check_prompt, Long.valueOf(this.maxStayingMills / 1000)));
            ThreadPlugins.runInUIThread$default(new Runnable() {
                @Override
                public final void run() {
                    CheckSpecialPermissionViewModel.SettingSafeGuard.m1044start$lambda0(this.f$0);
                }
            }, 0L, 2, null);
            PolicyManager.INSTANCE.enableSettingForUsagePermission();
        }

        public final void stop(boolean shouldDisableSettings) {
            if (this.monitoring) {
                MyLog.i("[Lc]::", "安全检查护卫，禁用设置，停止监听顶部应用变化");
                ThreadPlugins.runInUIThread$default(new Runnable() {
                    @Override
                    public final void run() {
                        CheckSpecialPermissionViewModel.SettingSafeGuard.m1045stop$lambda1(this.f$0);
                    }
                }, 0L, 2, null);
                if (shouldDisableSettings) {
                    disableSettingsDeferred();
                }
                this.monitoring = false;
            }
        }
    }

    public CheckSpecialPermissionViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.settingSafeGuard = LazyKt.lazy(new Function0<SettingSafeGuard>() {
            {
                super(0);
            }

            @Override
            public final CheckSpecialPermissionViewModel.SettingSafeGuard invoke() {
                return this.this$0.new SettingSafeGuard();
            }
        });
    }

    @JvmStatic
    public static final boolean checkFloatWindowPermission(Context context) {
        return INSTANCE.checkFloatWindowPermission(context);
    }

    private final Intent getIntent(String packageName) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        }
        if (Build.VERSION.SDK_INT < 23) {
            return (Intent) null;
        }
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + packageName));
        return intent;
    }

    private final SettingSafeGuard getSettingSafeGuard() {
        return (SettingSafeGuard) this.settingSafeGuard.getValue();
    }

    public final void forceRequestFloatWindowPermission(Context context, Function1<? super Intent, Unit> requestPermissionBlocker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestPermissionBlocker, "requestPermissionBlocker");
        getSettingSafeGuard().start();
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        Intent intent = getIntent(packageName);
        if (intent != null) {
            requestPermissionBlocker.invoke(intent);
        }
    }

    public final void onDenied() {
        LauncherSPUtil.putCheckFloatWindowPermissionState(false);
    }

    public final void onGrantComplete() {
        LauncherSPUtil.putCheckFloatWindowPermissionState(true);
    }

    public final void stop() {
        SettingSafeGuard.stop$default(getSettingSafeGuard(), false, 1, null);
    }

    public final boolean supportCheckFloatWindowPermission(Context context, Function1<? super Intent, Unit> requestPermissionBlocker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestPermissionBlocker, "requestPermissionBlocker");
        if (!SessionData.isStudentLauncher() || !DeviceSupportCompat.INSTANCE.isDeviceSupport() || DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice() || XXPermissionsExtKt.hasFloatWindowPermission(context)) {
            return true;
        }
        forceRequestFloatWindowPermission(context, requestPermissionBlocker);
        return false;
    }
}
