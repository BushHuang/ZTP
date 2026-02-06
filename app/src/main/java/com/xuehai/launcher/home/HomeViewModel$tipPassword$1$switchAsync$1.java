package com.xuehai.launcher.home;

import com.xuehai.launcher.common.data.entity.PwdChangeSwitch;
import com.xuehai.launcher.common.model.ModelFactory;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/xuehai/launcher/common/data/entity/PwdChangeSwitch;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$tipPassword$1$switchAsync$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HomeViewModel$tipPassword$1$switchAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PwdChangeSwitch>, Object> {
    int label;

    HomeViewModel$tipPassword$1$switchAsync$1(Continuation<? super HomeViewModel$tipPassword$1$switchAsync$1> continuation) {
        super(2, continuation);
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$tipPassword$1$switchAsync$1(continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PwdChangeSwitch> continuation) {
        return ((HomeViewModel$tipPassword$1$switchAsync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return ModelFactory.getAccountModel().getPasswordTipSwitch();
    }
}
