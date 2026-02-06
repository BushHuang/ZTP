package com.xuehai.launcher.common.data.entity;

import java.io.Serializable;

@Deprecated
public class AppSwitch implements Serializable {
    private static final long serialVersionUID = 2263890975299340845L;
    private String appId;
    private String appName;
    private int appSwitchId;
    private String iconUrl;
    private Long id;
    private String packageName;
    private int switchType;

    public AppSwitch() {
    }

    public AppSwitch(Long l, String str, String str2, int i, String str3, String str4, int i2) {
        this.id = l;
        this.appId = str;
        this.appName = str2;
        this.appSwitchId = i;
        this.iconUrl = str3;
        this.packageName = str4;
        this.switchType = i2;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public int getAppSwitchId() {
        return this.appSwitchId;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public Long getId() {
        return this.id;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getSwitchType() {
        return this.switchType;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setAppSwitchId(int i) {
        this.appSwitchId = i;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setSwitchType(int i) {
        this.switchType = i;
    }
}
