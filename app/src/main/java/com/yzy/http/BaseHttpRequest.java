package com.yzy.http;

import com.yzy.http.callback.IHttpApiRequest;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/yzy/http/BaseHttpRequest;", "", "()V", "getApiRequest", "Lcom/yzy/http/callback/IHttpApiRequest;", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class BaseHttpRequest {
    public IHttpApiRequest getApiRequest() {
        return HttpRequestHelper.INSTANCE.createHttpApiRequest();
    }
}
