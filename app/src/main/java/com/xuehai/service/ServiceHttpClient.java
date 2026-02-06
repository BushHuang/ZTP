package com.xuehai.service;

import com.xh.xhcore.common.http.strategy.okhttp.HttpDetailCollector;
import com.xh.xhcore.common.http.strategy.okhttp.callback.BaseCallback;
import com.xh.xhcore.common.http.strategy.okhttp.upload.UploadOkHttp;
import com.xh.xhcore.common.http.strategy.xh.download.XHDownloadOkHttpProxy;
import com.xh.xhcore.common.http.strategy.xh.download.XHDownloadProxy;
import com.xh.xhcore.common.http.strategy.xh.request.XHRequestOkHttpProxy;
import com.xh.xhcore.common.http.strategy.xh.request.XHRequestProxy;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xh.xhcore.common.util.XmJsonUtil;
import com.xuehai.service.ServiceCallback;
import com.xuehai.service.log.ServiceLog;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Response;
import org.json.JSONObject;

public class ServiceHttpClient {
    private static final String TAG = "BasketRequest";

    private class RestfulError {
        private int code;
        private String description;
        private String errors;
        private String msg;
        private String traceId;

        private RestfulError() {
        }

        public int getCode() {
            return this.code;
        }

        public String getDescription() {
            return this.description;
        }

        public String getErrors() {
            return this.errors;
        }

        public String getMsg() {
            return this.msg;
        }

        public String getTraceId() {
            return this.traceId;
        }

        public void setCode(int i) {
            this.code = i;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setErrors(String str) {
            this.errors = str;
        }

        public void setMsg(String str) {
            this.msg = str;
        }

        public void setTraceId(String str) {
            this.traceId = str;
        }
    }

    private static void dealRESFul(String str, int i, String str2, String str3, ServiceCallback.Request request) {
        ServiceLog.d("BasketRequest", String.format("receiver json : %s \n %s", str, str2));
        if (!isSuccess(i)) {
            RestfulError restfulError = (RestfulError) XmJsonUtil.parseJson(str2, RestfulError.class);
            if (restfulError != null) {
                request.onError(i, restfulError.getMsg());
                return;
            } else {
                request.onError(i, str3);
                return;
            }
        }
        if (XHStringUtil.isEmpty(str2) || str2.equalsIgnoreCase("null")) {
            str2 = null;
        } else {
            try {
                str2 = new JSONObject(str2).optString("httpResponse", str2);
            } catch (Exception unused) {
                ServiceLog.e("BasketRequest", "不包含: httpResponse 直接返回原格式");
            }
        }
        if (request != null) {
            request.onSuccess(str2);
        }
    }

    public static XHDownloadOkHttpProxy download(String str, String str2) {
        return ((XHDownloadOkHttpProxy) XHDownloadProxy.createOkHttp().setUrl(str)).setSavePath(str2);
    }

    private static boolean isSuccess(int i) {
        return i >= 200 && i < 300;
    }

    public static XHRequestOkHttpProxy request(String str) {
        return (XHRequestOkHttpProxy) XHRequestProxy.createOkHttp().setUrl(str);
    }

    public static UploadOkHttp upload(final String str, String str2, final ServiceCallback.Request request) {
        return (UploadOkHttp) ((UploadOkHttp) new UploadOkHttp().setUrl(str)).setFile(str2).setCallback(new BaseCallback() {
            @Override
            public void onFailure(Call call, IOException iOException) {
                super.onFailure(call, iOException);
                request.onError(ServiceError.REQUEST_ERROR.getErrorCode(), "文件上传: " + iOException.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                super.onResponse(call, response);
                ServiceHttpClient.dealRESFul(str, response.code(), response.body() != null ? HttpDetailCollector.getResponseBodyStringBuilder(response.headers(), response.body()).toString() : "", response.message(), request);
            }
        });
    }
}
