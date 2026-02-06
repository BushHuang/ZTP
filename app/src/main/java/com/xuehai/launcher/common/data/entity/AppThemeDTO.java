package com.xuehai.launcher.common.data.entity;

public class AppThemeDTO {
    private String appName;
    private String desc;
    private int displaySize;
    private String icon;
    private Long modeId;
    private int themeType;

    public String getAppName() {
        return this.appName;
    }

    public String getDesc() {
        return this.desc;
    }

    public int getDisplaySize() {
        return this.displaySize;
    }

    public String getIcon() {
        return this.icon;
    }

    public Long getModeId() {
        return this.modeId;
    }

    public int getThemeType() {
        return this.themeType;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setDisplaySize(int i) {
        this.displaySize = i;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setModeId(Long l) {
        this.modeId = l;
    }

    public void setThemeType(int i) {
        this.themeType = i;
    }
}
