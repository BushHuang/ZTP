package com.xuehai.launcher.common.download;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J*\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0016J*\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\"\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/common/download/SpeedSamplingDownloadCallback;", "Lcom/xuehai/launcher/common/download/DownloadCallback;", "packageName", "", "callback", "(Ljava/lang/String;Lcom/xuehai/launcher/common/download/DownloadCallback;)V", "getCallback", "()Lcom/xuehai/launcher/common/download/DownloadCallback;", "getPackageName", "()Ljava/lang/String;", "speedSampling", "Lcom/xuehai/launcher/common/download/SpeedSampling;", "getSpeedSampling", "()Lcom/xuehai/launcher/common/download/SpeedSampling;", "speedSampling$delegate", "Lkotlin/Lazy;", "onFailed", "", "id", "", "code", "s", "savePath", "onProgress", "fileTotalSize", "", "fileDownSize", "onStart", "onSuccess", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SpeedSamplingDownloadCallback implements DownloadCallback {
    private final DownloadCallback callback;
    private final String packageName;

    private final Lazy speedSampling = LazyKt.lazy(new Function0<SpeedSampling>() {
        {
            super(0);
        }

        @Override
        public final SpeedSampling invoke() {
            if (this.this$0.getPackageName() != null) {
                return new SpeedSampling(this.this$0.getPackageName());
            }
            return null;
        }
    });

    public SpeedSamplingDownloadCallback(String str, DownloadCallback downloadCallback) {
        this.packageName = str;
        this.callback = downloadCallback;
    }

    private final SpeedSampling getSpeedSampling() {
        return (SpeedSampling) this.speedSampling.getValue();
    }

    public final DownloadCallback getCallback() {
        return this.callback;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    @Override
    public void onFailed(int id, int code, String s, String savePath) {
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        SpeedSampling speedSampling = getSpeedSampling();
        if (speedSampling != null) {
            speedSampling.finish();
        }
        DownloadCallback downloadCallback = this.callback;
        if (downloadCallback != null) {
            downloadCallback.onFailed(id, code, s, savePath);
        }
    }

    @Override
    public void onProgress(int id, double fileTotalSize, double fileDownSize, String s) {
        SpeedSampling speedSampling = getSpeedSampling();
        if (speedSampling != null) {
            speedSampling.update(fileDownSize);
        }
        DownloadCallback downloadCallback = this.callback;
        if (downloadCallback != null) {
            downloadCallback.onProgress(id, fileTotalSize, fileDownSize, s);
        }
    }

    @Override
    public void onStart(int id) {
        SpeedSampling speedSampling = getSpeedSampling();
        if (speedSampling != null) {
            speedSampling.start();
        }
        DownloadCallback downloadCallback = this.callback;
        if (downloadCallback != null) {
            downloadCallback.onStart(id);
        }
    }

    @Override
    public void onSuccess(int id, String s, String savePath) {
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        SpeedSampling speedSampling = getSpeedSampling();
        if (speedSampling != null) {
            speedSampling.finish();
        }
        DownloadCallback downloadCallback = this.callback;
        if (downloadCallback != null) {
            downloadCallback.onSuccess(id, s, savePath);
        }
    }
}
