package com.xuehai.launcher.db.room.entities;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0002\u0010\rJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003Je\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\bHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001e\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u0016\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000fR\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0017R\u001e\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0017R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u0013¨\u00061"}, d2 = {"Lcom/xuehai/launcher/db/room/entities/AppUsageSampling;", "", "id", "", "packageName", "versionName", "tag", "usedTime", "", "userUsedTime", "syncUsedTime", "dayStart", "updateAt", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJJJ)V", "getDayStart", "()J", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getPackageName", "getSyncUsedTime", "setSyncUsedTime", "(J)V", "getTag", "setTag", "getUpdateAt", "getUsedTime", "setUsedTime", "getUserUsedTime", "setUserUsedTime", "getVersionName", "setVersionName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppUsageSampling {
    private final long dayStart;
    private String id;
    private final String packageName;
    private long syncUsedTime;
    private String tag;
    private final long updateAt;
    private long usedTime;
    private long userUsedTime;
    private String versionName;

    public AppUsageSampling(String str, String str2, String str3, String str4, long j, long j2, long j3, long j4, long j5) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "packageName");
        Intrinsics.checkNotNullParameter(str4, "tag");
        this.id = str;
        this.packageName = str2;
        this.versionName = str3;
        this.tag = str4;
        this.usedTime = j;
        this.userUsedTime = j2;
        this.syncUsedTime = j3;
        this.dayStart = j4;
        this.updateAt = j5;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final String getTag() {
        return this.tag;
    }

    public final long getUsedTime() {
        return this.usedTime;
    }

    public final long getUserUsedTime() {
        return this.userUsedTime;
    }

    public final long getSyncUsedTime() {
        return this.syncUsedTime;
    }

    public final long getDayStart() {
        return this.dayStart;
    }

    public final long getUpdateAt() {
        return this.updateAt;
    }

    public final AppUsageSampling copy(String id, String packageName, String versionName, String tag, long usedTime, long userUsedTime, long syncUsedTime, long dayStart, long updateAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new AppUsageSampling(id, packageName, versionName, tag, usedTime, userUsedTime, syncUsedTime, dayStart, updateAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppUsageSampling)) {
            return false;
        }
        AppUsageSampling appUsageSampling = (AppUsageSampling) other;
        return Intrinsics.areEqual(this.id, appUsageSampling.id) && Intrinsics.areEqual(this.packageName, appUsageSampling.packageName) && Intrinsics.areEqual(this.versionName, appUsageSampling.versionName) && Intrinsics.areEqual(this.tag, appUsageSampling.tag) && this.usedTime == appUsageSampling.usedTime && this.userUsedTime == appUsageSampling.userUsedTime && this.syncUsedTime == appUsageSampling.syncUsedTime && this.dayStart == appUsageSampling.dayStart && this.updateAt == appUsageSampling.updateAt;
    }

    public final long getDayStart() {
        return this.dayStart;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getSyncUsedTime() {
        return this.syncUsedTime;
    }

    public final String getTag() {
        return this.tag;
    }

    public final long getUpdateAt() {
        return this.updateAt;
    }

    public final long getUsedTime() {
        return this.usedTime;
    }

    public final long getUserUsedTime() {
        return this.userUsedTime;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.packageName.hashCode()) * 31;
        String str = this.versionName;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.tag.hashCode()) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.usedTime)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.userUsedTime)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.syncUsedTime)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.dayStart)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.updateAt);
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setSyncUsedTime(long j) {
        this.syncUsedTime = j;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public final void setUsedTime(long j) {
        this.usedTime = j;
    }

    public final void setUserUsedTime(long j) {
        this.userUsedTime = j;
    }

    public final void setVersionName(String str) {
        this.versionName = str;
    }

    public String toString() {
        return "AppUsageSampling(id=" + this.id + ", packageName=" + this.packageName + ", versionName=" + this.versionName + ", tag=" + this.tag + ", usedTime=" + this.usedTime + ", userUsedTime=" + this.userUsedTime + ", syncUsedTime=" + this.syncUsedTime + ", dayStart=" + this.dayStart + ", updateAt=" + this.updateAt + ')';
    }
}
