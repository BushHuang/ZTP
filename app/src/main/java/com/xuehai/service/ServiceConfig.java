package com.xuehai.service;

import com.xuehai.service.utils.ServiceLoader;

public class ServiceConfig {
    private ServiceLoader serviceLoader;
    private String serviceType;
    private long timeoutMillis;

    public ServiceConfig(String str, long j) {
        this.serviceType = str;
        this.timeoutMillis = j;
    }

    public ServiceConfig fork() {
        ServiceConfig serviceConfig = new ServiceConfig(this.serviceType, this.timeoutMillis);
        serviceConfig.setServiceLoader(getServiceLoader());
        return serviceConfig;
    }

    public ServiceLoader getServiceLoader() {
        return this.serviceLoader;
    }

    public String getServiceType() {
        return this.serviceType;
    }

    public long getTimeoutMillis() {
        return this.timeoutMillis;
    }

    public void setServiceLoader(ServiceLoader serviceLoader) {
        this.serviceLoader = serviceLoader;
    }

    public void setTimeoutMillis(long j) {
        this.timeoutMillis = j;
    }

    public ServiceConfig updateLoaderIfNull(ServiceLoader serviceLoader) {
        if (this.serviceLoader == null) {
            this.serviceLoader = serviceLoader;
        }
        return this;
    }
}
