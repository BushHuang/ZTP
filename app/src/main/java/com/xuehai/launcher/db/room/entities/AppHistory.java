package com.xuehai.launcher.db.room.entities;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/db/room/entities/AppHistory;", "", "packageName", "", "lastVisitTime", "", "(Ljava/lang/String;J)V", "getLastVisitTime", "()J", "getPackageName", "()Ljava/lang/String;", "setPackageName", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppHistory {
    private final long lastVisitTime;
    private String packageName;

    public AppHistory(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        this.packageName = str;
        this.lastVisitTime = j;
    }

    public static AppHistory copy$default(AppHistory appHistory, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appHistory.packageName;
        }
        if ((i & 2) != 0) {
            j = appHistory.lastVisitTime;
        }
        return appHistory.copy(str, j);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getLastVisitTime() {
        return this.lastVisitTime;
    }

    public final AppHistory copy(String packageName, long lastVisitTime) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new AppHistory(packageName, lastVisitTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppHistory)) {
            return false;
        }
        AppHistory appHistory = (AppHistory) other;
        return Intrinsics.areEqual(this.packageName, appHistory.packageName) && this.lastVisitTime == appHistory.lastVisitTime;
    }

    public final long getLastVisitTime() {
        return this.lastVisitTime;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        return (this.packageName.hashCode() * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.lastVisitTime);
    }

    public final void setPackageName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageName = str;
    }

    public String toString() {
        return "AppHistory(packageName=" + this.packageName + ", lastVisitTime=" + this.lastVisitTime + ')';
    }
}
