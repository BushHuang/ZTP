package com.yzy.http.callback;

import com.xh.xhcore.common.http.strategy.xh.request.XHRequestOkHttpProxy;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.impl.HttpCallbackImpl;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import okhttp3.Interceptor;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H&J\u001c\u0010\u0002\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0007H&J\u001a\u0010\b\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H&J\u001c\u0010\b\u001a\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0007H&J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\rH&J\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0004H&J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0018\u0010\u0013\u001a\u00020\u00002\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H&J\u0012\u0010\u0017\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0001H&J\u0010\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0012H&J\u0012\u0010\u001a\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0004H&J\u0010\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!H&J\u0012\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u0012H&¨\u0006$"}, d2 = {"Lcom/yzy/http/callback/IHttpApiRequest;", "", "addHeaders", "key", "", "value", "headers", "", "addParams", "params", "call", "Lcom/xh/xhcore/common/http/strategy/xh/request/XHRequestOkHttpProxy;", "callback", "Lcom/yzy/http/impl/HttpCallbackImpl;", "setApiPath", "api", "setExchangeToMainThread", "exchangeToMainThread", "", "setInterceptors", "interceptors", "", "Lokhttp3/Interceptor;", "setParams", "setPrintLog", "printLog", "setRequestMethod", "requestMethod", "Lcom/yzy/http/HttpRequestMethod;", "setServerType", "serverType", "setTimeout", "timeout", "", "useGzipRequest", "useGzip", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IHttpApiRequest {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static IHttpApiRequest useGzipRequest$default(IHttpApiRequest iHttpApiRequest, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: useGzipRequest");
            }
            if ((i & 1) != 0) {
                z = true;
            }
            return iHttpApiRequest.useGzipRequest(z);
        }
    }

    IHttpApiRequest addHeaders(String key, Object value);

    IHttpApiRequest addHeaders(Map<String, Object> headers);

    IHttpApiRequest addParams(String key, Object value);

    IHttpApiRequest addParams(Map<String, Object> params);

    XHRequestOkHttpProxy call(HttpCallbackImpl<?> callback);

    IHttpApiRequest setApiPath(String api);

    IHttpApiRequest setExchangeToMainThread(boolean exchangeToMainThread);

    IHttpApiRequest setInterceptors(List<Interceptor> interceptors);

    IHttpApiRequest setParams(Object params);

    IHttpApiRequest setPrintLog(boolean printLog);

    IHttpApiRequest setRequestMethod(HttpRequestMethod requestMethod);

    IHttpApiRequest setServerType(String serverType);

    IHttpApiRequest setTimeout(long timeout);

    IHttpApiRequest useGzipRequest(boolean useGzip);
}
