package com.yzy.http;

import com.yzy.http.callback.IHttpApiRequest;
import com.yzy.http.impl.HttpApiRequestImpl;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/yzy/http/HttpRequestHelper;", "", "()V", "printLog", "", "getPrintLog", "()Z", "setPrintLog", "(Z)V", "createHttpApiRequest", "Lcom/yzy/http/callback/IHttpApiRequest;", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HttpRequestHelper {
    public static final HttpRequestHelper INSTANCE = new HttpRequestHelper();
    private static boolean printLog;

    private HttpRequestHelper() {
    }

    public final IHttpApiRequest createHttpApiRequest() {
        return new HttpApiRequestImpl();
    }

    public final boolean getPrintLog() {
        return printLog;
    }

    public final void setPrintLog(boolean z) {
        printLog = z;
    }
}
