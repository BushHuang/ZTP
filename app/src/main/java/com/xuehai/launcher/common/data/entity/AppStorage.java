package com.xuehai.launcher.common.data.entity;

import com.xuehai.launcher.data.util.FormatUtil;

public class AppStorage {
    private String appName;
    private long enableCleanSpace;
    private boolean isSearching = false;
    private String packageName;
    private long time;
    private long usedSpace;

    public AppStorage() {
    }

    public AppStorage(String str) {
        this.packageName = str;
    }

    public void clearSpace() {
        this.usedSpace = Math.max(0L, this.usedSpace - this.enableCleanSpace);
        this.enableCleanSpace = 0L;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getDetail() {
        return (this.isSearching && this.usedSpace == 0) ? "正在计算..." : FormatUtil.toByteUnit(this.enableCleanSpace, 2);
    }

    public long getEnableCleanSpace() {
        return this.enableCleanSpace;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public long getTime() {
        return this.time;
    }

    public long getUsedSpace() {
        return this.usedSpace;
    }

    public boolean hasClearData() {
        return this.enableCleanSpace > 0;
    }

    public boolean isSearching() {
        return this.isSearching;
    }

    public boolean needReScan() {
        return Math.abs(System.currentTimeMillis() - this.time) > 28800000 || this.usedSpace <= 10485760;
    }

    public void resetSpace() {
        this.usedSpace = 0L;
        this.enableCleanSpace = 0L;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setEnableCleanSpace(long j) {
        this.enableCleanSpace = j;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setSearching(boolean z) {
        this.isSearching = z;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void setUsedSpace(long j) {
        this.usedSpace = j;
    }
}
