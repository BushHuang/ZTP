package com.xuehai.service;

import android.text.TextUtils;

public class ServiceAddress {
    private String ip;
    private String url;

    public ServiceAddress() {
    }

    public ServiceAddress(String str, String str2) {
        this.ip = str;
        this.url = str2;
    }

    public String getIp() {
        return this.ip;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isEnable() {
        return (TextUtils.isEmpty(this.ip) || TextUtils.isEmpty(this.url)) ? false : true;
    }

    public void setIp(String str) {
        this.ip = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
