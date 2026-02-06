package com.xuehai.launcher.network;

import android.os.Build;
import android.view.View;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.event.EventObject;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.common.poll.PollInterfaceManager;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.box.BoxManager;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/network/NetworkBusiness;", "", "()V", "refreshWifi", "", "networkType", "Lcom/xuehai/launcher/common/network/NetworkType;", "tipAndClearHttpProxy", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NetworkBusiness {
    public static final NetworkBusiness INSTANCE = new NetworkBusiness();

    private NetworkBusiness() {
    }

    private static final void m1141tipAndClearHttpProxy$lambda0() {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        String str = property;
        if (str == null || str.length() == 0) {
            String str2 = property2;
            if (str2 == null || str2.length() == 0) {
                return;
            }
        }
        MyLog.i("[Lc]::Wifi", "检测到存在网络代理(" + property + ':' + property2 + ')');
        if (PolicyManager.getWifiPolicyProxy().resetNetworkSetting()) {
            DialogProvider.Builder.buildCustomDialog$default(DialogProvider.Builder.positive$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), "检测到存在网络代理, 已重置网络配置", 0, 2, null), null, new Function1<View, Unit>() {
                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                }
            }, 1, null).cancelable(true).applicationOverlay(true), BaseApplication.INSTANCE.getInstance(), null, 2, null).show();
        }
    }

    public final void refreshWifi(NetworkType networkType) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        NetworkUtil.INSTANCE.updateNetworkType(networkType, true);
        if (networkType.getIsAvailable()) {
            tipAndClearHttpProxy();
            BoxManager.checkBox$default(null, false, 3, null);
            if (SessionData.isLogin()) {
                PollInterfaceManager.INSTANCE.resetErrorInfos();
                ModelFactory.getMessageModel().initializePushMessage(true);
                ModelFactory.getControlModel().startControlMode();
                EventBus.getDefault().post(EventObject.WifiConnectedEvent.INSTANCE);
            }
        }
    }

    public final void tipAndClearHttpProxy() {
        if (!ClientConfig.INSTANCE.isStudentClient() || Permission.checkPermission(1024L)) {
            return;
        }
        if (Intrinsics.areEqual(Build.MODEL, "SM-P615C") || Intrinsics.areEqual(Build.MODEL, "SM-P620")) {
            ThreadPlugins.runInUIThread(new Runnable() {
                @Override
                public final void run() {
                    NetworkBusiness.m1141tipAndClearHttpProxy$lambda0();
                }
            }, 1000L);
        }
    }
}
