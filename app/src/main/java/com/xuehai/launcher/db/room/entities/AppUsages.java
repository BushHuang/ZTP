package com.xuehai.launcher.db.room.entities;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u000eJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003Jo\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0006\u0010/\u001a\u00020\u0007J\u0006\u00100\u001a\u000201J\b\u00102\u001a\u000201H\u0016J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u001e\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u001aR\u0016\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010R\u001e\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u001aR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012¨\u00064"}, d2 = {"Lcom/xuehai/launcher/db/room/entities/AppUsages;", "", "id", "", "packageName", "versionName", "installTime", "", "usedTime", "preInstallTime", "preUsedTime", "dayStart", "updateAt", "lastTimeUsed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJJJJJ)V", "getDayStart", "()J", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getInstallTime", "getLastTimeUsed", "getPackageName", "getPreInstallTime", "setPreInstallTime", "(J)V", "getPreUsedTime", "setPreUsedTime", "getUpdateAt", "getUsedTime", "setUsedTime", "getVersionName", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getActualUsedTime", "getActualUsedTimeSeconds", "", "hashCode", "toString", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppUsages {
    private final long dayStart;
    private String id;
    private final long installTime;
    private final long lastTimeUsed;
    private final String packageName;
    private long preInstallTime;
    private long preUsedTime;
    private final long updateAt;
    private long usedTime;
    private final String versionName;

    public AppUsages(String str, String str2, String str3, long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "packageName");
        this.id = str;
        this.packageName = str2;
        this.versionName = str3;
        this.installTime = j;
        this.usedTime = j2;
        this.preInstallTime = j3;
        this.preUsedTime = j4;
        this.dayStart = j5;
        this.updateAt = j6;
        this.lastTimeUsed = j7;
    }

    public final String getId() {
        return this.id;
    }

    public final long getLastTimeUsed() {
        return this.lastTimeUsed;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final long getInstallTime() {
        return this.installTime;
    }

    public final long getUsedTime() {
        return this.usedTime;
    }

    public final long getPreInstallTime() {
        return this.preInstallTime;
    }

    public final long getPreUsedTime() {
        return this.preUsedTime;
    }

    public final long getDayStart() {
        return this.dayStart;
    }

    public final long getUpdateAt() {
        return this.updateAt;
    }

    public final AppUsages copy(String id, String packageName, String versionName, long installTime, long usedTime, long preInstallTime, long preUsedTime, long dayStart, long updateAt, long lastTimeUsed) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new AppUsages(id, packageName, versionName, installTime, usedTime, preInstallTime, preUsedTime, dayStart, updateAt, lastTimeUsed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.db.room.entities.AppUsages");
        }
        AppUsages appUsages = (AppUsages) other;
        return Intrinsics.areEqual(this.packageName, appUsages.packageName) && Intrinsics.areEqual(this.versionName, appUsages.versionName) && this.dayStart == appUsages.dayStart && getActualUsedTime() == appUsages.getActualUsedTime();
    }

    public final long getActualUsedTime() {
        return this.usedTime + this.preUsedTime;
    }

    public final int getActualUsedTimeSeconds() {
        return (int) (getActualUsedTime() / 1000);
    }

    public final long getDayStart() {
        return this.dayStart;
    }

    public final String getId() {
        return this.id;
    }

    public final long getInstallTime() {
        return this.installTime;
    }

    public final long getLastTimeUsed() {
        return this.lastTimeUsed;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getPreInstallTime() {
        return this.preInstallTime;
    }

    public final long getPreUsedTime() {
        return this.preUsedTime;
    }

    public final long getUpdateAt() {
        return this.updateAt;
    }

    public final long getUsedTime() {
        return this.usedTime;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        int iHashCode = this.packageName.hashCode() * 31;
        String str = this.versionName;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.dayStart);
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setPreInstallTime(long j) {
        this.preInstallTime = j;
    }

    public final void setPreUsedTime(long j) {
        this.preUsedTime = j;
    }

    public final void setUsedTime(long j) {
        this.usedTime = j;
    }

    public String toString() {
        return "AppUsages(id=" + this.id + ", packageName=" + this.packageName + ", versionName=" + this.versionName + ", installTime=" + this.installTime + ", usedTime=" + this.usedTime + ", preInstallTime=" + this.preInstallTime + ", preUsedTime=" + this.preUsedTime + ", dayStart=" + this.dayStart + ", updateAt=" + this.updateAt + ", lastTimeUsed=" + this.lastTimeUsed + ')';
    }
}
