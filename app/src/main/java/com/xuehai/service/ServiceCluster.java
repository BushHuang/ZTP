package com.xuehai.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ServiceCluster {
    private final Map<String, ServiceStatus> serviceStatusMap = new ConcurrentHashMap();

    private String classKey(int i) {
        return "c" + i + "c";
    }

    private String createKey(String str, int i) {
        return serviceTypeKey(str) + "_" + classKey(i);
    }

    private String serviceTypeKey(String str) {
        return "&" + str + "&";
    }

    public static void updateServerStatus(ServiceCluster serviceCluster, Map<Integer, ServiceStatus> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        Iterator<Integer> it = map.keySet().iterator();
        while (it.hasNext()) {
            ServiceStatus serviceStatus = map.get(Integer.valueOf(it.next().intValue()));
            if (serviceStatus != null) {
                serviceCluster.updateServerStatus(serviceStatus);
            }
        }
    }

    private void updateServerStatus(ServiceStatus serviceStatus) {
        if (serviceStatus != null) {
            this.serviceStatusMap.put(createKey(serviceStatus.getServerType(), serviceStatus.getClassId()), serviceStatus);
        }
    }

    public ServiceStatus getServerStatus(String str, int i) {
        return this.serviceStatusMap.get(createKey(str, i));
    }

    public Map<String, ServiceStatus> getServiceStatusMap() {
        return new HashMap(this.serviceStatusMap);
    }

    public ServiceCluster getServicesStatus(int i) {
        ServiceCluster serviceCluster = new ServiceCluster();
        for (String str : this.serviceStatusMap.keySet()) {
            if (str.contains(classKey(i))) {
                serviceCluster.updateServerStatus(this.serviceStatusMap.get(str));
            }
        }
        return serviceCluster;
    }

    public List<ServiceStatus> getServicesStatus(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : this.serviceStatusMap.keySet()) {
            if (str2.contains(serviceTypeKey(str))) {
                arrayList.add(this.serviceStatusMap.get(str2));
            }
        }
        return arrayList;
    }

    public boolean isSchoolServiceEnable(String str) {
        return getServicesStatus(0).isServerEnable(str, 0);
    }

    public boolean isServerEnable(String str, int i) {
        return ServiceStatus.isServerEnable(getServerStatus(str, i));
    }
}
