package com.xuehai.launcher.user.vm;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.user.vm.WeChatLoginBindModel$loginSuccess$1$needToSign$1", f = "WeChatLoginBindModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WeChatLoginBindModel$loginSuccess$1$needToSign$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    int label;
    final WeChatLoginBindModel this$0;

    WeChatLoginBindModel$loginSuccess$1$needToSign$1(WeChatLoginBindModel weChatLoginBindModel, Continuation<? super WeChatLoginBindModel$loginSuccess$1$needToSign$1> continuation) {
        super(2, continuation);
        this.this$0 = weChatLoginBindModel;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WeChatLoginBindModel$loginSuccess$1$needToSign$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((WeChatLoginBindModel$loginSuccess$1$needToSign$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(this.this$0.signatureRepository.needToSign());
    }
}
