package com.xuehai.launcher.home;

import com.xuehai.launcher.home.HomeViewData;
import com.zaze.utils.date.DateUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.home.HomeTopViewModel$dateTimeTask$1$run$1", f = "HomeTopViewModel.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
final class HomeTopViewModel$dateTimeTask$1$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final HomeTopViewModel this$0;

    HomeTopViewModel$dateTimeTask$1$run$1(HomeTopViewModel homeTopViewModel, Continuation<? super HomeTopViewModel$dateTimeTask$1$run$1> continuation) {
        super(2, continuation);
        this.this$0 = homeTopViewModel;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeTopViewModel$dateTimeTask$1$run$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeTopViewModel$dateTimeTask$1$run$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            MutableSharedFlow<HomeViewData.ClockTime> clockTime = this.this$0.getClockTime();
            this.label = 1;
            if (clockTime.emit(new HomeViewData.ClockTime(DateUtil.timeMillisToString$default(jCurrentTimeMillis, "MM月dd日", null, 4, null) + ' ' + DateUtil.getWeek(jCurrentTimeMillis).getCn_s(), DateUtil.timeMillisToString$default(jCurrentTimeMillis, "HH:mm", null, 4, null)), this) == coroutine_suspended) {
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
