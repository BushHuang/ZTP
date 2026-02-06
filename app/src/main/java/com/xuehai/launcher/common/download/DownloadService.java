package com.xuehai.launcher.common.download;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.download.DownloadCheckInterceptor;
import com.xuehai.launcher.common.http.download.DownloadExtKt;
import com.xuehai.launcher.common.http.download.OkHttpDownload;
import com.xuehai.launcher.common.interceptor.Interceptor;
import com.xuehai.launcher.common.interceptor.RealInterceptorChain;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0002$%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\fH\u0002J(\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\u00180\u0017J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\fH\u0016J\b\u0010\u001e\u001a\u00020\fH\u0016J\b\u0010\u001f\u001a\u00020\fH\u0002J\b\u0010 \u001a\u00020\fH\u0002J\u0010\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020#H\u0002R\u0012\u0010\u0003\u001a\u00060\u0004R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006&"}, d2 = {"Lcom/xuehai/launcher/common/download/DownloadService;", "Landroid/app/Service;", "()V", "binder", "Lcom/xuehai/launcher/common/download/DownloadService$LocalBinder;", "notificationManager", "Landroid/app/NotificationManager;", "getNotificationManager", "()Landroid/app/NotificationManager;", "notificationManager$delegate", "Lkotlin/Lazy;", "clearAllNotification", "", "clearNotification", "createNotification", "Landroid/app/Notification;", "contentText", "", "createNotificationChannel", "downloadFile", "request", "Lcom/xuehai/launcher/common/http/LRequest;", "interceptors", "", "Lcom/xuehai/launcher/common/interceptor/Interceptor;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "startForegroundService", "stopForegroundService", "updateNotification", "progress", "", "Companion", "LocalBinder", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DownloadService extends Service {
    private static final String CHANNEL_ID = "ZtyDownloadServiceChannel";
    public static final int DOWNLOAD_SERVICE_NOTIFY_ID = 99999;
    private final LocalBinder binder = new LocalBinder();

    private final Lazy notificationManager = LazyKt.lazy(new Function0<NotificationManager>() {
        {
            super(0);
        }

        @Override
        public final NotificationManager invoke() {
            Object systemService = this.this$0.getSystemService("notification");
            if (systemService != null) {
                return (NotificationManager) systemService;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
        }
    });

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/xuehai/launcher/common/download/DownloadService$LocalBinder;", "Landroid/os/Binder;", "(Lcom/xuehai/launcher/common/download/DownloadService;)V", "getService", "Lcom/xuehai/launcher/common/download/DownloadService;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class LocalBinder extends Binder {
        public LocalBinder() {
        }

        public final DownloadService getThis$0() {
            return DownloadService.this;
        }
    }

    private final void clearAllNotification() {
        clearNotification();
        getNotificationManager().cancelAll();
    }

    private final void clearNotification() {
        getNotificationManager().cancel(99999);
    }

    private final Notification createNotification(String contentText) {
        Notification notificationBuild = new NotificationCompat.Builder(this, "ZtyDownloadServiceChannel").setContentText(contentText).setSmallIcon(17301633).setDefaults(-1).setPriority(0).setSound(null).setVibrate(null).setLights(0, 0, 0).setAutoCancel(true).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "Builder(this, CHANNEL_ID…rue)\n            .build()");
        return notificationBuild;
    }

    private final void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            getNotificationManager().createNotificationChannel(new NotificationChannel("ZtyDownloadServiceChannel", "Zty_Download_Service_Channel", 4));
        }
    }

    private final NotificationManager getNotificationManager() {
        return (NotificationManager) this.notificationManager.getValue();
    }

    private final void startForegroundService() {
        startForeground(99999, createNotification("正在下载文件中..."));
    }

    private final void stopForegroundService() {
        stopForeground(true);
        getNotificationManager().cancel(99999);
    }

    private final void updateNotification(float progress) {
        getNotificationManager().notify(99999, createNotification("下载进度: " + ((int) (progress * 100)) + '%'));
    }

    public final void downloadFile(LRequest request, List<? extends Interceptor<LRequest, Unit>> interceptors) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        startForegroundService();
        final DownloadCallback downloadCallback = DownloadExtKt.getDownloadCallback(request);
        LRequest.Builder builder = new LRequest.Builder(request);
        DownloadExtKt.setDownloadCallback(builder, new DownloadCallback() {
            @Override
            public void onFailed(int id, int code, String s, String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                this.stopForegroundService();
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.onFailed(id, code, s, savePath);
                }
            }

            @Override
            public void onProgress(int id, double fileTotalSize, double fileDownSize, String s) {
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.onProgress(id, fileTotalSize, fileDownSize, s);
                }
            }

            @Override
            public void onStart(int id) {
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.onStart(id);
                }
            }

            @Override
            public void onSuccess(int id, String s, String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                this.stopForegroundService();
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.onSuccess(id, s, savePath);
                }
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DownloadCheckInterceptor());
        arrayList.addAll(interceptors);
        arrayList.add(new OkHttpDownload());
        LRequest lRequestBuild = builder.build();
        new RealInterceptorChain(arrayList, lRequestBuild, 0, 4, null).process(lRequestBuild);
    }

    @Override
    public IBinder onBind(Intent intent) {
        return this.binder;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopForegroundService();
        clearAllNotification();
    }
}
