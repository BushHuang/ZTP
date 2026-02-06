package com.xuehai.launcher.common.download;

import com.xuehai.launcher.common.download.SpeedStatistics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/common/download/SpeedSampling;", "Lcom/xuehai/launcher/common/download/SpeedStatistics$DownloadTask;", "pkgName", "", "(Ljava/lang/String;)V", "currentSize", "", "lastSamplingSize", "getPkgName", "()Ljava/lang/String;", "finish", "", "getIncrementSize", "getPackageName", "start", "update", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SpeedSampling implements SpeedStatistics.DownloadTask {
    private double currentSize;
    private double lastSamplingSize;
    private final String pkgName;

    public SpeedSampling(String str) {
        Intrinsics.checkNotNullParameter(str, "pkgName");
        this.pkgName = str;
    }

    @Override
    public void finish() {
    }

    @Override
    public double getIncrementSize() {
        double d = this.currentSize;
        double d2 = d - this.lastSamplingSize;
        this.lastSamplingSize = d;
        return d2;
    }

    @Override
    public String getPkgName() {
        return this.pkgName;
    }

    public final String getPkgName() {
        return this.pkgName;
    }

    @Override
    public void start() {
    }

    public final void update(double currentSize) {
        this.currentSize = currentSize;
    }
}
