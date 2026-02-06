package com.xuehai.launcher.common.util;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/common/util/BatteryStatus;", "", "percent", "", "isCharging", "", "(IZ)V", "()Z", "getPercent", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BatteryStatus {
    private final boolean isCharging;
    private final int percent;

    public BatteryStatus(int i, boolean z) {
        this.percent = i;
        this.isCharging = z;
    }

    public static BatteryStatus copy$default(BatteryStatus batteryStatus, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = batteryStatus.percent;
        }
        if ((i2 & 2) != 0) {
            z = batteryStatus.isCharging;
        }
        return batteryStatus.copy(i, z);
    }

    public final int getPercent() {
        return this.percent;
    }

    public final boolean getIsCharging() {
        return this.isCharging;
    }

    public final BatteryStatus copy(int percent, boolean isCharging) {
        return new BatteryStatus(percent, isCharging);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatteryStatus)) {
            return false;
        }
        BatteryStatus batteryStatus = (BatteryStatus) other;
        return this.percent == batteryStatus.percent && this.isCharging == batteryStatus.isCharging;
    }

    public final int getPercent() {
        return this.percent;
    }

    public int hashCode() {
        int i = this.percent * 31;
        boolean z = this.isCharging;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        return i + i2;
    }

    public final boolean isCharging() {
        return this.isCharging;
    }

    public String toString() {
        return "BatteryStatus(percent=" + this.percent + ", isCharging=" + this.isCharging + ')';
    }
}
