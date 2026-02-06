package com.xuehai.service.file;

import android.os.Environment;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.reflect.TypeToken;
import com.xh.xhcore.common.data.XmData;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xh.xhcore.common.http.strategy.okhttp.upload.UploadOkHttp;
import com.xh.xhcore.common.http.strategy.xh.config.AllowUploadNetworkError;
import com.xh.xhcore.common.http.strategy.xh.download.XHDownloadOkHttpProxy;
import com.xh.xhcore.common.http.strategy.xh.request.XHRequestOkHttpProxy;
import com.xh.xhcore.common.http.strategy.xh.security.SingleDownloadSecurityConfig;
import com.xh.xhcore.common.util.XHFileUtil;
import com.xh.xhcore.common.util.XmJsonUtil;
import com.xuehai.provider.core.dto.CPVDUser;
import com.xuehai.service.ServiceAddress;
import com.xuehai.service.ServiceCallback;
import com.xuehai.service.ServiceConfig;
import com.xuehai.service.ServiceError;
import com.xuehai.service.ServiceStatus;
import com.xuehai.service.ServiceUrl;
import com.xuehai.service.file.FileServiceCallback;
import com.xuehai.service.file.FileServiceStatus;
import com.xuehai.service.log.ServiceBury;
import com.xuehai.service.log.ServiceLog;
import com.xuehai.service.utils.ServiceLoader;
import com.xuehai.service.utils.ServiceUtil;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

public class FileService extends AbsFileService {
    private static final long MAX_ERROR_TIME = 30000;
    private static final String TAG = "FileService";
    private static long firstTimeout;

    public FileService(ServiceConfig serviceConfig) {
        super(serviceConfig);
    }

    private void onReqFailed(ServiceUrl serviceUrl, int i, String str) {
        if (107004001 == i) {
            if (firstTimeout == 0) {
                firstTimeout = SystemClock.elapsedRealtime();
            } else if (Math.abs(SystemClock.elapsedRealtime() - firstTimeout) > 30000) {
                updateServiceStatus(new ServiceStatus(serviceUrl.getClassId(), getServiceType(), false, String.format(Locale.getDefault(), "%s(%s)", str, Integer.valueOf(i))));
            }
        }
    }

    private void onReqSuccess() {
        firstTimeout = 0L;
    }

    private void startDownload(XHDownloadOkHttpProxy xHDownloadOkHttpProxy, boolean z, FileServiceCallback.Download download) {
        if (download != null) {
            download.beforeStart(z, xHDownloadOkHttpProxy);
        }
        if (xHDownloadOkHttpProxy != null) {
            if (z) {
                SingleDownloadSecurityConfig singleDownloadSecurityConfig = xHDownloadOkHttpProxy.getSingleDownloadSecurityConfig();
                if (singleDownloadSecurityConfig == null) {
                    singleDownloadSecurityConfig = new SingleDownloadSecurityConfig();
                }
                singleDownloadSecurityConfig.setUrlRemoteType(2);
                xHDownloadOkHttpProxy.setSingleDownloadSecurityConfig(singleDownloadSecurityConfig);
            }
            xHDownloadOkHttpProxy.request();
            return;
        }
        ServiceLog.e("FileService", "proxy is null 请检查");
        if (download != null) {
            download.failed(ServiceError.REQUEST_PARAM_ERROR.getErrorCode(), ServiceError.REQUEST_PARAM_ERROR.getErrorMsg() + " proxy is null 请检查");
        }
    }

