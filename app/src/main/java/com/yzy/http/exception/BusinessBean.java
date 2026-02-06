package com.yzy.http.exception;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/yzy/http/exception/BusinessBean;", "", "()V", "code", "", "getCode", "()Ljava/lang/Long;", "setCode", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "msg", "", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "getShowMsg", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class BusinessBean {
    private Long code;
    private String msg;

    public final Long getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public String getShowMsg() {
        return this.msg;
    }

    public final void setCode(Long l) {
        this.code = l;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }
}
