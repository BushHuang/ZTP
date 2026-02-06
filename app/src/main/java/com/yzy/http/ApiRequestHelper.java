package com.yzy.http;

import com.google.gson.reflect.TypeToken;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xh.xhcore.common.http.strategy.xh.request.XHRequestOkHttpProxy;
import com.xh.xhcore.common.util.JsonUtil;
import com.yzy.http.callback.IHttpApiRequest;
import com.yzy.http.exception.RequestFailBean;
import com.yzy.http.exception.XhCustomException;
import com.yzy.http.exception.XhNetException;
import com.yzy.http.impl.HttpCallbackImpl;
import java.lang.reflect.Type;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ%\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\fJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0006\b\u0000\u0010\n\u0018\u00012\u0006\u0010\u000f\u001a\u00020\u0010H\u0086\bJ'\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u000e\"\u0006\b\u0000\u0010\n\u0018\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0086\bJ'\u0010\u0011\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u0011\u0010\u0013\u001a\u00020\b\"\u0006\b\u0000\u0010\n\u0018\u0001H\u0086\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/yzy/http/ApiRequestHelper;", "", "()V", "TAG", "", "isTypeString", "", "type", "Ljava/lang/reflect/Type;", "parseObject", "T", "data", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "sendAsFlow", "Lkotlinx/coroutines/flow/Flow;", "request", "Lcom/yzy/http/callback/IHttpApiRequest;", "sendAsSuspend", "(Lcom/yzy/http/callback/IHttpApiRequest;Ljava/lang/reflect/Type;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeOf", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApiRequestHelper {
    public static final ApiRequestHelper INSTANCE = new ApiRequestHelper();
    private static final String TAG = "IHttpApiRequestHelper";

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {1, 6, 0}, xi = 176)
    @DebugMetadata(c = "com.yzy.http.ApiRequestHelper$sendAsFlow$1", f = "ApiRequestHelper.kt", i = {}, l = {51, 51}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        final IHttpApiRequest $request;
        final Type $type;
        private Object L$0;
        int label;

        public AnonymousClass1(IHttpApiRequest iHttpApiRequest, Type type, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$request = iHttpApiRequest;
            this.$type = type;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$request, this.$type, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector2 = (FlowCollector) this.L$0;
                this.L$0 = flowCollector2;
                this.label = 1;
                obj = ApiRequestHelper.INSTANCE.sendAsSuspend(this.$request, this.$type, this);
                flowCollector = flowCollector2;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                FlowCollector flowCollector3 = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                flowCollector = flowCollector3;
            }
            this.L$0 = null;
            this.label = 2;
            if (flowCollector.emit(obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    private ApiRequestHelper() {
    }

    private final <T> T parseObject(String data, Type type) throws XhCustomException {
        String str = data == null ? "" : data;
        try {
            if (isTypeString(type)) {
                return (T) str;
            }
            T t = (T) JsonUtil.parseObject(str, type);
            if (t != null) {
                return t;
            }
            LogUtils.Companion companion = LogUtils.INSTANCE;
            StringBuilder sb = new StringBuilder();
            sb.append("解析请求返回值出现了null（type=");
            sb.append(type);
            sb.append(" data={");
            String str2 = data;
            sb.append(str2 == null || str2.length() == 0 ? "数据为空" : "数据不为空");
            sb.append("}）");
            LogUtils.Companion.e$default(companion, "IHttpApiRequestHelper", sb.toString(), null, 4, null);
            throw new XhCustomException("服务器数据异常，请稍候再试");
        } catch (Exception e) {
            LogUtils.Companion companion2 = LogUtils.INSTANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("解析请求返回值 Gson 解析失败了（type=");
            sb2.append(type);
            sb2.append(" data={");
            String str3 = data;
            sb2.append(str3 == null || str3.length() == 0 ? "数据为空" : "数据不为空");
            sb2.append("}）");
            LogUtils.Companion.e$default(companion2, "IHttpApiRequestHelper", sb2.toString(), null, 4, null);
            e.printStackTrace();
            throw new XhCustomException("服务器数据异常，请稍候再试");
        }
    }

    public final boolean isTypeString(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (type instanceof Class) && Intrinsics.areEqual("java.lang.String", ((Class) type).getCanonicalName());
    }

    public final <T> Flow<T> sendAsFlow(IHttpApiRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.needClassReification();
        Type type = new TypeToken<T>() {
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
        Intrinsics.needClassReification();
        return FlowKt.flow(new ApiRequestHelper$sendAsFlow$$inlined$sendAsFlow$1(request, type, null));
    }

    public final <T> Flow<T> sendAsFlow(IHttpApiRequest request, Type type) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.needClassReification();
        return FlowKt.flow(new AnonymousClass1(request, type, null));
    }

    public final <T> Object sendAsSuspend(IHttpApiRequest iHttpApiRequest, final Type type, Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final XHRequestOkHttpProxy xHRequestOkHttpProxyCall = iHttpApiRequest.call(new HttpCallbackImpl<String>() {
            {
                super(false);
            }

            @Override
            public void onFailure(int code, String httpMsg, String msg) {
                XhNetException xhNetException = new XhNetException(new RequestFailBean(code, msg, httpMsg, null, 8, null));
                Continuation continuation2 = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(xhNetException)));
            }

            @Override
            public void onSuccess(String t) {
                Object objM1512constructorimpl;
                Type type2 = type;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM1512constructorimpl = Result.m1512constructorimpl(ApiRequestHelper.INSTANCE.parseObject(t, type2));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
                Continuation continuation2 = cancellableContinuationImpl2;
                if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
                    Result.Companion companion3 = Result.INSTANCE;
                    continuation2.resumeWith(Result.m1512constructorimpl(objM1512constructorimpl));
                }
                Continuation continuation3 = cancellableContinuationImpl2;
                Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
                if (thM1515exceptionOrNullimpl == null) {
                    return;
                }
                Result.Companion companion4 = Result.INSTANCE;
                continuation3.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(thM1515exceptionOrNullimpl)));
            }

            @Override
            public void onSuccessData(String result) {
                Object objM1512constructorimpl;
                Type type2 = type;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM1512constructorimpl = Result.m1512constructorimpl(ApiRequestHelper.INSTANCE.parseObject(result, type2));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
                Continuation continuation2 = cancellableContinuationImpl2;
                if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
                    Result.Companion companion3 = Result.INSTANCE;
                    continuation2.resumeWith(Result.m1512constructorimpl(objM1512constructorimpl));
                }
                Continuation continuation3 = cancellableContinuationImpl2;
                Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
                if (thM1515exceptionOrNullimpl == null) {
                    return;
                }
                Result.Companion companion4 = Result.INSTANCE;
                continuation3.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(thM1515exceptionOrNullimpl)));
            }
        });
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            public final void invoke2(Throwable th) {
                if (xHRequestOkHttpProxyCall.isCanceled()) {
                    return;
                }
                xHRequestOkHttpProxyCall.cancel();
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final <T> Type typeOf() {
        Intrinsics.needClassReification();
        Type type = new TypeToken<T>() {
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
        return type;
    }
}