    @Override
    protected void checkStatus(final ServiceUrl serviceUrl, final ServiceCallback.ServerCheck serverCheck) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        int classId = serviceUrl.getClassId();
        String str = Environment.getExternalStorageDirectory() + File.separator + classId + "_check.xh";
        XHFileUtil.deleteFile(str);
        String domainOrIp = serviceUrl.getDomainOrIp();
        final ServiceStatus serviceStatus = new ServiceStatus(classId, getServiceType());
        serviceStatus.setServiceAddress(new ServiceAddress(domainOrIp, serviceUrl.getMicroUrl("")));
        if (TextUtils.isEmpty(domainOrIp)) {
            ServiceLog.w("FileService", "未获取到可用的盒子地址");
            serverCheck.onFinish(serviceStatus.setEnable(false).setMessage("未获取到可用的盒子地址"));
            return;
        }
        ((XHDownloadOkHttpProxy) ((XHDownloadOkHttpProxy) ((XHDownloadOkHttpProxy) download(domainOrIp + File.separator + "check.xh", str).setDownloadAgainWhenFail(false).tag((Class<? super Class>) AllowUploadNetworkError.class, (Class) new AllowUploadNetworkError(false))).setTimeout(getServiceConfig().getTimeoutMillis())).setCallback(new XHRequestCallBack.XHDownloadCallBack() {
            @Override
            public void failed(int i, String str2) {
                if (serviceUrl.nextMicro()) {
                    FileService.this.checkStatus(serviceUrl, serverCheck);
                } else {
                    serverCheck.onFinish(serviceStatus.setEnable(false).setMessage(String.format(Locale.getDefault(), "%s(%s)", str2, Integer.valueOf(i))));
                }
            }

            @Override
            public void success(String str2) throws JSONException {
                String file2String = XHFileUtil.readFile2String(str2, "utf-8");
                String str3 = "从文件盒子 下载检查文件内容 : " + file2String;
                ServiceLog.i("FileService", str3);
                boolean z = true;
                if ("xh".equals(file2String)) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    ServiceLog.i("FileService", String.format("从文件盒子 下载检查文件内容ok 耗时: %s ms", Long.valueOf(jCurrentTimeMillis2)));
                    ServiceBury.buryFileServiceCheckTime(jCurrentTimeMillis2);
                } else {
                    str3 = "从文件盒子 下载检查文件内容错误: " + file2String;
                    ServiceLog.e("FileService", str3);
                    z = false;
                }
                serverCheck.onFinish(serviceStatus.setEnable(z).setMessage(str3));
            }
        })).request();
    }

    @Override
    public void download(final FileServiceStatus.DownRequest downRequest, final FileServiceCallback.Download download) {
        String strBuildGetRequest;
        int classId = downRequest.getClassId();
        final boolean zHasFlag = downRequest.hasFlag(1);
        final String url = downRequest.getUrl();
        final String savePath = downRequest.getSavePath();
        final ServiceUrl serviceUrl = getServiceUrl(classId);
        String microUrl = serviceUrl.getMicroUrl("/box/file");
        boolean z = isServerEnable(classId) && !TextUtils.isEmpty(microUrl);
        if (z) {
            ServiceLog.i("FileService", "当前文件盒子服务可用~");
            HashMap map = new HashMap();
            map.put("url", Base64.encodeToString(url.getBytes(), 0));
            map.put("md5", downRequest.getMd5());
            map.put("type", String.valueOf(downRequest.getType()));
            map.put("tag", downRequest.getTag());
            strBuildGetRequest = ServiceUtil.buildGetRequest(microUrl, map);
        } else {
            ServiceLog.e("FileService", "当前文件盒子不可用!");
            if (zHasFlag) {
                ServiceLog.e("FileService", "该此请求仅从盒子下载! 直接返回失败。");
                if (download != null) {
                    download.failed(ServiceError.ONLY_BOX.getErrorCode(), ServiceError.ONLY_BOX.getErrorMsg());
                    return;
                }
                return;
            }
            strBuildGetRequest = url;
        }
        ServiceLog.i("FileService", String.format("准备下载 %s(%s): ", strBuildGetRequest, savePath));
        final boolean z2 = z;
        startDownload((XHDownloadOkHttpProxy) download(strBuildGetRequest, savePath).setDownloadAgainWhenFail(!z).setCallback(new XHRequestCallBack.XHDownloadCallBack() {
            @Override
            public void failed(int i, String str) {
                FileService.this.onReqFailed(serviceUrl, i, str);
                if (zHasFlag) {
                    ServiceLog.e("FileService", String.format("向文件盒子请求下载失败(%s)%s", Integer.valueOf(ServiceError.ONLY_BOX.getErrorCode()), ServiceError.ONLY_BOX.getErrorMsg()));
                    FileServiceCallback.Download download2 = download;
                    if (download2 != null) {
                        download2.failed(i, str);
                        return;
                    }
                    return;
                }
                if (!z2) {
                    ServiceLog.e("FileService", String.format("直接从外网下载失败(%s)%s", Integer.valueOf(i), str));
                    FileServiceCallback.Download download3 = download;
                    if (download3 != null) {
                        download3.failed(i, str);
                        return;
                    }
                    return;
                }
                if (downRequest.isAutoRetry() && i != 107001301) {
                    ServiceLog.e("FileService", String.format("向文件盒子请求下载失败, 尝试从外网下载(%s)%s", Integer.valueOf(i), str));
                    FileService fileService = FileService.this;
                    fileService.startDownload(((XHDownloadOkHttpProxy) fileService.download(url, savePath).setCallback(download)).setDownloadAgainWhenFail(true), false, download);
                } else {
                    ServiceLog.e("FileService", String.format("文件盒子下载失败, 并且不需要重试(%s)%s", Integer.valueOf(i), str));
                    FileServiceCallback.Download download4 = download;
                    if (download4 != null) {
                        download4.failed(i, str);
                    }
                }
            }

            @Override
            public void onProgress(int i, double d, double d2, String str) {
                super.onProgress(i, d, d2, str);
                FileServiceCallback.Download download2 = download;
                if (download2 != null) {
                    download2.onProgress(i, d, d2, str);
                }
            }

            @Override
            public void success(String str) {
                FileService.this.onReqSuccess();
                ServiceLog.i("FileService", "文件下载成功 ： " + str);
                FileServiceCallback.Download download2 = download;
                if (download2 != null) {
                    download2.success(str);
                }
            }

            @Override
            public void successInner(Response response) {
                FileService.this.onReqSuccess();
                StringBuilder sb = new StringBuilder();
                sb.append("文件缓存成功 ： ");
                sb.append((response == null ? "没有数据" : response).toString());
                ServiceLog.i("FileService", sb.toString());
                super.successInner(response);
                FileServiceCallback.Download download2 = download;
                if (download2 != null) {
                    download2.successInner(response);
                }
            }
        }), z, download);
    }

    @Override
    protected void init(ServiceConfig serviceConfig) {
        serviceConfig.updateLoaderIfNull(new ServiceLoader(new FileStatusLoader()));
    }

    @Override
    public void reqDownloadUrl(FileServiceStatus.TransformRequest transformRequest, final FileServiceCallback.Transform transform) {
        int classId = transformRequest.getClassId();
        if (!isServerEnable(classId)) {
            ServiceLog.e("FileService", "当前文件盒子不可用 直接返回原始地址");
            transform.onError(ServiceError.SERVER_DISABLE.getErrorCode(), ServiceError.SERVER_DISABLE.getErrorMsg());
            return;
        }
        final ServiceUrl serviceUrl = getServiceUrl(classId);
        String microUrl = serviceUrl.getMicroUrl("/api/v2/box/download");
        if (!TextUtils.isEmpty(microUrl)) {
            ((XHRequestOkHttpProxy) post(microUrl).setRequestBody(XmJsonUtil.objToJson(transformRequest)).setCallback(new XHRequestCallBack.HttpCallBack<String>() {
                @Override
                public void failed(int i, String str) {
                    String str2 = String.format("向文件盒子 请求下载地址失败，直接返回原始地址(%s)%s\n%s", Integer.valueOf(i), str, getBusinessErrorMsg());
                    ServiceLog.e("FileService", str2);
                    FileService.this.onReqFailed(serviceUrl, i, str2);
                    transform.onError(i, str);
                }

                @Override
                public void success(String str) {
                    ServiceLog.i("FileService", "文件盒子返回 ： " + str);
                    FileService.this.onReqSuccess();
                    FileServiceStatus.TransformResponse transformResponse = (FileServiceStatus.TransformResponse) XmJsonUtil.parseJson(str, FileServiceStatus.TransformResponse.class);
                    if (transformResponse == null || TextUtils.isEmpty(transformResponse.getUrl())) {
                        transform.onError(ServiceError.RESPONSE_NULL.getErrorCode(), ServiceError.RESPONSE_NULL.getErrorMsg());
                        return;
                    }
                    if (transformResponse.needWaiting()) {
                        transform.onWaiting(transformResponse);
                    } else if (transformResponse.boxDownloadEnable()) {
                        transform.localDownload(transformResponse);
                    } else {
                        transform.remoteDownload(transformResponse);
                    }
                }
            })).request();
        } else {
            ServiceLog.e("FileService", "当前文件盒子地址为空");
            transform.onError(ServiceError.NO_SERVER_URL.getErrorCode(), ServiceError.NO_SERVER_URL.getErrorMsg());
        }
    }

    @Override
    @Deprecated
    public void reqDownloadUrlList(List<FileServiceStatus.TransformRequest> list, int i, final FileServiceCallback.MultiTransform multiTransform) throws JSONException {
        final ArrayList arrayList = new ArrayList();
        Iterator<FileServiceStatus.TransformRequest> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getUrl());
        }
        if (list.isEmpty()) {
            ServiceLog.e("FileService", "请求参数错误 : requests.isEmpty");
            multiTransform.onError(ServiceError.REQUEST_PARAM_ERROR.getErrorCode(), ServiceError.REQUEST_PARAM_ERROR.getErrorMsg(), arrayList);
            return;
        }
        if (!isServerEnable(i)) {
            ServiceLog.e("FileService", "当前文件盒子不可用 直接返回原始地址");
            multiTransform.onError(ServiceError.SERVER_DISABLE.getErrorCode(), ServiceError.SERVER_DISABLE.getErrorMsg(), arrayList);
            return;
        }
        final ServiceUrl serviceUrl = getServiceUrl(i);
        CPVDUser user = XmData.getUser();
        Object[] objArr = new Object[1];
        objArr[0] = Long.valueOf(user != null ? user.getUserId() : 0L);
        String microUrl = serviceUrl.getMicroUrl(String.format("/api/v1/box/server/%s/download", objArr));
        if (TextUtils.isEmpty(microUrl)) {
            ServiceLog.e("FileService", "当前文件盒子地址为空");
            multiTransform.onError(ServiceError.NO_SERVER_URL.getErrorCode(), ServiceError.NO_SERVER_URL.getErrorMsg(), arrayList);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request", XmJsonUtil.toJsonArray(list));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        ((XHRequestOkHttpProxy) post(microUrl).setRequestBody(XmJsonUtil.objToJson(jSONObject)).setCallback(new XHRequestCallBack.HttpCallBack<String>() {
            @Override
            public void failed(int i2, String str) {
                String str2 = String.format("向文件盒子 请求下载地址失败，直接返回原始地址(%s)%s\n%s", Integer.valueOf(i2), str, getBusinessErrorMsg());
                ServiceLog.e("FileService", str2);
                FileService.this.onReqFailed(serviceUrl, i2, str2);
                multiTransform.onError(i2, str, arrayList);
            }

            @Override
            public void success(String str) {
                List jsonToList;
                ServiceLog.i("FileService", "文件盒子返回 ： " + str);
                FileService.this.onReqSuccess();
                ArrayList arrayList2 = new ArrayList();
                if (!TextUtils.isEmpty(str) && (jsonToList = XmJsonUtil.parseJsonToList(str, new TypeToken<List<FileServiceStatus.TransformResponse>>() {
                }.getType())) != null) {
                    Iterator it2 = jsonToList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((FileServiceStatus.TransformResponse) it2.next()).getUrl());
                    }
                }
                if (!arrayList2.isEmpty()) {
                    multiTransform.onSuccess(arrayList2);
                } else {
                    ServiceLog.i("FileService", "文件盒子返回 空内容!!!");
                    multiTransform.onError(ServiceError.RESPONSE_NULL.getErrorCode(), ServiceError.RESPONSE_NULL.getErrorMsg(), arrayList);
                }
            }
        })).request();
    }

    @Override
    public void upload(FileServiceStatus.UploadRequest uploadRequest, final FileServiceCallback.Upload upload) throws NoSuchAlgorithmException, IOException {
        int classId = uploadRequest.getClassId();
        if (!isServerEnable(classId)) {
            ServiceLog.e("FileService", "当前文件盒子不可用 直接返回原始地址");
            upload.failed(ServiceError.SERVER_DISABLE.getErrorCode(), ServiceError.SERVER_DISABLE.getErrorMsg());
            return;
        }
        final ServiceUrl serviceUrl = getServiceUrl(classId);
        String microUrl = serviceUrl.getMicroUrl("/api/v2/box/upload");
        if (TextUtils.isEmpty(microUrl)) {
            ServiceLog.e("FileService", "当前文件盒子地址为空");
            upload.failed(ServiceError.NO_SERVER_URL.getErrorCode(), ServiceError.NO_SERVER_URL.getErrorMsg());
            return;
        }
        String localPath = uploadRequest.getLocalPath();
        HashMap map = new HashMap();
        map.put("AppId", uploadRequest.getAppId());
        String md5 = uploadRequest.getMd5();
        if (TextUtils.isEmpty(md5)) {
            md5 = ServiceUtil.getMD5(new File(localPath));
        }
        map.put("XueHai-MD5", md5);
        map.put("Type", String.valueOf(uploadRequest.getType()));
        if (TextUtils.isEmpty(uploadRequest.getTag())) {
            map.put("Tag", "unKnow");
        } else {
            map.put("Tag", uploadRequest.getTag());
        }
        if (!TextUtils.isEmpty(uploadRequest.getFolder())) {
            map.put("Folder", uploadRequest.getFolder());
        }
        map.put("SyncWaitTime", String.valueOf(uploadRequest.getSyncWaitTime()));
        map.put("SyncType", String.valueOf(uploadRequest.getSyncType()));
        ((UploadOkHttp) upload(microUrl, localPath, new ServiceCallback.Request() {
            @Override
            public void onError(int i, String str) {
                ServiceLog.e("FileService", String.format("上传文件到文件盒子失败:%s(%s)", Integer.valueOf(i), str));
                FileService.this.onReqFailed(serviceUrl, i, str);
                upload.failed(i, str);
            }

            @Override
            public void onSuccess(String str) {
                FileService.this.onReqSuccess();
                ServiceLog.i("FileService", String.format("上传文件到盒子文件服务: %s", str));
                FileServiceStatus.UploadResponse uploadResponse = (FileServiceStatus.UploadResponse) XmJsonUtil.parseJson(str, FileServiceStatus.UploadResponse.class);
                if (uploadResponse == null) {
                    upload.failed(ServiceError.RESPONSE_NULL.getErrorCode(), ServiceError.RESPONSE_NULL.getErrorMsg());
                    return;
                }
                if (!uploadResponse.checkStatus()) {
                    upload.failed(uploadResponse.getCode(), uploadResponse.getCodeDesc());
                    return;
                }
                if (uploadResponse.checkCode()) {
                    upload.success(uploadResponse);
                } else if (uploadResponse.remoteFailed()) {
                    upload.remoteFailed(uploadResponse);
                } else {
                    upload.failed(uploadResponse.getCode(), uploadResponse.getCodeDesc());
                }
            }
        }).setHeaders((Map<String, Object>) map)).request();
    }
}
