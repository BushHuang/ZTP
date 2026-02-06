package com.xuehai.launcher.common.data.entity;

import java.io.Serializable;

public class PersonalAppData implements Serializable {
    private static final long serialVersionUID = 4764941904374818173L;
    private String packageName;
    private long updateTime;

    public String getPackageName() {
        return this.packageName;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public String toString() {
        return "PersonalAppData{, packageName='" + this.packageName + "', updateTime=" + this.updateTime + '}';
    }
}
