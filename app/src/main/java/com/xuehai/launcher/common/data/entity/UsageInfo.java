package com.xuehai.launcher.common.data.entity;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003Je\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\fHÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011¨\u00064"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/UsageInfo;", "", "totalRxBytes", "", "totalTxBytes", "wifiTotalData", "mobileTotalData", "mobileRxBytes", "mobileTxBytes", "wifiRxBytes", "wifiTxBytes", "uid", "", "(JJJJJJJJLjava/lang/String;)V", "getMobileRxBytes", "()J", "setMobileRxBytes", "(J)V", "getMobileTotalData", "setMobileTotalData", "getMobileTxBytes", "setMobileTxBytes", "getTotalRxBytes", "setTotalRxBytes", "getTotalTxBytes", "setTotalTxBytes", "getUid", "()Ljava/lang/String;", "setUid", "(Ljava/lang/String;)V", "getWifiRxBytes", "setWifiRxBytes", "getWifiTotalData", "setWifiTotalData", "getWifiTxBytes", "setWifiTxBytes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UsageInfo {
    private long mobileRxBytes;
    private long mobileTotalData;
    private long mobileTxBytes;
    private long totalRxBytes;
    private long totalTxBytes;
    private String uid;
    private long wifiRxBytes;
    private long wifiTotalData;
    private long wifiTxBytes;

    public UsageInfo() {
        this(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, 511, null);
    }

    public UsageInfo(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, String str) {
        this.totalRxBytes = j;
        this.totalTxBytes = j2;
        this.wifiTotalData = j3;
        this.mobileTotalData = j4;
        this.mobileRxBytes = j5;
        this.mobileTxBytes = j6;
        this.wifiRxBytes = j7;
        this.wifiTxBytes = j8;
        this.uid = str;
    }

    public UsageInfo(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? 0L : j4, (i & 16) != 0 ? 0L : j5, (i & 32) != 0 ? 0L : j6, (i & 64) != 0 ? 0L : j7, (i & 128) == 0 ? j8 : 0L, (i & 256) != 0 ? null : str);
    }

    public final long getTotalRxBytes() {
        return this.totalRxBytes;
    }

    public final long getTotalTxBytes() {
        return this.totalTxBytes;
    }

    public final long getWifiTotalData() {
        return this.wifiTotalData;
    }

    public final long getMobileTotalData() {
        return this.mobileTotalData;
    }

    public final long getMobileRxBytes() {
        return this.mobileRxBytes;
    }

    public final long getMobileTxBytes() {
        return this.mobileTxBytes;
    }

    public final long getWifiRxBytes() {
        return this.wifiRxBytes;
    }

    public final long getWifiTxBytes() {
        return this.wifiTxBytes;
    }

    public final String getUid() {
        return this.uid;
    }

    public final UsageInfo copy(long totalRxBytes, long totalTxBytes, long wifiTotalData, long mobileTotalData, long mobileRxBytes, long mobileTxBytes, long wifiRxBytes, long wifiTxBytes, String uid) {
        return new UsageInfo(totalRxBytes, totalTxBytes, wifiTotalData, mobileTotalData, mobileRxBytes, mobileTxBytes, wifiRxBytes, wifiTxBytes, uid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageInfo)) {
            return false;
        }
        UsageInfo usageInfo = (UsageInfo) other;
        return this.totalRxBytes == usageInfo.totalRxBytes && this.totalTxBytes == usageInfo.totalTxBytes && this.wifiTotalData == usageInfo.wifiTotalData && this.mobileTotalData == usageInfo.mobileTotalData && this.mobileRxBytes == usageInfo.mobileRxBytes && this.mobileTxBytes == usageInfo.mobileTxBytes && this.wifiRxBytes == usageInfo.wifiRxBytes && this.wifiTxBytes == usageInfo.wifiTxBytes && Intrinsics.areEqual(this.uid, usageInfo.uid);
    }

    public final long getMobileRxBytes() {
        return this.mobileRxBytes;
    }

    public final long getMobileTotalData() {
        return this.mobileTotalData;
    }

    public final long getMobileTxBytes() {
        return this.mobileTxBytes;
    }

    public final long getTotalRxBytes() {
        return this.totalRxBytes;
    }

    public final long getTotalTxBytes() {
        return this.totalTxBytes;
    }

    public final String getUid() {
        return this.uid;
    }

    public final long getWifiRxBytes() {
        return this.wifiRxBytes;
    }

    public final long getWifiTotalData() {
        return this.wifiTotalData;
    }

    public final long getWifiTxBytes() {
        return this.wifiTxBytes;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.totalRxBytes) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.totalTxBytes)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.wifiTotalData)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.mobileTotalData)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.mobileRxBytes)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.mobileTxBytes)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.wifiRxBytes)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.wifiTxBytes)) * 31;
        String str = this.uid;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setMobileRxBytes(long j) {
        this.mobileRxBytes = j;
    }

    public final void setMobileTotalData(long j) {
        this.mobileTotalData = j;
    }

    public final void setMobileTxBytes(long j) {
        this.mobileTxBytes = j;
    }

    public final void setTotalRxBytes(long j) {
        this.totalRxBytes = j;
    }

    public final void setTotalTxBytes(long j) {
        this.totalTxBytes = j;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setWifiRxBytes(long j) {
        this.wifiRxBytes = j;
    }

    public final void setWifiTotalData(long j) {
        this.wifiTotalData = j;
    }

    public final void setWifiTxBytes(long j) {
        this.wifiTxBytes = j;
    }

    public String toString() {
        return "UsageInfo(totalRxBytes=" + this.totalRxBytes + ", totalTxBytes=" + this.totalTxBytes + ", wifiTotalData=" + this.wifiTotalData + ", mobileTotalData=" + this.mobileTotalData + ", mobileRxBytes=" + this.mobileRxBytes + ", mobileTxBytes=" + this.mobileTxBytes + ", wifiRxBytes=" + this.wifiRxBytes + ", wifiTxBytes=" + this.wifiTxBytes + ", uid=" + this.uid + ')';
    }
}
