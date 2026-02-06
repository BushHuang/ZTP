package com.xuehai.service.control;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0010¢\u0006\u0002\b\fJ\u001a\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0018\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/xuehai/service/control/TimeControl;", "Lcom/xuehai/service/control/ControlData;", "beginTime", "", "endTime", "(JJ)V", "getBeginTime", "()J", "getEndTime", "checkInControl", "", "timeMillis", "checkInControl$business_release", "getForwardMinute", "", "expectMin", "isInForward", "toString", "", "business_release"}, k = 1, mv = {1, 1, 15})
public class TimeControl extends ControlData {
    private final long beginTime;
    private final long endTime;

    public TimeControl(long j, long j2) {
        this.beginTime = j;
        this.endTime = j2;
    }

    public static int getForwardMinute$default(TimeControl timeControl, long j, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getForwardMinute");
        }
        if ((i2 & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return timeControl.getForwardMinute(j, i);
    }

    public static boolean isInForward$default(TimeControl timeControl, long j, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isInForward");
        }
        if ((i2 & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return timeControl.isInForward(j, i);
    }

    @Override
    public boolean checkInControl$business_release(long timeMillis) {
        return this.beginTime <= timeMillis && this.endTime >= timeMillis;
    }

    public final long getBeginTime() {
        return this.beginTime;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public int getForwardMinute(long timeMillis, int expectMin) {
        if (checkInControl$business_release(timeMillis)) {
            return -1;
        }
        long j = this.beginTime;
        if (j <= timeMillis || (expectMin * 60000) + timeMillis <= j) {
            return -1;
        }
        return (int) Math.ceil(((j - timeMillis) * 1.0f) / 60000);
    }

    public final boolean isInForward(long timeMillis, int expectMin) {
        int forwardMinute = getForwardMinute(timeMillis, expectMin);
        return 1 <= forwardMinute && expectMin >= forwardMinute;
    }

    public String toString() {
        return "TimeControl(beginTime=" + this.beginTime + ", endTime=" + this.endTime + ')';
    }
}
