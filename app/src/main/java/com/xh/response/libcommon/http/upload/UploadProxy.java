package com.xh.response.libcommon.http.upload;

import com.xh.response.libcommon.http.OnBaseDownloadAndUploadCallback;
import com.xh.response.libcommon.http.upload.UploadProxy;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xh.xhcore.common.http.strategy.xh.upload.XHUploadOkHttpProxy;
import com.xh.xhcore.common.http.strategy.xh.upload.XHUploadProxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JD\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007JH\u0010\u0010\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xh/response/libcommon/http/upload/UploadProxy;", "", "()V", "TAG", "", "upload", "", "localFilePath", "url", "jsonParams", "aliYunExtraPath", "", "isExchangeToMainThread", "", "callback", "Lcom/xh/response/libcommon/http/upload/UploadProxy$OnUploadCallback;", "uploadForBatch", "localFilePaths", "OnUploadCallback", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UploadProxy {
    public static final UploadProxy INSTANCE = new UploadProxy();
    private static final String TAG = "UploadProxy";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/xh/response/libcommon/http/upload/UploadProxy$OnUploadCallback;", "Lcom/xh/response/libcommon/http/OnBaseDownloadAndUploadCallback;", "success", "", "reqId", "", "url", "", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface OnUploadCallback extends OnBaseDownloadAndUploadCallback {
        void success(int reqId, String url);
    }

    private UploadProxy() {
    }

    @JvmStatic
    public static final void upload(String localFilePath, String url, String jsonParams, List<String> aliYunExtraPath, boolean isExchangeToMainThread, final OnUploadCallback callback) {
        Intrinsics.checkNotNullParameter(localFilePath, "localFilePath");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(aliYunExtraPath, "aliYunExtraPath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XHUploadOkHttpProxy xHUploadOkHttpProxyCreateOkHttp = XHUploadProxy.createOkHttp();
        xHUploadOkHttpProxyCreateOkHttp.setUrl(url);
        xHUploadOkHttpProxyCreateOkHttp.setLocalPath(localFilePath);
        xHUploadOkHttpProxyCreateOkHttp.setRequestJsonParams(jsonParams);
        xHUploadOkHttpProxyCreateOkHttp.setExchangeToMainThread(isExchangeToMainThread);
        xHUploadOkHttpProxyCreateOkHttp.setAliyunExtraPath(aliYunExtraPath);
        xHUploadOkHttpProxyCreateOkHttp.setCallback(new XHRequestCallBack.XHUploadCallBack() {
            @Override
            public void failed(int code, String msg) {
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "UploadProxy", "单文件上传失败，code-->" + code + "，msg-->" + ((Object) msg), null, 4, null);
                callback.failed(code, msg);
            }

            @Override
            public void onProgress(int id, double total, double now, String jsonParam) {
                callback.onProgress(id, total, now, jsonParam);
            }

            @Override
            public void success(int reqId, String filePath) {
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "UploadProxy", Intrinsics.stringPlus("单文件上传成功，url-->", filePath), null, 4, null);
                UploadProxy.OnUploadCallback onUploadCallback = callback;
                if (filePath == null) {
                    filePath = "";
                }
                onUploadCallback.success(reqId, filePath);
            }
        });
        xHUploadOkHttpProxyCreateOkHttp.request();
    }

    public static void upload$default(String str, String str2, String str3, List list, boolean z, OnUploadCallback onUploadCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        upload(str, str2, str3, list, (i & 16) != 0 ? true : z, onUploadCallback);
    }

    public static void uploadForBatch$default(UploadProxy uploadProxy, List list, String str, String str2, List list2, boolean z, OnUploadCallback onUploadCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        uploadProxy.uploadForBatch(list, str, str2, list2, (i & 16) != 0 ? false : z, onUploadCallback);
    }

    public final void uploadForBatch(List<String> localFilePaths, String url, String jsonParams, List<String> aliYunExtraPath, boolean isExchangeToMainThread, final OnUploadCallback callback) {
        Intrinsics.checkNotNullParameter(localFilePaths, "localFilePaths");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(aliYunExtraPath, "aliYunExtraPath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XHUploadOkHttpProxy xHUploadOkHttpProxyCreateOkHttp = XHUploadProxy.createOkHttp();
        xHUploadOkHttpProxyCreateOkHttp.setUrl(url);
        Object[] array = localFilePaths.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        xHUploadOkHttpProxyCreateOkHttp.setLocalPaths((String[]) array);
        xHUploadOkHttpProxyCreateOkHttp.setRequestJsonParams(jsonParams);
        xHUploadOkHttpProxyCreateOkHttp.setExchangeToMainThread(isExchangeToMainThread);
        xHUploadOkHttpProxyCreateOkHttp.setAliyunExtraPath(aliYunExtraPath);
        xHUploadOkHttpProxyCreateOkHttp.setCallback(new XHRequestCallBack.XHUploadCallBack() {
            @Override
            public void failed(int code, String msg) {
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "UploadProxy", "文件批量上传失败，code-->" + code + "，msg-->" + ((Object) msg), null, 4, null);
                callback.failed(code, msg);
            }

            @Override
            public void onProgress(int id, double total, double now, String jsonParam) {
                callback.onProgress(id, total, now, jsonParam);
            }

            @Override
            public void success(int reqId, String filePath) {
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "UploadProxy", Intrinsics.stringPlus("文件批量上传成功，url-->", filePath), null, 4, null);
                UploadProxy.OnUploadCallback onUploadCallback = callback;
                if (filePath == null) {
                    filePath = "";
                }
                onUploadCallback.success(reqId, filePath);
            }
        });
        xHUploadOkHttpProxyCreateOkHttp.request();
    }
}
