package com.yzy.http.interceptor;

import com.xh.xhcore.common.http.strategy.LogUtils;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/yzy/http/interceptor/LoggerInterceptor;", "Lokhttp3/Interceptor;", "printLog", "", "(Z)V", "bodyToString", "", "request", "Lokhttp3/Request;", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "isText", "mediaType", "Lokhttp3/MediaType;", "logForRequest", "", "logForResponse", "response", "Companion", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoggerInterceptor implements Interceptor {
    private static final String TAG = "YZY_HTTP_LOG";
    private final boolean printLog;

    public LoggerInterceptor() {
        this(false, 1, null);
    }

    public LoggerInterceptor(boolean z) {
        this.printLog = z;
    }

    public LoggerInterceptor(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    private final String bodyToString(Request request) {
        try {
            Request requestBuild = request.newBuilder().build();
            Intrinsics.checkNotNullExpressionValue(requestBuild, "request.newBuilder().build()");
            Buffer buffer = new Buffer();
            RequestBody requestBodyBody = requestBuild.body();
            if (requestBodyBody != null) {
                requestBodyBody.writeTo(buffer);
            }
            String utf8 = buffer.readUtf8();
            Intrinsics.checkNotNullExpressionValue(utf8, "{\n            val copy: …ffer.readUtf8()\n        }");
            return utf8;
        } catch (IOException unused) {
            return "something error when show requestBody.";
        }
    }

    private final boolean isText(MediaType mediaType) {
        String strType = mediaType.type();
        String str = strType;
        if (!(str == null || str.length() == 0) && Intrinsics.areEqual(strType, "text")) {
            return true;
        }
        String strSubtype = mediaType.subtype();
        String str2 = strSubtype;
        if (!(str2 == null || str2.length() == 0) && strSubtype != null) {
            switch (strSubtype.hashCode()) {
                case -1597268188:
                    if (!strSubtype.equals("webviewhtml")) {
                    }
                    break;
                case 118807:
                    if (!strSubtype.equals("xml")) {
                    }
                    break;
                case 3213227:
                    if (!strSubtype.equals("html")) {
                    }
                    break;
                case 3271912:
                    if (!strSubtype.equals("json")) {
                    }
                    break;
                case 1136956509:
                    if (!strSubtype.equals("x-www-form-urlencoded")) {
                    }
                    break;
            }
            return true;
        }
        return false;
    }

    private final void logForRequest(Request request) {
        MediaType mediaTypeContentType;
        if (this.printLog) {
            try {
                String string = request.url().toString();
                Intrinsics.checkNotNullExpressionValue(string, "request.url().toString()");
                Headers headers = request.headers();
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", "========request'log=======", null, 4, null);
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", Intrinsics.stringPlus("method : ", request.method()), null, 4, null);
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", Intrinsics.stringPlus("url : ", string), null, 4, null);
                if (headers != null && headers.size() > 0) {
                    LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", Intrinsics.stringPlus("headers : ", headers), null, 4, null);
                }
                RequestBody requestBodyBody = request.body();
                if (requestBodyBody != null && (mediaTypeContentType = requestBodyBody.contentType()) != null) {
                    LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", Intrinsics.stringPlus("requestBody's contentType : ", mediaTypeContentType), null, 4, null);
                    if (isText(mediaTypeContentType)) {
                        LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", Intrinsics.stringPlus("requestBody's content : ", bodyToString(request)), null, 4, null);
                    } else {
                        LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", "requestBody's content : maybe [file part] , too large too print , ignored!", null, 4, null);
                    }
                }
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", "========request'log=======end", null, 4, null);
            } catch (Exception unused) {
            }
        }
    }

    private final Response logForResponse(Response response) {
        MediaType mediaTypeContentType;
        if (!this.printLog) {
            return response;
        }
        try {
            LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", "========response'log=======", null, 4, null);
            Response.Builder builderNewBuilder = response.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "response.newBuilder()");
            Response responseBuild = builderNewBuilder.build();
            Intrinsics.checkNotNullExpressionValue(responseBuild, "builder.build()");
            LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", Intrinsics.stringPlus("url : ", responseBuild.request().url()), null, 4, null);
            LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", Intrinsics.stringPlus("code : ", Integer.valueOf(responseBuild.code())), null, 4, null);
            LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", Intrinsics.stringPlus("protocol : ", responseBuild.protocol()), null, 4, null);
            String strMessage = responseBuild.message();
            String str = strMessage;
            if (!(str == null || str.length() == 0)) {
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", Intrinsics.stringPlus("message : ", strMessage), null, 4, null);
            }
            ResponseBody responseBodyBody = responseBuild.body();
            if (responseBodyBody != null && (mediaTypeContentType = responseBodyBody.contentType()) != null) {
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", Intrinsics.stringPlus("responseBody's contentType : ", mediaTypeContentType), null, 4, null);
                if (isText(mediaTypeContentType)) {
                    String strString = responseBodyBody.string();
                    LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", Intrinsics.stringPlus("responseBody's content : ", strString), null, 4, null);
                    Response responseBuild2 = response.newBuilder().body(ResponseBody.create(mediaTypeContentType, strString)).build();
                    Intrinsics.checkNotNullExpressionValue(responseBuild2, "response.newBuilder().body(body).build()");
                    return responseBuild2;
                }
                LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", "responseBody's content : maybe [file part] , too large too print , ignored!", null, 4, null);
            }
            LogUtils.Companion.i$default(LogUtils.INSTANCE, "YZY_HTTP_LOG", "========response'log=======end", null, 4, null);
        } catch (Exception unused) {
        }
        return response;
    }

    @Override
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Intrinsics.checkNotNullExpressionValue(request, "chain.request()");
        logForRequest(request);
        Response responseProceed = chain.proceed(request);
        Intrinsics.checkNotNullExpressionValue(responseProceed, "chain.proceed(request)");
        return logForResponse(responseProceed);
    }
}
