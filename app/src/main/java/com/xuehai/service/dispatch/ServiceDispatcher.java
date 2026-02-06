package com.xuehai.service.dispatch;

import com.xuehai.service.BaseService;
import com.xuehai.service.ServiceConfig;

public abstract class ServiceDispatcher<T extends BaseService> {
    private ServiceConfig serviceConfig;

    public ServiceDispatcher(ServiceConfig serviceConfig) {
        this.serviceConfig = serviceConfig;
    }

    public abstract T actualService();

    public ServiceConfig getServiceConfig() {
        return this.serviceConfig;
    }
}
