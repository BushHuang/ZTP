package com.xuehai.launcher.application.util;

import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.DescriptionUtil;

public class StorageStats {
    private long freeSpace;
    private long totalSpace;
    private long usedSpace = -1;

    public void addFreeSpace(long j) {
        this.freeSpace += j;
    }

    public void addTotalSpace(long j) {
        this.totalSpace += j;
    }

    public long getFreeSpace() {
        return this.freeSpace;
    }

    public long getTotalSpace() {
        return this.totalSpace;
    }

    public long getUsedSpace() {
        long j = this.usedSpace;
        return j < 0 ? this.totalSpace - this.freeSpace : j;
    }

    public void log() {
        MyLog.v("[Lc]::Debug", "totalSize = " + DescriptionUtil.toByteUnit(this.totalSpace).toUpperCase() + " ,freeSpace = " + DescriptionUtil.toByteUnit(this.freeSpace).toUpperCase());
    }

    public void setUsedSpace(long j) {
        this.usedSpace = j;
    }
}
