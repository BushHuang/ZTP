package com.xuehai.launcher.log;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.SystemClock;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.util.FileCheckUtil;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.CacheManager;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.log.LogDirListener;
import com.xuehai.launcher.router.thread.DefaultFactory;
import com.zaze.utils.FileUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0002J\b\u0010\u0018\u001a\u00020\u000eH\u0002J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/log/LogService;", "Landroid/app/Service;", "Lcom/xuehai/launcher/log/LogDirListener$UploadFace;", "()V", "config", "Lcom/xuehai/launcher/log/LogServiceConfig;", "isRunning", "", "listenerList", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/log/LogDirListener;", "looperExecutor", "Ljava/util/concurrent/ExecutorService;", "dealRealTimeLog", "", "dealTimingLog", "loopRun", "onBind", "Landroid/os/IBinder;", "arg0", "Landroid/content/Intent;", "onUnbind", "intent", "startWatching", "stopWatching", "uploadToKibana", "file", "Ljava/io/File;", "module-log_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LogService extends Service implements LogDirListener.UploadFace {
    private boolean isRunning;
    private final ArrayList<LogDirListener> listenerList;
    private final LogServiceConfig config = new LogServiceConfig();
    private final ExecutorService looperExecutor = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MINUTES, new LinkedBlockingQueue(), new DefaultFactory("log"));

    public LogService() {
        ArrayList<LogDirListener> arrayList = new ArrayList<>();
        LogService logService = this;
        arrayList.add(new LogDirListener(LogFile.LOG_DIR_CRASH_AND_UPLOAD, logService));
        arrayList.add(new LogDirListener(LogFile.CRASH_LOG_PATH, logService));
        this.listenerList = arrayList;
    }

    private final void dealRealTimeLog() throws JSONException {
        Iterator<T> it = this.config.getRealTimeFiles().iterator();
        while (it.hasNext()) {
            ClientLogManager.checkAndUploadKibanaLog((String) it.next());
        }
    }

    private final void dealTimingLog() throws Throwable {
        if (Math.abs(System.currentTimeMillis() - LauncherSPUtil.getStatisticsLogUploadTime()) > this.config.getTimingLogCheckInterval()) {
            ClientLogManager.dumpAllTimingLog();
            LauncherSPUtil.setStatisticsLogUploadTime(System.currentTimeMillis());
        }
        ClientLogManager.checkAndUploadFileLogDir(LogFile.INSTANCE.getLOG_DIR_UPLOAD_BY_FILE());
        ClientLogManager.checkAndUploadKibanaLog(LogFile.INSTANCE.getLOG_DIR_UPLOAD_BY_IO());
    }

    private final void loopRun() throws Throwable {
        FileCheckUtil.autoCheckXhDir(Long.valueOf(SessionData.getSchoolId()));
        if (Permission.checkPermission(512L)) {
            FileUtil.deleteFile(LogFile.LOG_DIR_NET_CHECK);
            if (SessionData.getUserId() < 0) {
                MyLog.w("[Lc]::Log", "跳过自动上传日志文件, 没有获取到用户信息！");
            } else {
                dealRealTimeLog();
                dealTimingLog();
            }
        }
    }

    private static final void m1039onBind$lambda1(LogService logService) {
        Intrinsics.checkNotNullParameter(logService, "this$0");
        MyLog.i("[Lc]::Log", "LogService start : " + Thread.currentThread().getId());
        while (logService.isRunning) {
            try {
                SystemClock.sleep(logService.config.getLooperCheckInterval());
                logService.loopRun();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        MyLog.e("[Lc]::Log", "LogService stop : " + Thread.currentThread().getId());
    }

    private final void startWatching() {
        Iterator<T> it = this.listenerList.iterator();
        while (it.hasNext()) {
            ((LogDirListener) it.next()).startWatching();
        }
    }

    private final void stopWatching() {
        Iterator<T> it = this.listenerList.iterator();
        while (it.hasNext()) {
            ((LogDirListener) it.next()).stopWatching();
        }
    }

    @Override
    public IBinder onBind(Intent arg0) {
        Configuration.loadEnvironment();
        CacheManager.clearCache();
        this.isRunning = true;
        this.looperExecutor.execute(new Runnable() {
            @Override
            public final void run() {
                LogService.m1039onBind$lambda1(this.f$0);
            }
        });
        startWatching();
        return null;
    }

    @Override
    public boolean onUnbind(Intent intent) {
        this.isRunning = false;
        this.looperExecutor.shutdown();
        stopWatching();
        return super.onUnbind(intent);
    }

    @Override
    public void uploadToKibana(File file) throws JSONException {
        Intrinsics.checkNotNullParameter(file, "file");
        MyLog.d("[Lc]::Log", "uploadByIo : " + file.getAbsolutePath());
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
        String packageName = BaseApplication.INSTANCE.getInstance().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "BaseApplication.getInstance().packageName");
        if (StringsKt.contains$default((CharSequence) absolutePath, (CharSequence) packageName, false, 2, (Object) null)) {
            return;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "file.name");
        String typeName = ClientLogType.CRASH.getTypeName();
        Intrinsics.checkNotNullExpressionValue(typeName, "CRASH.typeName");
        if (StringsKt.startsWith$default(name, typeName, false, 2, (Object) null)) {
            ClientLogManager.uploadClientLogToKibana(file);
        }
    }
}
