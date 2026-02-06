package com.xh.response.libcommon.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/xh/response/libcommon/exception/UserErrorException;", "Lcom/xh/response/libcommon/exception/CustomException;", "code", "", "msg", "", "(ILjava/lang/String;)V", "getCode", "()I", "getMsg", "()Ljava/lang/String;", "showMsg", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserErrorException extends CustomException {
    private final int code;
    private final String msg;

    public UserErrorException() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public UserErrorException(int i, String str) {
        super(null, 1, null);
        this.code = i;
        this.msg = str;
    }

    public UserErrorException(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? null : str);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    @Override
    public String showMsg() {
        String str = this.msg;
        return str == null ? "用户信息异常" : str;
    }
}
