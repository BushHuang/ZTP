package com.xuehai.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class StatusLoader {
    public static final String TAG = "StatusLoader";
    final Map<String, ServiceStatus> serverStatusMap = new ConcurrentHashMap();

    private String getKey(int i, String str) {
        return i + "_" + str;
    }

    public ServiceStatus loadServiceStatus(int i, String str) {
        ServiceStatus serviceStatus = this.serverStatusMap.get(getKey(i, str));
        return serviceStatus == null ? new ServiceStatus(i, str, false, "") : serviceStatus;
    }

    public void updateServiceStatus(ServiceStatus serviceStatus) {
        this.serverStatusMap.put(getKey(serviceStatus.getClassId(), serviceStatus.getServerType()), serviceStatus);
    }
}
