package com.xuehai.launcher.common.download;

import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.download.BoxDownload;
import com.xuehai.launcher.common.http.download.DownloadCall;
import com.xuehai.launcher.common.http.download.DownloadExtKt;
import com.xuehai.launcher.common.http.download.DownloadRetryInterceptor;
import com.xuehai.launcher.common.http.download.DownloadTaskManager;
import com.xuehai.launcher.common.interceptor.Interceptor;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ,\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0014\u0018\u00010\u0013J\b\u0010\u0015\u001a\u00020\u0006H\u0007J\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0004J\b\u0010\u0018\u001a\u00020\bH\u0007J\b\u0010\u0019\u001a\u00020\bH\u0007J\u000e\u0010\u001a\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/common/download/DownloadManager;", "", "()V", "downloadService", "Lcom/xuehai/launcher/common/download/DownloadService;", "running", "", "download", "", "url", "", "savePath", "md5", "callback", "Lcom/xuehai/launcher/common/download/DownloadCallback;", "downloadFromBox", "request", "Lcom/xuehai/launcher/common/http/LRequest;", "interceptors", "", "Lcom/xuehai/launcher/common/interceptor/Interceptor;", "isRunning", "setDownloadService", "service", "start", "stopAllAndClose", "stopDownload", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DownloadManager {
    private static DownloadService downloadService;
    public static final DownloadManager INSTANCE = new DownloadManager();
    private static boolean running = true;

    private DownloadManager() {
    }

    public static void download$default(DownloadManager downloadManager, String str, String str2, String str3, DownloadCallback downloadCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        downloadManager.download(str, str2, str3, downloadCallback);
    }

    public static void downloadFromBox$default(DownloadManager downloadManager, LRequest lRequest, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        downloadManager.downloadFromBox(lRequest, list);
    }

    @JvmStatic
    public static final synchronized boolean isRunning() {
        return running;
    }

    @JvmStatic
    public static final synchronized void start() {
        running = true;
    }

    @JvmStatic
    public static final synchronized void stopAllAndClose() {
        running = false;
        DownloadTaskManager.stopAll();
        running = true;
    }

    public final void download(String url, String savePath, String md5, DownloadCallback callback) {
        LRequest.Builder builder = new LRequest.Builder();
        if (url == null) {
            url = "";
        }
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(builder, url, null, 2, null);
        DownloadExtKt.setMd5(builderUrl$default, md5);
        DownloadExtKt.setDownloadCallback(builderUrl$default, callback);
        DownloadExtKt.setSavePath(builderUrl$default, savePath);
        new DownloadCall(builderUrl$default.build()).executeByService(downloadService);
    }

    public final void downloadFromBox(LRequest request, List<? extends Interceptor<LRequest, Unit>> interceptors) {
        Intrinsics.checkNotNullParameter(request, "request");
        new DownloadCall(request).addInterceptors(interceptors).addInterceptor(new BoxDownload(null, 1, 0 == true ? 1 : 0)).addInterceptor(new DownloadRetryInterceptor()).executeByService(downloadService);
    }

    public final void setDownloadService(DownloadService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        downloadService = service;
    }

    public final void stopDownload(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        DownloadTaskManager.stop(url);
    }
}
