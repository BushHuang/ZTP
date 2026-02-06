package com.xh.response.libcommon.flowbus;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J+\u0010\u000f\u001a\u00020\u000e2#\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0007R6\u0010\u0003\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006`\bX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xh/response/libcommon/flowbus/FlowBusCore;", "Landroidx/lifecycle/ViewModel;", "()V", "eventFlows", "Ljava/util/HashMap;", "", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "Lkotlin/collections/HashMap;", "logger", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "msg", "", "bindLogger", "log", "getFlow", "eventName", "isSticky", "", "observeEvent", "postEvent", "event", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FlowBusCore extends ViewModel {
    private final HashMap<String, MutableSharedFlow<Object>> eventFlows = new HashMap<>();
    private Function1<? super String, Unit> logger;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.flowbus.FlowBusCore$postEvent$1", f = "FlowBusCore.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Object $event;
        final String $eventName;
        int label;

        AnonymousClass1(String str, Object obj, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$eventName = str;
            this.$event = obj;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlowBusCore.this.new AnonymousClass1(this.$eventName, this.$event, continuation);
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
                this.label = 1;
                if (FlowBusCore.getFlow$default(FlowBusCore.this, this.$eventName, false, 2, null).emit(this.$event, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FlowBusCore.this.log("end postEvent(" + this.$eventName + ')');
            return Unit.INSTANCE;
        }
    }

    private final MutableSharedFlow<Object> getFlow(String eventName, boolean isSticky) {
        MutableSharedFlow<Object> mutableSharedFlow = this.eventFlows.get(eventName);
        if (mutableSharedFlow != null) {
            return mutableSharedFlow;
        }
        MutableSharedFlow<Object> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(isSticky ? 1 : 0, Integer.MAX_VALUE, BufferOverflow.SUSPEND);
        this.eventFlows.put(eventName, MutableSharedFlow);
        return MutableSharedFlow;
    }

    static MutableSharedFlow getFlow$default(FlowBusCore flowBusCore, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return flowBusCore.getFlow(str, z);
    }

    private final void log(String msg) {
        Function1<? super String, Unit> function1 = this.logger;
        if (function1 == null) {
            return;
        }
        function1.invoke(msg);
    }

    public final void bindLogger(Function1<? super String, Unit> log) {
        this.logger = log;
    }

    public final MutableSharedFlow<Object> observeEvent(String eventName, boolean isSticky) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return getFlow(eventName, isSticky);
    }

    public final void postEvent(String eventName, Object event) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(event, "event");
        log("start postEvent(" + eventName + ',' + event + ')');
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(eventName, event, null), 3, null);
    }
}
