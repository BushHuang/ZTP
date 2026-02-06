package com.xuehai.launcher.network;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.NetworkUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/network/MyNetworkCallback;", "Landroid/net/ConnectivityManager$NetworkCallback;", "()V", "onAvailable", "", "network", "Landroid/net/Network;", "onCapabilitiesChanged", "networkCapabilities", "Landroid/net/NetworkCapabilities;", "onLinkPropertiesChanged", "linkProperties", "Landroid/net/LinkProperties;", "onLosing", "maxMsToLive", "", "onLost", "onUnavailable", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MyNetworkCallback extends ConnectivityManager.NetworkCallback {
    @Override
    public void onAvailable(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        super.onAvailable(network);
        MyLog.i("[Lc]::Wifi", "onAvailable : " + network);
        NetworkBusiness.INSTANCE.refreshWifi(NetworkUtil.getNetworkType(BaseApplication.INSTANCE.getInstance()));
        NetworkFile.INSTANCE.writeCurrentNetworkInfo("onAvailable", network);
    }

    @Override
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
        super.onCapabilitiesChanged(network, networkCapabilities);
        NetworkFile.INSTANCE.writeCurrentNetworkInfo("onCapabilitiesChanged", network);
    }

    @Override
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(linkProperties, "linkProperties");
        super.onLinkPropertiesChanged(network, linkProperties);
        NetworkFile.INSTANCE.writeCurrentNetworkInfo("onLinkPropertiesChanged", network);
    }

    @Override
    public void onLosing(Network network, int maxMsToLive) {
        Intrinsics.checkNotNullParameter(network, "network");
        super.onLosing(network, maxMsToLive);
        MyLog.d("[Lc]::Wifi", "onLosing : " + network + "   maxMsToLive : " + maxMsToLive);
        NetworkBusiness.INSTANCE.tipAndClearHttpProxy();
    }

    @Override
    public void onLost(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        super.onLost(network);
        MyLog.w("[Lc]::Wifi", "onLost : networkId = " + network);
        NetworkBusiness.INSTANCE.refreshWifi(NetworkType.Null.INSTANCE);
        NetworkFile.INSTANCE.writeNetworkInfo("当前网络状态 =  onLost, 当前网络信息 = networkId(" + network + ')');
    }

    @Override
    public void onUnavailable() {
        super.onUnavailable();
        MyLog.w("[Lc]::Wifi", "onUnavailable ");
        NetworkFile.writeCurrentNetworkInfo$default(NetworkFile.INSTANCE, "onUnavailable", null, 2, null);
    }
}
