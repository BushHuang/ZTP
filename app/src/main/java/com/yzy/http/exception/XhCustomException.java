package com.yzy.http.exception;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0004H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/yzy/http/exception/XhCustomException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "msg", "", "(Ljava/lang/String;)V", "getShowMsg", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class XhCustomException extends Exception {
    private final String msg;

    public XhCustomException(String str) {
        super(str);
        this.msg = str;
    }

    public String getShowMsg() {
        String str = this.msg;
        return str == null ? "未知异常" : str;
    }
}
