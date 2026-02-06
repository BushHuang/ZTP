package com.xh.module.taskrewardstu.modules.clock.event;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/clock/event/ClockModelChangeEvent;", "", "model", "", "(I)V", "getModel", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClockModelChangeEvent {
    public static final int MODEL_TEXT = 10;
    public static final int MODEL_WATCH = 11;
    private final int model;

    public ClockModelChangeEvent(int i) {
        this.model = i;
    }

    public static ClockModelChangeEvent copy$default(ClockModelChangeEvent clockModelChangeEvent, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = clockModelChangeEvent.model;
        }
        return clockModelChangeEvent.copy(i);
    }

    public final int getModel() {
        return this.model;
    }

    public final ClockModelChangeEvent copy(int model) {
        return new ClockModelChangeEvent(model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ClockModelChangeEvent) && this.model == ((ClockModelChangeEvent) other).model;
    }

    public final int getModel() {
        return this.model;
    }

    public int hashCode() {
        return this.model;
    }

    public String toString() {
        return "ClockModelChangeEvent(model=" + this.model + ')';
    }
}
