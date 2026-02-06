package com.yzy.http.exception;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0005\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u0011\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0002\u0010\u0013J$\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\f\"\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/yzy/http/exception/RequestFailBean;", "", "code", "", "msg", "", "httpMsg", "tip", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()I", "getHttpMsg", "()Ljava/lang/String;", "getMsg", "getTip", "setTip", "(Ljava/lang/String;)V", "getFailedContent", "", "()[Ljava/lang/String;", "messageFormat", "text", "serverMessage", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RequestFailBean {
    private final int code;
    private final String httpMsg;
    private final String msg;
    private String tip;

    public RequestFailBean(int i, String str, String str2, String str3) {
        this.code = i;
        this.msg = str;
        this.httpMsg = str2;
        this.tip = str3;
    }

    public RequestFailBean(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, (i2 & 8) != 0 ? "" : str3);
    }

    private final String messageFormat(int code, String text, String serverMessage) {
        if (text == null) {
            text = "";
        }
        if (serverMessage == null) {
            serverMessage = "";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%s\r\ncode:%d\r\nmessage:%s", Arrays.copyOf(new Object[]{text, Integer.valueOf(code), serverMessage}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        return str;
    }

    public final int getCode() {
        return this.code;
    }

    public final String[] getFailedContent() {
        String str = this.msg;
        String str2 = this.httpMsg;
        String str3 = this.tip;
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        return new String[]{String.valueOf(this.code), str3, str2, messageFormat(this.code, str3, str)};
    }

    public final String getHttpMsg() {
        return this.httpMsg;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getTip() {
        return this.tip;
    }

    public final void setTip(String str) {
        this.tip = str;
    }
}
