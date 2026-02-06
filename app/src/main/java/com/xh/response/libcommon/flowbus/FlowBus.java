package com.xh.response.libcommon.flowbus;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J+\u0010\u0003\u001a\u00020\u00042#\u0010\u0005\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0002J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0011J+\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00130\u000e\"\u0006\b\u0000\u0010\u0013\u0018\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0086\bJ+\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00130\u000e\"\u0006\b\u0000\u0010\u0013\u0018\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0086\bJ\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0007¨\u0006\u0018"}, d2 = {"Lcom/xh/response/libcommon/flowbus/FlowBus;", "", "()V", "bindLogger", "", "log", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "msg", "getFlowBusCore", "Lcom/xh/response/libcommon/flowbus/FlowBusCore;", "observeEvent", "Lkotlinx/coroutines/flow/Flow;", "eventName", "isSticky", "", "observeWith", "T", "observeWithSub", "postEvent", "event", "Companion", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FlowBus {

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<FlowBus> instance$delegate = LazyKt.lazy(new Function0<FlowBus>() {
        @Override
        public final FlowBus invoke() {
            return new FlowBus(null);
        }
    });

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0004H\u0007R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/xh/response/libcommon/flowbus/FlowBus$Companion;", "", "()V", "instance", "Lcom/xh/response/libcommon/flowbus/FlowBus;", "getInstance", "()Lcom/xh/response/libcommon/flowbus/FlowBus;", "instance$delegate", "Lkotlin/Lazy;", "get", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final FlowBus getInstance() {
            return (FlowBus) FlowBus.instance$delegate.getValue();
        }

        @JvmStatic
        public final FlowBus get() {
            return getInstance();
        }
    }

    private FlowBus() {
    }

    public FlowBus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    public static final FlowBus get() {
        return INSTANCE.get();
    }

    private final FlowBusCore getFlowBusCore() {
        return (FlowBusCore) ApplicationViewModelProvider.INSTANCE.getScopeViewModel(FlowBusCore.class);
    }

    public static Flow observeEvent$default(FlowBus flowBus, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return flowBus.observeEvent(str, z);
    }

    public static Flow observeWith$default(FlowBus flowBus, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            Intrinsics.reifiedOperationMarker(4, "T");
            String name = Object.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "T::class.java.name");
            str = name;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(str, "eventName");
        Flow<Object> flowObserveEvent = flowBus.observeEvent(str, z);
        Intrinsics.needClassReification();
        return new FlowBus$observeWith$$inlined$filterIsInstance$1(flowObserveEvent);
    }

    public static Flow observeWithSub$default(FlowBus flowBus, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            Intrinsics.reifiedOperationMarker(4, "T");
            String name = Object.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "T::class.java.name");
            str = name;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(str, "eventName");
        Intrinsics.reifiedOperationMarker(4, "T");
        Flow<Object> flowObserveEvent = flowBus.observeEvent(str, z);
        Intrinsics.needClassReification();
        return new FlowBus$observeWithSub$$inlined$mapNotNull$1(flowObserveEvent, Object.class);
    }

    public static void postEvent$default(FlowBus flowBus, Object obj, String str, int i, Object obj2) {
        if ((i & 2) != 0) {
            str = obj.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(str, "fun postEvent(event: Any…t(eventName, event)\n    }");
        }
        flowBus.postEvent(obj, str);
    }

    public final void bindLogger(Function1<? super String, Unit> log) {
        getFlowBusCore().bindLogger(log);
    }

    public final Flow<Object> observeEvent(String eventName, boolean isSticky) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return getFlowBusCore().observeEvent(eventName, isSticky);
    }

    public final <T> Flow<T> observeWith(String eventName, boolean isSticky) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Flow<Object> flowObserveEvent = observeEvent(eventName, isSticky);
        Intrinsics.needClassReification();
        return new FlowBus$observeWith$$inlined$filterIsInstance$1(flowObserveEvent);
    }

    public final <T> Flow<T> observeWithSub(String eventName, boolean isSticky) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.reifiedOperationMarker(4, "T");
        Flow<Object> flowObserveEvent = observeEvent(eventName, isSticky);
        Intrinsics.needClassReification();
        return new FlowBus$observeWithSub$$inlined$mapNotNull$1(flowObserveEvent, Object.class);
    }

    public final void postEvent(Object event, String eventName) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        getFlowBusCore().postEvent(eventName, event);
    }
}
