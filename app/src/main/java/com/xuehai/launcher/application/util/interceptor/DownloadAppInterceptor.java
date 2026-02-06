package com.xuehai.launcher.application.util.interceptor;

import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.download.DownloadCallback;
import com.xuehai.launcher.common.download.SpeedSamplingDownloadCallback;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.download.DownloadExtKt;
import com.xuehai.launcher.common.interceptor.Interceptor;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\nB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/application/util/interceptor/DownloadAppInterceptor;", "Lcom/xuehai/launcher/common/interceptor/Interceptor;", "Lcom/xuehai/launcher/common/http/LRequest;", "", "appUpdateTask", "Lcom/xuehai/launcher/common/data/entity/AppUpdateTask;", "(Lcom/xuehai/launcher/common/data/entity/AppUpdateTask;)V", "intercept", "chain", "Lcom/xuehai/launcher/common/interceptor/Interceptor$Chain;", "Companion", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DownloadAppInterceptor implements Interceptor<LRequest, Unit> {

    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> appUpdateSet = Collections.synchronizedSet(new HashSet());
    private final AppUpdateTask appUpdateTask;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005R2\u0010\u0003\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/application/util/interceptor/DownloadAppInterceptor$Companion;", "", "()V", "appUpdateSet", "", "", "kotlin.jvm.PlatformType", "", "addUpdateApp", "", "packageName", "isIdle", "", "removeUpdateApp", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void addUpdateApp(String packageName) {
            if (packageName != null) {
                DownloadAppInterceptor.appUpdateSet.add(packageName);
            }
        }

        public final boolean isIdle() {
            return DownloadAppInterceptor.appUpdateSet.size() < 2;
        }

        public final void removeUpdateApp(String packageName) {
            if (packageName != null) {
                DownloadAppInterceptor.appUpdateSet.remove(packageName);
            }
        }
    }

    public DownloadAppInterceptor(AppUpdateTask appUpdateTask) {
        Intrinsics.checkNotNullParameter(appUpdateTask, "appUpdateTask");
        this.appUpdateTask = appUpdateTask;
    }

    @Override
    public Unit intercept(Interceptor.Chain<LRequest, Unit> chain) {
        intercept2(chain);
        return Unit.INSTANCE;
    }

    public void intercept2(Interceptor.Chain<LRequest, Unit> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        LRequest lRequestInput = chain.input();
        final DownloadCallback downloadCallback = DownloadExtKt.getDownloadCallback(lRequestInput);
        final String packageName = this.appUpdateTask.getPackageName();
        LRequest.Builder builderNewBuilder = lRequestInput.newBuilder();
        DownloadExtKt.setDownloadCallback(builderNewBuilder, new SpeedSamplingDownloadCallback(packageName, new DownloadCallback() {
            @Override
            public void onFailed(int id, int code, String s, String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                DownloadAppInterceptor.INSTANCE.removeUpdateApp(packageName);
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
                DownloadAppInterceptor.INSTANCE.addUpdateApp(packageName);
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.onStart(id);
                }
            }

            @Override
            public void onSuccess(int id, String s, String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                DownloadAppInterceptor.INSTANCE.removeUpdateApp(packageName);
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.onSuccess(id, s, savePath);
                }
            }
        }));
        chain.process(builderNewBuilder.build());
    }
}
