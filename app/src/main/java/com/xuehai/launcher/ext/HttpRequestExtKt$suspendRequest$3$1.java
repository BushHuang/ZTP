package com.xuehai.launcher.ext;

import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.constants.error.ErrorCode;
import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.ZCallback;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/xuehai/launcher/ext/HttpRequestExtKt$suspendRequest$3$1", "Lcom/zaze/utils/ZCallback;", "", "onCompleted", "", "onError", "errorCode", "", "errorMsg", "onNext", "result", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 176)
public final class HttpRequestExtKt$suspendRequest$3$1 extends ZCallback<String> {
    final CancellableContinuation<T> $it;

    public HttpRequestExtKt$suspendRequest$3$1(CancellableContinuation<? super T> cancellableContinuation) {
        this.$it = cancellableContinuation;
    }

    @Override
    public void onCompleted() {
    }

    @Override
    public void onError(int errorCode, String errorMsg) {
        super.onError(errorCode, errorMsg);
        NetworkException networkException = new NetworkException(errorCode, errorMsg);
        Continuation continuation = this.$it;
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(networkException)));
    }

    @Override
    public void onNext(String result) {
        Object objM1512constructorimpl;
        Object obj;
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.needClassReification();
            Type type = new TypeToken<T>() {
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            Type type2 = type;
            if (HttpRequestExtKt.stringOfType(type2)) {
                Intrinsics.reifiedOperationMarker(1, "T");
                obj = result;
            } else {
                Object objFromJson = HttpRequestExtKt.getGson().fromJson(result, type2);
                Intrinsics.reifiedOperationMarker(1, "T?");
                obj = objFromJson;
            }
            objM1512constructorimpl = Result.m1512constructorimpl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Continuation continuation = this.$it;
        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
            Result.Companion companion3 = Result.INSTANCE;
            continuation.resumeWith(Result.m1512constructorimpl(objM1512constructorimpl));
        }
        Continuation continuation2 = this.$it;
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl != null) {
            MyLog.e("suspendRequest->onFailure" + thM1515exceptionOrNullimpl.getMessage());
            Result.Companion companion4 = Result.INSTANCE;
            continuation2.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(new NetworkException(ErrorCode.ERROR_PARSER_JSON.getCode(), ErrorCode.ERROR_PARSER_JSON.getMsg()))));
        }
    }
}
