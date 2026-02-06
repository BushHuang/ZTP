package com.xuehai.launcher.control.data;

import com.xuehai.launcher.db.room.entities.ControlMode;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$reqForbiddenDetailV2$modeId$1", f = "ControlRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ControlRepository$reqForbiddenDetailV2$modeId$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    int label;
    final ControlRepository this$0;

    ControlRepository$reqForbiddenDetailV2$modeId$1(ControlRepository controlRepository, Continuation<? super ControlRepository$reqForbiddenDetailV2$modeId$1> continuation) {
        super(2, continuation);
        this.this$0 = controlRepository;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ControlRepository$reqForbiddenDetailV2$modeId$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
        return ((ControlRepository$reqForbiddenDetailV2$modeId$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ControlMode studentSelectedControlMode$default = ControlRepository.getStudentSelectedControlMode$default(this.this$0, false, 1, null);
        return Boxing.boxLong(studentSelectedControlMode$default != null ? studentSelectedControlMode$default.getModeId() : -1L);
    }
}
