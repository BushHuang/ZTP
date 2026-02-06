package com.xuehai.launcher.user.protocol;

import com.xuehai.launcher.user.protocol.ProtocolViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolViewModel$remoteToSign$1$3", f = "ProtocolViewModel.kt", i = {0}, l = {139}, m = "emit", n = {"this"}, s = {"L$0"})
final class ProtocolViewModel$remoteToSign$1$3$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final ProtocolViewModel.AnonymousClass1.AnonymousClass3<T> this$0;

    ProtocolViewModel$remoteToSign$1$3$emit$1(ProtocolViewModel.AnonymousClass1.AnonymousClass3<? super T> anonymousClass3, Continuation<? super ProtocolViewModel$remoteToSign$1$3$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass3;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(false, (Continuation<? super Unit>) this);
    }
}
