package com.xuehai.launcher.component.box;

import com.xh.xhcore.common.http.XHMicroServer;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.interceptor.RealInterceptorChain;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.box.interceptor.BeforeCheckBoxInterceptor;
import com.xuehai.launcher.component.box.interceptor.BoxBuryInterceptor;
import com.xuehai.launcher.component.box.interceptor.RealCheckBoxInterceptor;
import com.xuehai.launcher.component.box.interceptor.UpdateBoxStatusInterceptor;
import com.xuehai.launcher.component.box.interceptor.UploadBoxStatusInterceptor;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.service.ServerConfig;
import com.xuehai.service.ServiceCallback;
import com.xuehai.service.ServiceConfig;
import com.xuehai.service.ServiceStatus;
import com.xuehai.service.file.FileService;
import com.xuehai.service.utils.ServiceUtil;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0012J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u001e\u0010\u001a\u001a\u00020\u00152\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u000eH\u0007J\u000e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0012J\u001c\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00190 2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0006\u0010!\u001a\u00020\u000eJ\u0010\u0010\"\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u000eR\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n0\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/xuehai/launcher/component/box/BoxManager;", "", "()V", "callbackSet", "Ljava/util/HashSet;", "Lcom/xuehai/service/ServiceCallback$ServerCheck;", "Lkotlin/collections/HashSet;", "classId", "", "delayInterval", "", "fileService", "Lcom/xuehai/service/file/FileService;", "isRunnable", "", "maxDelay", "ssIdDelay", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "autoCheck", "", "calculateDelay", "ssId", "checkAndUpdateBox", "Lcom/xuehai/service/ServiceStatus;", "checkBox", "callback", "force", "checkBoxByAction", "action", "createCheckBoxChain", "Lcom/xuehai/launcher/common/interceptor/RealInterceptorChain;", "isBoxEnable", "syncCheckBox", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BoxManager {
    private static final HashSet<ServiceCallback.ServerCheck> callbackSet;
    private static final int classId = 0;
    private static final long delayInterval = 3600000;
    private static final FileService fileService;
    private static boolean isRunnable = false;
    private static final long maxDelay = 86400000;
    public static final BoxManager INSTANCE = new BoxManager();
    private static final HashMap<String, Long> ssIdDelay = new HashMap<>();

    static {
        ServiceConfig serviceConfigBoxFileServiceConfig = ServerConfig.getConfig().boxFileServiceConfig();
        serviceConfigBoxFileServiceConfig.setTimeoutMillis(2000L);
        fileService = new FileService(serviceConfigBoxFileServiceConfig);
        callbackSet = new HashSet<>();
    }

    private BoxManager() {
    }

    private final void autoCheck() {
        if (isBoxEnable() && isRunnable) {
            return;
        }
        TaskPlugins.postTask$default(new Runnable() {
            @Override
            public final void run() {
                BoxManager.m569autoCheck$lambda1();
            }
        }, 0L, 2, (Object) null);
    }

    private static final void m569autoCheck$lambda1() {
        Long lValueOf;
        String ssid = ServiceUtil.getSSID();
        if (ssIdDelay.containsKey(ssid)) {
            lValueOf = ssIdDelay.get(ssid);
            if (lValueOf == null) {
                lValueOf = 0L;
            }
        } else {
            BoxManager boxManager = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(ssid, "ssId");
            lValueOf = Long.valueOf(boxManager.calculateDelay(ssid));
        }
        if (System.currentTimeMillis() > lValueOf.longValue()) {
            INSTANCE.checkAndUpdateBox();
        }
    }

    private final ServiceStatus checkAndUpdateBox() {
        isRunnable = true;
        XHMicroServer.getInstance().clearMicroServerMemoryCache();
        ServiceStatus serviceStatusProcess = createCheckBoxChain(fileService).process(fileService);
        isRunnable = false;
        synchronized (callbackSet) {
            Iterator<T> it = callbackSet.iterator();
            while (it.hasNext()) {
                ((ServiceCallback.ServerCheck) it.next()).onFinish(serviceStatusProcess);
            }
            callbackSet.clear();
            Unit unit = Unit.INSTANCE;
        }
        return serviceStatusProcess;
    }

    @JvmStatic
    public static final void checkBox(ServiceCallback.ServerCheck callback, boolean force) {
        if (!force && INSTANCE.isBoxEnable()) {
            if (callback != null) {
                callback.onFinish(fileService.getServiceStatus(0));
                return;
            }
            return;
        }
        synchronized (callbackSet) {
            if (callback != null) {
                try {
                    callbackSet.add(callback);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (isRunnable) {
                MyLog.i("[Lc]::Box", "盒子正在检测中~~");
            } else {
                TaskPlugins.postTask$default(new Runnable() {
                    @Override
                    public final void run() {
                        BoxManager.m570checkBox$lambda4$lambda3();
                    }
                }, 0L, 2, (Object) null);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static void checkBox$default(ServiceCallback.ServerCheck serverCheck, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            serverCheck = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        checkBox(serverCheck, z);
    }

    private static final void m570checkBox$lambda4$lambda3() {
        INSTANCE.checkAndUpdateBox();
    }

    private final RealInterceptorChain<FileService, ServiceStatus> createCheckBoxChain(FileService fileService2) {
        return new RealInterceptorChain<>(CollectionsKt.arrayListOf(new BeforeCheckBoxInterceptor(), new UploadBoxStatusInterceptor(), new UpdateBoxStatusInterceptor(), new BoxBuryInterceptor(), new RealCheckBoxInterceptor(0)), fileService2, 0);
    }

    public static ServiceStatus syncCheckBox$default(BoxManager boxManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return boxManager.syncCheckBox(z);
    }

    public final long calculateDelay(String ssId) {
        long updateTime;
        long jMin;
        Intrinsics.checkNotNullParameter(ssId, "ssId");
        BoxConnectStatus boxConnectStatus = new BoxConnectStatus(ssId);
        long successCount = boxConnectStatus.getSuccessCount();
        long errorCount = boxConnectStatus.getErrorCount();
        long j = (successCount == 0 && errorCount == 0) ? 0L : errorCount * (errorCount / (successCount + errorCount)) * 3600000;
        if (Permission.checkPermission(8192L)) {
            updateTime = boxConnectStatus.getUpdateTime();
            jMin = Math.min(j + 5000, 86400000L);
        } else {
            updateTime = boxConnectStatus.getUpdateTime();
            jMin = Math.min(j + 300000, 86400000L);
        }
        long j2 = updateTime + jMin;
        ssIdDelay.put(ssId, Long.valueOf(j2));
        return j2;
    }

    public final void checkBoxByAction(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(action, "com.xuehai.service.box.force_check")) {
            checkBox$default(null, false, 3, null);
        } else if (Intrinsics.areEqual(action, "com.xuehai.service.box.auto_check")) {
            autoCheck();
        }
    }

    public final boolean isBoxEnable() {
        return fileService.isServerEnable(0);
    }

    public final ServiceStatus syncCheckBox(boolean force) {
        if (force || !isBoxEnable()) {
            return checkAndUpdateBox();
        }
        ServiceStatus serviceStatus = fileService.getServiceStatus(0);
        Intrinsics.checkNotNullExpressionValue(serviceStatus, "fileService.getServiceStatus(classId)");
        return serviceStatus;
    }
}
