package com.xuehai.launcher.config;

import com.xuehai.launcher.common.config.Permission;

public class ConfigProperty {
    private boolean isEnable;
    private long propertyId;
    private String propertyName;

    public ConfigProperty() {
    }

    public ConfigProperty(long j, String str) {
        this.propertyId = j;
        this.propertyName = str;
        this.isEnable = Permission.checkPermission(j);
    }

    public long getPropertyId() {
        return this.propertyId;
    }

    public String getPropertyName() {
        return this.propertyName;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public void setEnable(boolean z) {
        this.isEnable = z;
    }

    public void setPropertyId(long j) {
        this.propertyId = j;
    }

    public void setPropertyName(String str) {
        this.propertyName = str;
    }
}
