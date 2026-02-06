package com.xuehai.launcher.common.download;

import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/common/download/SpeedStatistics;", "", "()V", "SAMPLING_INTERVAL", "", "SAMPLING_RATE", "disposable", "Lio/reactivex/disposables/Disposable;", "listener", "Lcom/xuehai/launcher/common/download/SpeedStatistics$SpeedSamplingCallback;", "getListener", "()Lcom/xuehai/launcher/common/download/SpeedStatistics$SpeedSamplingCallback;", "setListener", "(Lcom/xuehai/launcher/common/download/SpeedStatistics$SpeedSamplingCallback;)V", "totalDownloadTasks", "Ljava/util/HashMap;", "", "Lcom/xuehai/launcher/common/download/SpeedStatistics$DownloadTask;", "Lkotlin/collections/HashMap;", "format", "speed", "", "isDownloading", "", "registerDownloadTask", "", "downloadTask", "unregisterDownloadTask", "DownloadTask", "SpeedSamplingCallback", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SpeedStatistics {
    private static final int SAMPLING_INTERVAL = 500;
    private static final int SAMPLING_RATE = 2;
    private static Disposable disposable;
    private static SpeedSamplingCallback listener;
    public static final SpeedStatistics INSTANCE = new SpeedStatistics();
    private static final HashMap<String, DownloadTask> totalDownloadTasks = new HashMap<>();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/common/download/SpeedStatistics$DownloadTask;", "", "finish", "", "getIncrementSize", "", "getPackageName", "", "start", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface DownloadTask {
        void finish();

        double getIncrementSize();

        String getPkgName();

        void start();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001c\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H&¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/common/download/SpeedStatistics$SpeedSamplingCallback;", "", "onFinish", "", "onSampling", "datas", "", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface SpeedSamplingCallback {
        void onFinish();

        void onSampling(Map<String, String> datas);
    }

    private SpeedStatistics() {
    }

    private static final void m526registerDownloadTask$lambda1(Long l) {
        HashMap map = new HashMap();
        for (Map.Entry<String, DownloadTask> entry : totalDownloadTasks.entrySet()) {
            map.put(entry.getKey(), INSTANCE.format(entry.getValue().getIncrementSize() * 2));
        }
        SpeedSamplingCallback speedSamplingCallback = listener;
        if (speedSamplingCallback != null) {
            speedSamplingCallback.onSampling(map);
        }
    }

    public final String format(double speed) {
        if (speed > 1048576.0d) {
            StringBuilder sb = new StringBuilder();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(speed / 1048576)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            sb.append(str);
            sb.append(" Mb/s");
            return sb.toString();
        }
        if (speed > 1024.0d) {
            StringBuilder sb2 = new StringBuilder();
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(speed / 1024)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
            sb2.append(str2);
            sb2.append(" Kb/s");
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(speed)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(format, *args)");
        sb3.append(str3);
        sb3.append(" b/s");
        return sb3.toString();
    }

    public final SpeedSamplingCallback getListener() {
        return listener;
    }

    public final boolean isDownloading() {
        return !totalDownloadTasks.isEmpty();
    }

    public final void registerDownloadTask(DownloadTask downloadTask) {
        Intrinsics.checkNotNullParameter(downloadTask, "downloadTask");
        totalDownloadTasks.put(downloadTask.getPkgName(), downloadTask);
        if (disposable == null) {
            disposable = Observable.interval(500L, TimeUnit.MILLISECONDS).observeOn(ThreadPlugins.multiScheduler()).subscribe(new Consumer() {
                @Override
                public final void accept(Object obj) {
                    SpeedStatistics.m526registerDownloadTask$lambda1((Long) obj);
                }
            });
        }
    }

    public final void setListener(SpeedSamplingCallback speedSamplingCallback) {
        listener = speedSamplingCallback;
    }

    public final void unregisterDownloadTask(DownloadTask downloadTask) {
        Intrinsics.checkNotNullParameter(downloadTask, "downloadTask");
        totalDownloadTasks.remove(downloadTask.getPkgName());
        if (isDownloading()) {
            return;
        }
        Disposable disposable2 = disposable;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        disposable = null;
        SpeedSamplingCallback speedSamplingCallback = listener;
        if (speedSamplingCallback != null) {
            speedSamplingCallback.onFinish();
        }
    }
}
