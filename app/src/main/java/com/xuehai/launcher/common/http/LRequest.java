package com.xuehai.launcher.common.http;

import android.text.TextUtils;
import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.HttpUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001.B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\u0003R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR\u0011\u0010\u001b\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u001d\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u001f\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010!\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0014R\u0011\u0010)\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\f¨\u0006/"}, d2 = {"Lcom/xuehai/launcher/common/http/LRequest;", "", "builder", "Lcom/xuehai/launcher/common/http/LRequest$Builder;", "(Lcom/xuehai/launcher/common/http/LRequest$Builder;)V", "body", "Lcom/xuehai/launcher/common/http/LRequestBody;", "getBody", "()Lcom/xuehai/launcher/common/http/LRequestBody;", "description", "", "getDescription", "()Ljava/lang/String;", "extMap", "Ljava/util/HashMap;", "getExtMap", "()Ljava/util/HashMap;", "gzip", "", "getGzip", "()Z", "header", "Lcom/xuehai/launcher/common/http/LRequestHeader;", "getHeader", "()Lcom/xuehai/launcher/common/http/LRequestHeader;", "method", "getMethod", "needHeader", "getNeedHeader", "needLog", "getNeedLog", "needVerifyResponseSign", "getNeedVerifyResponseSign", "saveError", "getSaveError", "timeout", "", "getTimeout", "()J", "toast", "getToast", "url", "getUrl", "log", "", "newBuilder", "Builder", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LRequest {
    private final LRequestBody body;
    private final String description;
    private final HashMap<String, Object> extMap;
    private final boolean gzip;
    private final LRequestHeader header;
    private final String method;
    private final boolean needHeader;
    private final boolean needLog;
    private final boolean needVerifyResponseSign;
    private final boolean saveError;
    private final long timeout;
    private final boolean toast;
    private final String url;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010;\u001a\u00020\u0004J\u0014\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010=\u001a\u00020\u0000J\u0016\u0010\u001c\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\r2\u0006\u0010?\u001a\u00020\rJ\u001a\u0010@\u001a\u00020\u00002\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010BJ\u000e\u0010C\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010#\u001a\u00020\u0000J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0017J\u0006\u0010)\u001a\u00020\u0000J\u000e\u0010D\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010E\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010F\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010G\u001a\u00020\u0017J\u000e\u0010/\u001a\u00020\u00002\u0006\u0010/\u001a\u000200J\u000e\u00105\u001a\u00020\u00002\u0006\u0010H\u001a\u00020\u0017J(\u00108\u001a\u00020\u00002\u0006\u00108\u001a\u00020\r2\u0016\b\u0002\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010BH\u0007R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001dX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u0011R\u001a\u0010#\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001a\u0010&\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001bR\u001a\u0010)\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR\u001a\u0010,\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0019\"\u0004\b.\u0010\u001bR\u001a\u0010/\u001a\u000200X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u0010\u001bR\u001a\u00108\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u000f\"\u0004\b:\u0010\u0011¨\u0006J"}, d2 = {"Lcom/xuehai/launcher/common/http/LRequest$Builder;", "", "()V", "request", "Lcom/xuehai/launcher/common/http/LRequest;", "(Lcom/xuehai/launcher/common/http/LRequest;)V", "body", "Lcom/xuehai/launcher/common/http/LRequestBody;", "getBody$common_studentToBRelease", "()Lcom/xuehai/launcher/common/http/LRequestBody;", "setBody$common_studentToBRelease", "(Lcom/xuehai/launcher/common/http/LRequestBody;)V", "description", "", "getDescription$common_studentToBRelease", "()Ljava/lang/String;", "setDescription$common_studentToBRelease", "(Ljava/lang/String;)V", "extMap", "Ljava/util/HashMap;", "getExtMap$common_studentToBRelease", "()Ljava/util/HashMap;", "gzip", "", "getGzip$common_studentToBRelease", "()Z", "setGzip$common_studentToBRelease", "(Z)V", "header", "Lcom/xuehai/launcher/common/http/LRequestHeader;", "getHeader$common_studentToBRelease", "()Lcom/xuehai/launcher/common/http/LRequestHeader;", "method", "getMethod$common_studentToBRelease", "setMethod$common_studentToBRelease", "needHeader", "getNeedHeader$common_studentToBRelease", "setNeedHeader$common_studentToBRelease", "needLog", "getNeedLog$common_studentToBRelease", "setNeedLog$common_studentToBRelease", "needVerifyResponseSign", "getNeedVerifyResponseSign$common_studentToBRelease", "setNeedVerifyResponseSign$common_studentToBRelease", "saveError", "getSaveError$common_studentToBRelease", "setSaveError$common_studentToBRelease", "timeout", "", "getTimeout$common_studentToBRelease", "()J", "setTimeout$common_studentToBRelease", "(J)V", "toast", "getToast$common_studentToBRelease", "setToast$common_studentToBRelease", "url", "getUrl$common_studentToBRelease", "setUrl$common_studentToBRelease", "build", "delete", "get", "name", "value", "headers", "headerMap", "", "needGzip", "patch", "post", "put", "needSave", "enable", "map", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Builder {
        private LRequestBody body;
        private String description;
        private final HashMap<String, Object> extMap;
        private boolean gzip;
        private final LRequestHeader header;
        private String method;
        private boolean needHeader;
        private boolean needLog;
        private boolean needVerifyResponseSign;
        private boolean saveError;
        private long timeout;
        private boolean toast;
        private String url;

        public Builder() {
            this.url = "";
            this.method = "GET";
            this.header = new LRequestHeader();
            this.timeout = -1L;
            this.extMap = new HashMap<>();
            this.saveError = true;
        }

        public Builder(LRequest lRequest) {
            Intrinsics.checkNotNullParameter(lRequest, "request");
            this.url = "";
            this.method = "GET";
            this.header = new LRequestHeader();
            this.timeout = -1L;
            this.extMap = new HashMap<>();
            this.saveError = true;
            this.url = lRequest.getUrl();
            this.method = lRequest.getMethod();
            this.header.headers(lRequest.getHeader().headers);
            this.body = lRequest.getBody();
            this.extMap.putAll(lRequest.getExtMap());
            this.toast = lRequest.getToast();
            this.saveError = lRequest.getSaveError();
        }

        public static Builder delete$default(Builder builder, LRequestBody lRequestBody, int i, Object obj) {
            if ((i & 1) != 0) {
                lRequestBody = null;
            }
            return builder.delete(lRequestBody);
        }

        public static Builder url$default(Builder builder, String str, Map map, int i, Object obj) {
            if ((i & 2) != 0) {
                map = null;
            }
            return builder.url(str, map);
        }

        public final LRequest build() {
            return new LRequest(this, null);
        }

        public final Builder delete() {
            return delete$default(this, null, 1, null);
        }

        public final Builder delete(LRequestBody body) {
            this.method = "DELETE";
            this.body = body;
            return this;
        }

        public final Builder description(String description) {
            Intrinsics.checkNotNullParameter(description, "description");
            this.description = description;
            return this;
        }

        public final Builder get() {
            this.method = "GET";
            return this;
        }

        public final LRequestBody getBody() {
            return this.body;
        }

        public final String getDescription() {
            return this.description;
        }

        public final HashMap<String, Object> getExtMap$common_studentToBRelease() {
            return this.extMap;
        }

        public final boolean getGzip() {
            return this.gzip;
        }

        public final LRequestHeader getHeader() {
            return this.header;
        }

        public final String getMethod() {
            return this.method;
        }

        public final boolean getNeedHeader() {
            return this.needHeader;
        }

        public final boolean getNeedLog() {
            return this.needLog;
        }

        public final boolean getNeedVerifyResponseSign() {
            return this.needVerifyResponseSign;
        }

        public final boolean getSaveError() {
            return this.saveError;
        }

        public final long getTimeout() {
            return this.timeout;
        }

        public final boolean getToast() {
            return this.toast;
        }

        public final String getUrl() {
            return this.url;
        }

        public final Builder header(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                this.header.header(name, value);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return this;
        }

        public final Builder headers(Map<String, ? extends Object> headerMap) {
            Intrinsics.checkNotNullParameter(headerMap, "headerMap");
            this.header.headers(headerMap);
            return this;
        }

        public final Builder needGzip(boolean gzip) {
            this.gzip = gzip;
            return this;
        }

        public final Builder needHeader() {
            this.needHeader = true;
            return this;
        }

        public final Builder needLog(boolean needLog) {
            this.needLog = needLog;
            return this;
        }

        public final Builder needVerifyResponseSign() {
            this.needVerifyResponseSign = true;
            return this;
        }

        public final Builder patch(LRequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.method = "PATCH";
            this.body = body;
            return this;
        }

        public final Builder post(LRequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.method = "POST";
            this.body = body;
            return this;
        }

        public final Builder put(LRequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.method = "PUT";
            this.body = body;
            return this;
        }

        public final Builder saveError(boolean needSave) {
            this.saveError = needSave;
            return this;
        }

        public final void setBody$common_studentToBRelease(LRequestBody lRequestBody) {
            this.body = lRequestBody;
        }

        public final void setDescription$common_studentToBRelease(String str) {
            this.description = str;
        }

        public final void setGzip$common_studentToBRelease(boolean z) {
            this.gzip = z;
        }

        public final void setMethod$common_studentToBRelease(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.method = str;
        }

        public final void setNeedHeader$common_studentToBRelease(boolean z) {
            this.needHeader = z;
        }

        public final void setNeedLog$common_studentToBRelease(boolean z) {
            this.needLog = z;
        }

        public final void setNeedVerifyResponseSign$common_studentToBRelease(boolean z) {
            this.needVerifyResponseSign = z;
        }

        public final void setSaveError$common_studentToBRelease(boolean z) {
            this.saveError = z;
        }

        public final void setTimeout$common_studentToBRelease(long j) {
            this.timeout = j;
        }

        public final void setToast$common_studentToBRelease(boolean z) {
            this.toast = z;
        }

        public final void setUrl$common_studentToBRelease(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.url = str;
        }

        public final Builder timeout(long timeout) {
            this.timeout = timeout;
            return this;
        }

        public final Builder toast(boolean enable) {
            this.toast = enable;
            return this;
        }

        public final Builder url(String str) {
            Intrinsics.checkNotNullParameter(str, "url");
            return url$default(this, str, null, 2, null);
        }

        public final Builder url(String url, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(url, "url");
            if (!TextUtils.isEmpty(url)) {
                String strBuildGetRequest = HttpUtil.buildGetRequest(url, map);
                Intrinsics.checkNotNullExpressionValue(strBuildGetRequest, "buildGetRequest(url, map)");
                this.url = strBuildGetRequest;
            }
            return this;
        }
    }

    private LRequest(Builder builder) {
        this.url = builder.getUrl();
        this.method = builder.getMethod();
        this.header = builder.getHeader();
        this.body = builder.getBody();
        this.extMap = builder.getExtMap$common_studentToBRelease();
        this.gzip = builder.getGzip();
        this.timeout = builder.getTimeout();
        this.needHeader = builder.getNeedHeader();
        this.needVerifyResponseSign = builder.getNeedVerifyResponseSign();
        this.description = builder.getDescription();
        this.needLog = builder.getNeedLog();
        this.saveError = builder.getSaveError();
        this.toast = builder.getToast();
    }

    public LRequest(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final LRequestBody getBody() {
        return this.body;
    }

    public final String getDescription() {
        return this.description;
    }

    public final HashMap<String, Object> getExtMap() {
        return this.extMap;
    }

    public final boolean getGzip() {
        return this.gzip;
    }

    public final LRequestHeader getHeader() {
        return this.header;
    }

    public final String getMethod() {
        return this.method;
    }

    public final boolean getNeedHeader() {
        return this.needHeader;
    }

    public final boolean getNeedLog() {
        return this.needLog;
    }

    public final boolean getNeedVerifyResponseSign() {
        return this.needVerifyResponseSign;
    }

    public final boolean getSaveError() {
        return this.saveError;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public final boolean getToast() {
        return this.toast;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void log() throws JSONException {
        if (this.needLog) {
            StringBuilder sb = new StringBuilder();
            String str = this.description;
            if (str == null) {
                str = "Request";
            }
            sb.append(str);
            sb.append(">> ");
            sb.append(this.url);
            sb.append('(');
            sb.append(this.method);
            sb.append(')');
            MyLog.i("[Lc]::Http", sb.toString());
            this.header.log();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("------ postData : ");
            LRequestBody lRequestBody = this.body;
            sb2.append(lRequestBody != null ? lRequestBody.getContent() : null);
            MyLog.d("[Lc]::Http", sb2.toString());
        }
    }

    public final Builder newBuilder() {
        return new Builder(this);
    }
}
