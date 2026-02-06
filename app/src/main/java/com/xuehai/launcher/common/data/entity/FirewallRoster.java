package com.xuehai.launcher.common.data.entity;

import com.xh.xhcore.common.http.archi.MD5Util;

public class FirewallRoster {
    private String appId;
    private String classUrl;
    private int firewallType;
    private Long id;
    private String name;
    private int network;
    private String packageName;
    private boolean show = true;
    private int status;
    private long version;

    public String getAppId() {
        return this.appId;
    }

    public String getClassUrl() {
        return this.classUrl;
    }

    public int getFirewallType() {
        return this.firewallType;
    }

    public Long getId() {
        return this.id;
    }

    public String getKey() {
        return MD5Util.encode(this.packageName + "_" + this.firewallType);
    }

    public String getName() {
        return this.name;
    }

    public int getNetwork() {
        return this.network;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public boolean getShow() {
        return this.show;
    }

    public int getStatus() {
        return this.status;
    }

    public long getVersion() {
        return this.version;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setClassUrl(String str) {
        this.classUrl = str;
    }

    public void setFirewallType(int i) {
        this.firewallType = i;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNetwork(int i) {
        this.network = i;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setShow(boolean z) {
        this.show = z;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setVersion(long j) {
        this.version = j;
    }
}
