package com.xuehai.launcher.common.event;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/common/event/PersonalAppsEvent;", "", "packageName", "", "isAdd", "", "(Ljava/lang/String;Z)V", "()Z", "getPackageName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonalAppsEvent {
    private final boolean isAdd;
    private final String packageName;

    public PersonalAppsEvent(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        this.packageName = str;
        this.isAdd = z;
    }

    public static PersonalAppsEvent copy$default(PersonalAppsEvent personalAppsEvent, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = personalAppsEvent.packageName;
        }
        if ((i & 2) != 0) {
            z = personalAppsEvent.isAdd;
        }
        return personalAppsEvent.copy(str, z);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final boolean getIsAdd() {
        return this.isAdd;
    }

    public final PersonalAppsEvent copy(String packageName, boolean isAdd) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new PersonalAppsEvent(packageName, isAdd);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalAppsEvent)) {
            return false;
        }
        PersonalAppsEvent personalAppsEvent = (PersonalAppsEvent) other;
        return Intrinsics.areEqual(this.packageName, personalAppsEvent.packageName) && this.isAdd == personalAppsEvent.isAdd;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        int iHashCode = this.packageName.hashCode() * 31;
        boolean z = this.isAdd;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final boolean isAdd() {
        return this.isAdd;
    }

    public String toString() {
        return "PersonalAppsEvent(packageName=" + this.packageName + ", isAdd=" + this.isAdd + ')';
    }
}
