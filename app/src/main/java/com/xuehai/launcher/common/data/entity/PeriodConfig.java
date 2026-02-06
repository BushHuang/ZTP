package com.xuehai.launcher.common.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/PeriodConfig;", "", "day", "", "periods", "Lcom/xuehai/launcher/common/data/entity/Period;", "selected", "", "(ILcom/xuehai/launcher/common/data/entity/Period;Z)V", "getDay", "()I", "getPeriods", "()Lcom/xuehai/launcher/common/data/entity/Period;", "getSelected", "()Z", "setSelected", "(Z)V", "component1", "component2", "component3", "copy", "dayText", "", "equals", "other", "hashCode", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PeriodConfig {
    private final int day;
    private final Period periods;
    private transient boolean selected;

    public PeriodConfig(int i, Period period, boolean z) {
        Intrinsics.checkNotNullParameter(period, "periods");
        this.day = i;
        this.periods = period;
        this.selected = z;
    }

    public PeriodConfig(int i, Period period, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, period, (i2 & 4) != 0 ? false : z);
    }

    public static PeriodConfig copy$default(PeriodConfig periodConfig, int i, Period period, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = periodConfig.day;
        }
        if ((i2 & 2) != 0) {
            period = periodConfig.periods;
        }
        if ((i2 & 4) != 0) {
            z = periodConfig.selected;
        }
        return periodConfig.copy(i, period, z);
    }

    public final int getDay() {
        return this.day;
    }

    public final Period getPeriods() {
        return this.periods;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final PeriodConfig copy(int day, Period periods, boolean selected) {
        Intrinsics.checkNotNullParameter(periods, "periods");
        return new PeriodConfig(day, periods, selected);
    }

    public final String dayText() {
        switch (this.day) {
            case 1:
                return "周一";
            case 2:
                return "周二";
            case 3:
                return "周三";
            case 4:
                return "周四";
            case 5:
                return "周五";
            case 6:
                return "周六";
            case 7:
                return "周日";
            default:
                return "";
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PeriodConfig)) {
            return false;
        }
        PeriodConfig periodConfig = (PeriodConfig) other;
        return this.day == periodConfig.day && Intrinsics.areEqual(this.periods, periodConfig.periods) && this.selected == periodConfig.selected;
    }

    public final int getDay() {
        return this.day;
    }

    public final Period getPeriods() {
        return this.periods;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        int iHashCode = ((this.day * 31) + this.periods.hashCode()) * 31;
        boolean z = this.selected;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public String toString() {
        return "PeriodConfig(day=" + this.day + ", periods=" + this.periods + ", selected=" + this.selected + ')';
    }
}
