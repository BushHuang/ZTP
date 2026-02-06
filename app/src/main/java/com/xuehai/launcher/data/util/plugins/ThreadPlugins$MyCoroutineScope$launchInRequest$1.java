package com.xuehai.launcher.data.util.plugins;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.data.util.plugins.ThreadPlugins$MyCoroutineScope$launchInRequest$1", f = "ThreadPlugins.kt", i = {}, l = {350}, m = "invokeSuspend", n = {}, s = {})
final class ThreadPlugins$MyCoroutineScope$launchInRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
    private Object L$0;
    int label;

    ThreadPlugins$MyCoroutineScope$launchInRequest$1(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ThreadPlugins$MyCoroutineScope$launchInRequest$1> continuation) {
        super(2, continuation);
        this.$block = function2;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ThreadPlugins$MyCoroutineScope$launchInRequest$1 threadPlugins$MyCoroutineScope$launchInRequest$1 = new ThreadPlugins$MyCoroutineScope$launchInRequest$1(this.$block, continuation);
        threadPlugins$MyCoroutineScope$launchInRequest$1.L$0 = obj;
        return threadPlugins$MyCoroutineScope$launchInRequest$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThreadPlugins$MyCoroutineScope$launchInRequest$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = this.$block;
            this.label = 1;
            if (function2.invoke(coroutineScope, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
