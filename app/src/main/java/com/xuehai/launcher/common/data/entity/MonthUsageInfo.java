package com.xuehai.launcher.common.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006)"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/MonthUsageInfo;", "", "time", "", "mobileTotal", "mobileUpload", "mobileDown", "wifiTotal", "wifiUpload", "wifiDown", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMobileDown", "()Ljava/lang/String;", "setMobileDown", "(Ljava/lang/String;)V", "getMobileTotal", "setMobileTotal", "getMobileUpload", "setMobileUpload", "getTime", "setTime", "getWifiDown", "setWifiDown", "getWifiTotal", "setWifiTotal", "getWifiUpload", "setWifiUpload", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MonthUsageInfo {
    private String mobileDown;
    private String mobileTotal;
    private String mobileUpload;
    private String time;
    private String wifiDown;
    private String wifiTotal;
    private String wifiUpload;

    public MonthUsageInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public MonthUsageInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.time = str;
        this.mobileTotal = str2;
        this.mobileUpload = str3;
        this.mobileDown = str4;
        this.wifiTotal = str5;
        this.wifiUpload = str6;
        this.wifiDown = str7;
    }

    public MonthUsageInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }

    public static MonthUsageInfo copy$default(MonthUsageInfo monthUsageInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = monthUsageInfo.time;
        }
        if ((i & 2) != 0) {
            str2 = monthUsageInfo.mobileTotal;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = monthUsageInfo.mobileUpload;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = monthUsageInfo.mobileDown;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = monthUsageInfo.wifiTotal;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = monthUsageInfo.wifiUpload;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = monthUsageInfo.wifiDown;
        }
        return monthUsageInfo.copy(str, str8, str9, str10, str11, str12, str7);
    }

    public final String getTime() {
        return this.time;
    }

    public final String getMobileTotal() {
        return this.mobileTotal;
    }

    public final String getMobileUpload() {
        return this.mobileUpload;
    }

    public final String getMobileDown() {
        return this.mobileDown;
    }

    public final String getWifiTotal() {
        return this.wifiTotal;
    }

    public final String getWifiUpload() {
        return this.wifiUpload;
    }

    public final String getWifiDown() {
        return this.wifiDown;
    }

    public final MonthUsageInfo copy(String time, String mobileTotal, String mobileUpload, String mobileDown, String wifiTotal, String wifiUpload, String wifiDown) {
        return new MonthUsageInfo(time, mobileTotal, mobileUpload, mobileDown, wifiTotal, wifiUpload, wifiDown);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonthUsageInfo)) {
            return false;
        }
        MonthUsageInfo monthUsageInfo = (MonthUsageInfo) other;
        return Intrinsics.areEqual(this.time, monthUsageInfo.time) && Intrinsics.areEqual(this.mobileTotal, monthUsageInfo.mobileTotal) && Intrinsics.areEqual(this.mobileUpload, monthUsageInfo.mobileUpload) && Intrinsics.areEqual(this.mobileDown, monthUsageInfo.mobileDown) && Intrinsics.areEqual(this.wifiTotal, monthUsageInfo.wifiTotal) && Intrinsics.areEqual(this.wifiUpload, monthUsageInfo.wifiUpload) && Intrinsics.areEqual(this.wifiDown, monthUsageInfo.wifiDown);
    }

    public final String getMobileDown() {
        return this.mobileDown;
    }

    public final String getMobileTotal() {
        return this.mobileTotal;
    }

    public final String getMobileUpload() {
        return this.mobileUpload;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getWifiDown() {
        return this.wifiDown;
    }

    public final String getWifiTotal() {
        return this.wifiTotal;
    }

    public final String getWifiUpload() {
        return this.wifiUpload;
    }

    public int hashCode() {
        String str = this.time;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mobileTotal;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mobileUpload;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mobileDown;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.wifiTotal;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.wifiUpload;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.wifiDown;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final void setMobileDown(String str) {
        this.mobileDown = str;
    }

    public final void setMobileTotal(String str) {
        this.mobileTotal = str;
    }

    public final void setMobileUpload(String str) {
        this.mobileUpload = str;
    }

    public final void setTime(String str) {
        this.time = str;
    }

    public final void setWifiDown(String str) {
        this.wifiDown = str;
    }

    public final void setWifiTotal(String str) {
        this.wifiTotal = str;
    }

    public final void setWifiUpload(String str) {
        this.wifiUpload = str;
    }

    public String toString() {
        return "MonthUsageInfo(time=" + this.time + ", mobileTotal=" + this.mobileTotal + ", mobileUpload=" + this.mobileUpload + ", mobileDown=" + this.mobileDown + ", wifiTotal=" + this.wifiTotal + ", wifiUpload=" + this.wifiUpload + ", wifiDown=" + this.wifiDown + ')';
    }
}
