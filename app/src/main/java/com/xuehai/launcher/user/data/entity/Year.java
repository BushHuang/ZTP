package com.xuehai.launcher.user.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/user/data/entity/Year;", "", "year", "", "desc", "", "isSelected", "", "(ILjava/lang/String;Z)V", "getDesc", "()Ljava/lang/String;", "()Z", "setSelected", "(Z)V", "getYear", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Year {
    private final String desc;
    private boolean isSelected;
    private final int year;

    public Year(int i, String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "desc");
        this.year = i;
        this.desc = str;
        this.isSelected = z;
    }

    public Year(int i, String str, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? false : z);
    }

    public static Year copy$default(Year year, int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = year.year;
        }
        if ((i2 & 2) != 0) {
            str = year.desc;
        }
        if ((i2 & 4) != 0) {
            z = year.isSelected;
        }
        return year.copy(i, str, z);
    }

    public final int getYear() {
        return this.year;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final Year copy(int year, String desc, boolean isSelected) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new Year(year, desc, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Year)) {
            return false;
        }
        Year year = (Year) other;
        return this.year == year.year && Intrinsics.areEqual(this.desc, year.desc) && this.isSelected == year.isSelected;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getYear() {
        return this.year;
    }

    public int hashCode() {
        int iHashCode = ((this.year * 31) + this.desc.hashCode()) * 31;
        boolean z = this.isSelected;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String toString() {
        return "Year(year=" + this.year + ", desc=" + this.desc + ", isSelected=" + this.isSelected + ')';
    }
}
