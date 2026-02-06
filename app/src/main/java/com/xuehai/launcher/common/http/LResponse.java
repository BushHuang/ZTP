package com.xuehai.launcher.common.http;

import com.xuehai.launcher.common.constants.error.ErrorCode;
import com.xuehai.launcher.common.constants.error.RestfulError;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.component.MyLog;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.Headers;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u0000 )2\u00020\u0001:\u0001)B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001d\u001a\u00020\u001bJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0018\u0010 \u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u0006\u0010!\u001a\u00020\u0012J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$J$\u0010\"\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006*"}, d2 = {"Lcom/xuehai/launcher/common/http/LResponse;", "", "request", "Lcom/xuehai/launcher/common/http/LRequest;", "(Lcom/xuehai/launcher/common/http/LRequest;)V", "<set-?>", "", "code", "getCode", "()I", "header", "Lokhttp3/Headers;", "getHeader", "()Lokhttp3/Headers;", "setHeader", "(Lokhttp3/Headers;)V", "getRequest", "()Lcom/xuehai/launcher/common/http/LRequest;", "", "responseBody", "getResponseBody", "()Ljava/lang/String;", "Lcom/xuehai/launcher/common/constants/error/RestfulError;", "restfulError", "getRestfulError", "()Lcom/xuehai/launcher/common/constants/error/RestfulError;", "isError", "", "isSessionFailed", "isSuccessful", "log", "", "onSuccess", "printError", "setError", "errorEnum", "Lcom/xuehai/launcher/common/constants/error/ErrorCode;", "errorCode", "errorMessage", "exception", "", "Companion", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LResponse {

    public static final Companion INSTANCE = new Companion(null);
    private static final LResponse EMPTY_RESPONSE = new LResponse(new LRequest.Builder().build());
    private volatile int code;
    private Headers header;
    private final LRequest request;
    private String responseBody;
    private RestfulError restfulError;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/common/http/LResponse$Companion;", "", "()V", "EMPTY_RESPONSE", "Lcom/xuehai/launcher/common/http/LResponse;", "getEMPTY_RESPONSE", "()Lcom/xuehai/launcher/common/http/LResponse;", "buildErrorMessage", "", "tag", "message", "code", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String buildErrorMessage(String tag, String message, int code) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            return tag + ':' + message + "\n(" + code + ')';
        }

        public final LResponse getEMPTY_RESPONSE() {
            return LResponse.EMPTY_RESPONSE;
        }
    }

    public LResponse(LRequest lRequest) {
        Intrinsics.checkNotNullParameter(lRequest, "request");
        this.request = lRequest;
        this.responseBody = "";
    }

    public static LResponse setError$default(LResponse lResponse, int i, String str, RestfulError restfulError, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            restfulError = null;
        }
        return lResponse.setError(i, str, restfulError);
    }

    public final int getCode() {
        return this.code;
    }

    public final Headers getHeader() {
        return this.header;
    }

    public final LRequest getRequest() {
        return this.request;
    }

    public final String getResponseBody() {
        return this.responseBody;
    }

    public final RestfulError getRestfulError() {
        return this.restfulError;
    }

    public final boolean isError() {
        return !isSuccessful();
    }

    public final boolean isSessionFailed() {
        return 107000401 == this.code;
    }

    public final boolean isSuccessful() {
        return this.code >= 200 && this.code < 300;
    }

    public final void log() {
        if (isSuccessful()) {
            MyLog.d("[Lc]::Http", "Response Success>> " + this.request.getUrl() + " >> " + this.responseBody);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Response Error>> ");
        sb.append(this.request.getUrl());
        sb.append("  ");
        RestfulError restfulError = this.restfulError;
        sb.append(restfulError != null ? restfulError.getDescription() : null);
        sb.append(' ');
        RestfulError restfulError2 = this.restfulError;
        sb.append(restfulError2 != null ? restfulError2.getMsg() : null);
        sb.append('(');
        RestfulError restfulError3 = this.restfulError;
        sb.append(restfulError3 != null ? Integer.valueOf(restfulError3.getCode()) : null);
        sb.append(')');
        MyLog.w("[Lc]::Http", sb.toString());
    }

    public final LResponse onSuccess(int code, String responseBody) {
        this.code = code;
        if (responseBody == null) {
            responseBody = "";
        }
        this.responseBody = responseBody;
        return this;
    }

    public final String printError() {
        RestfulError restfulError = this.restfulError;
        String strPrint = restfulError != null ? restfulError.print() : null;
        if (strPrint != null) {
            return strPrint;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%s(%d)", Arrays.copyOf(new Object[]{this.responseBody, Integer.valueOf(this.code)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        return str;
    }

    public final LResponse setError(int errorCode, String errorMessage, RestfulError restfulError) {
        RestfulError restfulError2;
        String msg;
        if (restfulError == null) {
            restfulError2 = new RestfulError();
            restfulError2.setCode(errorCode);
            restfulError2.setMsg(errorMessage);
            restfulError2.setDescription(errorMessage);
        } else {
            restfulError2 = restfulError;
        }
        this.restfulError = restfulError2;
        this.code = errorCode;
        if (restfulError != null && (msg = restfulError.getMsg()) != null) {
            errorMessage = msg;
        } else if (errorMessage == null) {
            errorMessage = "";
        }
        this.responseBody = errorMessage;
        return this;
    }

    public final LResponse setError(ErrorCode errorEnum) {
        Intrinsics.checkNotNullParameter(errorEnum, "errorEnum");
        return setError$default(this, errorEnum.getCode(), errorEnum.getMsg(), null, 4, null);
    }

    public final LResponse setError(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (exception instanceof ResponseException) {
            return ((ResponseException) exception).getResponse();
        }
        return setError$default(this, ErrorCode.ERROR_CLIENT_UN_CATCH.getCode(), "客户端发生异常: " + exception.getMessage(), null, 4, null);
    }

    public final void setHeader(Headers headers) {
        this.header = headers;
    }
}
