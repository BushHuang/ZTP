package com.xuehai.launcher.common.data.entity;

import com.xuehai.launcher.common.constants.AppPermission;

public class AppConfig {
    private Long id;
    private String packageName;
    private int permission;
    private long version;

    public AppConfig() {
    }

    public AppConfig(Long l, String str, int i, long j) {
        this.id = l;
        this.packageName = str;
        this.permission = i;
        this.version = j;
    }

    public boolean clearDataEnable() {
        return AppPermission.CLEAR_ONLY.getCode() == getPermission() || AppPermission.CLEAR_AND_DELETE.getCode() == getPermission();
    }

    public Long getId() {
        return this.id;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getPermission() {
        return this.permission;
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

    public void setPermission(int i) {
        this.permission = i;
    }

    public void setVersion(long j) {
        this.version = j;
    }

    public boolean uninstallEnable() {
        return AppPermission.DELETE_ONLY.getCode() == getPermission() || AppPermission.CLEAR_AND_DELETE.getCode() == getPermission();
    }
}
