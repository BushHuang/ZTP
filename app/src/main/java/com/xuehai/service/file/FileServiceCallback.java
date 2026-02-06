package com.xuehai.service.file;

import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xh.xhcore.common.http.strategy.xh.download.XHDownloadOkHttpProxy;
import com.xuehai.service.file.FileServiceStatus;
import java.util.List;

public interface FileServiceCallback {

    public static abstract class Download extends XHRequestCallBack.XHDownloadCallBack {
        public void beforeStart(boolean z, XHDownloadOkHttpProxy xHDownloadOkHttpProxy) {
        }
    }

    public interface MultiTransform {
        void onError(int i, String str, List<String> list);

        void onSuccess(List<String> list);
    }

    public interface Transform {
        void localDownload(FileServiceStatus.TransformResponse transformResponse);

        void onError(int i, String str);

        void onWaiting(FileServiceStatus.TransformResponse transformResponse);

        void remoteDownload(FileServiceStatus.TransformResponse transformResponse);
    }

    public interface Upload {
        void failed(int i, String str);

        void remoteFailed(FileServiceStatus.UploadResponse uploadResponse);

        void success(FileServiceStatus.UploadResponse uploadResponse);
    }
}
