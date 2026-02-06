package com.xh.module.taskrewardstu.event;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/xh/module/taskrewardstu/event/FlutterChannelEvents;", "", "method", "", "arguments", "(Ljava/lang/String;Ljava/lang/Object;)V", "getArguments", "()Ljava/lang/Object;", "setArguments", "(Ljava/lang/Object;)V", "getMethod", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FlutterChannelEvents {
    private Object arguments;
    private final String method;

    public FlutterChannelEvents(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "method");
        this.method = str;
        this.arguments = obj;
    }

    public FlutterChannelEvents(String str, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : obj);
    }

    public static FlutterChannelEvents copy$default(FlutterChannelEvents flutterChannelEvents, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = flutterChannelEvents.method;
        }
        if ((i & 2) != 0) {
            obj = flutterChannelEvents.arguments;
        }
        return flutterChannelEvents.copy(str, obj);
    }

    public final String getMethod() {
        return this.method;
    }

    public final Object getArguments() {
        return this.arguments;
    }

    public final FlutterChannelEvents copy(String method, Object arguments) {
        Intrinsics.checkNotNullParameter(method, "method");
        return new FlutterChannelEvents(method, arguments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlutterChannelEvents)) {
            return false;
        }
        FlutterChannelEvents flutterChannelEvents = (FlutterChannelEvents) other;
        return Intrinsics.areEqual(this.method, flutterChannelEvents.method) && Intrinsics.areEqual(this.arguments, flutterChannelEvents.arguments);
    }

    public final Object getArguments() {
        return this.arguments;
    }

    public final String getMethod() {
        return this.method;
    }

    public int hashCode() {
        int iHashCode = this.method.hashCode() * 31;
        Object obj = this.arguments;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final void setArguments(Object obj) {
        this.arguments = obj;
    }

    public String toString() {
        return "FlutterChannelEvents(method=" + this.method + ", arguments=" + this.arguments + ')';
    }
}
