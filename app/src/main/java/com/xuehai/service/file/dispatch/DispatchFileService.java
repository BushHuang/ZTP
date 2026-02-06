package com.xuehai.service.file.dispatch;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.service.ServiceCallback;
import com.xuehai.service.ServiceConfig;
import com.xuehai.service.file.AbsFileService;
import com.xuehai.service.file.FileService;
import com.xuehai.service.file.FileServiceCallback;
import com.xuehai.service.file.FileServiceStatus;
import com.xuehai.service.log.ServiceLog;
import com.xuehai.service.utils.ServiceLoader;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import org.json.JSONException;

public class DispatchFileService extends AbsFileService {
    private static final String TAG = "DispatchFileService";
    private static CheckBoxReceiver receiver;
    private FileService fileService;

    public class CheckBoxReceiver extends BroadcastReceiver {
        public static final String ACTION_REFRESH = "com.xuehai.service.box.refresh";

        public CheckBoxReceiver() {
            XhBaseApplication.mContext.registerReceiver(this, new IntentFilter("com.xuehai.service.box.refresh"));
        }

        @Override
        public void onReceive(Context context, Intent intent) {
            ServiceLog.i("DispatchFileService", "盒子重新检测完成");
            DispatchFileAddressLoader.clearUrl();
        }
    }

    public DispatchFileService(ServiceConfig serviceConfig) {
        super(serviceConfig);
    }

    private void sendCheckBoxBroadCast(String str) {
        XhBaseApplication.mContext.sendBroadcast(new Intent(str));
    }

    @Override
    public void checkStatus(int i, ServiceCallback.ServerCheck serverCheck) throws Exception {
        ServiceLog.i("DispatchFileService", "平台支持检测, 转由平台处理 : " + getServiceType() + " >> " + i);
        sendCheckBoxBroadCast("com.xuehai.service.box.force_check");
        serverCheck.onFinish(getServiceStatus(i));
    }

    @Override
    public void download(FileServiceStatus.DownRequest downRequest, FileServiceCallback.Download download) {
        sendCheckBoxBroadCast("com.xuehai.service.box.auto_check");
        this.fileService.download(downRequest, download);
    }

    @Override
    protected void init(ServiceConfig serviceConfig) {
        serviceConfig.updateLoaderIfNull(new ServiceLoader(new DispatchFileStatusLoader(), new DispatchFileAddressLoader()));
        this.fileService = new FileService(serviceConfig);
        if (receiver == null) {
            receiver = new CheckBoxReceiver();
        }
    }

    @Override
    public void reqDownloadUrl(FileServiceStatus.TransformRequest transformRequest, FileServiceCallback.Transform transform) {
        sendCheckBoxBroadCast("com.xuehai.service.box.auto_check");
        this.fileService.reqDownloadUrl(transformRequest, transform);
    }

    @Override
    @Deprecated
    public void reqDownloadUrlList(List<FileServiceStatus.TransformRequest> list, int i, FileServiceCallback.MultiTransform multiTransform) throws JSONException {
        sendCheckBoxBroadCast("com.xuehai.service.box.auto_check");
        this.fileService.reqDownloadUrlList(list, i, multiTransform);
    }

    @Override
    public void upload(FileServiceStatus.UploadRequest uploadRequest, FileServiceCallback.Upload upload) throws NoSuchAlgorithmException, IOException {
        sendCheckBoxBroadCast("com.xuehai.service.box.auto_check");
        this.fileService.upload(uploadRequest, upload);
    }
}
