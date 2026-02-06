package com.xuehai.service;

public class ServiceStatus {
    private int classId;
    private boolean isEnable;
    private String message;
    private String serverType;
    private ServiceAddress serviceAddress;

    public ServiceStatus(int i, String str) {
        this(i, str, false);
    }

    public ServiceStatus(int i, String str, boolean z) {
        this(i, str, z, "");
    }

    public ServiceStatus(int i, String str, boolean z, String str2) {
        this.classId = i;
        this.serverType = str;
        this.isEnable = z;
        this.message = str2;
    }

    public ServiceStatus(String str) {
        this(str, false);
    }

    public ServiceStatus(String str, boolean z) {
        this(str, z, "");
    }

    public ServiceStatus(String str, boolean z, String str2) {
        this(0, str, z, str2);
    }

    public static boolean isServerEnable(ServiceStatus serviceStatus) {
        return serviceStatus != null && serviceStatus.isEnable();
    }

    public int getClassId() {
        return this.classId;
    }

    public String getMessage() {
        return this.message;
    }

    public String getServerType() {
        return this.serverType;
    }

    public ServiceAddress getServiceAddress() {
        return this.serviceAddress;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public void setClassId(int i) {
        this.classId = i;
    }

    public ServiceStatus setEnable(boolean z) {
        this.isEnable = z;
        return this;
    }

    public ServiceStatus setMessage(String str) {
        this.message = str;
        return this;
    }

    public void setServerType(String str) {
        this.serverType = str;
    }

    public ServiceStatus setServiceAddress(ServiceAddress serviceAddress) {
        this.serviceAddress = serviceAddress;
        return this;
    }

    public String toString() {
        return "ServiceStatus{classId=" + this.classId + ", serverType='" + this.serverType + "', isEnable=" + this.isEnable + ", message='" + this.message + "'}";
    }
}
