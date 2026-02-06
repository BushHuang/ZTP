package com.xh.response.libcommon.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/xh/response/libcommon/exception/CustomException;", "Ljava/lang/Exception;", "customMsg", "", "(Ljava/lang/String;)V", "getCustomMsg", "()Ljava/lang/String;", "showMsg", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class CustomException extends Exception {
    private final String customMsg;

    public CustomException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public CustomException(String str) {
        this.customMsg = str;
    }

    public CustomException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public final String getCustomMsg() {
        return this.customMsg;
    }

    public String showMsg() {
        return this.customMsg;
    }
}
