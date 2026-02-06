package com.xuehai.launcher.application.util;

import android.text.TextUtils;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.application.data.AppRepository;
import com.xuehai.launcher.application.util.interceptor.DownloadAppInterceptor;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.constants.anno.UpdateLevel;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppInstalledStatus;
import com.xuehai.launcher.common.data.entity.AppUpdateStatus;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.download.DownloadCallback;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.download.DownloadExtKt;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.util.CameraUtils;
import com.xuehai.launcher.common.util.DeviceModelUtil;
import com.xuehai.launcher.common.util.GalleryUtils;
import com.xuehai.launcher.common.util.StartSpecialPackageNameUtils;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.box.BoxManager;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.AppUtil;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.task.TaskEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bJ\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u001a\u0010!\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u0016\u0010\"\u001a\u00020\u001d2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0007J\u0012\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u0005H\u0007J\b\u0010%\u001a\u00020\u001dH\u0007J \u0010&\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0007J \u0010(\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u001bH\u0002J\u001e\u0010+\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020,J(\u0010+\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020,H\u0007J\u000e\u0010-\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0006J\u0012\u0010.\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J\u0010\u0010/\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J\u0010\u00100\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J\u001a\u00101\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u00102\u001a\u00020\u0012H\u0007J\u0018\u00103\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u00104\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0005H\u0003J\u0006\u00105\u001a\u00020\u001dJ\u000e\u00106\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0006J\u001c\u00107\u001a\u00020\u001d2\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020:\u0018\u000109R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006;"}, d2 = {"Lcom/xuehai/launcher/application/util/AppUpdateManager;", "", "()V", "appDownloadTasks", "Ljava/util/LinkedHashMap;", "", "Lcom/xuehai/launcher/common/data/entity/AppUpdateTask;", "Lkotlin/collections/LinkedHashMap;", "appProgressHandler", "Lcom/xuehai/launcher/application/util/AppProgressHandler;", "noNeedUpdateList", "", "getNoNeedUpdateList", "()Ljava/util/List;", "noNeedUpdateList$delegate", "Lkotlin/Lazy;", "updateAppFilter", "Lkotlin/Function1;", "", "getUpdateAppFilter", "()Lkotlin/jvm/functions/Function1;", "setUpdateAppFilter", "(Lkotlin/jvm/functions/Function1;)V", "checkSelfOrLauncher", "appName", "packageName", "versionCode", "", "downloadAndInstall", "", "appUpdateTask", "callback", "Lcom/xuehai/launcher/common/download/DownloadCallback;", "downloadApp", "executeAppUpdateTask", "taskList", "getUpdateTask", "notifyDAI", "postInstallStatus", "updateType", "postToUI", "updateStatus", "progress", "postUpdateStatus", "", "preDownloadApp", "processAppUpdateTask", "pushAppDeleteTask", "pushAppUpdateTask", "pushDownloadTask", "addFirst", "realDownloadApp", "setEnableResponseApp", "stopAllDownloadTasks", "stopDownloadApp", "stopDownloadTasks", "stopMap", "", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppUpdateManager {
    public static final AppUpdateManager INSTANCE = new AppUpdateManager();
    private static final AppProgressHandler appProgressHandler = AppProgressHandler.INSTANCE.getInstance();
    private static final LinkedHashMap<String, AppUpdateTask> appDownloadTasks = new LinkedHashMap<>();
    private static Function1<? super AppUpdateTask, Boolean> updateAppFilter = new Function1<AppUpdateTask, Boolean>() {
        @Override
        public final Boolean invoke(AppUpdateTask appUpdateTask) {
            Intrinsics.checkNotNullParameter(appUpdateTask, "it");
            return true;
        }
    };

    private static final Lazy noNeedUpdateList = LazyKt.lazy(new Function0<List<? extends String>>() {
        @Override
        public final List<? extends String> invoke() {
            Set setMutableSetOf = SetsKt.mutableSetOf("com.google.android.webview", CameraUtils.INSTANCE.getXhCamera(), GalleryUtils.INSTANCE.getXhGallery());
            setMutableSetOf.addAll(StartSpecialPackageNameUtils.INSTANCE.getSpecialPackages());
            return CollectionsKt.toList(setMutableSetOf);
        }
    });

    private AppUpdateManager() {
    }

    private final void downloadApp(AppUpdateTask appUpdateTask, DownloadCallback callback) {
        AppUpdateTask appUpdateTaskProcessAppUpdateTask = processAppUpdateTask(appUpdateTask);
        if (appUpdateTaskProcessAppUpdateTask != null) {
            INSTANCE.realDownloadApp(appUpdateTaskProcessAppUpdateTask, callback);
            return;
        }
        MyLog.i("[Lc]::Download", "当前已是最新版本");
        if (callback != null) {
            callback.onSuccess(1, "当前已是最新版本", "当前已是最新版本");
        }
    }

    @JvmStatic
    public static final void executeAppUpdateTask(List<? extends AppUpdateTask> taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        if (Permission.checkPermission(32L)) {
            boolean autoUninstallApp = ModelFactory.getSystemModel().getSysAuthority().getAutoUninstallApp();
            ArrayList<AppUpdateTask> arrayList = new ArrayList();
            for (Object obj : taskList) {
                if (true ^ INSTANCE.getNoNeedUpdateList().contains(((AppUpdateTask) obj).getPackageName())) {
                    arrayList.add(obj);
                }
            }
            for (AppUpdateTask appUpdateTask : arrayList) {
                int type = appUpdateTask.getType();
                if (type != 0) {
                    if (type == 1 && autoUninstallApp) {
                        INSTANCE.pushAppDeleteTask(appUpdateTask);
                    }
                } else if (updateAppFilter.invoke(appUpdateTask).booleanValue()) {
                    INSTANCE.pushAppUpdateTask(appUpdateTask);
                }
            }
        } else {
            MyLog.w("[Lc]::App", "没有执行更新应用操作权限! ");
        }
        if (DownloadAppInterceptor.INSTANCE.isIdle()) {
            AppTaskPlugins.downloadApp().execute();
        }
    }

    private final List<String> getNoNeedUpdateList() {
        return (List) noNeedUpdateList.getValue();
    }

    @JvmStatic
    public static final AppUpdateTask getUpdateTask(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return ModelFactory.getAppUpdateModel().getAppUpdateTask(packageName);
    }

    @JvmStatic
    public static final void notifyDAI() {
        if (DownloadAppInterceptor.INSTANCE.isIdle()) {
            AppTaskPlugins.downloadApp().notifyExecute();
        }
    }

    @JvmStatic
    public static final void postInstallStatus(final String packageName, final int versionCode, final int updateType) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                AppUpdateManager.m489postInstallStatus$lambda15(packageName, updateType, versionCode);
            }
        });
    }

    private static final void m489postInstallStatus$lambda15(String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "$packageName");
        AppShortcut appShortcut = ApplicationManager.getAppShortcut(str);
        Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(packageName)");
        AppRepository appRepository = new AppRepository();
        AppInstalledStatus appInstalledStatus = appRepository.getAppInstalledStatus(str);
        if (appInstalledStatus.getType() != i || appInstalledStatus.getUploadStatus() != 3 || appInstalledStatus.getVersionCode() != i2) {
            appInstalledStatus.setOldVersionCode(appInstalledStatus.getVersionCode());
            appInstalledStatus.setVersionCode(i2);
            appInstalledStatus.setType(i);
            appInstalledStatus.setInstallTime(appShortcut.getFirstInstallTime());
            if (i == 3) {
                appInstalledStatus.setChangeAt(System.currentTimeMillis());
            } else {
                appInstalledStatus.setChangeAt(appShortcut.getLastUpdateTime());
            }
            appInstalledStatus.setUploadStatus(1);
            appRepository.saveAppInstalledStatus(appInstalledStatus);
        }
        AppTaskPlugins.notifyUploadAppInstallResult();
    }

    private final void postToUI(String packageName, int updateStatus, int progress) {
        appProgressHandler.post(packageName, updateStatus, progress);
    }

    @JvmStatic
    public static final void postUpdateStatus(String packageName, int versionCode, int updateStatus, double progress) {
        Unit unit;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        AppUpdateTask appUpdateTask = ModelFactory.getAppUpdateModel().getAppUpdateTask(packageName);
        if (appUpdateTask != null) {
            appUpdateTask.setOldVersionCode(appUpdateTask.getVersionCode());
            appUpdateTask.setVersionCode(versionCode);
            INSTANCE.postUpdateStatus(appUpdateTask, updateStatus, progress);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            INSTANCE.postToUI(packageName, updateStatus, (int) progress);
        }
    }

    private static final void m490postUpdateStatus$lambda12(AppUpdateTask appUpdateTask, int i, String str, int i2) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "$appUpdateTask");
        AppRepository appRepository = new AppRepository();
        appUpdateTask.setStatus(i);
        ModelFactory.getAppUpdateModel().saveAppUpdateTask(appUpdateTask);
        if (appUpdateTask.isRemoteTask()) {
            Intrinsics.checkNotNullExpressionValue(str, "packageName");
            AppUpdateStatus appUpdateStatus = appRepository.getAppUpdateStatus(str, i2);
            if (appUpdateStatus == null) {
                appUpdateStatus = new AppUpdateStatus();
            }
            appUpdateStatus.fromTask(appUpdateTask);
            appRepository.saveAppUpdateStatus(appUpdateStatus);
            AppTaskPlugins.notifyUploadAppUpdateResult();
        }
        if (appUpdateTask.getProgramType() == 2 && appUpdateTask.isUpdateTask() && appUpdateTask.isFinish()) {
            String savePath = appUpdateTask.getSavePath();
            try {
                Intrinsics.checkNotNullExpressionValue(savePath, "apkFilePath");
                FileUtil.deleteFile(savePath);
                MyLog.i("[Lc]::App", "删除三方应用的安装包 " + appUpdateTask.getAppName() + '(' + str + "): " + savePath);
            } catch (Exception e) {
                MyLog.e("[Lc]::App", "删除三方应用的安装包 " + appUpdateTask.getAppName() + '(' + str + "): " + savePath + " 错误:", e);
            }
        }
    }

    private final AppUpdateTask processAppUpdateTask(AppUpdateTask appUpdateTask) {
        String packageName = appUpdateTask.getPackageName();
        int versionCode = appUpdateTask.getVersionCode();
        MyLog.i("[Lc]::App", "检查应用 " + appUpdateTask.getAppName() + '(' + packageName + '|' + versionCode + ") 是否需要更新");
        if (appUpdateTask.checkNeedUpdate()) {
            postUpdateStatus(appUpdateTask, 1, 0.0d);
            return appUpdateTask;
        }
        postUpdateStatus(appUpdateTask, 101, 100.0d);
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        postInstallStatus(packageName, versionCode, 1);
        return (AppUpdateTask) null;
    }

    private final void pushAppDeleteTask(AppUpdateTask appUpdateTask) {
        String packageName = appUpdateTask.getPackageName();
        int versionCode = appUpdateTask.getVersionCode();
        String str = packageName;
        if (XHStringUtil.equals(str, XhApplication.getInstance().getPackageName()) || XHStringUtil.equals(str, "com.zhitongyun.wifimanager") || XHStringUtil.equals(str, "com.xuehai.settings") || XHStringUtil.isEmpty(str) || versionCode <= 0) {
            return;
        }
        String str2 = ZStringUtil.format("添加应用删除任务（%s : %s）", packageName, Integer.valueOf(versionCode));
        Intrinsics.checkNotNullExpressionValue(str2, "format(\"添加应用删除任务（%s : %s…packageName, versionCode)");
        MyLog.i("[Lc]::App", str2);
        AppShortcut appShortcut = ApplicationManager.getAppShortcut(packageName);
        Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(packageName)");
        MyLog.i("[Lc]::App", "localVersion=" + ((int) appShortcut.getVersionCode()) + ",versionCode=" + versionCode);
        AppInstallManager appInstallManager = AppInstallManager.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        appInstallManager.unInstallApp(packageName);
        appUpdateTask.setUpdateType(3);
        appUpdateTask.setStatus(101);
        postUpdateStatus(appUpdateTask, 101, 100.0d);
        postInstallStatus(packageName, versionCode, 3);
    }

    private final void pushAppUpdateTask(AppUpdateTask appUpdateTask) {
        AppUpdateTask appUpdateTaskProcessAppUpdateTask;
        if (appUpdateTask.getPackageName() == null || (appUpdateTaskProcessAppUpdateTask = INSTANCE.processAppUpdateTask(appUpdateTask)) == null) {
            return;
        }
        pushDownloadTask(appUpdateTaskProcessAppUpdateTask, appUpdateTask.getUpdateLevel() == UpdateLevel.FORCE.ordinal());
    }

    @JvmStatic
    public static final void pushDownloadTask(final AppUpdateTask appUpdateTask, boolean addFirst) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "appUpdateTask");
        final String packageName = appUpdateTask.getPackageName();
        int versionCode = appUpdateTask.getVersionCode();
        if (XHStringUtil.isEmpty(packageName) || versionCode <= 0) {
            return;
        }
        if (appDownloadTasks.get(packageName) != null) {
            MyLog.i("[Lc]::App", appUpdateTask.getAppName() + '[' + appUpdateTask.getPackageName() + "] 下载任务已经存在，不重复添加！");
            return;
        }
        synchronized (appDownloadTasks) {
            LinkedHashMap<String, AppUpdateTask> linkedHashMap = appDownloadTasks;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            linkedHashMap.put(packageName, appUpdateTask);
            Unit unit = Unit.INSTANCE;
        }
        MyLog.i("[Lc]::App", "添加应用下载任务（" + packageName + " : " + versionCode + (char) 65289);
        INSTANCE.postUpdateStatus(appUpdateTask, 1, 0.0d);
        final String str = "download_" + packageName + '_' + versionCode;
        TaskEntity taskEntity = new TaskEntity(str) {
            @Override
            public void onExecute(TaskEntity taskEntity2) {
                Intrinsics.checkNotNullParameter(taskEntity2, "taskEntity");
                AppUpdateManager appUpdateManager = AppUpdateManager.INSTANCE;
                final AppUpdateTask appUpdateTask2 = appUpdateTask;
                final String str2 = packageName;
                appUpdateManager.downloadAndInstall(appUpdateTask2, new DownloadCallback() {
                    @Override
                    public void onFailed(int id, int code, String s, String savePath) {
                        Intrinsics.checkNotNullParameter(savePath, "savePath");
                        AppUpdateManager.notifyDAI();
                        LinkedHashMap linkedHashMap2 = AppUpdateManager.appDownloadTasks;
                        String str3 = str2;
                        synchronized (linkedHashMap2) {
                        }
                    }

                    @Override
                    public void onProgress(int id, double fileTotalSize, double fileDownSize, String s) {
                    }

                    @Override
                    public void onStart(int id) {
                    }

                    @Override
                    public void onSuccess(int id, String s, String savePath) {
                        Intrinsics.checkNotNullParameter(savePath, "savePath");
                        AppUpdateManager.notifyDAI();
                        MyLog.i("[Lc]::Download", "下载完成 >>> " + appUpdateTask2.getAppName());
                        LinkedHashMap linkedHashMap2 = AppUpdateManager.appDownloadTasks;
                        String str3 = str2;
                        synchronized (linkedHashMap2) {
                        }
                    }
                });
            }
        };
        if (!appUpdateTask.isMarkFirstDownLoad() && !addFirst) {
            AppTaskPlugins.downloadApp().push(taskEntity);
            return;
        }
        MyLog.i("[Lc]::Download", "首先下载 >>> " + appUpdateTask.getAppName());
        AppTaskPlugins.downloadApp().pushToHead(taskEntity);
    }

    public static void pushDownloadTask$default(AppUpdateTask appUpdateTask, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        pushDownloadTask(appUpdateTask, z);
    }

    @JvmStatic
    private static final void setEnableResponseApp(String packageName) {
        if (DeviceSupportCompat.INSTANCE.isDeviceSupport() && DeviceModelUtil.isSMP620() && TextUtils.equals(packageName, "com.xh.arespunc")) {
            PolicyManager.getApplicationPolicyProxy().setEnableApplication("com.xh.arespunc");
        }
    }

    public final boolean checkSelfOrLauncher(String appName, String packageName, int versionCode) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (!Permission.checkPermission(64L)) {
            MyLog.i("[Lc]::App", "跳过更新,客户端没有更新" + appName + '(' + packageName + ")权限");
            return false;
        }
        if (!LauncherUtil.isUserTypeMatched()) {
            return false;
        }
        AppRepository appRepository = new AppRepository();
        XhApplication xhApplication = XhApplication.getInstance();
        Intrinsics.checkNotNullExpressionValue(xhApplication, "getInstance()");
        int appVersionCode = AppUtil.getAppVersionCode(xhApplication, packageName);
        String str = appName + packageName + '(' + appVersionCode + " >> " + versionCode + ')';
        if (appVersionCode < versionCode) {
            MyLog.i("[Lc]::App", str + " 需要更新!");
            AppInstalledStatus appInstalledStatus = appRepository.getAppInstalledStatus(packageName);
            appInstalledStatus.setUploadStatus(0);
            long j = (long) versionCode;
            appInstalledStatus.setOldVersionCode(j);
            appInstalledStatus.setVersionCode(j);
            appRepository.saveAppInstalledStatus(appInstalledStatus);
            return true;
        }
        if (appVersionCode != versionCode) {
            MyLog.w("[Lc]::App", str + " 发生版本回退, 不处理！");
            return false;
        }
        MyLog.i("[Lc]::App", str + " 版本相同不必更新！");
        AppInstalledStatus appInstalledStatus2 = appRepository.getAppInstalledStatus(packageName);
        if (appInstalledStatus2.getUploadStatus() != 3) {
            appInstalledStatus2.setVersionCode(versionCode);
            appInstalledStatus2.setType(2);
            appInstalledStatus2.setUploadStatus(1);
            appRepository.saveAppInstalledStatus(appInstalledStatus2);
            AppTaskPlugins.notifyUploadAppInstallResult();
        }
        return false;
    }

    public final void downloadAndInstall(final AppUpdateTask appUpdateTask, final DownloadCallback callback) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "appUpdateTask");
        downloadApp(appUpdateTask, new DownloadCallback() {
            @Override
            public void onFailed(int id, int code, String s, String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                if (code == 107001301) {
                    AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 16, 0.0d);
                } else {
                    AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 15, 0.0d);
                }
                DownloadCallback downloadCallback = callback;
                if (downloadCallback != null) {
                    downloadCallback.onFailed(id, code, s, savePath);
                }
            }

            @Override
            public void onProgress(int id, double fileTotalSize, double fileDownSize, String s) {
                AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 13, (fileDownSize / fileTotalSize) * 99.0f);
                DownloadCallback downloadCallback = callback;
                if (downloadCallback != null) {
                    downloadCallback.onProgress(id, fileTotalSize, fileDownSize, s);
                }
            }

            @Override
            public void onStart(int id) {
                AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 12, 0.0d);
                DownloadCallback downloadCallback = callback;
                if (downloadCallback != null) {
                    downloadCallback.onStart(id);
                }
            }

            @Override
            public void onSuccess(int id, String s, String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 14, 100.0d);
                DownloadCallback downloadCallback = callback;
                if (downloadCallback != null) {
                    downloadCallback.onSuccess(id, s, savePath);
                }
                AppInstallManager.INSTANCE.addToInstallPool(appUpdateTask);
            }
        });
    }

    public final Function1<AppUpdateTask, Boolean> getUpdateAppFilter() {
        return updateAppFilter;
    }

    public final void postUpdateStatus(final AppUpdateTask appUpdateTask, final int updateStatus, double progress) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "appUpdateTask");
        final String packageName = appUpdateTask.getPackageName();
        final int versionCode = appUpdateTask.getVersionCode();
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        postToUI(packageName, updateStatus, (int) progress);
        if (updateStatus != 13) {
            ThreadPlugins.runInIoThread(new Runnable() {
                @Override
                public final void run() {
                    AppUpdateManager.m490postUpdateStatus$lambda12(appUpdateTask, updateStatus, packageName, versionCode);
                }
            });
        }
    }

    public final void preDownloadApp(final AppUpdateTask appUpdateTask) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "appUpdateTask");
        if (!BoxManager.INSTANCE.isBoxEnable()) {
            MyLog.i("[Lc]::Download", "当前盒子不可用，取消预下载!!");
            return;
        }
        if (!ModelFactory.getSystemModel().getSysAuthority().getPreDownloadApp()) {
            MyLog.i("[Lc]::Download", "当前版本不支持预下载!!");
            return;
        }
        MyLog.i("[Lc]::Download", "开始应用预下载(" + appUpdateTask.getPackageName() + " : " + appUpdateTask.getVersionCode() + ')');
        downloadApp(appUpdateTask, new DownloadCallback() {
            @Override
            public void onFailed(int id, int code, String s, String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 15, -1.0d);
            }

            @Override
            public void onProgress(int id, double fileTotalSize, double fileDownSize, String s) {
            }

            @Override
            public void onStart(int id) {
            }

            @Override
            public void onSuccess(int id, String s, String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                AppUpdateManager.INSTANCE.postUpdateStatus(appUpdateTask, 201, -1.0d);
            }
        });
    }

    public final void realDownloadApp(AppUpdateTask appUpdateTask, DownloadCallback callback) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "appUpdateTask");
        LRequest.Builder builder = new LRequest.Builder();
        String downloadUrl = appUpdateTask.getDownloadUrl();
        Intrinsics.checkNotNullExpressionValue(downloadUrl, "appUpdateTask.downloadUrl");
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(builder, downloadUrl, null, 2, null);
        DownloadExtKt.setMd5(builderUrl$default, appUpdateTask.getMd5());
        DownloadExtKt.setSavePath(builderUrl$default, appUpdateTask.getSavePath());
        DownloadExtKt.setDownloadCallback(builderUrl$default, callback);
        DownloadManager.INSTANCE.downloadFromBox(builderUrl$default.build(), CollectionsKt.arrayListOf(new DownloadAppInterceptor(appUpdateTask)));
    }

    public final void setUpdateAppFilter(Function1<? super AppUpdateTask, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        updateAppFilter = function1;
    }

    public final void stopAllDownloadTasks() {
        synchronized (appDownloadTasks) {
            Iterator<Map.Entry<String, AppUpdateTask>> it = appDownloadTasks.entrySet().iterator();
            while (it.hasNext()) {
                INSTANCE.stopDownloadApp(it.next().getValue());
            }
            appDownloadTasks.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void stopDownloadApp(AppUpdateTask appUpdateTask) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "appUpdateTask");
        MyLog.d("[Lc]::Download", "停止应用下载: " + appUpdateTask.getAppName() + '[' + appUpdateTask.getPackageName() + ']');
        AppTaskPlugins.downloadApp().removeTask("download_" + appUpdateTask.getPackageName() + '_' + appUpdateTask.getVersionCode());
        DownloadManager downloadManager = DownloadManager.INSTANCE;
        String downloadUrl = appUpdateTask.getDownloadUrl();
        if (downloadUrl == null) {
            downloadUrl = "";
        }
        downloadManager.stopDownload(downloadUrl);
        postUpdateStatus(appUpdateTask, 16, 0.0d);
    }

    public final void stopDownloadTasks(Map<String, ? extends AppInfo> stopMap) {
        AppUpdateTask appUpdateTaskRemove;
        if (stopMap == null || stopMap.isEmpty()) {
            return;
        }
        for (Map.Entry<String, ? extends AppInfo> entry : stopMap.entrySet()) {
            synchronized (appDownloadTasks) {
                appUpdateTaskRemove = appDownloadTasks.remove(entry.getKey());
            }
            if (appUpdateTaskRemove != null) {
                INSTANCE.stopDownloadApp(appUpdateTaskRemove);
            }
        }
    }
}
