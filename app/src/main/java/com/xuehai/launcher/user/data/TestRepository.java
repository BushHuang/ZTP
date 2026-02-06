package com.xuehai.launcher.user.data;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.constants.error.ErrorCode;
import com.xuehai.launcher.common.data.entity.TestUserQR;
import com.xuehai.launcher.common.http.LCall;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.ext.HttpRequestExtKt;
import com.xuehai.launcher.ext.NetworkException;
import com.zaze.utils.ZCallback;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004J\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/user/data/TestRepository;", "", "()V", "getTestUserQR", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/data/entity/TestUserQR;", "getTestUserQR2", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TestRepository {

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/xuehai/launcher/common/data/entity/TestUserQR;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.TestRepository$getTestUserQR$1", f = "TestRepository.kt", i = {0}, l = {74}, m = "invokeSuspend", n = {"request$iv"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super TestUserQR>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(Continuation<? super TestUserQR> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HashMap map = new HashMap();
                map.put("userId", String.valueOf(SessionData.getUserId()));
                String url = BaseRemoteDataSource.INSTANCE.formatUrl("/api/v1/pub/platform/customer/%s/qrcode", "users");
                LRequest.Builder builder = new LRequest.Builder();
                if (Intrinsics.areEqual("GET", "GET")) {
                    builder.get().url(url, map instanceof Map ? map : null);
                } else if (Intrinsics.areEqual("GET", "POST")) {
                    LRequestBody lRequestBodyCreate = LRequestBody.create(new Gson().toJson(map));
                    Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(Gson().toJson(data))");
                    LRequest.Builder.url$default(builder.post(lRequestBodyCreate), url, null, 2, null);
                }
                LRequest lRequestBuild = builder.build();
                this.L$0 = lRequestBuild;
                this.label = 1;
                AnonymousClass1 anonymousClass1 = this;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass1), 1);
                cancellableContinuationImpl.initCancellability();
                final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                new LCall(lRequestBuild).execute(new ZCallback<String>() {
                    @Override
                    public void onCompleted() {
                    }

                    @Override
                    public void onError(int errorCode, String errorMsg) {
                        super.onError(errorCode, errorMsg);
                        NetworkException networkException = new NetworkException(errorCode, errorMsg);
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(networkException)));
                    }

                    @Override
                    public void onNext(String result) {
                        Object objM1512constructorimpl;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Type type = new TypeToken<TestUserQR>() {
                            }.getType();
                            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                            objM1512constructorimpl = Result.m1512constructorimpl(HttpRequestExtKt.stringOfType(type) ? (TestUserQR) result : (TestUserQR) HttpRequestExtKt.getGson().fromJson(result, type));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                        }
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
                            Result.Companion companion3 = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m1512constructorimpl(objM1512constructorimpl));
                        }
                        CancellableContinuation cancellableContinuation2 = cancellableContinuationImpl2;
                        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
                        if (thM1515exceptionOrNullimpl != null) {
                            MyLog.e("suspendRequest->onFailure" + thM1515exceptionOrNullimpl.getMessage());
                            Result.Companion companion4 = Result.INSTANCE;
                            cancellableContinuation2.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(new NetworkException(ErrorCode.ERROR_PARSER_JSON.getCode(), ErrorCode.ERROR_PARSER_JSON.getMsg()))));
                        }
                    }
                });
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.TestRepository$getTestUserQR2$1", f = "TestRepository.kt", i = {0}, l = {74}, m = "invokeSuspend", n = {"request$iv"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HashMap map = new HashMap();
                map.put("userId", String.valueOf(SessionData.getUserId()));
                String url = BaseRemoteDataSource.INSTANCE.formatUrl("/api/v1/pub/platform/customer/%s/qrcode", "users");
                LRequest.Builder builder = new LRequest.Builder();
                if (Intrinsics.areEqual("GET", "GET")) {
                    builder.get().url(url, map instanceof Map ? map : null);
                } else if (Intrinsics.areEqual("GET", "POST")) {
                    LRequestBody lRequestBodyCreate = LRequestBody.create(new Gson().toJson(map));
                    Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(Gson().toJson(data))");
                    LRequest.Builder.url$default(builder.post(lRequestBodyCreate), url, null, 2, null);
                }
                LRequest lRequestBuild = builder.build();
                this.L$0 = lRequestBuild;
                this.label = 1;
                AnonymousClass1 anonymousClass1 = this;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass1), 1);
                cancellableContinuationImpl.initCancellability();
                final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                new LCall(lRequestBuild).execute(new ZCallback<String>() {
                    @Override
                    public void onCompleted() {
                    }

                    @Override
                    public void onError(int errorCode, String errorMsg) {
                        super.onError(errorCode, errorMsg);
                        NetworkException networkException = new NetworkException(errorCode, errorMsg);
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(networkException)));
                    }

                    @Override
                    public void onNext(String result) {
                        Object objM1512constructorimpl;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Type type = new TypeToken<String>() {
                            }.getType();
                            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                            if (!HttpRequestExtKt.stringOfType(type)) {
                                result = (String) HttpRequestExtKt.getGson().fromJson(result, type);
                            }
                            objM1512constructorimpl = Result.m1512constructorimpl(result);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                        }
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
                            Result.Companion companion3 = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m1512constructorimpl(objM1512constructorimpl));
                        }
                        CancellableContinuation cancellableContinuation2 = cancellableContinuationImpl2;
                        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
                        if (thM1515exceptionOrNullimpl != null) {
                            MyLog.e("suspendRequest->onFailure" + thM1515exceptionOrNullimpl.getMessage());
                            Result.Companion companion4 = Result.INSTANCE;
                            cancellableContinuation2.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(new NetworkException(ErrorCode.ERROR_PARSER_JSON.getCode(), ErrorCode.ERROR_PARSER_JSON.getMsg()))));
                        }
                    }
                });
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public final Flow<TestUserQR> getTestUserQR() {
        return HttpRequestExtKt.loadAsFlow(new AnonymousClass1(null));
    }

    public final Flow<String> getTestUserQR2() {
        return HttpRequestExtKt.loadAsFlow(new AnonymousClass1(null));
    }
}
