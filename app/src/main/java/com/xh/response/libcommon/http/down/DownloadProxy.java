package com.xh.response.libcommon.http.down;

import android.text.TextUtils;
import com.xh.response.libcommon.http.OnBaseDownloadAndUploadCallback;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xh.xhcore.common.http.strategy.xh.download.XHDownloadOkHttpProxy;
import com.xh.xhcore.common.http.strategy.xh.download.XHDownloadProxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J@\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/xh/response/libcommon/http/down/DownloadProxy;", "", "()V", "TAG", "", "download", "", "saveDir", "url", "jsonParam", "exchangeToMainThread", "", "callback", "Lcom/xh/response/libcommon/http/down/DownloadProxy$OnDownloadCallback;", "downloadForBatch", "batchDownloadUrl", "urls", "", "isExchangeToMainThread", "OnDownloadCallback", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DownloadProxy {
    public static final DownloadProxy INSTANCE = new DownloadProxy();
    private static final String TAG = "DownloadProxy";

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/xh/response/libcommon/http/down/DownloadProxy$OnDownloadCallback;", "Lcom/xh/response/libcommon/http/OnBaseDownloadAndUploadCallback;", "success", "", "savePath", "", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface OnDownloadCallback extends OnBaseDownloadAndUploadCallback {
        void success(String savePath);
    }

    private DownloadProxy() {
    }

    @JvmStatic
    public static final void download(final String saveDir, final String url, String jsonParam, boolean exchangeToMainThread, final OnDownloadCallback callback) {
        Intrinsics.checkNotNullParameter(saveDir, "saveDir");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (TextUtils.isEmpty(url)) {
            LogUtils.Companion.e$default(LogUtils.INSTANCE, "DownloadProxy", "文件下载失败：没有可下载的url", null, 4, null);
            callback.failed(10001, "没有可下载的url");
            return;
        }
        XHDownloadOkHttpProxy xHDownloadOkHttpProxyCreateOkHttp = XHDownloadProxy.createOkHttp();
        xHDownloadOkHttpProxyCreateOkHttp.setUrl(url);
        xHDownloadOkHttpProxyCreateOkHttp.setSavePath(saveDir);
        xHDownloadOkHttpProxyCreateOkHttp.setRequestJsonParams(jsonParam);
        xHDownloadOkHttpProxyCreateOkHttp.setExchangeToMainThread(exchangeToMainThread);
        xHDownloadOkHttpProxyCreateOkHttp.setDownloadAgainWhenFail(true);
        xHDownloadOkHttpProxyCreateOkHttp.setCallback(new XHRequestCallBack.XHDownloadCallBack() {
            @Override
            public void failed(int code, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                LogUtils.Companion.e$default(LogUtils.INSTANCE, "DownloadProxy", "文件下载失败：code-->" + code + "，msg-->" + msg + "，url-->" + url, null, 4, null);
                callback.failed(code, msg);
            }

            @Override
            public void success(String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                if (TextUtils.isEmpty(savePath)) {
                    savePath = saveDir;
                }
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "DownloadProxy", "文件下载成功：localFilePath-->" + savePath + "，url-->" + url, null, 4, null);
                callback.success(savePath);
            }
        });
        xHDownloadOkHttpProxyCreateOkHttp.request();
    }

    public static void download$default(String str, String str2, String str3, boolean z, OnDownloadCallback onDownloadCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            z = true;
        }
        download(str, str2, str3, z, onDownloadCallback);
    }

    @JvmStatic
    public static final void downloadForBatch(String batchDownloadUrl, final String saveDir, List<String> urls, String jsonParam, boolean isExchangeToMainThread, final OnDownloadCallback callback) {
        Intrinsics.checkNotNullParameter(batchDownloadUrl, "batchDownloadUrl");
        Intrinsics.checkNotNullParameter(saveDir, "saveDir");
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(jsonParam, "jsonParam");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (urls.isEmpty()) {
            LogUtils.Companion.e$default(LogUtils.INSTANCE, "DownloadProxy", "批量下载失败：没有可下载的url", null, 4, null);
            callback.failed(10001, "没有可下载的url");
            return;
        }
        XHDownloadOkHttpProxy xHDownloadOkHttpProxyCreateOkHttp = XHDownloadProxy.createOkHttp();
        xHDownloadOkHttpProxyCreateOkHttp.setBatchDownloadUrl(batchDownloadUrl);
        xHDownloadOkHttpProxyCreateOkHttp.setSavePath(saveDir);
        Object[] array = urls.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        xHDownloadOkHttpProxyCreateOkHttp.setUrls((String[]) array);
        xHDownloadOkHttpProxyCreateOkHttp.setRequestJsonParams(jsonParam);
        xHDownloadOkHttpProxyCreateOkHttp.setExchangeToMainThread(isExchangeToMainThread);
        xHDownloadOkHttpProxyCreateOkHttp.setCallback(new XHRequestCallBack.XHDownloadCallBack() {
            @Override
            public void failed(int code, String msg) {
                LogUtils.Companion.e$default(LogUtils.INSTANCE, "DownloadProxy", "批量下载失败：code-->" + code + "，msg-->" + ((Object) msg), null, 4, null);
                callback.failed(code, msg);
            }

            @Override
            public void onProgress(int id, double total, double now, String jsonParam2) {
                callback.onProgress(id, total, now, jsonParam2);
            }

            @Override
            public void success(String savePath) {
                if (savePath == null || TextUtils.isEmpty(savePath)) {
                    savePath = saveDir;
                }
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "DownloadProxy", Intrinsics.stringPlus("批量下载成功：localFilePath-->", savePath), null, 4, null);
                callback.success(savePath);
            }
        });
        xHDownloadOkHttpProxyCreateOkHttp.request();
    }
}
