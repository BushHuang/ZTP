package com.xuehai.launcher.user.signature;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.user.signature.SignatureContactViewModel$contactChoiceList$1", f = "SignatureContactViewModel.kt", i = {}, l = {20}, m = "invokeSuspend", n = {}, s = {})
final class SignatureContactViewModel$contactChoiceList$1 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends String>>, Continuation<? super Unit>, Object> {
    private Object L$0;
    int label;

    SignatureContactViewModel$contactChoiceList$1(Continuation<? super SignatureContactViewModel$contactChoiceList$1> continuation) {
        super(2, continuation);
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SignatureContactViewModel$contactChoiceList$1 signatureContactViewModel$contactChoiceList$1 = new SignatureContactViewModel$contactChoiceList$1(continuation);
        signatureContactViewModel$contactChoiceList$1.L$0 = obj;
        return signatureContactViewModel$contactChoiceList$1;
    }

    @Override
    public Object invoke(FlowCollector<? super List<? extends String>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super List<String>>) flowCollector, continuation);
    }

    public final Object invoke2(FlowCollector<? super List<String>> flowCollector, Continuation<? super Unit> continuation) {
        return ((SignatureContactViewModel$contactChoiceList$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (((FlowCollector) this.L$0).emit(CollectionsKt.arrayListOf("爸爸", "妈妈", "爷爷", "奶奶", "外公", "外婆", "其他"), this) == coroutine_suspended) {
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
