package com.xuehai.launcher.common.data.entity;

import com.xuehai.system.mdm.NetworkStatsBean;

public class NetworkStats {
    public long mobileRxBytes;
    public long mobileTxBytes;
    public int uid;
    public long wifiRxBytes;
    public long wifiTxBytes;

    public NetworkStats() {
    }

    public NetworkStats(NetworkStatsBean networkStatsBean) {
        this.uid = networkStatsBean.uid;
        this.wifiRxBytes = networkStatsBean.wifiRxBytes;
        this.wifiTxBytes = networkStatsBean.wifiTxBytes;
        this.mobileRxBytes = networkStatsBean.mobileRxBytes;
        this.mobileTxBytes = networkStatsBean.mobileTxBytes;
    }

    public String toString() {
        return "{\"uid\":" + this.uid + ",\"wifiRxBytes\":" + this.wifiRxBytes + ",\"wifiTxBytes\":" + this.wifiTxBytes + ",\"mobileRxBytes\":" + this.mobileRxBytes + ",\"mobileTxBytes\":" + this.mobileTxBytes + "}";
    }
}
