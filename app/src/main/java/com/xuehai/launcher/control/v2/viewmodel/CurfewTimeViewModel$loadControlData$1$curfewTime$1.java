package com.xuehai.launcher.control.v2.viewmodel;

import com.xuehai.launcher.common.data.entity.CurfewTime;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/xuehai/launcher/common/data/entity/CurfewTime;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.control.v2.viewmodel.CurfewTimeViewModel$loadControlData$1$curfewTime$1", f = "CurfewTimeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CurfewTimeViewModel$loadControlData$1$curfewTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CurfewTime>, Object> {
    final long $studentId;
    int label;
    final CurfewTimeViewModel this$0;

    CurfewTimeViewModel$loadControlData$1$curfewTime$1(CurfewTimeViewModel curfewTimeViewModel, long j, Continuation<? super CurfewTimeViewModel$loadControlData$1$curfewTime$1> continuation) {
        super(2, continuation);
        this.this$0 = curfewTimeViewModel;
        this.$studentId = j;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CurfewTimeViewModel$loadControlData$1$curfewTime$1(this.this$0, this.$studentId, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CurfewTime> continuation) {
        return ((CurfewTimeViewModel$loadControlData$1$curfewTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            return this.this$0.controlRepository.requestStudentCurfewDetail(this.$studentId);
        } catch (Exception e) {
            this.this$0.toastMessage("获取夜禁时段失败: " + e.getMessage());
            return (CurfewTime) null;
        }
    }
}
