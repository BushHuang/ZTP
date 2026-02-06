package com.xuehai.launcher.library.network.traffic;

import android.text.TextUtils;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.app.ApplicationManager;

public class NetTrafficStats {
    private long bootTime;
    private long mergedRxBytes;
    private long mergedTxBytes;
    private String packageName;
    private long rxBytes;
    private long txBytes;
    private int uid;

    public static NetTrafficStats merge(NetTrafficStats netTrafficStats, NetTrafficStats netTrafficStats2) {
        AppShortcut appShortcutByUid;
        if (netTrafficStats2 != null) {
            if (netTrafficStats != null) {
                netTrafficStats2.setRxBytes(netTrafficStats.getRxBytes());
                netTrafficStats2.setTxBytes(netTrafficStats.getTxBytes());
                netTrafficStats2.setBootTime(netTrafficStats.getBootTime());
            }
            netTrafficStats = netTrafficStats2;
        }
        if (netTrafficStats != null && TextUtils.isEmpty(netTrafficStats.getPackageName()) && (appShortcutByUid = ApplicationManager.getAppShortcutByUid(netTrafficStats.getUid())) != null) {
            netTrafficStats.setUid(appShortcutByUid.getUid());
            netTrafficStats.setPackageName(appShortcutByUid.getPackageName());
        }
        return netTrafficStats;
    }

    public long getBootTime() {
        return this.bootTime;
    }

    public long getDiffRxBytes() {
        long j = this.rxBytes;
        long j2 = j - this.mergedRxBytes;
        this.mergedRxBytes = j;
        if (j2 > 0) {
            return j2;
        }
        return 0L;
    }

    public long getDiffTxBytes() {
        long j = this.txBytes;
        long j2 = j - this.mergedTxBytes;
        this.mergedTxBytes = j;
        if (j2 > 0) {
            return j2;
        }
        return 0L;
    }

    public long getMergedRxBytes() {
        return this.mergedRxBytes;
    }

    public long getMergedTxBytes() {
        return this.mergedTxBytes;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public long getRxBytes() {
        return this.rxBytes;
    }

    public long getTxBytes() {
        return this.txBytes;
    }

    public int getUid() {
        return this.uid;
    }

    public void setBootTime(long j) {
        if (this.bootTime != j) {
            this.bootTime = j;
            setMergedRxBytes(0L);
            setMergedTxBytes(0L);
        }
    }

    public void setMergedRxBytes(long j) {
        this.mergedRxBytes = j;
    }

    public void setMergedTxBytes(long j) {
        this.mergedTxBytes = j;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setRxBytes(long j) {
        this.rxBytes = j;
    }

    public void setTxBytes(long j) {
        this.txBytes = j;
    }

    public void setUid(int i) {
        this.uid = i;
    }
}
