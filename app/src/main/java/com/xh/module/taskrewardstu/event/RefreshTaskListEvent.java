package com.xh.module.taskrewardstu.event;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/xh/module/taskrewardstu/event/RefreshTaskListEvent;", "", "refreshStartTime", "", "refreshEndTime", "(Ljava/lang/Long;Ljava/lang/Long;)V", "getRefreshEndTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRefreshStartTime", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/Long;)Lcom/xh/module/taskrewardstu/event/RefreshTaskListEvent;", "equals", "", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RefreshTaskListEvent {
    private final Long refreshEndTime;
    private final Long refreshStartTime;

    public RefreshTaskListEvent() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public RefreshTaskListEvent(Long l, Long l2) {
        this.refreshStartTime = l;
        this.refreshEndTime = l2;
    }

    public RefreshTaskListEvent(Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2);
    }

    public static RefreshTaskListEvent copy$default(RefreshTaskListEvent refreshTaskListEvent, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            l = refreshTaskListEvent.refreshStartTime;
        }
        if ((i & 2) != 0) {
            l2 = refreshTaskListEvent.refreshEndTime;
        }
        return refreshTaskListEvent.copy(l, l2);
    }

    public final Long getRefreshStartTime() {
        return this.refreshStartTime;
    }

    public final Long getRefreshEndTime() {
        return this.refreshEndTime;
    }

    public final RefreshTaskListEvent copy(Long refreshStartTime, Long refreshEndTime) {
        return new RefreshTaskListEvent(refreshStartTime, refreshEndTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RefreshTaskListEvent)) {
            return false;
        }
        RefreshTaskListEvent refreshTaskListEvent = (RefreshTaskListEvent) other;
        return Intrinsics.areEqual(this.refreshStartTime, refreshTaskListEvent.refreshStartTime) && Intrinsics.areEqual(this.refreshEndTime, refreshTaskListEvent.refreshEndTime);
    }

    public final Long getRefreshEndTime() {
        return this.refreshEndTime;
    }

    public final Long getRefreshStartTime() {
        return this.refreshStartTime;
    }

    public int hashCode() {
        Long l = this.refreshStartTime;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.refreshEndTime;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "RefreshTaskListEvent(refreshStartTime=" + this.refreshStartTime + ", refreshEndTime=" + this.refreshEndTime + ')';
    }
}
