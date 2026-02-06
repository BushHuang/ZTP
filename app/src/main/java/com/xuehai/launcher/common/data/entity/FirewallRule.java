package com.xuehai.launcher.common.data.entity;

import android.text.TextUtils;
import java.io.Serializable;

public class FirewallRule implements Serializable {
    private static final long serialVersionUID = 8041339469858093269L;
    private Long id;
    private String name;
    private int status;
    private long updateAt;
    private String url;

    public FirewallRule() {
    }

    public FirewallRule(Long l, String str, String str2, long j, int i) {
        this.id = l;
        this.name = str;
        this.url = str2;
        this.updateAt = j;
        this.status = i;
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getStatus() {
        return this.status;
    }

    public long getUpdateAt() {
        return this.updateAt;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isDelete() {
        return this.status == 0;
    }

    public boolean isEnable() {
        return this.status == 1 && !TextUtils.isEmpty(this.url);
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setUpdateAt(long j) {
        this.updateAt = j;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
