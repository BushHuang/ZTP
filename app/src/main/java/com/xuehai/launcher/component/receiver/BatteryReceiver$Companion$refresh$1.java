package com.xuehai.launcher.component.receiver;

import android.content.Context;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.util.BatteryStatus;
import com.xuehai.launcher.common.util.SystemUtil;
import com.xuehai.launcher.component.receiver.BatteryReceiver;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.component.receiver.BatteryReceiver$Companion$refresh$1", f = "BatteryReceiver.kt", i = {}, l = {43, 46}, m = "invokeSuspend", n = {}, s = {})
final class BatteryReceiver$Companion$refresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    BatteryReceiver$Companion$refresh$1(Continuation<? super BatteryReceiver$Companion$refresh$1> continuation) {
        super(2, continuation);
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BatteryReceiver$Companion$refresh$1(continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BatteryReceiver$Companion$refresh$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (BatteryReceiver.INSTANCE.getBatteryStatusTemp() != null) {
                MutableSharedFlow batteryStatusFlow = BatteryReceiver.INSTANCE.getBatteryStatusFlow();
                BatteryStatus batteryStatusTemp = BatteryReceiver.INSTANCE.getBatteryStatusTemp();
                Intrinsics.checkNotNull(batteryStatusTemp);
                this.label = 1;
                if (batteryStatusFlow.emit(batteryStatusTemp, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                BatteryReceiver.Companion companion = BatteryReceiver.INSTANCE;
                SystemUtil systemUtil = SystemUtil.INSTANCE;
                Context context = XhApplication.mContext;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                companion.setBatteryStatusTemp(systemUtil.getBatteryPercent(context));
                MutableSharedFlow batteryStatusFlow2 = BatteryReceiver.INSTANCE.getBatteryStatusFlow();
                BatteryStatus batteryStatusTemp2 = BatteryReceiver.INSTANCE.getBatteryStatusTemp();
                Intrinsics.checkNotNull(batteryStatusTemp2);
                this.label = 2;
                if (batteryStatusFlow2.emit(batteryStatusTemp2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
