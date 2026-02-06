package com.xuehai.service.file.dispatch;

import com.xuehai.service.ServiceStatus;
import com.xuehai.service.StatusLoader;
import com.xuehai.service.utils.ConfigLoader;
import com.xuehai.service.utils.ServiceJsonUtil;

public class DispatchFileStatusLoader extends StatusLoader {
    @Override
    public ServiceStatus loadServiceStatus(int i, String str) {
        ServiceStatus serviceStatus = (ServiceStatus) ServiceJsonUtil.parseJson(ConfigLoader.loadConfig(i, str).getProperty("status"), ServiceStatus.class);
        if (serviceStatus != null) {
            return serviceStatus;
        }
        ServiceStatus serviceStatus2 = new ServiceStatus(str, false);
        serviceStatus2.setClassId(i);
        return serviceStatus2;
    }

    @Override
    public void updateServiceStatus(ServiceStatus serviceStatus) {
    }
}
