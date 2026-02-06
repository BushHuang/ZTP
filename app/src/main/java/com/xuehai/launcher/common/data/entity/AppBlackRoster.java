package com.xuehai.launcher.common.data.entity;

public class AppBlackRoster {
    private Long id;
    private String packageName;
    private long version;

    public AppBlackRoster() {
    }

    public AppBlackRoster(Long l, String str, long j) {
        this.id = l;
        this.packageName = str;
        this.version = j;
    }

    public Long getId() {
        return this.id;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public long getVersion() {
        return this.version;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setVersion(long j) {
        this.version = j;
    }
}
