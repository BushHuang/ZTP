package com.xuehai.launcher.reminder;

import com.xuehai.launcher.reminder.dialog.MaterialDialog;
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
@DebugMetadata(c = "com.xuehai.launcher.reminder.CheckUpdateReminderCenter$dismissAlertDialog$1$1", f = "CheckUpdateReminderCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CheckUpdateReminderCenter$dismissAlertDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final MaterialDialog $it;
    int label;

    CheckUpdateReminderCenter$dismissAlertDialog$1$1(MaterialDialog materialDialog, Continuation<? super CheckUpdateReminderCenter$dismissAlertDialog$1$1> continuation) {
        super(2, continuation);
        this.$it = materialDialog;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckUpdateReminderCenter$dismissAlertDialog$1$1(this.$it, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CheckUpdateReminderCenter$dismissAlertDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$it.dismiss();
        return Unit.INSTANCE;
    }
}
