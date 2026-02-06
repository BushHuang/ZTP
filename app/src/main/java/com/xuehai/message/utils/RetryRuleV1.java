package com.xuehai.message.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/message/utils/RetryRuleV1;", "", "defaultTime", "", "maxTime", "gentlyCount", "", "incrementalTime", "(JJIJ)V", "retryCount", "retryTime", "reset", "", "retryNext", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class RetryRuleV1 {
    private final long defaultTime;
    private final int gentlyCount;
    private final long incrementalTime;
    private final long maxTime;
    private int retryCount;
    private long retryTime;

    public RetryRuleV1(long j, long j2, int i, long j3) {
        this.defaultTime = j;
        this.maxTime = j2;
        this.gentlyCount = i;
        this.incrementalTime = j3;
        this.retryTime = j;
    }

    public RetryRuleV1(long j, long j2, int i, long j3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        long j4 = (i2 & 1) != 0 ? 3000L : j;
        this(j4, j2, (i2 & 4) != 0 ? 5 : i, (i2 & 8) != 0 ? j4 : j3);
    }

    public final void reset() {
        this.retryTime = this.defaultTime;
        this.retryCount = 0;
    }

    public final long retryNext() {
        int i = this.retryCount + 1;
        this.retryCount = i;
        long jCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i > this.gentlyCount ? this.retryTime + this.incrementalTime : this.defaultTime, 0L), this.maxTime);
        this.retryTime = jCoerceAtMost;
        return jCoerceAtMost;
    }
}
