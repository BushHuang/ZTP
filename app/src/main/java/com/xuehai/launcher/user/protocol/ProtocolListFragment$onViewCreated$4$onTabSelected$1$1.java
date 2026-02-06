package com.xuehai.launcher.user.protocol;

import com.google.android.material.tabs.TabLayout;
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
@DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolListFragment$onViewCreated$4$onTabSelected$1$1", f = "ProtocolListFragment.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
final class ProtocolListFragment$onViewCreated$4$onTabSelected$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final TabLayout.Tab $it;
    int label;
    final ProtocolListFragment this$0;

    ProtocolListFragment$onViewCreated$4$onTabSelected$1$1(ProtocolListFragment protocolListFragment, TabLayout.Tab tab, Continuation<? super ProtocolListFragment$onViewCreated$4$onTabSelected$1$1> continuation) {
        super(2, continuation);
        this.this$0 = protocolListFragment;
        this.$it = tab;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProtocolListFragment$onViewCreated$4$onTabSelected$1$1(this.this$0, this.$it, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProtocolListFragment$onViewCreated$4$onTabSelected$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.this$0.getViewModel().updateTabIndex(this.$it.getPosition(), this) == coroutine_suspended) {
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
