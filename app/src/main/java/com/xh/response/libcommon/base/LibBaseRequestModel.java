package com.xh.response.libcommon.base;

import com.xh.response.libcommon.config.LibNetConfig;
import com.xh.response.libcommon.manager.LibUserManager;
import com.yzy.http.BaseHttpRequest;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J;\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052'\u0010\u0006\u001a#\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u00040\u0007J;\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052'\u0010\u0006\u001a#\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u00040\u0007JP\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052<\u0010\u0006\u001a8\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u00040\u000fJ\b\u0010\u0010\u001a\u00020\bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J \u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0012H\u0016¨\u0006\u001b"}, d2 = {"Lcom/xh/response/libcommon/base/LibBaseRequestModel;", "Lcom/yzy/http/BaseHttpRequest;", "()V", "checkChildUserId", "Lkotlinx/coroutines/flow/Flow;", "T", "block", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "childUserId", "checkUserId", "userId", "checkUserIdAndChildUserId", "Lkotlin/Function2;", "getChildUserIdWithError", "getRequest", "Lcom/yzy/http/callback/IHttpApiRequest;", "requestMethod", "Lcom/yzy/http/HttpRequestMethod;", "url", "", "getUserIdWithError", "warpApiPath", "key", "apiRequest", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class LibBaseRequestModel extends BaseHttpRequest {
    public final <T> Flow<T> checkChildUserId(Function1<? super Long, ? extends Flow<? extends T>> block) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(block.invoke(Long.valueOf(getChildUserIdWithError())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl != null) {
            objM1512constructorimpl = FlowKt.flow(new LibBaseRequestModel$checkChildUserId$2$1(thM1515exceptionOrNullimpl, null));
        }
        return (Flow) objM1512constructorimpl;
    }

    public final <T> Flow<T> checkUserId(Function1<? super Long, ? extends Flow<? extends T>> block) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(block.invoke(Long.valueOf(getUserIdWithError())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl != null) {
            objM1512constructorimpl = FlowKt.flow(new LibBaseRequestModel$checkUserId$2$1(thM1515exceptionOrNullimpl, null));
        }
        return (Flow) objM1512constructorimpl;
    }

    public final <T> Flow<T> checkUserIdAndChildUserId(Function2<? super Long, ? super Long, ? extends Flow<? extends T>> block) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(block.invoke(Long.valueOf(getUserIdWithError()), Long.valueOf(getChildUserIdWithError())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl != null) {
            objM1512constructorimpl = FlowKt.flow(new LibBaseRequestModel$checkUserIdAndChildUserId$2$1(thM1515exceptionOrNullimpl, null));
        }
        return (Flow) objM1512constructorimpl;
    }

    public long getChildUserIdWithError() {
        return LibUserManager.INSTANCE.get().getChildUserIdWithError();
    }

    public IHttpApiRequest getRequest(HttpRequestMethod requestMethod, String url) {
        Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
        Intrinsics.checkNotNullParameter(url, "url");
        IHttpApiRequest requestMethod2 = getApiRequest().useGzipRequest(false).setRequestMethod(requestMethod);
        requestMethod2.setApiPath(warpApiPath("", url, requestMethod2));
        return requestMethod2;
    }

    public long getUserIdWithError() {
        return LibUserManager.INSTANCE.get().getUserIdWithError();
    }

    public String warpApiPath(String key, String url, IHttpApiRequest apiRequest) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(apiRequest, "apiRequest");
        return LibNetConfig.INSTANCE.appendBaseUrl(key, url);
    }
}
