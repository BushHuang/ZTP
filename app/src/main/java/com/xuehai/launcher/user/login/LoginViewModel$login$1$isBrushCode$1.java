package com.xuehai.launcher.user.login;

import com.xuehai.launcher.common.model.ModelFactory;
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
@DebugMetadata(c = "com.xuehai.launcher.user.login.LoginViewModel$login$1$isBrushCode$1", f = "LoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class LoginViewModel$login$1$isBrushCode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final String $accountName;
    final boolean $expectLocal;
    int label;
    final LoginViewModel this$0;

    LoginViewModel$login$1$isBrushCode$1(LoginViewModel loginViewModel, String str, boolean z, Continuation<? super LoginViewModel$login$1$isBrushCode$1> continuation) {
        super(2, continuation);
        this.this$0 = loginViewModel;
        this.$accountName = str;
        this.$expectLocal = z;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$login$1$isBrushCode$1(this.this$0, this.$accountName, this.$expectLocal, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((LoginViewModel$login$1$isBrushCode$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(ModelFactory.getMdmModel().checkBrushCode(this.this$0.curSecretKey, this.$accountName, this.$expectLocal));
    }
}
