package com.xh.module.taskrewardstu.event;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/xh/module/taskrewardstu/event/RefreshDailyTaskListEvent;", "", "startDateTime", "", "(Ljava/lang/Long;)V", "getStartDateTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "copy", "(Ljava/lang/Long;)Lcom/xh/module/taskrewardstu/event/RefreshDailyTaskListEvent;", "equals", "", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RefreshDailyTaskListEvent {
    private final Long startDateTime;

    public RefreshDailyTaskListEvent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public RefreshDailyTaskListEvent(Long l) {
        this.startDateTime = l;
    }

    public RefreshDailyTaskListEvent(Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l);
    }

    public static RefreshDailyTaskListEvent copy$default(RefreshDailyTaskListEvent refreshDailyTaskListEvent, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            l = refreshDailyTaskListEvent.startDateTime;
        }
        return refreshDailyTaskListEvent.copy(l);
    }

    public final Long getStartDateTime() {
        return this.startDateTime;
    }

    public final RefreshDailyTaskListEvent copy(Long startDateTime) {
        return new RefreshDailyTaskListEvent(startDateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RefreshDailyTaskListEvent) && Intrinsics.areEqual(this.startDateTime, ((RefreshDailyTaskListEvent) other).startDateTime);
    }

    public final Long getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        Long l = this.startDateTime;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public String toString() {
        return "RefreshDailyTaskListEvent(startDateTime=" + this.startDateTime + ')';
    }
}
