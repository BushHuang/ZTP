package com.xuehai.launcher.common.poll;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/common/poll/PollInterfaceErrorInfo;", "", "errorCount", "", "lastErrorTime", "", "(IJ)V", "getErrorCount", "()I", "setErrorCount", "(I)V", "getLastErrorTime", "()J", "setLastErrorTime", "(J)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "reset", "", "toString", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PollInterfaceErrorInfo {
    private int errorCount;
    private long lastErrorTime;

    public PollInterfaceErrorInfo() {
        this(0, 0L, 3, null);
    }

    public PollInterfaceErrorInfo(int i, long j) {
        this.errorCount = i;
        this.lastErrorTime = j;
    }

    public PollInterfaceErrorInfo(int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? 0L : j);
    }

    public static PollInterfaceErrorInfo copy$default(PollInterfaceErrorInfo pollInterfaceErrorInfo, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = pollInterfaceErrorInfo.errorCount;
        }
        if ((i2 & 2) != 0) {
            j = pollInterfaceErrorInfo.lastErrorTime;
        }
        return pollInterfaceErrorInfo.copy(i, j);
    }

    public final int getErrorCount() {
        return this.errorCount;
    }

    public final long getLastErrorTime() {
        return this.lastErrorTime;
    }

    public final PollInterfaceErrorInfo copy(int errorCount, long lastErrorTime) {
        return new PollInterfaceErrorInfo(errorCount, lastErrorTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PollInterfaceErrorInfo)) {
            return false;
        }
        PollInterfaceErrorInfo pollInterfaceErrorInfo = (PollInterfaceErrorInfo) other;
        return this.errorCount == pollInterfaceErrorInfo.errorCount && this.lastErrorTime == pollInterfaceErrorInfo.lastErrorTime;
    }

    public final int getErrorCount() {
        return this.errorCount;
    }

    public final long getLastErrorTime() {
        return this.lastErrorTime;
    }

    public int hashCode() {
        return (this.errorCount * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.lastErrorTime);
    }

    public final void reset() {
        this.errorCount = 0;
        this.lastErrorTime = 0L;
    }

    public final void setErrorCount(int i) {
        this.errorCount = i;
    }

    public final void setLastErrorTime(long j) {
        this.lastErrorTime = j;
    }

    public String toString() {
        return "PollInterfaceErrorInfo(errorCount=" + this.errorCount + ", lastErrorTime=" + this.lastErrorTime + ')';
    }
}
