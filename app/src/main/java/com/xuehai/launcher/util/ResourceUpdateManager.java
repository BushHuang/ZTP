package com.xuehai.launcher.util;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.data.entity.ResourceUpdateBean;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.ResourceUpdateModel;
import com.xuehai.launcher.common.poll.PollInterfaceManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.provider.core.CPVDProcess;
import com.xuehai.provider.core.db.CPVDResourceData;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0004H\u0007J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cH\u0003J\u0017\u0010\u001d\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0004H\u0002J\u0018\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0004H\u0003J\b\u0010$\u001a\u00020\u0013H\u0007J\b\u0010%\u001a\u00020\u0013H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u00020\u00048BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\u00048BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006&"}, d2 = {"Lcom/xuehai/launcher/util/ResourceUpdateManager;", "", "()V", "DEFAULT_INTERVAL", "", "DELAY", "", "IMMEDIATELY", "MIN_INTERVAL", "TAG", "", "handler", "Landroid/os/Handler;", "localInterval", "getLocalInterval", "()J", "localVersion", "getLocalVersion", "disposeDataCodes", "", "dataCodes", "disposeMessage", "msg", "Lcom/xuehai/launcher/common/data/entity/ResourceUpdateBean;", "onReceiverMessage", "version", "reqResourceUpdate", "force", "", "saveIntervalTime", "interval", "(Ljava/lang/Long;)V", "saveVersion", "sendDelayTask", "what", "delay", "startLooper", "stop", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ResourceUpdateManager {
    private static final long DEFAULT_INTERVAL = 300;
    private static final int DELAY = 1;
    private static final int IMMEDIATELY = 2;
    private static final long MIN_INTERVAL = 60;
    private static final String TAG = "[Lc]::资源同步";
    private static Handler handler;
    private static long localInterval;
    public static final ResourceUpdateManager INSTANCE = new ResourceUpdateManager();
    private static long localVersion = -1;

    static {
        final Looper mainLooper = Looper.getMainLooper();
        handler = new Handler(mainLooper) {
            @Override
            public void handleMessage(Message msg) {
                ResourceUpdateManager.sendDelayTask(1, ResourceUpdateManager.INSTANCE.getLocalInterval());
                if (msg != null && SessionData.isLogin()) {
                    if (msg.what == 2) {
                        ResourceUpdateManager.reqResourceUpdate(true);
                    } else if (msg.what == 1) {
                        ResourceUpdateManager.reqResourceUpdate(false);
                    }
                }
            }
        };
    }

    private ResourceUpdateManager() {
    }

    private final void disposeDataCodes(String dataCodes) throws RuntimeException {
        if (dataCodes == null) {
            return;
        }
        MyLog.d("[Lc]::资源同步", "发送资源通知: " + dataCodes);
        for (String str : StringsKt.split$default((CharSequence) dataCodes, new String[]{","}, false, 0, 6, (Object) null)) {
            if (str.length() == 20) {
                Context context = XhBaseApplication.mContext;
                String strSubstring = str.substring(0, 8);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                CPVDProcess.resourceUpdate(context, strSubstring, str);
                CPVDResourceData.setApiNeedUpdate(str);
            }
        }
    }

    @JvmStatic
    public static final void disposeMessage(ResourceUpdateBean msg) throws RuntimeException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        INSTANCE.saveIntervalTime(msg.getIntervalTime());
        Long version = msg.getVersion();
        long jLongValue = version != null ? version.longValue() : -1L;
        if (jLongValue >= INSTANCE.getLocalVersion()) {
            INSTANCE.saveVersion(jLongValue);
            INSTANCE.disposeDataCodes(msg.getDataCodes());
            return;
        }
        MyLog.d("[Lc]::资源同步", "版本信息小于当前版本，选择丢弃该信息，当前版本 = " + INSTANCE.getLocalVersion() + ",收到版本 = " + jLongValue);
    }

    private final long getLocalInterval() {
        long j = localInterval;
        if (j > 0) {
            return j;
        }
        long localInterval2 = ModelFactory.getResourceUpdateModel().getLocalInterval();
        if (localInterval2 <= 0) {
            localInterval2 = 300;
        }
        localInterval = localInterval2;
        return localInterval2;
    }

    private final long getLocalVersion() {
        long j = localVersion;
        return j >= 0 ? j : ModelFactory.getResourceUpdateModel().getVersion();
    }

    @JvmStatic
    public static final void onReceiverMessage(long version) {
        if (version > INSTANCE.getLocalVersion()) {
            sendDelayTask(2, 0L);
            return;
        }
        MyLog.d("[Lc]::资源同步", "版本信息小于当前版本，选择丢弃该信息，当前版本 = " + INSTANCE.getLocalVersion() + ",收到版本 = " + version);
    }

    @JvmStatic
    private static final void reqResourceUpdate(boolean force) {
        if (!force && PollInterfaceManager.isIntercept(PollInterfaceManager.InterfaceName.RESOURCE_UPDATE)) {
            MyLog.d("[Lc]::资源同步", "过滤高频错误请求！");
            return;
        }
        LauncherSPUtil.put("loopNumber", Integer.valueOf(((Number) LauncherSPUtil.get("loopNumber", 0)).intValue() + 1));
        ResourceUpdateModel resourceUpdateModel = ModelFactory.getResourceUpdateModel();
        resourceUpdateModel.reqResourceUpdate(SessionData.getUserId(), SessionData.getLongClassIds(), SessionData.getSchoolId(), resourceUpdateModel.getVersion()).subscribe(new MyObserver<ResourceUpdateBean>() {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                PollInterfaceManager.requestFail(PollInterfaceManager.InterfaceName.RESOURCE_UPDATE);
            }

            @Override
            public void onNext(ResourceUpdateBean result) throws RuntimeException {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                PollInterfaceManager.requestSuccess(PollInterfaceManager.InterfaceName.RESOURCE_UPDATE);
                ResourceUpdateManager.disposeMessage(result);
            }
        });
    }

    private final void saveIntervalTime(Long interval) {
        if (interval == null) {
            return;
        }
        long jLongValue = 60;
        if (interval.longValue() <= 0) {
            jLongValue = 300;
        } else if (interval.longValue() >= 60) {
            jLongValue = interval.longValue();
        }
        if (getLocalInterval() != jLongValue) {
            Integer num = (Integer) LauncherSPUtil.get("loopNumber", 0);
            LauncherSPUtil.put("loopNumber", 0);
            long localInterval2 = getLocalInterval();
            Intrinsics.checkNotNullExpressionValue(num, "number");
            BuryDetail.resourceServiceIntervalChange(localInterval2, num.intValue(), jLongValue);
            localInterval = jLongValue;
            ModelFactory.getResourceUpdateModel().saveLocalInterval(getLocalInterval());
        }
    }

    private final void saveVersion(long version) {
        if (version != getLocalVersion()) {
            ModelFactory.getResourceUpdateModel().saveVersion(version);
            localVersion = version;
        }
    }

    @JvmStatic
    private static final void sendDelayTask(int what, long delay) {
        MyLog.d("[Lc]::资源同步", "ResourceManager sendDelayTask: 1 " + INSTANCE.getLocalInterval());
        handler.removeMessages(1);
        handler.removeMessages(2);
        handler.sendEmptyMessageDelayed(what, Permission.checkPermission(8192L) ? 10000L : delay * 1000);
    }

    @JvmStatic
    public static final void startLooper() {
        MyLog.d("[Lc]::资源同步", "开启资源同步轮询");
        sendDelayTask(1, INSTANCE.getLocalInterval());
    }

    @JvmStatic
    public static final void stop() {
        handler.removeMessages(1);
        handler.removeMessages(2);
    }
}
