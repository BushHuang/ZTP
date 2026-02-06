package com.xh.response.libcommon.exception;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/xh/response/libcommon/exception/XHUploadException;", "Lcom/xh/response/libcommon/exception/CustomException;", "code", "", "msg", "", "isMultiFile", "", "(ILjava/lang/String;Z)V", "getCode", "()I", "()Z", "getMsg", "()Ljava/lang/String;", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class XHUploadException extends CustomException {
    private final int code;
    private final boolean isMultiFile;
    private final String msg;

    public XHUploadException(int i, String str, boolean z) {
        super(str == null ? "" : str);
        this.code = i;
        this.msg = str;
        this.isMultiFile = z;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final boolean getIsMultiFile() {
        return this.isMultiFile;
    }
}
