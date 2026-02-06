package com.xuehai.launcher.control.v2.viewmodel;

import com.xuehai.launcher.common.data.entity.CurfewTime;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.xuehai.launcher.control.v2.data.ControlTimeEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.control.v2.viewmodel.CurfewTimeViewModel$loadControlData$1$actualCurfewAsync$1", f = "CurfewTimeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CurfewTimeViewModel$loadControlData$1$actualCurfewAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ControlTimeEntity>, Object> {
    final CurfewTime $curfewTime;
    int label;

    CurfewTimeViewModel$loadControlData$1$actualCurfewAsync$1(CurfewTime curfewTime, Continuation<? super CurfewTimeViewModel$loadControlData$1$actualCurfewAsync$1> continuation) {
        super(2, continuation);
        this.$curfewTime = curfewTime;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CurfewTimeViewModel$loadControlData$1$actualCurfewAsync$1(this.$curfewTime, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ControlTimeEntity> continuation) {
        return ((CurfewTimeViewModel$loadControlData$1$actualCurfewAsync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        CurfewTime.Curfew curfew;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CurfewTime curfewTime = this.$curfewTime;
        if (curfewTime == null || (curfew = curfewTime.getCurfew()) == null) {
            return null;
        }
        ControlTimeEntity controlTimeEntityObtain = ControlTimeEntity.INSTANCE.obtain(curfew);
        controlTimeEntityObtain.setTitle("实际管控时段");
        controlTimeEntityObtain.setHideDetail(controlTimeEntityObtain.getControlStatus() == ControlStatus.CLOSE_CONTROL);
        return controlTimeEntityObtain;
    }
}
