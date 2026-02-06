package com.xuehai.launcher.data.util.font;

import com.xuehai.launcher.common.download.DownloadCallback;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.font.FontDownloadManager;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.provider.core.font.FontEntity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0007J\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0003J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0007J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000bJ\b\u0010\u0016\u001a\u00020\u000eH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/data/util/font/FontDownloadManager;", "", "()V", "fontDownloadCallback", "Lcom/xuehai/launcher/data/util/font/FontDownloadManager$FontDownloadCallback;", "getFontDownloadCallback", "()Lcom/xuehai/launcher/data/util/font/FontDownloadManager$FontDownloadCallback;", "setFontDownloadCallback", "(Lcom/xuehai/launcher/data/util/font/FontDownloadManager$FontDownloadCallback;)V", "fontDownloadingTaskList", "", "Lcom/xuehai/provider/core/font/FontEntity;", "fontWaitDownloadTaskList", "addFontDownloadTask", "", "fontEntity", "downloadFinish", "isSuccess", "", "downloadFont", "isFontDownloading", "isFontWaitDownload", "notifyIdle", "FontDownloadCallback", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FontDownloadManager {
    private static FontDownloadCallback fontDownloadCallback;
    public static final FontDownloadManager INSTANCE = new FontDownloadManager();
    private static final List<FontEntity> fontWaitDownloadTaskList = new ArrayList();
    private static final List<FontEntity> fontDownloadingTaskList = new ArrayList();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/data/util/font/FontDownloadManager$FontDownloadCallback;", "", "onProcess", "", "fontEntity", "Lcom/xuehai/provider/core/font/FontEntity;", "fontStatus", "Lcom/xuehai/launcher/data/util/font/FontStatus;", "process", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface FontDownloadCallback {

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onProcess$default(FontDownloadCallback fontDownloadCallback, FontEntity fontEntity, FontStatus fontStatus, int i, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onProcess");
                }
                if ((i2 & 4) != 0) {
                    i = 100;
                }
                fontDownloadCallback.onProcess(fontEntity, fontStatus, i);
            }
        }

        void onProcess(FontEntity fontEntity, FontStatus fontStatus, int process);
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0016J*\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\"\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u0010"}, d2 = {"com/xuehai/launcher/data/util/font/FontDownloadManager$downloadFont$1", "Lcom/xuehai/launcher/common/download/DownloadCallback;", "onFailed", "", "id", "", "code", "s", "", "savePath", "onProgress", "fileTotalSize", "", "fileDownSize", "onStart", "onSuccess", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass1 implements DownloadCallback {
        final FontEntity $fontEntity;

        AnonymousClass1(FontEntity fontEntity) {
            this.$fontEntity = fontEntity;
        }

        private static final void m941onFailed$lambda3(FontEntity fontEntity) throws IOException {
            Intrinsics.checkNotNullParameter(fontEntity, "$fontEntity");
            FontDownloadCallback fontDownloadCallback = FontDownloadManager.INSTANCE.getFontDownloadCallback();
            if (fontDownloadCallback != null) {
                FontDownloadCallback.DefaultImpls.onProcess$default(fontDownloadCallback, fontEntity, FontStatus.STATUS_RETRY, 0, 4, null);
            }
            FontDownloadManager.downloadFinish(fontEntity, false);
        }

        private static final void m942onProgress$lambda1(FontEntity fontEntity, double d, double d2) {
            Intrinsics.checkNotNullParameter(fontEntity, "$fontEntity");
            FontDownloadCallback fontDownloadCallback = FontDownloadManager.INSTANCE.getFontDownloadCallback();
            if (fontDownloadCallback != null) {
                fontDownloadCallback.onProcess(fontEntity, FontStatus.STATUS_DOWNLOADING, (int) ((d / d2) * 99.0f));
            }
        }

        private static final void m943onStart$lambda0(FontEntity fontEntity) {
            Intrinsics.checkNotNullParameter(fontEntity, "$fontEntity");
            FontDownloadCallback fontDownloadCallback = FontDownloadManager.INSTANCE.getFontDownloadCallback();
            if (fontDownloadCallback != null) {
                fontDownloadCallback.onProcess(fontEntity, FontStatus.STATUS_DOWNLOADING, 0);
            }
        }

        private static final void m944onSuccess$lambda2(FontEntity fontEntity) throws IOException {
            Intrinsics.checkNotNullParameter(fontEntity, "$fontEntity");
            FontDownloadCallback fontDownloadCallback = FontDownloadManager.INSTANCE.getFontDownloadCallback();
            if (fontDownloadCallback != null) {
                FontDownloadCallback.DefaultImpls.onProcess$default(fontDownloadCallback, fontEntity, FontStatus.STATUS_FINISH, 0, 4, null);
            }
            FontDownloadManager.downloadFinish(fontEntity, true);
        }

        @Override
        public void onFailed(int id, int code, String s, String savePath) {
            Intrinsics.checkNotNullParameter(savePath, "savePath");
            final FontEntity fontEntity = this.$fontEntity;
            ThreadPlugins.runInUIThread$default(new Runnable() {
                @Override
                public final void run() throws IOException {
                    FontDownloadManager.AnonymousClass1.m941onFailed$lambda3(fontEntity);
                }
            }, 0L, 2, null);
        }

        @Override
        public void onProgress(int id, final double fileTotalSize, final double fileDownSize, String s) {
            final FontEntity fontEntity = this.$fontEntity;
            ThreadPlugins.runInUIThread$default(new Runnable() {
                @Override
                public final void run() {
                    FontDownloadManager.AnonymousClass1.m942onProgress$lambda1(fontEntity, fileDownSize, fileTotalSize);
                }
            }, 0L, 2, null);
        }

        @Override
        public void onStart(int id) {
            final FontEntity fontEntity = this.$fontEntity;
            ThreadPlugins.runInUIThread$default(new Runnable() {
                @Override
                public final void run() {
                    FontDownloadManager.AnonymousClass1.m943onStart$lambda0(fontEntity);
                }
            }, 0L, 2, null);
        }

        @Override
        public void onSuccess(int id, String s, String savePath) {
            Intrinsics.checkNotNullParameter(savePath, "savePath");
            final FontEntity fontEntity = this.$fontEntity;
            ThreadPlugins.runInUIThread$default(new Runnable() {
                @Override
                public final void run() throws IOException {
                    FontDownloadManager.AnonymousClass1.m944onSuccess$lambda2(fontEntity);
                }
            }, 0L, 2, null);
        }
    }

    private FontDownloadManager() {
    }

    @JvmStatic
    public static final void addFontDownloadTask(FontEntity fontEntity) {
        Intrinsics.checkNotNullParameter(fontEntity, "fontEntity");
        MyLog.d("[Lc]::Download", "下载队列中已存在，待下载队列：" + fontDownloadingTaskList + ",待下载队列：" + fontWaitDownloadTaskList + ",字体:" + fontEntity);
        if (fontWaitDownloadTaskList.contains(fontEntity) || fontDownloadingTaskList.contains(fontEntity)) {
            return;
        }
        fontWaitDownloadTaskList.add(fontEntity);
        FontDownloadCallback fontDownloadCallback2 = fontDownloadCallback;
        if (fontDownloadCallback2 != null) {
            FontDownloadCallback.DefaultImpls.onProcess$default(fontDownloadCallback2, fontEntity, FontStatus.STATUS_WAITTING_DOWNLOAD, 0, 4, null);
        }
        INSTANCE.notifyIdle();
    }

    @JvmStatic
    private static final void downloadFinish(FontEntity fontEntity, boolean isSuccess) throws IOException {
        fontDownloadingTaskList.remove(fontEntity);
        INSTANCE.notifyIdle();
        if (!isSuccess) {
            MyLog.i("[Lc]::Debug", "字体下载失败：" + fontEntity.getFontType());
            return;
        }
        MyLog.i("[Lc]::Debug", "字体下载成功：" + fontEntity.getFontType());
        FontManager.addOrUpdateFont(fontEntity);
    }

    @JvmStatic
    public static final void downloadFont(FontEntity fontEntity) {
        Intrinsics.checkNotNullParameter(fontEntity, "fontEntity");
        DownloadManager.INSTANCE.download(fontEntity.getFontUri(), FontManager.getFontPath(fontEntity), fontEntity.getMd5(), new AnonymousClass1(fontEntity));
    }

    private final void notifyIdle() {
        synchronized (this) {
            int size = fontDownloadingTaskList.size();
            int size2 = fontWaitDownloadTaskList.size();
            if (size < 2) {
                int iMin = Math.min(2 - size, size2);
                for (int i = 0; i < iMin; i++) {
                    FontEntity fontEntityRemove = fontWaitDownloadTaskList.remove(0);
                    fontDownloadingTaskList.add(fontEntityRemove);
                    downloadFont(fontEntityRemove);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final FontDownloadCallback getFontDownloadCallback() {
        return fontDownloadCallback;
    }

    public final boolean isFontDownloading(FontEntity fontEntity) {
        Intrinsics.checkNotNullParameter(fontEntity, "fontEntity");
        return fontDownloadingTaskList.contains(fontEntity);
    }

    public final boolean isFontWaitDownload(FontEntity fontEntity) {
        Intrinsics.checkNotNullParameter(fontEntity, "fontEntity");
        return fontWaitDownloadTaskList.contains(fontEntity);
    }

    public final void setFontDownloadCallback(FontDownloadCallback fontDownloadCallback2) {
        fontDownloadCallback = fontDownloadCallback2;
    }
}
