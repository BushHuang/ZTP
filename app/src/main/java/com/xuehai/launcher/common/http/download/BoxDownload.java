package com.xuehai.launcher.common.http.download;

import android.text.TextUtils;
import com.xh.xhcore.common.http.strategy.xh.download.XHDownloadOkHttpProxy;
import com.xuehai.launcher.common.download.DownloadCallback;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.interceptor.Interceptor;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.service.box.BoxServer;
import com.xuehai.service.file.FileServiceCallback;
import com.xuehai.service.file.FileServiceStatus;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\nB\u0011\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\tH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/common/http/download/BoxDownload;", "Lcom/xuehai/launcher/common/interceptor/Interceptor;", "Lcom/xuehai/launcher/common/http/LRequest;", "", "downloadReq", "Lcom/xuehai/service/file/FileServiceStatus$DownRequest;", "(Lcom/xuehai/service/file/FileServiceStatus$DownRequest;)V", "intercept", "chain", "Lcom/xuehai/launcher/common/interceptor/Interceptor$Chain;", "Companion", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BoxDownload implements Interceptor<LRequest, Unit> {

    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> URL_SET = Collections.synchronizedSet(new HashSet());
    private final FileServiceStatus.DownRequest downloadReq;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002R2\u0010\u0003\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/common/http/download/BoxDownload$Companion;", "", "()V", "URL_SET", "", "", "kotlin.jvm.PlatformType", "", "isFromBox", "", "url", "needRetryDownload", "errorCode", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean needRetryDownload(int errorCode) {
            return errorCode != 107001301;
        }

        public final boolean isFromBox(String url) {
            return !TextUtils.isEmpty(url) && BoxDownload.URL_SET.contains(url);
        }
    }

    public BoxDownload() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public BoxDownload(FileServiceStatus.DownRequest downRequest) {
        this.downloadReq = downRequest;
    }

    public BoxDownload(FileServiceStatus.DownRequest downRequest, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : downRequest);
    }

    @Override
    public Unit intercept(Interceptor.Chain<LRequest, Unit> chain) {
        intercept2(chain);
        return Unit.INSTANCE;
    }

    public void intercept2(final Interceptor.Chain<LRequest, Unit> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        final LRequest lRequestInput = chain.input();
        final String url = lRequestInput.getUrl();
        final DownloadCallback downloadCallback = DownloadExtKt.getDownloadCallback(lRequestInput);
        FileServiceStatus.DownRequest downRequest = this.downloadReq;
        if (downRequest == null) {
            downRequest = new FileServiceStatus.DownRequest(url, DownloadExtKt.getSavePath(lRequestInput));
        }
        downRequest.setFlag(1);
        BoxServer.getInstance().download(downRequest, new FileServiceCallback.Download() {
            @Override
            public void beforeStart(boolean isFromBox, XHDownloadOkHttpProxy downloadProxy) {
                BoxDownload.URL_SET.add(url);
                if (downloadProxy != null) {
                    String str = url;
                    DownloadCallback downloadCallback2 = downloadCallback;
                    downloadProxy.setExchangeToMainThread(false);
                    DownloadTaskManager.INSTANCE.addDownloadTask(str, downloadProxy);
                    if (downloadCallback2 != null) {
                        downloadCallback2.onStart(downloadProxy.getId());
                    }
                }
            }

            @Override
            public void failed(int code, String msg) {
                MyLog.w("[Lc]::Download", "从盒子下载失败!! " + url);
                BoxDownload.URL_SET.remove(url);
                DownloadTaskManager.INSTANCE.removeDownloadTask(url);
                if (BoxDownload.INSTANCE.needRetryDownload(code)) {
                    chain.process(lRequestInput);
                    return;
                }
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.onFailed(-1, code, msg, "");
                }
            }

            @Override
            public void onProgress(int id, double total, double now, String jsonParam) {
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.onProgress(id, total, now, jsonParam);
                }
            }

            @Override
            public void success(String path) {
                MyLog.i("[Lc]::Download", "从盒子下载成功!! " + url);
                BoxDownload.URL_SET.remove(url);
                DownloadTaskManager.INSTANCE.removeDownloadTask(url);
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    String savePath = DownloadExtKt.getSavePath(lRequestInput);
                    if (savePath == null) {
                        savePath = "";
                    }
                    downloadCallback2.onSuccess(-1, path, savePath);
                }
            }
        });
    }
}
