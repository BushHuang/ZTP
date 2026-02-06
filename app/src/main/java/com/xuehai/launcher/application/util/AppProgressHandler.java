package com.xuehai.launcher.application.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.util.DeviceModelUtil;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0003\u000f\u0010\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/application/util/AppProgressHandler;", "Landroid/os/Handler;", "looper", "Landroid/os/Looper;", "(Landroid/os/Looper;)V", "handleMessage", "", "msg", "Landroid/os/Message;", "post", "packageName", "", "updateStatus", "", "progress", "AppProgressCallback", "Companion", "UpdateDetail", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppProgressHandler extends Handler {
    private static final int CMD_UPDATE_PROGRESS = 1;
    private static final long MIN_INTERVAL = 32;
    private static AppProgressHandler appProgressHandler;

    public static final Companion INSTANCE = new Companion(null);
    private static final ArrayList<AppProgressCallback> callbacks = new ArrayList<>();
    private static final HashMap<String, UpdateDetail> updateDetails = new HashMap<>();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/application/util/AppProgressHandler$AppProgressCallback;", "", "onProgress", "", "packageName", "", "updateStatus", "", "progress", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface AppProgressCallback {
        void onProgress(String packageName, int updateStatus, int progress);
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\bH\u0007J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bJ\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/application/util/AppProgressHandler$Companion;", "", "()V", "CMD_UPDATE_PROGRESS", "", "MIN_INTERVAL", "", "appProgressHandler", "Lcom/xuehai/launcher/application/util/AppProgressHandler;", "callbacks", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/application/util/AppProgressHandler$AppProgressCallback;", "Lkotlin/collections/ArrayList;", "updateDetails", "Ljava/util/HashMap;", "", "Lcom/xuehai/launcher/application/util/AppProgressHandler$UpdateDetail;", "Lkotlin/collections/HashMap;", "getInstance", "getUpdateDetail", "packageName", "register", "", "appProgressCallback", "unRegister", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AppProgressHandler getInstance() {
            AppProgressHandler appProgressHandler;
            AppProgressHandler appProgressHandler2 = AppProgressHandler.appProgressHandler;
            if (appProgressHandler2 != null) {
                return appProgressHandler2;
            }
            synchronized (AppProgressHandler.class) {
                appProgressHandler = AppProgressHandler.appProgressHandler;
                if (appProgressHandler == null) {
                    Looper mainLooper = Looper.getMainLooper();
                    Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper()");
                    appProgressHandler = new AppProgressHandler(mainLooper);
                    Companion companion = AppProgressHandler.INSTANCE;
                    AppProgressHandler.appProgressHandler = appProgressHandler;
                }
            }
            return appProgressHandler;
        }

        public final UpdateDetail getUpdateDetail(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            UpdateDetail updateDetail = (UpdateDetail) AppProgressHandler.updateDetails.get(packageName);
            if (updateDetail != null) {
                return updateDetail;
            }
            AppShortcut appShortcut = ApplicationManager.getAppShortcut(packageName);
            Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(packageName)");
            int i = 1;
            if (!DeviceSupportCompat.INSTANCE.isDeviceSupport() || !DeviceModelUtil.isSMP620() || !TextUtils.equals(packageName, "com.xh.arespunc") ? appShortcut.isInstalled() : !(!appShortcut.isInstalled() || !appShortcut.isAppEnabled())) {
                i = 0;
            }
            return new UpdateDetail(packageName, i, 0);
        }

        public final void register(AppProgressCallback appProgressCallback) {
            Intrinsics.checkNotNullParameter(appProgressCallback, "appProgressCallback");
            AppProgressHandler.callbacks.add(appProgressCallback);
        }

        public final void unRegister(AppProgressCallback appProgressCallback) {
            Intrinsics.checkNotNullParameter(appProgressCallback, "appProgressCallback");
            AppProgressHandler.callbacks.remove(appProgressCallback);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0011J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\u0006\u0010\u001b\u001a\u00020\u0011J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/application/util/AppProgressHandler$UpdateDetail;", "", "packageName", "", "updateStatus", "", "progress", "(Ljava/lang/String;II)V", "getPackageName", "()Ljava/lang/String;", "getProgress", "()I", "setProgress", "(I)V", "getUpdateStatus", "setUpdateStatus", "canLongClickApps", "", "canPause", "canStartApp", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "needReUpdate", "toString", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UpdateDetail {
        private final String packageName;
        private int progress;
        private int updateStatus;

        public UpdateDetail(String str, int i, int i2) {
            Intrinsics.checkNotNullParameter(str, "packageName");
            this.packageName = str;
            this.updateStatus = i;
            this.progress = i2;
        }

        public UpdateDetail(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
        }

        public static UpdateDetail copy$default(UpdateDetail updateDetail, String str, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = updateDetail.packageName;
            }
            if ((i3 & 2) != 0) {
                i = updateDetail.updateStatus;
            }
            if ((i3 & 4) != 0) {
                i2 = updateDetail.progress;
            }
            return updateDetail.copy(str, i, i2);
        }

        public final boolean canLongClickApps() {
            int i = this.updateStatus;
            return i == 101 || i == 0 || i == 21 || i == 16;
        }

        public final boolean canPause() {
            return this.updateStatus == 13;
        }

        public final boolean canStartApp() {
            int i = this.updateStatus;
            return i == 101 || i == 0;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getUpdateStatus() {
            return this.updateStatus;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final UpdateDetail copy(String packageName, int updateStatus, int progress) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new UpdateDetail(packageName, updateStatus, progress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateDetail)) {
                return false;
            }
            UpdateDetail updateDetail = (UpdateDetail) other;
            return Intrinsics.areEqual(this.packageName, updateDetail.packageName) && this.updateStatus == updateDetail.updateStatus && this.progress == updateDetail.progress;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final int getUpdateStatus() {
            return this.updateStatus;
        }

        public int hashCode() {
            return (((this.packageName.hashCode() * 31) + this.updateStatus) * 31) + this.progress;
        }

        public final boolean needReUpdate() {
            int i = this.updateStatus;
            return i == 11 || i == 15 || i == 16 || i == 24 || i == 25;
        }

        public final void setProgress(int i) {
            this.progress = i;
        }

        public final void setUpdateStatus(int i) {
            this.updateStatus = i;
        }

        public String toString() {
            return "UpdateDetail(packageName=" + this.packageName + ", updateStatus=" + this.updateStatus + ", progress=" + this.progress + ')';
        }
    }

    public AppProgressHandler(Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    @JvmStatic
    public static final AppProgressHandler getInstance() {
        return INSTANCE.getInstance();
    }

    @Override
    public void handleMessage(Message msg) {
        Object obj;
        super.handleMessage(msg);
        if (msg == null || msg.what != 1 || (obj = msg.obj) == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "obj");
        Iterator<T> it = callbacks.iterator();
        while (it.hasNext()) {
            ((AppProgressCallback) it.next()).onProgress(obj.toString(), msg.arg1, msg.arg2);
        }
    }

    public final void post(String packageName, int updateStatus, int progress) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (progress < 0) {
            return;
        }
        UpdateDetail updateDetail = updateDetails.get(packageName);
        if (updateDetail == null) {
            updateDetail = new UpdateDetail(packageName, 0, 0, 6, null);
        }
        int i = 101;
        if (DeviceSupportCompat.INSTANCE.isDeviceSupport() && DeviceModelUtil.isSMP620() && TextUtils.equals(packageName, "com.xh.arespunc")) {
            AppShortcut appShortcut = ApplicationManager.getAppShortcut(packageName);
            Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(packageName)");
            if (updateStatus != 1 || !appShortcut.isInstalled() || !appShortcut.isAppEnabled()) {
            }
        } else if (updateStatus != 1 || !ApplicationManager.getAppShortcut(packageName).isInstalled()) {
            i = updateStatus;
        }
        if (updateDetail.getProgress() == progress && updateDetail.getUpdateStatus() == i) {
            return;
        }
        updateDetail.setProgress(progress);
        updateDetail.setUpdateStatus(i);
        updateDetails.put(packageName, updateDetail);
        removeMessages(1, packageName);
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = packageName;
        messageObtain.arg1 = updateStatus;
        messageObtain.arg2 = progress;
        sendMessageDelayed(messageObtain, 32L);
    }
}
