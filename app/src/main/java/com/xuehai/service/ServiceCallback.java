package com.xuehai.service;

public interface ServiceCallback {

    public interface Request {
        void onError(int i, String str);

        void onSuccess(String str);
    }

    public interface ServerCheck {
        void onFinish(ServiceStatus serviceStatus);
    }

    public interface ServerClusterCheck {
        void onFinish(ServiceCluster serviceCluster);
    }
}
