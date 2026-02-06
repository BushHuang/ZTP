package com.xuehai.service;

import com.xh.xhcore.common.http.strategy.xh.request.XHRequestOkHttpProxy;
import com.xuehai.service.ServiceCallback;
import com.xuehai.service.log.ServiceBury;
import com.xuehai.service.log.ServiceLog;
import com.xuehai.service.thread.ServiceThreadPoolExecutor;
import com.xuehai.service.utils.ServiceLoader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

public abstract class BaseService {
    private static final Set<ServiceObserver> OBSERVER_SET = new HashSet();
    private static final String TAG = "BaseService";
    private AddressLoader addressLoader;
    private ServiceConfig serviceConfig;
    private StatusLoader statusLoader;

    public BaseService(ServiceConfig serviceConfig) {
        this.serviceConfig = serviceConfig;
        init(serviceConfig);
        this.statusLoader = serviceConfig.getServiceLoader().getStatusLoader();
        this.addressLoader = serviceConfig.getServiceLoader().getAddressLoader();
    }

    public static void addObserver(ServiceObserver serviceObserver) {
        synchronized (OBSERVER_SET) {
            OBSERVER_SET.add(serviceObserver);
        }
    }

    public static synchronized void removeObserver(ServiceObserver serviceObserver) {
        synchronized (OBSERVER_SET) {
            OBSERVER_SET.remove(serviceObserver);
        }
    }

    public void checkStatus(int i, final ServiceCallback.ServerCheck serverCheck) throws Exception {
        checkStatus(getServiceUrl(i), new ServiceCallback.ServerCheck() {
            @Override
            public void onFinish(ServiceStatus serviceStatus) {
                BaseService.this.updateServiceStatus(serviceStatus);
                serverCheck.onFinish(serviceStatus);
            }
        });
    }

    protected void checkStatus(ServiceUrl serviceUrl, ServiceCallback.ServerCheck serverCheck) {
        serverCheck.onFinish(new ServiceStatus(serviceUrl.getClassId(), getServiceType(), true, "default check"));
    }

    protected XHRequestOkHttpProxy get(String str) {
        return (XHRequestOkHttpProxy) request(str).setMethod("GET");
    }

    protected ServiceConfig getServiceConfig() {
        return this.serviceConfig;
    }

    public ServiceStatus getServiceStatus(int i) {
        ServiceStatus serviceStatusLoadServiceStatus = this.statusLoader.loadServiceStatus(i, getServiceType());
        ServiceBury.logServiceStatus("加载服务", serviceStatusLoadServiceStatus);
        return serviceStatusLoadServiceStatus;
    }

    public String getServiceType() {
        return this.serviceConfig.getServiceType();
    }

    public ServiceUrl getServiceUrl(int i) {
        return new ServiceUrl(getServiceType(), i, this.addressLoader);
    }

    protected void init(ServiceConfig serviceConfig) {
        serviceConfig.updateLoaderIfNull(new ServiceLoader());
    }

    public boolean isServerEnable(int i) {
        return getServiceStatus(i).isEnable();
    }

    protected XHRequestOkHttpProxy post(String str) {
        return (XHRequestOkHttpProxy) request(str).setMethod("POST");
    }

    protected XHRequestOkHttpProxy request(String str) {
        ServiceLog.i("request", "url:" + str);
        return (XHRequestOkHttpProxy) ServiceHttpClient.request(str).setTimeout(this.serviceConfig.getTimeoutMillis());
    }

    public ServiceStatus syncCheckStatus(int i) throws InterruptedException {
        ServiceLog.i("BaseService", String.format(Locale.getDefault(), "开始检查服务 %s: %d ", this.serviceConfig.getServiceType(), Integer.valueOf(i)));
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            checkStatus(i, new ServiceCallback.ServerCheck() {
                @Override
                public void onFinish(ServiceStatus serviceStatus) {
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return getServiceStatus(i);
    }

    public Map<Integer, ServiceStatus> syncCheckStatus(int[] iArr) throws InterruptedException {
        final HashMap map = new HashMap();
        if (iArr != null) {
            final CountDownLatch countDownLatch = new CountDownLatch(iArr.length);
            for (final int i : iArr) {
                ServiceThreadPoolExecutor.getInstance().execute(new Runnable() {
                    @Override
                    public void run() {
                        map.put(Integer.valueOf(i), BaseService.this.syncCheckStatus(i));
                        countDownLatch.countDown();
                    }
                });
            }
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return map;
    }

    public void updateServiceStatus(ServiceStatus serviceStatus) {
        ServiceBury.logServiceStatus("更新服务", serviceStatus);
        ServiceStatus serviceStatusLoadServiceStatus = this.statusLoader.loadServiceStatus(serviceStatus.getClassId(), getServiceType());
        this.statusLoader.updateServiceStatus(serviceStatus);
        if (serviceStatus.isEnable() != serviceStatusLoadServiceStatus.isEnable()) {
            synchronized (OBSERVER_SET) {
                Iterator<ServiceObserver> it = OBSERVER_SET.iterator();
                while (it.hasNext()) {
                    it.next().onStatusChanged(serviceStatus);
                }
            }
        }
    }
}
