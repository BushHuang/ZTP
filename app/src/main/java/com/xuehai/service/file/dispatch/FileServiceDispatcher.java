package com.xuehai.service.file.dispatch;

import com.xuehai.service.ServiceConfig;
import com.xuehai.service.dispatch.ServiceDispatcher;
import com.xuehai.service.file.AbsFileService;
import com.xuehai.service.file.FileService;
import com.xuehai.service.utils.ServiceUtil;

public class FileServiceDispatcher extends ServiceDispatcher<AbsFileService> {
    private DispatchFileService dispatchFileService;
    private FileService microFileService;

    public FileServiceDispatcher(ServiceConfig serviceConfig) {
        super(serviceConfig);
        this.microFileService = new FileService(serviceConfig.fork());
        this.dispatchFileService = new DispatchFileService(serviceConfig.fork());
    }

    @Override
    public AbsFileService actualService() {
        return ServiceUtil.isLauncherRegisteredAction("com.xuehai.service.box.force_check") ? this.dispatchFileService : this.microFileService;
    }
}
