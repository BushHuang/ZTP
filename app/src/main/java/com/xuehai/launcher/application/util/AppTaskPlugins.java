package com.xuehai.launcher.application.util;

import android.content.Intent;
import android.os.Build;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xuehai.launcher.application.data.AppRepository;
import com.xuehai.launcher.application.storage.AppStorageService;
import com.xuehai.launcher.application.storage.AutoLogReportManager;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.data.entity.SysAuthority;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.plugins.LooperTask;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.task.Task;
import com.zaze.utils.task.TaskAsyncMulti;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0003\u0004\u0007\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0007J\b\u0010\u001d\u001a\u00020\u001cH\u0007J\u0006\u0010\u001e\u001a\u00020\u001cR\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR.\u0010\f\u001a\"\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00010\u0001 \u000e*\u000b\u0012\u0002\b\u0003\u0018\u00010\r¨\u0006\u00010\r¨\u0006\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/application/util/AppTaskPlugins;", "", "()V", "AutoLogUploadTask", "com/xuehai/launcher/application/util/AppTaskPlugins$AutoLogUploadTask$1", "Lcom/xuehai/launcher/application/util/AppTaskPlugins$AutoLogUploadTask$1;", "appStorageTask", "com/xuehai/launcher/application/util/AppTaskPlugins$appStorageTask$1", "Lcom/xuehai/launcher/application/util/AppTaskPlugins$appStorageTask$1;", "appUploadTask", "com/xuehai/launcher/application/util/AppTaskPlugins$appUploadTask$1", "Lcom/xuehai/launcher/application/util/AppTaskPlugins$appUploadTask$1;", "downloadAppTask", "Lcom/zaze/utils/task/TaskAsyncMulti;", "kotlin.jvm.PlatformType", "sysAuthority", "Lcom/xuehai/launcher/common/data/entity/SysAuthority;", "getSysAuthority", "()Lcom/xuehai/launcher/common/data/entity/SysAuthority;", "sysAuthority$delegate", "Lkotlin/Lazy;", "uploadAppInstallResultTask", "Ljava/lang/Runnable;", "uploadAppUpdateResultTask", "downloadApp", "getDelayMillis", "", "notifyUploadAppInstallResult", "", "notifyUploadAppUpdateResult", "runLooperTask", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppTaskPlugins {
    public static final AppTaskPlugins INSTANCE = new AppTaskPlugins();
    private static final TaskAsyncMulti downloadAppTask = Task.create("launcher_download_apk").executeOnAsyncMulti();
    private static final Runnable uploadAppInstallResultTask = new Runnable() {
        @Override
        public final void run() {
            AppTaskPlugins.m485uploadAppInstallResultTask$lambda1();
        }
    };

    private static final Lazy sysAuthority = LazyKt.lazy(new Function0<SysAuthority>() {
        @Override
        public final SysAuthority invoke() {
            return ModelFactory.getSystemModel().getSysAuthority();
        }
    });
    private static final Runnable uploadAppUpdateResultTask = new Runnable() {
        @Override
        public final void run() {
            AppTaskPlugins.m487uploadAppUpdateResultTask$lambda3();
        }
    };
    private static final AppTaskPlugins$appStorageTask$1 appStorageTask = new LooperTask() {
        @Override
        public boolean filter() {
            return !AppStorageService.INSTANCE.isLoading().get();
        }

        @Override
        public void run() {
            Intent intent = new Intent(XhApplication.getInstance(), (Class<?>) AppStorageService.class);
            try {
                XhApplication.getInstance().startService(intent);
            } catch (Throwable th) {
                LogUtils.INSTANCE.e("[Lc]::Error", "启动AppStorageService服务失败 ", th);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m1512constructorimpl(Build.VERSION.SDK_INT >= 26 ? XhApplication.getInstance().startForegroundService(intent) : XhApplication.getInstance().startService(intent));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m1512constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
    };
    private static final AppTaskPlugins$appUploadTask$1 appUploadTask = new LooperTask() {
        @Override
        public boolean filter() {
            return SessionData.isLogin() && needCheck(LauncherSPUtil.getCheckUpdateTime());
        }

        public final boolean needCheck(long checkTime) {
            if (Permission.checkPermission(8192L)) {
                return true;
            }
            return checkTime > 0 && Math.abs(System.currentTimeMillis() - checkTime) > 28800000;
        }

        @Override
        public void run() {
            MyLog.i("[Lc]::Debug", "执行检查应用更新");
            AppTaskPlugins.notifyUploadAppInstallResult();
            AppTaskPlugins.notifyUploadAppUpdateResult();
        }
    };
    private static final AppTaskPlugins$AutoLogUploadTask$1 AutoLogUploadTask = new LooperTask() {
        @Override
        public boolean filter() {
            return needCheck(LauncherSPUtil.getCheckAutoLogUploadTime());
        }

        public final boolean needCheck(long checkTime) {
            if (checkTime > 0 && !Permission.checkPermission(8192L)) {
                return checkTime > 0 && Math.abs(System.currentTimeMillis() - checkTime) > 300000;
            }
            return true;
        }

        @Override
        public void run() {
            MyLog.i("[Lc]::Debug", "执行检查是否有需要自动上传的日志任务");
            AutoLogReportManager.INSTANCE.checkLocalTaskWithAutoLogReportAsync();
        }
    };

    private AppTaskPlugins() {
    }

    @JvmStatic
    public static final TaskAsyncMulti<Object> downloadApp() {
        downloadAppTask.setMax(2).setNotifyCount(1);
        TaskAsyncMulti<Object> taskAsyncMulti = downloadAppTask;
        Intrinsics.checkNotNullExpressionValue(taskAsyncMulti, "downloadAppTask");
        return taskAsyncMulti;
    }

    private final long getDelayMillis() {
        if (ClientConfig.is2C()) {
            return 2000L;
        }
        return Permission.checkPermission(8192L) ? 15000L : 300000L;
    }

    private final SysAuthority getSysAuthority() {
        return (SysAuthority) sysAuthority.getValue();
    }

    @JvmStatic
    public static final void notifyUploadAppInstallResult() {
        if (INSTANCE.getSysAuthority().getUploadAppStatus()) {
            MyLog.d("[Lc]::App", "延迟执行上传APP安装结果");
            TaskPlugins.postTask(uploadAppInstallResultTask, INSTANCE.getDelayMillis());
        }
    }

    @JvmStatic
    public static final void notifyUploadAppUpdateResult() {
        if (INSTANCE.getSysAuthority().getUploadAppStatus()) {
            MyLog.d("[Lc]::App", "延迟执行上传APP更新结果");
            TaskPlugins.postTask(uploadAppUpdateResultTask, INSTANCE.getDelayMillis());
        }
    }

    private static final void m485uploadAppInstallResultTask$lambda1() {
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                AppTaskPlugins.m486uploadAppInstallResultTask$lambda1$lambda0();
            }
        });
    }

    private static final void m486uploadAppInstallResultTask$lambda1$lambda0() {
        AppRepository appRepository = new AppRepository();
        appRepository.uploadAppInstallResult(appRepository.getNeedUploadInstalledStatus(), null);
    }

    private static final void m487uploadAppUpdateResultTask$lambda3() {
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                AppTaskPlugins.m488uploadAppUpdateResultTask$lambda3$lambda2();
            }
        });
    }

    private static final void m488uploadAppUpdateResultTask$lambda3$lambda2() {
        AppRepository appRepository = new AppRepository();
        appRepository.uploadAppUpdateResult(appRepository.getNeedUploadUpdateStatus(), null);
    }

    public final void runLooperTask() {
        TaskPlugins.addLooperTask(appStorageTask);
        TaskPlugins.addLooperTask(appUploadTask);
        TaskPlugins.addLooperTask(AutoLogUploadTask);
    }
}
