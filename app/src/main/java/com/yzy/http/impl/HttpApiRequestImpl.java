package com.yzy.http.impl;

import com.google.gson.Gson;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xh.xhcore.common.http.strategy.okhttp.interceptors.GzipRequestInterceptor;
import com.xh.xhcore.common.http.strategy.xh.request.XHRequestOkHttpProxy;
import com.yzy.http.HttpRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import com.yzy.http.callback.IHttpCallback;
import com.yzy.http.exception.ApiPathNullException;
import com.yzy.http.exception.ParamsDoubleTypeException;
import com.yzy.http.exception.QueryParamException;
import com.yzy.http.exception.RequestMethodNullException;
import com.yzy.http.interceptor.LoggerInterceptor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0016\u0018\u0000 /2\u00020\u0001:\u0002/0B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u000eH\u0016J\u001c\u0010\u0018\u001a\u00020\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u001a\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u000eH\u0016J\u001c\u0010\u001b\u001a\u00020\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0016\u0010\u001c\u001a\u00020\u001d2\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0002J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u0004H\u0016J\u0012\u0010%\u001a\u00020 2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010&\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010'\u001a\u00020\u00012\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016J\u0012\u0010)\u001a\u00020\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010*\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0012\u0010+\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010,\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0004H\u0016J\u0010\u0010-\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010.\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u000bH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/yzy/http/impl/HttpApiRequestImpl;", "Lcom/yzy/http/callback/IHttpApiRequest;", "()V", "apiPath", "", "callback", "Lcom/yzy/http/callback/IHttpCallback;", "customInterceptors", "", "Lokhttp3/Interceptor;", "exchangeToMainThread", "", "headers", "", "", "params", "paramsForJson", "printLog", "requestMethod", "Lcom/yzy/http/HttpRequestMethod;", "serverType", "timeout", "", "useGzip", "addHeaders", "key", "value", "addParams", "call", "Lcom/xh/xhcore/common/http/strategy/xh/request/XHRequestOkHttpProxy;", "Lcom/yzy/http/impl/HttpCallbackImpl;", "clearParams", "", "getInterceptors", "request", "setApiPath", "api", "setCallback", "setExchangeToMainThread", "setInterceptors", "interceptors", "setParams", "setPrintLog", "setRequestMethod", "setServerType", "setTimeout", "useGzipRequest", "Companion", "RequestCallback", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class HttpApiRequestImpl implements IHttpApiRequest {
    private static final long DEFAULT_TIME_OUT = 15000;
    private String apiPath;
    private IHttpCallback callback;
    private List<Interceptor> customInterceptors;
    private boolean exchangeToMainThread;
    private String paramsForJson;
    private final Map<String, Object> headers = new LinkedHashMap();
    private final Map<String, Object> params = new LinkedHashMap();
    private long timeout = 15000;
    private HttpRequestMethod requestMethod = HttpRequestMethod.GET;
    private boolean useGzip = true;
    private boolean printLog = HttpRequestHelper.INSTANCE.getPrintLog();
    private String serverType = "";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"Lcom/yzy/http/impl/HttpApiRequestImpl$RequestCallback;", "Lcom/xh/xhcore/common/http/XHRequestCallBack$HttpCallBack;", "", "(Lcom/yzy/http/impl/HttpApiRequestImpl;)V", "failed", "", "code", "", "msg", "success", "t", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private final class RequestCallback extends XHRequestCallBack.HttpCallBack<String> {
        final HttpApiRequestImpl this$0;

        public RequestCallback(HttpApiRequestImpl httpApiRequestImpl) {
            Intrinsics.checkNotNullParameter(httpApiRequestImpl, "this$0");
            this.this$0 = httpApiRequestImpl;
        }

        @Override
        public void failed(int code, String msg) {
            this.this$0.clearParams();
            IHttpCallback iHttpCallback = this.this$0.callback;
            if (iHttpCallback == null) {
                return;
            }
            iHttpCallback.callFailure(code, msg, getBusinessErrorMsg());
        }

        @Override
        public void success(String t) {
            this.this$0.clearParams();
            IHttpCallback iHttpCallback = this.this$0.callback;
            if (iHttpCallback == null) {
                return;
            }
            iHttpCallback.parseResponse(t);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HttpRequestMethod.values().length];
            iArr[HttpRequestMethod.GET.ordinal()] = 1;
            iArr[HttpRequestMethod.DELETE.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void clearParams() {
        this.apiPath = null;
        this.headers.clear();
        this.params.clear();
        this.paramsForJson = null;
        this.timeout = 15000L;
        this.requestMethod = HttpRequestMethod.GET;
        this.exchangeToMainThread = false;
    }

    private final List<Interceptor> getInterceptors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LoggerInterceptor(this.printLog));
        List<Interceptor> list = this.customInterceptors;
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    private final XHRequestOkHttpProxy request(String apiPath) {
        XHRequestOkHttpProxy businessUrl = ((XHRequestOkHttpProxy) ((XHRequestOkHttpProxy) XHRequestOkHttpProxy.createOkHttp().setHeaders(this.headers)).setInterceptors(getInterceptors()).setMethod(this.requestMethod.getMethod())).setServerType(this.serverType).setBusinessUrl(apiPath);
        Intrinsics.checkNotNullExpressionValue(businessUrl, "createOkHttp()\n         …etBusinessUrl(requestUrl)");
        XHRequestOkHttpProxy xHRequestOkHttpProxy = businessUrl;
        if (this.useGzip) {
            xHRequestOkHttpProxy.setNetworkInterceptor((Interceptor) new GzipRequestInterceptor());
        }
        int i = WhenMappings.$EnumSwitchMapping$0[this.requestMethod.ordinal()];
        if (i == 1 || i == 2) {
            if (!this.params.isEmpty()) {
                for (Map.Entry<String, Object> entry : this.params.entrySet()) {
                    xHRequestOkHttpProxy.addQueryParam(entry.getKey(), entry.getValue().toString());
                }
                if (this.requestMethod == HttpRequestMethod.DELETE) {
                    xHRequestOkHttpProxy.setRequestBody((Object) this.params);
                }
            } else {
                String str = this.paramsForJson;
                if (!(str == null || str.length() == 0)) {
                    throw new QueryParamException("使用【" + this.requestMethod.getMethod() + "】请求时请使用【addParams()】添加参数");
                }
            }
        } else if (!this.params.isEmpty()) {
            xHRequestOkHttpProxy.setRequestBody((Object) this.params);
        } else {
            String str2 = this.paramsForJson;
            if (!(str2 == null || str2.length() == 0)) {
                xHRequestOkHttpProxy.setRequestBody(String.valueOf(this.paramsForJson));
            }
        }
        ((XHRequestOkHttpProxy) ((XHRequestOkHttpProxy) ((XHRequestOkHttpProxy) xHRequestOkHttpProxy.setExchangeToMainThread(this.exchangeToMainThread)).setTimeout(this.timeout)).setCallback(new RequestCallback(this))).request();
        return xHRequestOkHttpProxy;
    }

    private final void setCallback(IHttpCallback callback) {
        this.callback = callback;
    }

    @Override
    public IHttpApiRequest addHeaders(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.headers.put(key, value);
        return this;
    }

    @Override
    public IHttpApiRequest addHeaders(Map<String, Object> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (!headers.isEmpty()) {
            this.headers.putAll(headers);
        }
        return this;
    }

    @Override
    public IHttpApiRequest addParams(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (value != null) {
            this.params.put(key, value);
        }
        return this;
    }

    @Override
    public IHttpApiRequest addParams(Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!params.isEmpty()) {
            this.params.putAll(params);
        }
        return this;
    }

    @Override
    public XHRequestOkHttpProxy call(HttpCallbackImpl<?> callback) {
        setCallback(callback);
        String str = this.apiPath;
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            throw new ApiPathNullException("请求的接口路径不能为空的，请调用【setApiPath()】设置");
        }
        return request(str);
    }

    @Override
    public IHttpApiRequest setApiPath(String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.apiPath = api;
        return this;
    }

    @Override
    public IHttpApiRequest setExchangeToMainThread(boolean exchangeToMainThread) {
        this.exchangeToMainThread = exchangeToMainThread;
        return this;
    }

    @Override
    public IHttpApiRequest setInterceptors(List<Interceptor> interceptors) {
        this.customInterceptors = interceptors;
        return this;
    }

    @Override
    public IHttpApiRequest setParams(Object params) {
        if (!this.params.isEmpty()) {
            throw new ParamsDoubleTypeException("使用【setParams()】设置参数的时候，不能使用【addParams()】设置参数");
        }
        String json = params instanceof String ? (String) params : null;
        if (json == null) {
            json = new Gson().toJson(params);
        }
        this.paramsForJson = json;
        return this;
    }

    @Override
    public IHttpApiRequest setPrintLog(boolean printLog) {
        this.printLog = printLog;
        return this;
    }

    @Override
    public IHttpApiRequest setRequestMethod(HttpRequestMethod requestMethod) {
        if (requestMethod == null) {
            throw new RequestMethodNullException("请求类型不能传Null");
        }
        this.requestMethod = requestMethod;
        return this;
    }

    @Override
    public IHttpApiRequest setServerType(String serverType) {
        Intrinsics.checkNotNullParameter(serverType, "serverType");
        this.serverType = serverType;
        return this;
    }

    @Override
    public IHttpApiRequest setTimeout(long timeout) {
        if (timeout > 0) {
            this.timeout = timeout;
        }
        return this;
    }

    @Override
    public IHttpApiRequest useGzipRequest(boolean useGzip) {
        this.useGzip = useGzip;
        return this;
    }
}
