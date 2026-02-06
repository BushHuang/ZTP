package com.xuehai.launcher.control.v2.data;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/TimeAreaBean;", "", "startMin", "", "overMin", "startStr", "", "overStr", "(JJLjava/lang/String;Ljava/lang/String;)V", "getOverMin", "()J", "getOverStr", "()Ljava/lang/String;", "getStartMin", "getStartStr", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TimeAreaBean {
    private final long overMin;
    private final String overStr;
    private final long startMin;
    private final String startStr;

    public TimeAreaBean(long j, long j2, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "startStr");
        Intrinsics.checkNotNullParameter(str2, "overStr");
        this.startMin = j;
        this.overMin = j2;
        this.startStr = str;
        this.overStr = str2;
    }

    public static TimeAreaBean copy$default(TimeAreaBean timeAreaBean, long j, long j2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = timeAreaBean.startMin;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = timeAreaBean.overMin;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            str = timeAreaBean.startStr;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = timeAreaBean.overStr;
        }
        return timeAreaBean.copy(j3, j4, str3, str2);
    }

    public final long getStartMin() {
        return this.startMin;
    }

    public final long getOverMin() {
        return this.overMin;
    }

    public final String getStartStr() {
        return this.startStr;
    }

    public final String getOverStr() {
        return this.overStr;
    }

    public final TimeAreaBean copy(long startMin, long overMin, String startStr, String overStr) {
        Intrinsics.checkNotNullParameter(startStr, "startStr");
        Intrinsics.checkNotNullParameter(overStr, "overStr");
        return new TimeAreaBean(startMin, overMin, startStr, overStr);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeAreaBean)) {
            return false;
        }
        TimeAreaBean timeAreaBean = (TimeAreaBean) other;
        return this.startMin == timeAreaBean.startMin && this.overMin == timeAreaBean.overMin && Intrinsics.areEqual(this.startStr, timeAreaBean.startStr) && Intrinsics.areEqual(this.overStr, timeAreaBean.overStr);
    }

    public final long getOverMin() {
        return this.overMin;
    }

    public final String getOverStr() {
        return this.overStr;
    }

    public final long getStartMin() {
        return this.startMin;
    }

    public final String getStartStr() {
        return this.startStr;
    }

    public int hashCode() {
        return (((((C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.startMin) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.overMin)) * 31) + this.startStr.hashCode()) * 31) + this.overStr.hashCode();
    }

    public String toString() {
        return "TimeAreaBean(startMin=" + this.startMin + ", overMin=" + this.overMin + ", startStr=" + this.startStr + ", overStr=" + this.overStr + ')';
    }
}
