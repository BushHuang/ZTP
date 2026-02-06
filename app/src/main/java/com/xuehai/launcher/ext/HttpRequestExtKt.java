package com.xuehai.launcher.ext;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.http.LCall;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\u001aD\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\n2\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\r\u0012\u0004\u0012\u00020\u00070\f¢\u0006\u0002\b\u000eH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\u0011\"\u0006\b\u0000\u0010\b\u0018\u0001H\u0086\b\u001a8\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\b0\n\"\u0004\b\u0000\u0010\b2\u001c\u0010\u0013\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\fø\u0001\u0000¢\u0006\u0002\u0010\u0016\u001a\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0011\u001aQ\u0010\u001a\u001a\u0004\u0018\u0001H\b\"\u0006\b\u0000\u0010\b\u0018\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0018\u00010 H\u0086Hø\u0001\u0000¢\u0006\u0002\u0010!\"\u001b\u0010\u0000\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, d2 = {"gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "doRequest", "", "T", "flow", "Lkotlinx/coroutines/flow/Flow;", "builder", "Lkotlin/Function1;", "Lcom/xuehai/launcher/ext/FlowRequestBuilder;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gsonTypeOf", "Ljava/lang/reflect/Type;", "loadAsFlow", "request", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", "stringOfType", "", "type", "suspendRequest", "url", "", "data", "method", "headers", "", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "component_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class HttpRequestExtKt {
    private static final Lazy gson$delegate = LazyKt.lazy(new Function0<Gson>() {
        @Override
        public final Gson invoke() {
            return new Gson();
        }
    });

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.ext.HttpRequestExtKt$loadAsFlow$1", f = "HttpRequestExt.kt", i = {0}, l = {124, 125}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
    static final class AnonymousClass1<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        final Function1<Continuation<? super T>, Object> $request;
        private Object L$0;
        int label;

        AnonymousClass1(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$request = function1;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$request, continuation);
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
                Function1<Continuation<? super T>, Object> function1 = this.$request;
                this.L$0 = flowCollector2;
                this.label = 1;
                obj = function1.invoke(this);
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

    public static final <T> Object doRequest(Flow<? extends T> flow, Function1<? super FlowRequestBuilder<T>, Unit> function1, Continuation<? super Unit> continuation) {
        FlowRequestBuilder flowRequestBuilder = new FlowRequestBuilder(flow);
        function1.invoke(flowRequestBuilder);
        Object objCollect = FlowKt.collect(flowRequestBuilder.getFlow(), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static final Gson getGson() {
        return (Gson) gson$delegate.getValue();
    }

    public static final <T> Type gsonTypeOf() {
        Intrinsics.needClassReification();
        Type type = new TypeToken<T>() {
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
        return type;
    }

    public static final <T> Flow<T> loadAsFlow(Function1<? super Continuation<? super T>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, "request");
        return FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(function1, null)), Dispatchers.getIO());
    }

    public static final boolean stringOfType(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (type instanceof Class) && Intrinsics.areEqual("java.lang.String", ((Class) type).getCanonicalName());
    }

    public static final <T> Object suspendRequest(String str, Object obj, String str2, Map<String, String> map, Continuation<? super T> continuation) throws NetworkException {
        LRequest.Builder builder = new LRequest.Builder();
        if (Intrinsics.areEqual(str2, "GET")) {
            builder.get().url(str, obj instanceof Map ? (Map) obj : null);
        } else if (Intrinsics.areEqual(str2, "POST")) {
            LRequestBody lRequestBodyCreate = LRequestBody.create(new Gson().toJson(obj));
            Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(Gson().toJson(data))");
            LRequest.Builder.url$default(builder.post(lRequestBodyCreate), str, null, 2, null);
        }
        if (map != null && (!map.isEmpty())) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builder.header(entry.getKey(), entry.getValue());
            }
        }
        LRequest lRequestBuild = builder.build();
        InlineMarker.mark(0);
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        LCall lCall = new LCall(lRequestBuild);
        Intrinsics.needClassReification();
        lCall.execute(new HttpRequestExtKt$suspendRequest$3$1(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        InlineMarker.mark(1);
        return result;
    }

    public static Object suspendRequest$default(String str, Object obj, String str2, Map map, Continuation continuation, int i, Object obj2) throws NetworkException {
        if ((i & 2) != 0) {
            obj = null;
        }
        if ((i & 4) != 0) {
            str2 = "GET";
        }
        if ((i & 8) != 0) {
            map = null;
        }
        LRequest.Builder builder = new LRequest.Builder();
        if (Intrinsics.areEqual(str2, "GET")) {
            builder.get().url(str, obj instanceof Map ? (Map) obj : null);
        } else if (Intrinsics.areEqual(str2, "POST")) {
            LRequestBody lRequestBodyCreate = LRequestBody.create(new Gson().toJson(obj));
            Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(Gson().toJson(data))");
            LRequest.Builder.url$default(builder.post(lRequestBodyCreate), str, null, 2, null);
        }
        if (map != null && (!map.isEmpty())) {
            for (Map.Entry entry : map.entrySet()) {
                builder.header((String) entry.getKey(), (String) entry.getValue());
            }
        }
        LRequest lRequestBuild = builder.build();
        InlineMarker.mark(0);
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        LCall lCall = new LCall(lRequestBuild);
        Intrinsics.needClassReification();
        lCall.execute(new HttpRequestExtKt$suspendRequest$3$1(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        InlineMarker.mark(1);
        return result;
    }
}
