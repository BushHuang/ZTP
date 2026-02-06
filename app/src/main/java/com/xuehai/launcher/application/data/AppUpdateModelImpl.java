package com.xuehai.launcher.application.data;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.launcher.application.util.AppInstallManager;
import com.xuehai.launcher.application.util.AppTaskPlugins;
import com.xuehai.launcher.application.util.AppUpdateManager;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.constants.anno.UpdateLevel;
import com.xuehai.launcher.common.crash.CrashLevelManager;
import com.xuehai.launcher.common.data.entity.AppConfig;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.download.DownloadCallback;
import com.xuehai.launcher.common.model.AppUpdateModel;
import com.xuehai.launcher.common.model.MdmModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.util.DeviceModelUtil;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.ActivityUtil;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.CheckDataUtil;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZStringUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0016J¼\u0001\u0010\u0016\u001a\u00020\u000628\u0010\u0017\u001a4\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0017\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00060\u00182!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00060\u001e2M\u0010 \u001aI\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00060!2\u0006\u0010$\u001a\u00020\u000eH\u0002J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010&\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0016\u0010'\u001a\u00020\u00062\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0016J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010*\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u009f\u0001\u0010+\u001a\u00020\u000628\u0010\u0017\u001a4\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0017\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00060\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060,2M\u0010 \u001aI\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u00060!H\u0016J\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u00142\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u0014H\u0016J´\u0001\u00101\u001a\u00020\u000628\u0010\u0017\u001a4\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0017\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00060\u00182!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00060\u001e2M\u0010 \u001aI\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00060!H\u0016J\u009f\u0001\u00102\u001a\u00020\u000628\u0010\u0017\u001a4\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0017\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00060\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060,2M\u0010 \u001aI\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00060!H\u0016J³\u0001\u00103\u001a\u00020\u00062\u0012\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00140,28\u0010\u0017\u001a4\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0017\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00060\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060,2M\u0010 \u001aI\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00060!H\u0016J\u0016\u00105\u001a\u00020\u00062\f\u00106\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0016J\u0010\u00107\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/xuehai/launcher/application/data/AppUpdateModelImpl;", "Lcom/xuehai/launcher/common/model/AppUpdateModel;", "()V", "localDataSource", "Lcom/xuehai/launcher/application/data/AppLocalDataSource;", "downloadApp", "", "appUpdateTask", "Lcom/xuehai/launcher/common/data/entity/AppUpdateTask;", "addToFirst", "", "getAppConfig", "Lcom/xuehai/launcher/common/data/entity/AppConfig;", "packageName", "", "getAppUpdateTask", "getAppUpdateTaskByType", "type", "", "getInstallPauseAppUpdateTask", "", "getUnFinishAppUpdateTask", "installMDM", "progress", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "message", "next", "Lkotlin/Function1;", "upgrade", "error", "Lkotlin/Function3;", "updateTask", "pkg", "savePath", "preDownloadApp", "saveAppUpdateTask", "saveAppUpdateTasks", "appUpdateTasks", "setEnableResponseApp", "stopDownloadApp", "updateAllApps", "Lkotlin/Function0;", "pkgName", "updateAppTask", "appList", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "updateMDM", "updateSelf", "updateSomeApps", "getApps", "updateUnFinishAppsWithoutSelf", "taskList", "wakeupLauncher", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppUpdateModelImpl implements AppUpdateModel {
    private final AppLocalDataSource localDataSource = new AppLocalDataSource();

    private final void installMDM(Function2<? super Float, ? super String, Unit> progress, Function1<? super Boolean, Unit> next, Function3<? super AppUpdateTask, ? super String, ? super String, Unit> error, String savePath) {
        String mdmShowName = ClientConfig.INSTANCE.getMdmShowName();
        PackageInfo packageArchiveInfo = ApplicationUtil.INSTANCE.getPackageArchiveInfo(savePath);
        if (packageArchiveInfo == null) {
            error.invoke(null, mdmShowName + "更新失败, 安装包出错!!", ClientConfig.INSTANCE.getMdmPackageName());
            return;
        }
        if (!ModelFactory.getMdmModel().matchVersionCode(packageArchiveInfo.versionCode)) {
            error.invoke(null, "需要安装的" + mdmShowName + "版本过旧, 不可回退!", ClientConfig.INSTANCE.getMdmPackageName());
            return;
        }
        MdmModel mdmModel = ModelFactory.getMdmModel();
        String str = packageArchiveInfo.versionName;
        if (str == null) {
            str = "";
        }
        if (!mdmModel.matchVersionName(str)) {
            error.invoke(null, "需要安装的" + mdmShowName + "版本在此设备不可用! : " + packageArchiveInfo.versionName, ClientConfig.INSTANCE.getMdmPackageName());
            return;
        }
        progress.invoke(Float.valueOf(100.0f), "正在安装" + mdmShowName + ", 请稍后...");
        PolicyManager.getApplicationPolicyProxy().installApplication(savePath);
        next.invoke(true);
    }

    private final void setEnableResponseApp(String packageName) {
        if (DeviceSupportCompat.INSTANCE.isDeviceSupport() && DeviceModelUtil.isSMP620() && TextUtils.equals(packageName, "com.xh.arespunc")) {
            PolicyManager.getApplicationPolicyProxy().setEnableApplication("com.xh.arespunc");
        }
    }

    private static final void m391updateSomeApps$lambda9(final AppUpdateModelImpl appUpdateModelImpl, Function0 function0, final Function2 function2, final Function0 function02, final Function3 function3) {
        Intrinsics.checkNotNullParameter(appUpdateModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(function0, "$getApps");
        Intrinsics.checkNotNullParameter(function2, "$progress");
        Intrinsics.checkNotNullParameter(function02, "$next");
        Intrinsics.checkNotNullParameter(function3, "$error");
        try {
            HashSet hashSet = CollectionsKt.toHashSet(ClientConfig.INSTANCE.getPlatformLevelApps());
            hashSet.remove(ClientConfig.INSTANCE.getPackageName());
            hashSet.remove(ClientConfig.INSTANCE.getMdmPackageName());
            Iterable iterable = (Iterable) function0.invoke();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!hashSet.contains(((AppInfo) obj).getPackageName())) {
                    arrayList.add(obj);
                }
            }
            final List<AppUpdateTask> listUpdateAppTask = appUpdateModelImpl.updateAppTask(arrayList);
            final Function0<Unit> function03 = new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    final AppUpdateModelImpl appUpdateModelImpl2 = this.this$0;
                    Function2<Float, String, Unit> function22 = function2;
                    final List<AppUpdateTask> list = listUpdateAppTask;
                    final Function0<Unit> function04 = function02;
                    Function0<Unit> function05 = new Function0<Unit>() {
                        {
                            super(0);
                        }

                        @Override
                        public Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        public final void invoke2() {
                            appUpdateModelImpl2.updateUnFinishAppsWithoutSelf(list);
                            function04.invoke();
                        }
                    };
                    final Function3<AppUpdateTask, String, String, Unit> function32 = function3;
                    final AppUpdateModelImpl appUpdateModelImpl3 = this.this$0;
                    final List<AppUpdateTask> list2 = listUpdateAppTask;
                    appUpdateModelImpl2.updateSelf(function22, function05, new Function3<AppUpdateTask, String, String, Unit>() {
                        {
                            super(3);
                        }

                        @Override
                        public Unit invoke(AppUpdateTask appUpdateTask, String str, String str2) {
                            invoke2(appUpdateTask, str, str2);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(AppUpdateTask appUpdateTask, String str, String str2) {
                            Intrinsics.checkNotNullParameter(str, "error");
                            Intrinsics.checkNotNullParameter(str2, "pkg");
                            if (appUpdateTask != null && UpdateLevel.FORCE.ordinal() == appUpdateTask.getUpdateLevel()) {
                                function32.invoke(appUpdateTask, str, str2);
                            } else {
                                appUpdateModelImpl3.updateUnFinishAppsWithoutSelf(list2);
                                function32.invoke(appUpdateTask, str, str2);
                            }
                        }
                    });
                }
            };
            if (BaseApplication.INSTANCE.getInstance().getAppClientArgs().getMdmEnable()) {
                appUpdateModelImpl.updateMDM(function2, new Function1<Boolean, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        if (ClientConfig.INSTANCE.isStudentClient() && z) {
                            this.this$0.wakeupLauncher(ClientConfig.INSTANCE.getMdmPackageName());
                        }
                        function03.invoke();
                    }
                }, new Function3<AppUpdateTask, String, String, Unit>() {
                    {
                        super(3);
                    }

                    @Override
                    public Unit invoke(AppUpdateTask appUpdateTask, String str, String str2) {
                        invoke2(appUpdateTask, str, str2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(AppUpdateTask appUpdateTask, String str, String str2) {
                        Intrinsics.checkNotNullParameter(str, "msg");
                        Intrinsics.checkNotNullParameter(str2, "pkg");
                        function3.invoke(appUpdateTask, "MDM 更新失败...msg: " + str, str2);
                    }
                });
            } else {
                function03.invoke();
            }
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            throw new IllegalStateException(message.toString());
        }
    }

    private final void wakeupLauncher(String packageName) {
        PackageManager packageManager = XhBaseApplication.mContext.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "mContext.packageManager");
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
        if (launchIntentForPackage == null) {
            Intent intent = new Intent(packageName + ".launcher");
            intent.setPackage(packageName);
            Intrinsics.checkNotNullExpressionValue(packageManager.queryIntentActivities(intent, 0), "resolveInfoList");
            if (!r0.isEmpty()) {
                launchIntentForPackage = intent;
            }
        }
        if (launchIntentForPackage != null) {
            ActivityUtil.startActivity(XhBaseApplication.mContext, launchIntentForPackage);
            return;
        }
        MyLog.e("[Lc]::App", "MDM更新后唤醒MDM失败，无法启动(" + packageName + ')');
    }

    @Override
    public void downloadApp(AppUpdateTask appUpdateTask, boolean addToFirst) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "appUpdateTask");
        AppUpdateManager.pushDownloadTask(appUpdateTask, addToFirst);
        AppUpdateManager.notifyDAI();
    }

    @Override
    public AppConfig getAppConfig(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.localDataSource.getAppConfig(packageName);
    }

    @Override
    public AppUpdateTask getAppUpdateTask(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.localDataSource.getAppUpdateTask(packageName);
    }

    @Override
    public AppUpdateTask getAppUpdateTaskByType(String packageName, int type) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.localDataSource.getAppUpdateTaskByType(packageName, type);
    }

    @Override
    public List<AppUpdateTask> getInstallPauseAppUpdateTask() {
        List<AppUpdateTask> installPauseAppUpdateTask = this.localDataSource.getInstallPauseAppUpdateTask();
        Intrinsics.checkNotNullExpressionValue(installPauseAppUpdateTask, "localDataSource.installPauseAppUpdateTask");
        ArrayList arrayList = new ArrayList();
        for (Object obj : installPauseAppUpdateTask) {
            if (!ClientConfig.INSTANCE.getPlatformLevelApps().contains(((AppUpdateTask) obj).getPackageName())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override
    public List<AppUpdateTask> getUnFinishAppUpdateTask() {
        List<AppUpdateTask> unFinishAppUpdateTask = this.localDataSource.getUnFinishAppUpdateTask();
        Intrinsics.checkNotNullExpressionValue(unFinishAppUpdateTask, "localDataSource.unFinishAppUpdateTask");
        ArrayList arrayList = new ArrayList();
        for (Object obj : unFinishAppUpdateTask) {
            if (!ClientConfig.INSTANCE.getPlatformLevelApps().contains(((AppUpdateTask) obj).getPackageName())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override
    public void preDownloadApp(AppUpdateTask appUpdateTask) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "appUpdateTask");
        AppUpdateManager.INSTANCE.preDownloadApp(appUpdateTask);
    }

    @Override
    public void saveAppUpdateTask(AppUpdateTask appUpdateTask) {
        if (appUpdateTask != null) {
            if (appUpdateTask.getId() != null) {
                Long id = appUpdateTask.getId();
                Intrinsics.checkNotNullExpressionValue(id, "appUpdateTask.id");
                if (id.longValue() <= 0) {
                    String packageName = appUpdateTask.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "appUpdateTask.packageName");
                    AppUpdateTask appUpdateTask2 = getAppUpdateTask(packageName);
                    if (appUpdateTask2 != null) {
                        appUpdateTask.setId(appUpdateTask2.getId());
                    }
                }
            }
            this.localDataSource.saveAppUpdateTask(appUpdateTask);
        }
    }

    @Override
    public void saveAppUpdateTasks(List<? extends AppUpdateTask> appUpdateTasks) {
        Intrinsics.checkNotNullParameter(appUpdateTasks, "appUpdateTasks");
        this.localDataSource.saveAppUpdateTasks(appUpdateTasks);
    }

    @Override
    public void stopDownloadApp(AppUpdateTask appUpdateTask) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "appUpdateTask");
        AppUpdateManager.INSTANCE.stopDownloadApp(appUpdateTask);
    }

    @Override
    public void updateAllApps(Function2<? super Float, ? super String, Unit> progress, Function0<Unit> next, Function3<? super AppUpdateTask, ? super String, ? super String, Unit> error) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(error, "error");
        MyLog.i("[Lc]::App", "更新所有应用");
        updateSomeApps(new Function0<List<? extends AppInfo>>() {
            @Override
            public final List<? extends AppInfo> invoke() {
                return new AppRepository().getNeedUpdateList();
            }
        }, progress, next, error);
    }

    @Override
    public List<AppUpdateTask> updateAppTask(List<? extends AppInfo> appList) {
        Intrinsics.checkNotNullParameter(appList, "appList");
        if (appList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (AppInfo appInfo : appList) {
            String packageName = appInfo.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            AppUpdateTask appUpdateTask = getAppUpdateTask(packageName);
            if (appUpdateTask == null) {
                appUpdateTask = new AppUpdateTask(appInfo);
            } else {
                appUpdateTask.initAppInfo(appInfo);
            }
            if (appUpdateTask.getType() == 0) {
                setEnableResponseApp(packageName);
            }
            appUpdateTask.preTaskStatus();
            int i = 1;
            if (appUpdateTask.getStatus() == 1) {
                MyLog.i("[Lc]::App", "检测应用安装包，删除多余的安装包 " + appInfo.getShowAppName() + '(' + packageName + ')');
                File[] fileArrListFiles = new File(appUpdateTask.createAppSaveDir(packageName)).listFiles();
                if (fileArrListFiles != null) {
                    ArrayList arrayList2 = new ArrayList();
                    int length = fileArrListFiles.length;
                    int i2 = 0;
                    while (i2 < length) {
                        File file = fileArrListFiles[i2];
                        if (i == appUpdateTask.getType() || !Intrinsics.areEqual(file.getName(), String.valueOf(appInfo.getVersionCode()))) {
                            arrayList2.add(file);
                        }
                        i2++;
                        i = 1;
                    }
                    ArrayList<File> arrayList3 = arrayList2;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                    for (File file2 : arrayList3) {
                        MyLog.i("[Lc]::App", "删除多余的安装包 " + appInfo.getShowAppName() + '(' + packageName + "): " + file2.getAbsolutePath());
                        Intrinsics.checkNotNullExpressionValue(file2, "it");
                        arrayList4.add(Boolean.valueOf(FileUtil.deleteFile(file2)));
                    }
                }
            }
            arrayList.add(appUpdateTask);
        }
        ArrayList arrayList5 = arrayList;
        saveAppUpdateTasks(arrayList5);
        return arrayList5;
    }

    @Override
    public void updateMDM(final Function2<? super Float, ? super String, Unit> progress, final Function1<? super Boolean, Unit> next, final Function3<? super AppUpdateTask, ? super String, ? super String, Unit> error) {
        final String mdmShowName;
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(error, "error");
        try {
            mdmShowName = ClientConfig.INSTANCE.getMdmShowName();
            MyLog.i("[Lc]::App", "正在检查" + mdmShowName + "是否需要更新...");
        } catch (Throwable th) {
            th = th;
        }
        try {
            final AppUpdateTask appUpdateTask = getAppUpdateTask(ClientConfig.INSTANCE.getMdmPackageName());
            if (appUpdateTask == null) {
                MyLog.i("[Lc]::App", "MDM 不需要更新(UpdateTask is null)");
                next.invoke(false);
                return;
            }
            if (appUpdateTask.isDeleteTask()) {
                MyLog.i("[Lc]::App", "MDM 忽略更新>>>删除任务(type == 1)！");
                next.invoke(false);
                return;
            }
            final String appName = appUpdateTask.getAppName();
            final String packageName = appUpdateTask.getPackageName();
            int versionCode = appUpdateTask.getVersionCode();
            AppUpdateManager appUpdateManager = AppUpdateManager.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            if (appUpdateManager.checkSelfOrLauncher(appName, packageName, versionCode)) {
                AppUpdateManager.INSTANCE.realDownloadApp(appUpdateTask, new DownloadCallback() {
                    @Override
                    public void onFailed(int id, int code, String s, String savePath) {
                        Intrinsics.checkNotNullParameter(savePath, "savePath");
                        Function3<AppUpdateTask, String, String, Unit> function3 = error;
                        AppUpdateTask appUpdateTask2 = appUpdateTask;
                        String str = appName + " 下载失败...";
                        String str2 = packageName;
                        Intrinsics.checkNotNullExpressionValue(str2, "packageName");
                        function3.invoke(appUpdateTask2, str, str2);
                    }

                    @Override
                    public void onProgress(int id, double fileTotalSize, double fileDownSize, String s) {
                        float f = (float) ((fileDownSize * 100) / fileTotalSize);
                        progress.invoke(Float.valueOf(f), ZStringUtil.format(mdmShowName + "正在下载: %1.1f%s", Float.valueOf(f), "%"));
                    }

                    @Override
                    public void onStart(int id) {
                    }

                    @Override
                    public void onSuccess(int id, String s, String savePath) {
                        Intrinsics.checkNotNullParameter(savePath, "savePath");
                        this.installMDM(progress, next, error, savePath);
                    }
                });
            } else {
                next.invoke(false);
            }
        } catch (Throwable th2) {
            th = th2;
            th.printStackTrace();
            next.invoke(false);
        }
    }

    @Override
    public void updateSelf(final Function2<? super Float, ? super String, Unit> progress, Function0<Unit> next, final Function3<? super AppUpdateTask, ? super String, ? super String, Unit> error) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(error, "error");
        try {
            final Function2<Float, String, Unit> function2 = new Function2<Float, String, Unit>() {
                {
                    super(2);
                }

                @Override
                public Unit invoke(Float f, String str) {
                    invoke(f.floatValue(), str);
                    return Unit.INSTANCE;
                }

                public final void invoke(float f, String str) {
                    String str2 = str;
                    if (!(str2 == null || str2.length() == 0)) {
                        MyLog.i("[Lc]::App", str);
                    }
                    progress.invoke(Float.valueOf(f), str);
                }
            };
            final String launcherShowName$default = ClientConfig.getLauncherShowName$default(ClientConfig.INSTANCE, null, 1, null);
            final String packageName = BaseApplication.INSTANCE.getInstance().getPackageName();
            AppUpdateModel appUpdateModel = ModelFactory.getAppUpdateModel();
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            final AppUpdateTask appUpdateTask = appUpdateModel.getAppUpdateTask(packageName);
            if (appUpdateTask == null) {
                MyLog.i("[Lc]::App", launcherShowName$default + " 不需要更新(UpdateTask is null)");
                next.invoke();
                return;
            }
            if (appUpdateTask.isDeleteTask()) {
                MyLog.i("[Lc]::App", launcherShowName$default + " 忽略更新>>>删除任务(type == 1)！");
                next.invoke();
                return;
            }
            if (AppUpdateManager.INSTANCE.checkSelfOrLauncher(launcherShowName$default, packageName, appUpdateTask.getVersionCode())) {
                AppUpdateManager.INSTANCE.realDownloadApp(appUpdateTask, new DownloadCallback() {
                    @Override
                    public void onFailed(int id, int code, String s, String savePath) {
                        Intrinsics.checkNotNullParameter(savePath, "savePath");
                        MyLog.w("[Lc]::App", launcherShowName$default + "下载失败...!!");
                        Function3<AppUpdateTask, String, String, Unit> function3 = error;
                        AppUpdateTask appUpdateTask2 = appUpdateTask;
                        String str = launcherShowName$default + " 下载失败...";
                        String str2 = packageName;
                        Intrinsics.checkNotNullExpressionValue(str2, "packageName");
                        function3.invoke(appUpdateTask2, str, str2);
                    }

                    @Override
                    public void onProgress(int id, double fileTotalSize, double fileDownSize, String s) {
                        float f = (float) ((fileDownSize * 100) / fileTotalSize);
                        progress.invoke(Float.valueOf(f), ZStringUtil.format(launcherShowName$default + "正在下载: %1.1f%s", Float.valueOf(f), "%"));
                    }

                    @Override
                    public void onStart(int id) {
                    }

                    @Override
                    public void onSuccess(int id, String s, String savePath) {
                        Intrinsics.checkNotNullParameter(savePath, "savePath");
                        ModelFactory.getMessageModel().backupLocalMessageReadStatus();
                        function2.invoke(Float.valueOf(100.0f), "正在努力安装" + launcherShowName$default + ", 可能耗时较长, 请耐心等待...");
                        StringBuilder sb = new StringBuilder();
                        sb.append(launcherShowName$default);
                        sb.append("开始安装");
                        MyLog.i("[Lc]::App", sb.toString());
                        CrashLevelManager.INSTANCE.markStartupNormally();
                        AppInstallManager.INSTANCE.addRetryTask(appUpdateTask);
                        if (PolicyManager.getApplicationPolicyProxy().installApplication(savePath)) {
                            MyLog.i("[Lc]::App", launcherShowName$default + "安装成功");
                            return;
                        }
                        MyLog.e("[Lc]::App", launcherShowName$default + "安装失败!");
                        Function3<AppUpdateTask, String, String, Unit> function3 = error;
                        AppUpdateTask appUpdateTask2 = appUpdateTask;
                        String str = launcherShowName$default + "安装失败, 请尝试重新安装!!";
                        String str2 = packageName;
                        Intrinsics.checkNotNullExpressionValue(str2, "packageName");
                        function3.invoke(appUpdateTask2, str, str2);
                        AppInstallManager appInstallManager = AppInstallManager.INSTANCE;
                        String packageName2 = appUpdateTask.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName2, "launcherUpdateTask.packageName");
                        appInstallManager.removeRetryTask(packageName2);
                    }
                });
                return;
            }
            MyLog.i("[Lc]::App", launcherShowName$default + " 不需要更新");
            next.invoke();
        } catch (Throwable th) {
            MyLog.w("[Lc]::App", "下载失败...", th);
            next.invoke();
        }
    }

    @Override
    public void updateSomeApps(final Function0<? extends List<? extends AppInfo>> getApps, final Function2<? super Float, ? super String, Unit> progress, final Function0<Unit> next, final Function3<? super AppUpdateTask, ? super String, ? super String, Unit> error) {
        Intrinsics.checkNotNullParameter(getApps, "getApps");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(error, "error");
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                AppUpdateModelImpl.m391updateSomeApps$lambda9(this.f$0, getApps, progress, next, error);
            }
        });
    }

    @Override
    public void updateUnFinishAppsWithoutSelf(List<? extends AppUpdateTask> taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        MyLog.d("[Lc]::App", "更新平台完成之后的操作");
        ArrayList arrayList = new ArrayList();
        for (Object obj : taskList) {
            if (!ClientConfig.INSTANCE.getPlatformLevelApps().contains(((AppUpdateTask) obj).getPackageName())) {
                arrayList.add(obj);
            }
        }
        AppUpdateManager.executeAppUpdateTask(arrayList);
        CheckDataUtil.checkSettingStatus();
        CheckDataUtil.checkAppStatus();
        AppTaskPlugins.notifyUploadAppInstallResult();
        AppTaskPlugins.notifyUploadAppUpdateResult();
        if (!ClientConfig.INSTANCE.isStudentClient() || DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            return;
        }
        PolicyManager.getApplicationPolicyProxy().setDisableApplication("com.samsung.android.MtpApplication");
    }
}
