package com.xuehai.service;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.xuehai.service.ServiceCallback;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

public class ServiceManager {
    private static final Handler WORK_HANDLER;
    private static volatile ServiceManager serviceManager;
    private static HandlerThread workThread;
    private ConcurrentHashMap<String, BaseService> SERVICES = new ConcurrentHashMap<>();

    static {
        HandlerThread handlerThread = new HandlerThread("server_work_thread");
        workThread = handlerThread;
        handlerThread.start();
        WORK_HANDLER = new Handler(workThread.getLooper());
    }

    public static ServiceManager getInstance() {
        if (serviceManager == null) {
            synchronized (ServiceManager.class) {
                if (serviceManager == null) {
                    serviceManager = new ServiceManager();
                }
            }
        }
        return serviceManager;
    }

    public void addCustomService(BaseService baseService) {
        this.SERVICES.put(baseService.getServiceType(), baseService);
    }

    public void asyncCheckServiceCluster(final ServiceRequest serviceRequest, final ServiceCallback.ServerClusterCheck serverClusterCheck) {
        WORK_HANDLER.post(new Runnable() {
            @Override
            public void run() {
                ServiceCluster serviceClusterSyncCheckServiceStatus = ServiceManager.this.syncCheckServiceStatus(serviceRequest);
                ServiceCallback.ServerClusterCheck serverClusterCheck2 = serverClusterCheck;
                if (serverClusterCheck2 != null) {
                    serverClusterCheck2.onFinish(serviceClusterSyncCheckServiceStatus);
                }
            }
        });
    }

    public void clearAllServices() {
        this.SERVICES.clear();
    }

    public BaseService getCustomService(String str) {
        return this.SERVICES.get(str);
    }

    public ServiceCluster syncCheckServiceStatus(ServiceRequest serviceRequest) {
        int[] iArr = serviceRequest.classIds;
        ServiceCluster serviceCluster = new ServiceCluster();
        if (iArr == null || iArr.length <= 0 || this.SERVICES.isEmpty()) {
            return serviceCluster;
        }
        String str = serviceRequest.serviceType;
        if (TextUtils.isEmpty(str)) {
            Iterator<BaseService> it = this.SERVICES.values().iterator();
            while (it.hasNext()) {
                ServiceCluster.updateServerStatus(serviceCluster, it.next().syncCheckStatus(iArr));
            }
            return serviceCluster;
        }
        BaseService baseService = this.SERVICES.get(str);
        if (baseService != null) {
            ServiceCluster.updateServerStatus(serviceCluster, baseService.syncCheckStatus(iArr));
        }
        return serviceCluster;
    }
}
