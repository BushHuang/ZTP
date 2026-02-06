package com.xuehai.launcher.common.data.entity;

import java.io.Serializable;
import java.util.List;

public class AutoLogAppData implements Serializable {
    private static final long serialVersionUID = -3305967169964924513L;
    private List<String> additionalUploadAddress;
    private String packageName;

    public List<String> getAdditionalUploadAddress() {
        return this.additionalUploadAddress;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setAdditionalUploadAddress(List<String> list) {
        this.additionalUploadAddress = list;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String toString() {
        return "AutoLogAppData{packageName='" + this.packageName + "', additionalUploadAddress=" + this.additionalUploadAddress + '}';
    }
}
