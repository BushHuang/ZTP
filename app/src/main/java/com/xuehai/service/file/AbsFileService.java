package com.xuehai.service.file;

import com.xh.xhcore.common.http.strategy.okhttp.upload.UploadOkHttp;
import com.xh.xhcore.common.http.strategy.xh.download.XHDownloadOkHttpProxy;
import com.xuehai.service.BaseService;
import com.xuehai.service.ServiceCallback;
import com.xuehai.service.ServiceConfig;
import com.xuehai.service.ServiceHttpClient;
import com.xuehai.service.file.FileServiceCallback;
import com.xuehai.service.file.FileServiceStatus;
import java.util.List;

public abstract class AbsFileService extends BaseService {
    public AbsFileService(ServiceConfig serviceConfig) {
        super(serviceConfig);
    }

    protected XHDownloadOkHttpProxy download(String str, String str2) {
        return ServiceHttpClient.download(str, str2);
    }

    public abstract void download(FileServiceStatus.DownRequest downRequest, FileServiceCallback.Download download);

    public abstract void reqDownloadUrl(FileServiceStatus.TransformRequest transformRequest, FileServiceCallback.Transform transform);

    @Deprecated
    public abstract void reqDownloadUrlList(List<FileServiceStatus.TransformRequest> list, int i, FileServiceCallback.MultiTransform multiTransform);

    protected UploadOkHttp upload(String str, String str2, ServiceCallback.Request request) {
        return ServiceHttpClient.upload(str, str2, request);
    }

    public abstract void upload(FileServiceStatus.UploadRequest uploadRequest, FileServiceCallback.Upload upload);
}
