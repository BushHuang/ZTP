package com.xh.response.libcommon.base;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xh.response.libcommon.base.LibBaseRequestModel$checkUserIdAndChildUserId$2$1", f = "LibBaseRequestModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class LibBaseRequestModel$checkUserIdAndChildUserId$2$1<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
    final Throwable $it;
    int label;

    LibBaseRequestModel$checkUserIdAndChildUserId$2$1(Throwable th, Continuation<? super LibBaseRequestModel$checkUserIdAndChildUserId$2$1> continuation) {
        super(2, continuation);
        this.$it = th;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LibBaseRequestModel$checkUserIdAndChildUserId$2$1(this.$it, continuation);
    }

    @Override
    public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        return ((LibBaseRequestModel$checkUserIdAndChildUserId$2$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        throw this.$it;
    }
}
