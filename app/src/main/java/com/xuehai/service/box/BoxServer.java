package com.xuehai.service.box;

import com.xuehai.service.ServerConfig;
import com.xuehai.service.ServiceCallback;
import com.xuehai.service.ServiceManager;
import com.xuehai.service.ServiceRequest;
import com.xuehai.service.file.AbsFileService;
import com.xuehai.service.file.FileServiceCallback;
import com.xuehai.service.file.FileServiceStatus;
import com.xuehai.service.file.dispatch.FileServiceDispatcher;
import java.util.List;

public class BoxServer {
    private static volatile BoxServer boxServer;
    private FileServiceDispatcher fileServiceDispatcher = new FileServiceDispatcher(ServerConfig.getConfig().boxFileServiceConfig());

    private BoxServer() {
    }

    public static BoxServer getInstance() {
        if (boxServer == null) {
            synchronized (BoxServer.class) {
                if (boxServer == null) {
                    boxServer = new BoxServer();
                }
            }
        }
        return boxServer;
    }

    @Deprecated
    public void checkBoxEnable(ServiceCallback.ServerClusterCheck serverClusterCheck) {
        checkBoxStatus(serverClusterCheck);
    }

    public void checkBoxStatus(ServiceCallback.ServerClusterCheck serverClusterCheck) {
        AbsFileService fileService = getFileService();
        ServiceManager.getInstance().addCustomService(fileService);
        ServiceManager.getInstance().asyncCheckServiceCluster(new ServiceRequest.Builder().serviceType(fileService.getServiceType()).build(), serverClusterCheck);
    }

    public void download(FileServiceStatus.DownRequest downRequest, FileServiceCallback.Download download) {
        getFileService().download(downRequest, download);
    }

    public AbsFileService getFileService() {
        return this.fileServiceDispatcher.actualService();
    }

    public boolean isBoxEnable() {
        return getFileService().isServerEnable(0);
    }

    public void requestDownloadUrl(FileServiceStatus.TransformRequest transformRequest, FileServiceCallback.Transform transform) {
        getFileService().reqDownloadUrl(transformRequest, transform);
    }

    @Deprecated
    public void requestDownloadUrlList(List<FileServiceStatus.TransformRequest> list, FileServiceCallback.MultiTransform multiTransform) {
        getFileService().reqDownloadUrlList(list, 0, multiTransform);
    }

    public void upload(FileServiceStatus.UploadRequest uploadRequest, FileServiceCallback.Upload upload) {
        getFileService().upload(uploadRequest, upload);
    }
}
