package com.xh.module.taskrewardstu.modules.message.model;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J.\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/model/RedDotResp;", "", "count", "", "maxCreateTime", "", "time", "(ILjava/lang/Long;J)V", "getCount", "()I", "setCount", "(I)V", "getMaxCreateTime", "()Ljava/lang/Long;", "setMaxCreateTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getTime", "()J", "setTime", "(J)V", "component1", "component2", "component3", "copy", "(ILjava/lang/Long;J)Lcom/xh/module/taskrewardstu/modules/message/model/RedDotResp;", "equals", "", "other", "hashCode", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RedDotResp {
    private int count;
    private Long maxCreateTime;
    private long time;

    public RedDotResp(int i, Long l, long j) {
        this.count = i;
        this.maxCreateTime = l;
        this.time = j;
    }

    public RedDotResp(int i, Long l, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? 0L : l, j);
    }

    public static RedDotResp copy$default(RedDotResp redDotResp, int i, Long l, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = redDotResp.count;
        }
        if ((i2 & 2) != 0) {
            l = redDotResp.maxCreateTime;
        }
        if ((i2 & 4) != 0) {
            j = redDotResp.time;
        }
        return redDotResp.copy(i, l, j);
    }

    public final int getCount() {
        return this.count;
    }

    public final Long getMaxCreateTime() {
        return this.maxCreateTime;
    }

    public final long getTime() {
        return this.time;
    }

    public final RedDotResp copy(int count, Long maxCreateTime, long time) {
        return new RedDotResp(count, maxCreateTime, time);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedDotResp)) {
            return false;
        }
        RedDotResp redDotResp = (RedDotResp) other;
        return this.count == redDotResp.count && Intrinsics.areEqual(this.maxCreateTime, redDotResp.maxCreateTime) && this.time == redDotResp.time;
    }

    public final int getCount() {
        return this.count;
    }

    public final Long getMaxCreateTime() {
        return this.maxCreateTime;
    }

    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        int i = this.count * 31;
        Long l = this.maxCreateTime;
        return ((i + (l == null ? 0 : l.hashCode())) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.time);
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setMaxCreateTime(Long l) {
        this.maxCreateTime = l;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    public String toString() {
        return "RedDotResp(count=" + this.count + ", maxCreateTime=" + this.maxCreateTime + ", time=" + this.time + ')';
    }
}
