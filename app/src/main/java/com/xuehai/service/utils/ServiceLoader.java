package com.xuehai.service.utils;

import com.xuehai.service.AddressLoader;
import com.xuehai.service.StatusLoader;

public class ServiceLoader {
    public static final String TAG = "ServiceIni";
    private AddressLoader addressLoader;
    private StatusLoader statusLoader;

    public ServiceLoader() {
        this(new StatusLoader());
    }

    public ServiceLoader(StatusLoader statusLoader) {
        this(statusLoader, new AddressLoader());
    }

    public ServiceLoader(StatusLoader statusLoader, AddressLoader addressLoader) {
        this.statusLoader = statusLoader;
        this.addressLoader = addressLoader;
    }

    public AddressLoader getAddressLoader() {
        return this.addressLoader;
    }

    public StatusLoader getStatusLoader() {
        return this.statusLoader;
    }

    public void setAddressLoader(AddressLoader addressLoader) {
        this.addressLoader = addressLoader;
    }

    public void setStatusLoader(StatusLoader statusLoader) {
        this.statusLoader = statusLoader;
    }
}
