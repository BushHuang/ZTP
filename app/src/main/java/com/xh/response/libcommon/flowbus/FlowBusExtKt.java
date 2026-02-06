package com.xh.response.libcommon.flowbus;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001a+\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\b0\u0001\"\u0006\b\u0000\u0010\b\u0018\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0086\b\u001a+\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\u0001\"\u0006\b\u0000\u0010\b\u0018\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0086\b\u001a\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004¨\u0006\r"}, d2 = {"observeEvent", "Lkotlinx/coroutines/flow/Flow;", "", "eventName", "", "isSticky", "", "observeEventWith", "T", "observeEventWithSub", "postEvent", "", "event", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class FlowBusExtKt {
    public static final Flow<Object> observeEvent(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "eventName");
        return FlowBus.INSTANCE.get().observeEvent(str, z);
    }

    public static Flow observeEvent$default(String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return observeEvent(str, z);
    }

    public static final <T> Flow<T> observeEventWith(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "eventName");
        Flow<Object> flowObserveEvent = FlowBus.INSTANCE.get().observeEvent(str, z);
        Intrinsics.needClassReification();
        return new FlowBusExtKt$observeEventWith$$inlined$observeWith$1(flowObserveEvent);
    }

    public static Flow observeEventWith$default(String str, boolean z, int i, Object obj) {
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
        Flow<Object> flowObserveEvent = FlowBus.INSTANCE.get().observeEvent(str, z);
        Intrinsics.needClassReification();
        return new FlowBusExtKt$observeEventWith$$inlined$observeWith$1(flowObserveEvent);
    }

    public static final <T> Flow<T> observeEventWithSub(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "eventName");
        FlowBus flowBus = FlowBus.INSTANCE.get();
        Intrinsics.reifiedOperationMarker(4, "T");
        Flow<Object> flowObserveEvent = flowBus.observeEvent(str, z);
        Intrinsics.needClassReification();
        return new FlowBusExtKt$observeEventWithSub$$inlined$observeWithSub$1(flowObserveEvent, Object.class);
    }

    public static Flow observeEventWithSub$default(String str, boolean z, int i, Object obj) {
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
        FlowBus flowBus = FlowBus.INSTANCE.get();
        Intrinsics.reifiedOperationMarker(4, "T");
        Flow<Object> flowObserveEvent = flowBus.observeEvent(str, z);
        Intrinsics.needClassReification();
        return new FlowBusExtKt$observeEventWithSub$$inlined$observeWithSub$1(flowObserveEvent, Object.class);
    }

    public static final void postEvent(Object obj, String str) {
        Intrinsics.checkNotNullParameter(obj, "event");
        Intrinsics.checkNotNullParameter(str, "eventName");
        FlowBus.INSTANCE.get().postEvent(obj, str);
    }

    public static void postEvent$default(Object obj, String str, int i, Object obj2) {
        if ((i & 2) != 0) {
            str = obj.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(str, "fun postEvent(event: Any…Event(event, eventName)\n}");
        }
        postEvent(obj, str);
    }
}
