package com.xuehai.launcher.common.data.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ8\u0010\u0017\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006 "}, d2 = {"Lcom/xuehai/launcher/common/data/entity/AppData;", "", "appNetworkUsages", "", "Lcom/xuehai/launcher/common/data/entity/AppNetworkUsage;", "startTime", "", "endTime", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;)V", "getAppNetworkUsages", "()Ljava/util/List;", "setAppNetworkUsages", "(Ljava/util/List;)V", "getEndTime", "()Ljava/lang/Long;", "setEndTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getStartTime", "setStartTime", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;)Lcom/xuehai/launcher/common/data/entity/AppData;", "equals", "", "other", "hashCode", "", "toString", "", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppData {
    private List<AppNetworkUsage> appNetworkUsages;
    private Long endTime;
    private Long startTime;

    public AppData(List<AppNetworkUsage> list, Long l, Long l2) {
        this.appNetworkUsages = list;
        this.startTime = l;
        this.endTime = l2;
    }

    public static AppData copy$default(AppData appData, List list, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = appData.appNetworkUsages;
        }
        if ((i & 2) != 0) {
            l = appData.startTime;
        }
        if ((i & 4) != 0) {
            l2 = appData.endTime;
        }
        return appData.copy(list, l, l2);
    }

    public final List<AppNetworkUsage> component1() {
        return this.appNetworkUsages;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final AppData copy(List<AppNetworkUsage> appNetworkUsages, Long startTime, Long endTime) {
        return new AppData(appNetworkUsages, startTime, endTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppData)) {
            return false;
        }
        AppData appData = (AppData) other;
        return Intrinsics.areEqual(this.appNetworkUsages, appData.appNetworkUsages) && Intrinsics.areEqual(this.startTime, appData.startTime) && Intrinsics.areEqual(this.endTime, appData.endTime);
    }

    public final List<AppNetworkUsage> getAppNetworkUsages() {
        return this.appNetworkUsages;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        List<AppNetworkUsage> list = this.appNetworkUsages;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.startTime;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.endTime;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final void setAppNetworkUsages(List<AppNetworkUsage> list) {
        this.appNetworkUsages = list;
    }

    public final void setEndTime(Long l) {
        this.endTime = l;
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }

    public String toString() {
        return "AppData(appNetworkUsages=" + this.appNetworkUsages + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ')';
    }
}
