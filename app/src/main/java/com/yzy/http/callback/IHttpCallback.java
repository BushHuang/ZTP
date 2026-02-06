package com.yzy.http.callback;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0007H&¨\u0006\r"}, d2 = {"Lcom/yzy/http/callback/IHttpCallback;", "", "callFailure", "", "code", "", "httpMsg", "", "bussMsg", "onSuccessData", "result", "parseResponse", "response", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IHttpCallback {
    void callFailure(int code, String httpMsg, String bussMsg);

    void onSuccessData(String result);

    void parseResponse(String response);
}
