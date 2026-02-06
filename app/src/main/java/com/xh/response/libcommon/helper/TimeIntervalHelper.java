package com.xh.response.libcommon.helper;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0003J\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xh/response/libcommon/helper/TimeIntervalHelper;", "", "initialTime", "", "unit", "Ljava/util/concurrent/TimeUnit;", "(JLjava/util/concurrent/TimeUnit;)V", "intervalTime", "lastTime", "canDo", "", "reset", "", "setLastTime", "skipFirst", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TimeIntervalHelper {
    private final long intervalTime;
    private long lastTime;

    public TimeIntervalHelper() {
        this(0L, null, 3, null);
    }

    public TimeIntervalHelper(long j) {
        this(j, null, 2, null);
    }

    public TimeIntervalHelper(long j, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "unit");
        this.intervalTime = timeUnit.toMillis(j);
    }

    public TimeIntervalHelper(long j, TimeUnit timeUnit, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1L : j, (i & 2) != 0 ? TimeUnit.SECONDS : timeUnit);
    }

    public final boolean canDo() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.lastTime;
        if (j >= 0 && j <= this.intervalTime) {
            return false;
        }
        this.lastTime = jCurrentTimeMillis;
        return true;
    }

    public final void reset() {
        setLastTime(0L);
    }

    public final void setLastTime(long lastTime) {
        this.lastTime = lastTime;
    }

    public final void skipFirst() {
        setLastTime(System.currentTimeMillis());
    }
}
