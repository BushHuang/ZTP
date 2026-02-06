package com.xuehai.launcher.common.data.entity;

import java.util.List;

public class ShareConfig {
    private String packageName;
    private List<String> types;

    public String getPackageName() {
        return this.packageName;
    }

    public List<String> getTypes() {
        return this.types;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setTypes(List<String> list) {
        this.types = list;
    }
}
