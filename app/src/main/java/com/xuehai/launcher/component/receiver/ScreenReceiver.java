package com.xuehai.launcher.component.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.xuehai.launcher.common.event.ScreenOffEvent;
import com.xuehai.launcher.common.poll.PollInterfaceManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.receiver.ScreenState;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/component/receiver/ScreenReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "register", "unregisterReceiver", "Companion", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ScreenReceiver extends BroadcastReceiver {

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<MutableStateFlow<ScreenState>> screenStateEmitFlow$delegate = LazyKt.lazy(new Function0<MutableStateFlow<ScreenState>>() {
        @Override
        public final MutableStateFlow<ScreenState> invoke() {
            return StateFlowKt.MutableStateFlow(ScreenState.ScreenOn.INSTANCE);
        }
    });
    private static final Lazy<MutableStateFlow<ScreenState>> screenState$delegate = LazyKt.lazy(new Function0<MutableStateFlow<ScreenState>>() {
        @Override
        public final MutableStateFlow<ScreenState> invoke() {
            return ScreenReceiver.INSTANCE.getScreenStateEmitFlow();
        }
    });

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/component/receiver/ScreenReceiver$Companion;", "", "()V", "screenState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/xuehai/launcher/component/receiver/ScreenState;", "getScreenState", "()Lkotlinx/coroutines/flow/StateFlow;", "screenState$delegate", "Lkotlin/Lazy;", "screenStateEmitFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "getScreenStateEmitFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "screenStateEmitFlow$delegate", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MutableStateFlow<ScreenState> getScreenStateEmitFlow() {
            return (MutableStateFlow) ScreenReceiver.screenStateEmitFlow$delegate.getValue();
        }

        public final StateFlow<ScreenState> getScreenState() {
            return (StateFlow) ScreenReceiver.screenState$delegate.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.receiver.ScreenReceiver$onReceive$1", f = "ScreenReceiver.kt", i = {}, l = {43, 48, 59}, m = "invokeSuspend", n = {}, s = {})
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
            String action;
            Long latelyUseDate;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Intent intent = this.$intent;
                if (intent != null && (action = intent.getAction()) != null) {
                    if (Intrinsics.areEqual("android.intent.action.SCREEN_OFF", action)) {
                        MyLog.i("[Lc]::", "屏幕锁屏: ACTION_SCREEN_OFF");
                        MutableStateFlow screenStateEmitFlow = ScreenReceiver.INSTANCE.getScreenStateEmitFlow();
                        ScreenState.ScreenOff screenOff = ScreenState.ScreenOff.INSTANCE;
                        this.label = 1;
                        if (screenStateEmitFlow.emit(screenOff, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        EventBus.getDefault().post(new ScreenOffEvent());
                    } else if (Intrinsics.areEqual("android.intent.action.USER_PRESENT", action)) {
                        MyLog.i("[Lc]::", "屏幕解锁: ACTION_USER_PRESENT");
                        MutableStateFlow screenStateEmitFlow2 = ScreenReceiver.INSTANCE.getScreenStateEmitFlow();
                        ScreenState.UserPresent userPresent = ScreenState.UserPresent.INSTANCE;
                        this.label = 2;
                        if (screenStateEmitFlow2.emit(userPresent, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        latelyUseDate = LauncherSPUtil.getLatelyUseDate();
                        Intrinsics.checkNotNullExpressionValue(latelyUseDate, "getLatelyUseDate()");
                        if (latelyUseDate.longValue() < DayUtils.floorToDayStart(System.currentTimeMillis())) {
                        }
                    } else {
                        MyLog.i("[Lc]::", "屏幕亮屏");
                        MutableStateFlow screenStateEmitFlow3 = ScreenReceiver.INSTANCE.getScreenStateEmitFlow();
                        ScreenState.ScreenOn screenOn = ScreenState.ScreenOn.INSTANCE;
                        this.label = 3;
                        if (screenStateEmitFlow3.emit(screenOn, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                EventBus.getDefault().post(new ScreenOffEvent());
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                latelyUseDate = LauncherSPUtil.getLatelyUseDate();
                Intrinsics.checkNotNullExpressionValue(latelyUseDate, "getLatelyUseDate()");
                if (latelyUseDate.longValue() < DayUtils.floorToDayStart(System.currentTimeMillis())) {
                    LauncherSPUtil.setLatelyUseDate(Boxing.boxLong(System.currentTimeMillis()));
                    PollInterfaceManager.INSTANCE.resetErrorInfos();
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.receiver.ScreenReceiver$register$1", f = "ScreenReceiver.kt", i = {0}, l = {84}, m = "invokeSuspend", n = {"screenState"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Context $context;
        Object L$0;
        int label;

        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            ScreenState screenState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object systemService = this.$context.getSystemService("power");
                    if (systemService == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.os.PowerManager");
                    }
                    ScreenState screenState2 = ((PowerManager) systemService).isInteractive() ? ScreenState.ScreenOn.INSTANCE : ScreenState.ScreenOff.INSTANCE;
                    this.L$0 = screenState2;
                    this.label = 1;
                    if (ScreenReceiver.INSTANCE.getScreenStateEmitFlow().emit(screenState2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenState = screenState2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    screenState = (ScreenState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                MyLog.i("[Lc]::", "初始化屏幕亮屏状态: " + screenState);
            } catch (Throwable th) {
                MyLog.e("[Lc]::", "初始化屏幕亮屏状态失败", th);
            }
            return Unit.INSTANCE;
        }
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        ThreadPlugins.INSTANCE.getMyScope().launchInMulti(new AnonymousClass1(intent, null));
    }

    public final void register(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        context.registerReceiver(this, intentFilter);
        ThreadPlugins.INSTANCE.getMyScope().launchInMulti(new AnonymousClass1(context, null));
    }

    public final void unregisterReceiver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.unregisterReceiver(this);
    }
}
