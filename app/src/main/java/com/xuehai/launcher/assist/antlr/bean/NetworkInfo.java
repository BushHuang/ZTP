package com.xuehai.launcher.assist.antlr.bean;

import java.util.List;

public class NetworkInfo {
    private List<String> dns;
    private String gateWay;
    private String ip;
    private String networkType;
    private String ssid;
    private int status;
    private String wlanMacAddress;

    public List<String> getDns() {
        return this.dns;
    }

    public String getGateWay() {
        return this.gateWay;
    }

    public String getIp() {
        return this.ip;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public String getSsid() {
        return this.ssid;
    }

    public int getStatus() {
        return this.status;
    }

    public String getWlanMacAddress() {
        return this.wlanMacAddress;
    }

    public void setDns(List<String> list) {
        this.dns = list;
    }

    public void setGateWay(String str) {
        this.gateWay = str;
    }

    public void setIp(String str) {
        this.ip = str;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setWlanMacAddress(String str) {
        this.wlanMacAddress = str;
    }

    public String toString() {
        return "NetworkInfo{ip='" + this.ip + "', dns=" + this.dns + ", gateWay='" + this.gateWay + "', ssid='" + this.ssid + "', status=" + this.status + ", networkType='" + this.networkType + "', wlanMacAddress='" + this.wlanMacAddress + "'}";
    }
}
