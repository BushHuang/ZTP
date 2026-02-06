package com.xuehai.launcher.common.data.entity;

public class AppInstalledStatus {
    private String appName;
    private long changeAt;
    private Long id;
    private long installTime;
    private boolean isSystem;
    private long oldVersionCode;
    private String packageName;
    private int type;
    private int uploadStatus;
    private long versionCode;

    public AppInstalledStatus() {
    }

    public AppInstalledStatus(Long l, String str, String str2, long j, long j2, int i, int i2, boolean z, long j3, long j4) {
        this.id = l;
        this.appName = str;
        this.packageName = str2;
        this.oldVersionCode = j;
        this.versionCode = j2;
        this.type = i;
        this.uploadStatus = i2;
        this.isSystem = z;
        this.changeAt = j3;
        this.installTime = j4;
    }

    public String getAppName() {
        return this.appName;
    }

    public long getChangeAt() {
        return this.changeAt;
    }

    public Long getId() {
        return this.id;
    }

    public long getInstallTime() {
        return this.installTime;
    }

    public boolean getIsSystem() {
        return this.isSystem;
    }

    public long getOldVersionCode() {
        return this.oldVersionCode;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getType() {
        return this.type;
    }

    public int getUploadStatus() {
        return this.uploadStatus;
    }

    public long getVersionCode() {
        return this.versionCode;
    }

    public boolean isSystem() {
        return this.isSystem;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setChangeAt(long j) {
        this.changeAt = j;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setInstallTime(long j) {
        this.installTime = j;
    }

    public void setIsSystem(boolean z) {
        this.isSystem = z;
    }

    public void setOldVersionCode(long j) {
        this.oldVersionCode = j;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setSystem(boolean z) {
        this.isSystem = z;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUploadStatus(int i) {
        this.uploadStatus = i;
    }

    public void setVersionCode(long j) {
        this.versionCode = j;
    }
}
