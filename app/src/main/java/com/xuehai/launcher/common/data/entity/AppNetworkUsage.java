package com.xuehai.launcher.common.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J:\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/AppNetworkUsage;", "", "appVersion", "", "installDate", "", "packageName", "totalData", "", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;F)V", "getAppVersion", "()Ljava/lang/String;", "setAppVersion", "(Ljava/lang/String;)V", "getInstallDate", "()Ljava/lang/Long;", "setInstallDate", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getPackageName", "setPackageName", "getTotalData", "()F", "setTotalData", "(F)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;F)Lcom/xuehai/launcher/common/data/entity/AppNetworkUsage;", "equals", "", "other", "hashCode", "", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppNetworkUsage {
    private String appVersion;
    private Long installDate;
    private String packageName;
    private float totalData;

    public AppNetworkUsage(String str, Long l, String str2, float f) {
        Intrinsics.checkNotNullParameter(str2, "packageName");
        this.appVersion = str;
        this.installDate = l;
        this.packageName = str2;
        this.totalData = f;
    }

    public static AppNetworkUsage copy$default(AppNetworkUsage appNetworkUsage, String str, Long l, String str2, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appNetworkUsage.appVersion;
        }
        if ((i & 2) != 0) {
            l = appNetworkUsage.installDate;
        }
        if ((i & 4) != 0) {
            str2 = appNetworkUsage.packageName;
        }
        if ((i & 8) != 0) {
            f = appNetworkUsage.totalData;
        }
        return appNetworkUsage.copy(str, l, str2, f);
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final Long getInstallDate() {
        return this.installDate;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final float getTotalData() {
        return this.totalData;
    }

    public final AppNetworkUsage copy(String appVersion, Long installDate, String packageName, float totalData) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new AppNetworkUsage(appVersion, installDate, packageName, totalData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppNetworkUsage)) {
            return false;
        }
        AppNetworkUsage appNetworkUsage = (AppNetworkUsage) other;
        return Intrinsics.areEqual(this.appVersion, appNetworkUsage.appVersion) && Intrinsics.areEqual(this.installDate, appNetworkUsage.installDate) && Intrinsics.areEqual(this.packageName, appNetworkUsage.packageName) && Intrinsics.areEqual((Object) Float.valueOf(this.totalData), (Object) Float.valueOf(appNetworkUsage.totalData));
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final Long getInstallDate() {
        return this.installDate;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final float getTotalData() {
        return this.totalData;
    }

    public int hashCode() {
        String str = this.appVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.installDate;
        return ((((iHashCode + (l != null ? l.hashCode() : 0)) * 31) + this.packageName.hashCode()) * 31) + Float.floatToIntBits(this.totalData);
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public final void setInstallDate(Long l) {
        this.installDate = l;
    }

    public final void setPackageName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageName = str;
    }

    public final void setTotalData(float f) {
        this.totalData = f;
    }

    public String toString() {
        return "AppNetworkUsage(appVersion=" + this.appVersion + ", installDate=" + this.installDate + ", packageName=" + this.packageName + ", totalData=" + this.totalData + ')';
    }
}
