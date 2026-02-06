package com.xh.module.taskrewardstu.modules.quality.helper;

import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskRangeHelper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$DefNetItemConfig;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskRangeHelper$getGradeItemFromNet$req$2", f = "QualityTaskRangeHelper.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
final class QualityTaskRangeHelper$getGradeItemFromNet$req$2 extends SuspendLambda implements Function3<FlowCollector<? super QualityTaskRangeHelper.DefNetItemConfig>, Throwable, Continuation<? super Unit>, Object> {
    private Object L$0;
    int label;

    QualityTaskRangeHelper$getGradeItemFromNet$req$2(Continuation<? super QualityTaskRangeHelper$getGradeItemFromNet$req$2> continuation) {
        super(3, continuation);
    }

    @Override
    public final Object invoke(FlowCollector<? super QualityTaskRangeHelper.DefNetItemConfig> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        QualityTaskRangeHelper$getGradeItemFromNet$req$2 qualityTaskRangeHelper$getGradeItemFromNet$req$2 = new QualityTaskRangeHelper$getGradeItemFromNet$req$2(continuation);
        qualityTaskRangeHelper$getGradeItemFromNet$req$2.L$0 = flowCollector;
        return qualityTaskRangeHelper$getGradeItemFromNet$req$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (((FlowCollector) this.L$0).emit(new QualityTaskRangeHelper.DefNetItemConfig(QualityTaskRangeHelper.getGradeDef$default(QualityTaskRangeHelper.INSTANCE, null, 1, null), QualityTaskRangeHelper.getSemesterDef$default(QualityTaskRangeHelper.INSTANCE, null, 1, null)), this) == coroutine_suspended) {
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
