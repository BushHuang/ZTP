package com.xuehai.service;

import android.text.TextUtils;

public class ServiceUrl {
    private AddressLoader addressLoader;
    private int classId;
    private String serviceType;

    public ServiceUrl(String str, int i) {
        this(str, i, new AddressLoader());
    }

    public ServiceUrl(String str, int i, AddressLoader addressLoader) {
        this.serviceType = str;
        this.classId = i;
        this.addressLoader = addressLoader;
        addressLoader.loadServiceAddresses(i, str);
    }

    public int getClassId() {
        return this.classId;
    }

    public String getDomainOrIp() {
        return this.addressLoader.getDomainOrIp(this.classId, this.serviceType);
    }

    public String getMicroUrl(String str) {
        String microUrl = this.addressLoader.getMicroUrl(this.classId, this.serviceType);
        if (TextUtils.isEmpty(microUrl)) {
            return null;
        }
        return microUrl + str;
    }

    public String getServiceType() {
        return this.serviceType;
    }

    public boolean nextMicro() {
        return this.addressLoader.nextMicro(this.classId, this.serviceType);
    }
}
