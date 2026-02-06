package com.xh.module.taskrewardstu.modules.plan.helper;

import com.xh.module.taskrewardstu.modules.plan.helper.StudyPlanDownHelper;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "com/yzy/http/ApiRequestHelper$sendAsFlow$1", "com/yzy/http/ApiRequestHelper$sendAsFlow$$inlined$sendAsFlow$1", "com/xh/response/libcommon/extension/IHttpApiRequestExtKt$sendAsFlowWithTip$$inlined$sendAsFlow$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.yzy.http.ApiRequestHelper$sendAsFlow$1", f = "ApiRequestHelper.kt", i = {}, l = {51, 51}, m = "invokeSuspend", n = {}, s = {})
public final class StudyPlanDownHelper$loadPlanDownData$1$invoke$$inlined$sendAsFlowWithTip$2 extends SuspendLambda implements Function2<FlowCollector<? super StudyPlanDownHelper.PlanDownResponse>, Continuation<? super Unit>, Object> {
    final IHttpApiRequest $request;
    final Type $type;
    private Object L$0;
    int label;

    public StudyPlanDownHelper$loadPlanDownData$1$invoke$$inlined$sendAsFlowWithTip$2(IHttpApiRequest iHttpApiRequest, Type type, Continuation continuation) {
        super(2, continuation);
        this.$request = iHttpApiRequest;
        this.$type = type;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StudyPlanDownHelper$loadPlanDownData$1$invoke$$inlined$sendAsFlowWithTip$2 studyPlanDownHelper$loadPlanDownData$1$invoke$$inlined$sendAsFlowWithTip$2 = new StudyPlanDownHelper$loadPlanDownData$1$invoke$$inlined$sendAsFlowWithTip$2(this.$request, this.$type, continuation);
        studyPlanDownHelper$loadPlanDownData$1$invoke$$inlined$sendAsFlowWithTip$2.L$0 = obj;
        return studyPlanDownHelper$loadPlanDownData$1$invoke$$inlined$sendAsFlowWithTip$2;
    }

    @Override
    public final Object invoke(FlowCollector<? super StudyPlanDownHelper.PlanDownResponse> flowCollector, Continuation<? super Unit> continuation) {
        return ((StudyPlanDownHelper$loadPlanDownData$1$invoke$$inlined$sendAsFlowWithTip$2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = ApiRequestHelper.INSTANCE.sendAsSuspend(this.$request, this.$type, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit(obj, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
