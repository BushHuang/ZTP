package com.xuehai.launcher.application.util;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.xuehai.launcher.application.util.AppInstallManager;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.process.RootSysProcess;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.utils.AppUsagesManager;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.zaze.utils.AppUtil;
import com.zaze.utils.FileUtil;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001+B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rH\u0002J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rH\u0002J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010 \u001a\u00020\u0017H\u0002J\b\u0010!\u001a\u00020\u0017H\u0002J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0004J\u0006\u0010&\u001a\u00020\u0017J\b\u0010'\u001a\u00020\u0017H\u0002J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010)\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u0004J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u0012j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/xuehai/launcher/application/util/AppInstallManager;", "", "()V", "TAG", "", "_appInstallEvents", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "appInstallEvents", "Lkotlinx/coroutines/flow/Flow;", "getAppInstallEvents", "()Lkotlinx/coroutines/flow/Flow;", "installTasks", "Ljava/util/LinkedHashMap;", "Lcom/xuehai/launcher/application/util/AppInstallManager$InstallTask;", "Lkotlin/collections/LinkedHashMap;", "installing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "installingTasks", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "timeoutTask", "Ljava/lang/Runnable;", "addRetryTask", "", "installTask", "appUpdateTask", "Lcom/xuehai/launcher/common/data/entity/AppUpdateTask;", "addToInstallPool", "checkAndStart", "", "doNext", "installApp", "markBusy", "markIdle", "needInstall", "onAppInstalledUpdate", "packageName", "removeRetryTask", "retry", "skipToNext", "toInstall", "unInstallApp", "uninstallApplication", "InstallTask", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppInstallManager {
    public static final AppInstallManager INSTANCE = new AppInstallManager();
    public static final String TAG = "[Lc]::App_Install";
    private static final MutableSharedFlow<String> _appInstallEvents;
    private static final Flow<String> appInstallEvents;
    private static final LinkedHashMap<String, InstallTask> installTasks;
    private static final AtomicBoolean installing;
    private static final HashMap<String, InstallTask> installingTasks;
    private static final Runnable timeoutTask;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\r\u001a\u00020\u000eJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/application/util/AppInstallManager$InstallTask;", "", "updateTask", "Lcom/xuehai/launcher/common/data/entity/AppUpdateTask;", "retryCount", "", "(Lcom/xuehai/launcher/common/data/entity/AppUpdateTask;I)V", "getRetryCount", "()I", "setRetryCount", "(I)V", "getUpdateTask", "()Lcom/xuehai/launcher/common/data/entity/AppUpdateTask;", "canRetry", "", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class InstallTask {
        private int retryCount;
        private final AppUpdateTask updateTask;

        public InstallTask(AppUpdateTask appUpdateTask, int i) {
            Intrinsics.checkNotNullParameter(appUpdateTask, "updateTask");
            this.updateTask = appUpdateTask;
            this.retryCount = i;
        }

        public InstallTask(AppUpdateTask appUpdateTask, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(appUpdateTask, (i2 & 2) != 0 ? 0 : i);
        }

        public static InstallTask copy$default(InstallTask installTask, AppUpdateTask appUpdateTask, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                appUpdateTask = installTask.updateTask;
            }
            if ((i2 & 2) != 0) {
                i = installTask.retryCount;
            }
            return installTask.copy(appUpdateTask, i);
        }

        public final boolean canRetry() {
            return this.retryCount < 3;
        }

        public final AppUpdateTask getUpdateTask() {
            return this.updateTask;
        }

        public final int getRetryCount() {
            return this.retryCount;
        }

        public final InstallTask copy(AppUpdateTask updateTask, int retryCount) {
            Intrinsics.checkNotNullParameter(updateTask, "updateTask");
            return new InstallTask(updateTask, retryCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstallTask)) {
                return false;
            }
            InstallTask installTask = (InstallTask) other;
            return Intrinsics.areEqual(this.updateTask, installTask.updateTask) && this.retryCount == installTask.retryCount;
        }

        public final int getRetryCount() {
            return this.retryCount;
        }

        public final AppUpdateTask getUpdateTask() {
            return this.updateTask;
        }

        public int hashCode() {
            return (this.updateTask.hashCode() * 31) + this.retryCount;
        }

        public final void setRetryCount(int i) {
            this.retryCount = i;
        }

        public String toString() {
            return "InstallTask(updateTask=" + this.updateTask + ", retryCount=" + this.retryCount + ')';
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.application.util.AppInstallManager$onAppInstalledUpdate$1", f = "AppInstallManager.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final String $packageName;
        int label;

        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$packageName = str;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$packageName, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (AppInstallManager._appInstallEvents.emit(this.$packageName, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    static {
        MutableSharedFlow<String> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(0, 10, BufferOverflow.DROP_OLDEST);
        _appInstallEvents = MutableSharedFlow;
        appInstallEvents = MutableSharedFlow;
        installing = new AtomicBoolean(false);
        installTasks = new LinkedHashMap<>();
        installingTasks = new HashMap<>();
        timeoutTask = new Runnable() {
            @Override
            public final void run() {
                AppInstallManager.m483timeoutTask$lambda0();
            }
        };
    }

    private AppInstallManager() {
    }

    private final void addRetryTask(InstallTask installTask) {
        synchronized (this) {
            HashMap<String, InstallTask> map = installingTasks;
            String packageName = installTask.getUpdateTask().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "installTask.updateTask.packageName");
            map.put(packageName, installTask);
            Unit unit = Unit.INSTANCE;
        }
        ThreadPlugins.runInWorkThread(timeoutTask, Build.VERSION.SDK_INT >= 24 ? 60000L : 120000L);
    }

    private final void addToInstallPool(InstallTask installTask) {
        AppUpdateTask updateTask = installTask.getUpdateTask();
        AppUpdateManager.INSTANCE.postUpdateStatus(updateTask, 23, 0.0d);
        MyLog.d("[Lc]::App_Install", "优先安装 >>> " + updateTask.isMarkFirstDownLoad() + ' ' + updateTask.getAppName() + '[' + updateTask.getPackageName() + ']');
        synchronized (this) {
            LinkedHashMap<String, InstallTask> linkedHashMap = installTasks;
            String packageName = updateTask.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "appUpdateTask.packageName");
            linkedHashMap.put(packageName, installTask);
            Unit unit = Unit.INSTANCE;
        }
        if (checkAndStart()) {
            doNext();
            return;
        }
        MyLog.i("[Lc]::App_Install", "is installing: " + installingTasks.keySet());
    }

    private final boolean checkAndStart() {
        boolean zCompareAndSet = installing.compareAndSet(false, true);
        MyLog.i("[Lc]::App_Install", "state checkAndStart: " + zCompareAndSet);
        return zCompareAndSet;
    }

    private final void doNext() {
        Object next;
        final InstallTask installTaskRemove;
        synchronized (this) {
            Collection<InstallTask> collectionValues = installTasks.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "");
            Iterator<T> it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((InstallTask) next).getUpdateTask().isMarkFirstDownLoad()) {
                        break;
                    }
                }
            }
            InstallTask installTask = (InstallTask) next;
            if (installTask == null) {
                installTask = (InstallTask) CollectionsKt.firstOrNull(collectionValues);
            }
            installTaskRemove = installTask != null ? installTasks.remove(installTask.getUpdateTask().getPackageName()) : null;
        }
        if (installTaskRemove == null) {
            MyLog.i("[Lc]::App_Install", "待安装队列执行完成，当前没有需要等待安装的应用！");
            markIdle();
            return;
        }
        final String packageName = installTaskRemove.getUpdateTask().getPackageName();
        MyLog.i("[Lc]::App_Install", "doNext: " + installTaskRemove.getUpdateTask().isMarkFirstDownLoad() + ' ' + installTaskRemove.getUpdateTask().getAppName() + '[' + packageName + "], installingTasks: " + installingTasks.keySet());
        Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AppInstallManager.m480doNext$lambda8(installTaskRemove);
            }
        }).subscribeOn(ThreadPlugins.INSTANCE.getInstallExecutorStub().getRxScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppInstallManager.m481doNext$lambda9(installTaskRemove, packageName, (AppInstallManager.InstallTask) obj);
            }
        }).subscribe(new MyObserver<Unit>() {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                AppInstallManager.INSTANCE.skipToNext();
            }
        });
    }

    private static final InstallTask m480doNext$lambda8(InstallTask installTask) {
        return installTask;
    }

    private static final Unit m481doNext$lambda9(InstallTask installTask, String str, InstallTask installTask2) {
        Intrinsics.checkNotNullParameter(installTask2, "it");
        INSTANCE.addRetryTask(installTask);
        INSTANCE.markBusy();
        if (!INSTANCE.toInstall(installTask.getUpdateTask())) {
            AppInstallManager appInstallManager = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(str, "packageName");
            appInstallManager.removeRetryTask(str);
            INSTANCE.skipToNext();
        }
        return Unit.INSTANCE;
    }

    private final boolean installApp(AppUpdateTask appUpdateTask) {
        String savePath = appUpdateTask.getSavePath();
        String packageName = appUpdateTask.getPackageName();
        MyLog.i("[Lc]::App_Install", '[' + Thread.currentThread().getName() + "] 开始安装: " + appUpdateTask.getAppName() + '[' + packageName + '(' + appUpdateTask.getVersionCode() + ")] >>  " + savePath);
        if (TextUtils.isEmpty(savePath) || TextUtils.isEmpty(packageName)) {
            return false;
        }
        AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 21, 0.0d);
        ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
        Intrinsics.checkNotNullExpressionValue(savePath, "downFilePath");
        return applicationPolicyProxy.installApplication(savePath);
    }

    private final void markBusy() {
        MyLog.i("[Lc]::App_Install", "state markBusy");
        installing.set(true);
    }

    private final void markIdle() {
        MyLog.i("[Lc]::App_Install", "state markIdle");
        installing.set(false);
    }

    private final boolean needInstall(AppUpdateTask appUpdateTask) throws Throwable {
        if (appUpdateTask.getProgramType() == 3) {
            return false;
        }
        AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 23, 0.0d);
        String packageName = appUpdateTask.getPackageName();
        if (!BaseApplication.INSTANCE.getInstance().isOnTop() && Intrinsics.areEqual(packageName, ApplicationManager.getTopAppPkg())) {
            MyLog.d("[Lc]::App_Install", "应用 " + appUpdateTask.getAppName() + '[' + appUpdateTask.getPackageName() + "] 在前台，暂不安装");
            AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 25, 0.0d);
            return false;
        }
        MyLog.i("[Lc]::App_Install", "BEG------------------------------------------------------IN");
        int versionCode = appUpdateTask.getVersionCode();
        String savePath = appUpdateTask.getSavePath();
        try {
            XhApplication xhApplication = XhApplication.getInstance();
            Intrinsics.checkNotNullExpressionValue(xhApplication, "getInstance()");
            PackageInfo packageInfo$default = AppUtil.getPackageInfo$default(xhApplication, packageName, 0, 4, (Object) null);
            int i = packageInfo$default != null ? packageInfo$default.versionCode : 0;
            if (packageInfo$default != null && i == versionCode) {
                MyLog.i("[Lc]::App_Install", "本地已安装相同版本, 不需要安装 " + appUpdateTask.getAppName() + '[' + appUpdateTask.getPackageName() + ']');
                AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 101, 0.0d);
                MyLog.i("[Lc]::App_Install", "FIN------------------------------------------------------ISH");
                return false;
            }
            PackageInfo packageArchiveInfo = ApplicationUtil.INSTANCE.getPackageArchiveInfo(savePath);
            if (packageArchiveInfo == null) {
                String str = "安装文件异常!" + savePath + " (" + packageName + '/' + versionCode + ')';
                MyLog.w("[Lc]::App_Install", str);
                CustomToast.showErrorToast(str);
                Intrinsics.checkNotNullExpressionValue(savePath, "savePath");
                FileUtil.deleteFile(savePath);
                AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 24, 0.0d);
                MyLog.i("[Lc]::App_Install", "FIN------------------------------------------------------ISH");
                return false;
            }
            String str2 = "(U/S:" + packageArchiveInfo.versionCode + '/' + versionCode + ')' + packageName;
            if (packageArchiveInfo.versionCode != versionCode) {
                String str3 = "安装文件版本号不匹配" + str2;
                MyLog.w("[Lc]::App_Install", str3);
                CustomToast.showErrorToast(str3);
                Intrinsics.checkNotNullExpressionValue(savePath, "savePath");
                FileUtil.deleteFile(savePath);
                AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 24, 0.0d);
            } else {
                MyLog.i("[Lc]::App_Install", "安装文件版本号匹配" + str2);
                boolean z = true;
                if (i <= versionCode) {
                    MyLog.i("[Lc]::App_Install", "FIN------------------------------------------------------ISH");
                    return true;
                }
                if ((appUpdateTask.getProgramType() == 2) || !ModelFactory.getSystemModel().getSysAuthority().getSupportAppRollback()) {
                    z = false;
                }
                try {
                    if (z) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(packageName);
                        sb.append(" 版本回退: 本地版本");
                        sb.append(packageInfo$default != null ? Integer.valueOf(packageInfo$default.versionCode) : null);
                        sb.append(", 需要更新版本");
                        sb.append(versionCode);
                        MyLog.i("[Lc]::App_Install", sb.toString());
                        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                        uninstallApplication(packageName);
                        AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 25, 0.0d);
                    } else {
                        MyLog.i("[Lc]::App_Install", packageName + " 当前版本不支持应用回退，跳过，标记为安装成功");
                        AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 101, 0.0d);
                    }
                } catch (Throwable th) {
                    th = th;
                    MyLog.i("[Lc]::App_Install", "FIN------------------------------------------------------ISH");
                    throw th;
                }
            }
            MyLog.i("[Lc]::App_Install", "FIN------------------------------------------------------ISH");
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void skipToNext() {
        markIdle();
        doNext();
    }

    private static final void m483timeoutTask$lambda0() {
        Iterator it = new ArrayList(installingTasks.values()).iterator();
        while (it.hasNext()) {
            InstallTask installTask = (InstallTask) it.next();
            String packageName = installTask.getUpdateTask().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "it.updateTask.packageName");
            if (installTask.canRetry()) {
                MyLog.i("[Lc]::App_Install", "超时重试安装: " + installTask.getUpdateTask().getAppName() + '[' + packageName + "]; retryCount:" + installTask.getRetryCount());
                AppInstallManager appInstallManager = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(installTask, "it");
                appInstallManager.addToInstallPool(installTask);
                installTask.setRetryCount(installTask.getRetryCount() + 1);
            } else {
                MyLog.i("[Lc]::App_Install", "超出重试次数,安装失败: " + packageName);
                INSTANCE.removeRetryTask(packageName);
                AppUpdateManager.INSTANCE.postUpdateStatus(installTask.getUpdateTask(), 23, 0.0d);
            }
        }
        INSTANCE.skipToNext();
    }

    private final boolean toInstall(AppUpdateTask appUpdateTask) {
        if (!needInstall(appUpdateTask)) {
            return false;
        }
        String packageName = appUpdateTask.getPackageName();
        if (installApp(appUpdateTask)) {
            MyLog.i("[Lc]::App_Install", "调用安装成功, 等待最终安装结果 " + appUpdateTask.getAppName() + ' ' + packageName);
            return true;
        }
        if (BaseApplication.INSTANCE.getInstance().getAppClientArgs().getMdmEnable()) {
            MyLog.w("[Lc]::App_Install", "应用安装失败(" + packageName + "), 尝试删除并重试安装");
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            unInstallApp(packageName);
        } else {
            MyLog.w("[Lc]::App_Install", "应用安装失败(" + packageName + ')');
        }
        AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 24, 0.0d);
        return false;
    }

    private final boolean uninstallApplication(String packageName) {
        MyLog.i("[Lc]::App_Install", "删除应用 packageName(" + packageName + ')');
        AppUsagesManager.bakData$default(AppUsagesManager.INSTANCE, null, null, null, 7, null);
        return PolicyManager.getApplicationPolicyProxy().uninstallApplication(packageName);
    }

    public final void addRetryTask(AppUpdateTask appUpdateTask) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "appUpdateTask");
        addRetryTask(new InstallTask(appUpdateTask, 0, 2, null));
    }

    public final void addToInstallPool(AppUpdateTask appUpdateTask) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "appUpdateTask");
        addToInstallPool(new InstallTask(appUpdateTask, 0, 2, null));
    }

    public final Flow<String> getAppInstallEvents() {
        return appInstallEvents;
    }

    public final void onAppInstalledUpdate(String packageName) {
        boolean zIsEmpty;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass1(packageName, null), 3, null);
        if (installingTasks.get(packageName) != null) {
            synchronized (this) {
                installingTasks.remove(packageName);
                installTasks.remove(packageName);
                zIsEmpty = installingTasks.isEmpty();
                Unit unit = Unit.INSTANCE;
            }
            if (zIsEmpty) {
                MyLog.i("[Lc]::App_Install", "APP全部安装成功！");
                ThreadPlugins.removeWorkCallbacks(timeoutTask);
            }
            skipToNext();
        }
    }

    public final synchronized void removeRetryTask(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        installingTasks.remove(packageName);
    }

    public final void retry() {
        ThreadPlugins.runInWorkThread(timeoutTask, 1000L);
    }

    public final boolean unInstallApp(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        AppShortcut appShortcut = ApplicationManager.getAppShortcut(packageName);
        Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(packageName)");
        if (!appShortcut.isInstalled()) {
            MyLog.i("[Lc]::App_Install", packageName + " 应用未安装, 跳过卸载");
            return true;
        }
        if (!appShortcut.isSystemApp()) {
            return uninstallApplication(packageName);
        }
        MyLog.i("[Lc]::App_Install", packageName + " 是系统应用, 执行命令 删除 apk文件");
        return RootSysProcess.unInstallSystemApp(BaseApplication.INSTANCE.getInstance(), packageName);
    }
}
