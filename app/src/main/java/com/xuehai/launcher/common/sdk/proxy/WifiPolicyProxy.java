package com.xuehai.launcher.common.sdk.proxy;

import com.xuehai.launcher.common.data.entity.NetworkStats;
import com.xuehai.launcher.component.MdmLog;
import com.xuehai.system.mdm.NetworkStatsBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/WifiPolicyProxy;", "", "policy", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "(Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;)V", "getPolicy", "()Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "getApplicationNetworkStats", "", "Lcom/xuehai/launcher/common/data/entity/NetworkStats;", "resetNetworkSetting", "", "setNetworkSpeedState", "state", "setWiFiState", "enable", "Companion", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WifiPolicyProxy {
    public static final String TAG = "WifiPolicyProxy";
    private final LocalMdmInterface policy;

    public WifiPolicyProxy(LocalMdmInterface localMdmInterface) {
        Intrinsics.checkNotNullParameter(localMdmInterface, "policy");
        this.policy = localMdmInterface;
    }

    public final List<NetworkStats> getApplicationNetworkStats() {
        try {
            List<NetworkStatsBean> applicationNetworkStats = this.policy.getApplicationNetworkStats();
            Intrinsics.checkNotNullExpressionValue(applicationNetworkStats, "applicationNetworkStats");
            List<NetworkStatsBean> list = applicationNetworkStats;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new NetworkStats((NetworkStatsBean) it.next()));
            }
            ArrayList arrayList2 = arrayList;
            MdmLog.log$default("WifiPolicyProxy", "获取流量统计数据", null, 4, null);
            return arrayList2;
        } catch (Throwable th) {
            MdmLog.e("WifiPolicyProxy", "获取流量统计数据 发生异常", th);
            return new ArrayList();
        }
    }

    public final LocalMdmInterface getPolicy() {
        return this.policy;
    }

    public final boolean resetNetworkSetting() {
        PolicyManager.getLocationPolicyProxy().startGPS(true);
        try {
            boolean zResetNetworkSetting = this.policy.resetNetworkSetting();
            MdmLog.log("WifiPolicyProxy", "重置网络配置", Boolean.valueOf(zResetNetworkSetting));
            return zResetNetworkSetting;
        } catch (Throwable th) {
            MdmLog.e("WifiPolicyProxy", "重置网络配置 发生异常", th);
            return false;
        }
    }

    public final boolean setNetworkSpeedState(boolean state) {
        try {
            boolean networkSpeedState = this.policy.setNetworkSpeedState(state);
            MdmLog.log("WifiPolicyProxy", "设置网络速度显示状态: " + state, Boolean.valueOf(networkSpeedState));
            return networkSpeedState;
        } catch (Throwable th) {
            MdmLog.e("WifiPolicyProxy", "设置网络速度显示状态: " + state + " 发生异常", th);
            return false;
        }
    }

    public final boolean setWiFiState(boolean enable) {
        String str = enable ? "打开网络" : "关闭网络";
        try {
            boolean wiFiState = this.policy.setWiFiState(enable);
            MdmLog.log("WifiPolicyProxy", str, Boolean.valueOf(wiFiState));
            return wiFiState;
        } catch (Throwable th) {
            MdmLog.e("WifiPolicyProxy", str + " 发生异常", th);
            return false;
        }
    }
}
