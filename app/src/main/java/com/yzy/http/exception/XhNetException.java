package com.yzy.http.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/yzy/http/exception/XhNetException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "failBean", "Lcom/yzy/http/exception/RequestFailBean;", "(Lcom/yzy/http/exception/RequestFailBean;)V", "getFailBean", "()Lcom/yzy/http/exception/RequestFailBean;", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class XhNetException extends Exception {
    private final RequestFailBean failBean;

    public XhNetException(RequestFailBean requestFailBean) {
        Intrinsics.checkNotNullParameter(requestFailBean, "failBean");
        this.failBean = requestFailBean;
    }

    public final RequestFailBean getFailBean() {
        return this.failBean;
    }
}
