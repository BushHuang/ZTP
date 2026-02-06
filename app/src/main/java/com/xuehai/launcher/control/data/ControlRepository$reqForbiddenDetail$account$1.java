package com.xuehai.launcher.control.data;

import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.data.cache.SessionData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/xuehai/launcher/common/data/entity/Account;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$reqForbiddenDetail$account$1", f = "ControlRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ControlRepository$reqForbiddenDetail$account$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Account>, Object> {
    int label;

    ControlRepository$reqForbiddenDetail$account$1(Continuation<? super ControlRepository$reqForbiddenDetail$account$1> continuation) {
        super(2, continuation);
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ControlRepository$reqForbiddenDetail$account$1(continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Account> continuation) {
        return ((ControlRepository$reqForbiddenDetail$account$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return SessionData.getAccount();
    }
}
