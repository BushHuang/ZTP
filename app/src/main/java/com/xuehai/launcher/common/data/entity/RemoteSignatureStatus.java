package com.xuehai.launcher.common.data.entity;

@Deprecated
public class RemoteSignatureStatus {
    private Integer deviceStatus;
    private int partsStatus;
    private int protocolStatus;
    private Integer signInStatus;

    public Integer getDeviceStatus() {
        return this.deviceStatus;
    }

    public int getPartsStatus() {
        return this.partsStatus;
    }

    public int getProtocolStatus() {
        return this.protocolStatus;
    }

    public Integer getSignInStatus() {
        return this.signInStatus;
    }

    public void setDeviceStatus(Integer num) {
        this.deviceStatus = num;
    }

    public void setPartsStatus(int i) {
        this.partsStatus = i;
    }

    public void setProtocolStatus(int i) {
        this.protocolStatus = i;
    }

    public void setSignInStatus(Integer num) {
        this.signInStatus = num;
    }
}
