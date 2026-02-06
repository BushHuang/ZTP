package com.xuehai.launcher.component.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.xuehai.launcher.common.util.BatteryStatus;
import com.xuehai.launcher.common.util.SystemUtil;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/component/receiver/BatteryReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BatteryReceiver extends BroadcastReceiver {
    private static BatteryStatus batteryStatusTemp;

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<MutableSharedFlow<BatteryStatus>> batteryStatusFlow$delegate = LazyKt.lazy(new Function0<MutableSharedFlow<BatteryStatus>>() {
        @Override
        public final MutableSharedFlow<BatteryStatus> invoke() {
            return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        }
    });
    private static final Lazy<MutableSharedFlow<BatteryStatus>> batteryStatus$delegate = LazyKt.lazy(new Function0<MutableSharedFlow<BatteryStatus>>() {
        @Override
        public final MutableSharedFlow<BatteryStatus> invoke() {
            return BatteryReceiver.INSTANCE.getBatteryStatusFlow();
        }
    });

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/component/receiver/BatteryReceiver$Companion;", "", "()V", "batteryStatus", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/util/BatteryStatus;", "getBatteryStatus", "()Lkotlinx/coroutines/flow/Flow;", "batteryStatus$delegate", "Lkotlin/Lazy;", "batteryStatusFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "getBatteryStatusFlow", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "batteryStatusFlow$delegate", "batteryStatusTemp", "getBatteryStatusTemp", "()Lcom/xuehai/launcher/common/util/BatteryStatus;", "setBatteryStatusTemp", "(Lcom/xuehai/launcher/common/util/BatteryStatus;)V", "refresh", "", "register", "context", "Landroid/content/Context;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MutableSharedFlow<BatteryStatus> getBatteryStatusFlow() {
            return (MutableSharedFlow) BatteryReceiver.batteryStatusFlow$delegate.getValue();
        }

        public final Flow<BatteryStatus> getBatteryStatus() {
            return (Flow) BatteryReceiver.batteryStatus$delegate.getValue();
        }

        public final BatteryStatus getBatteryStatusTemp() {
            return BatteryReceiver.batteryStatusTemp;
        }

        public final void refresh() {
            BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new BatteryReceiver$Companion$refresh$1(null), 3, null);
        }

        public final void register(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            context.registerReceiver(new BatteryReceiver(), intentFilter);
        }

        public final void setBatteryStatusTemp(BatteryStatus batteryStatus) {
            BatteryReceiver.batteryStatusTemp = batteryStatus;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.receiver.BatteryReceiver$onReceive$1", f = "BatteryReceiver.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Intent $intent;
        int label;

        AnonymousClass1(Intent intent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$intent = intent;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$intent, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BatteryReceiver.INSTANCE.setBatteryStatusTemp(SystemUtil.INSTANCE.getBatteryPercent(this.$intent));
                if (BatteryReceiver.INSTANCE.getBatteryStatusTemp() != null) {
                    MutableSharedFlow batteryStatusFlow = BatteryReceiver.INSTANCE.getBatteryStatusFlow();
                    BatteryStatus batteryStatusTemp = BatteryReceiver.INSTANCE.getBatteryStatusTemp();
                    Intrinsics.checkNotNull(batteryStatusTemp);
                    this.label = 1;
                    if (batteryStatusFlow.emit(batteryStatusTemp, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null && action.hashCode() == -1538406691 && action.equals("android.intent.action.BATTERY_CHANGED")) {
            BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass1(intent, null), 3, null);
        }
    }
}
