package com.xuehai.launcher.library.network.traffic;

import com.xuehai.launcher.common.data.entity.NetworkStats;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import java.util.ArrayList;
import java.util.List;

class AnalyzeTrafficCompatSdk extends AnalyzeTrafficCompat {
    @Override
    protected List<NetTrafficStats> getNewestNetworkTraffic() {
        List<NetworkStats> applicationNetworkStats = PolicyManager.getWifiPolicyProxy().getApplicationNetworkStats();
        ArrayList arrayList = new ArrayList();
        for (NetworkStats networkStats : applicationNetworkStats) {
            long j = networkStats.mobileRxBytes + networkStats.wifiRxBytes;
            long j2 = networkStats.mobileTxBytes + networkStats.wifiTxBytes;
            if (j > 0 || j2 > 0) {
                NetTrafficStats netTrafficStats = new NetTrafficStats();
                netTrafficStats.setUid(networkStats.uid);
                netTrafficStats.setRxBytes(j);
                netTrafficStats.setTxBytes(j2);
                arrayList.add(netTrafficStats);
            }
        }
        return arrayList;
    }
}
