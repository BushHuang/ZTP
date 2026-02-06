package com.xuehai.launcher.common.data.entity;

import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.util.DateTimeUtils;
import com.xuehai.system.mdm.TrafficInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0017\u001a\u00020\u0018J\r\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\fJ\r\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\fJ\u0006\u0010\u001b\u001a\u00020\u0018J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/MobileNetworkLimitationResponse;", "", "billPeriodDay", "", "limit", "", "totalUsage", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)V", "getBillPeriodDay", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLimit", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTotalUsage", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)Lcom/xuehai/launcher/common/data/entity/MobileNetworkLimitationResponse;", "equals", "", "other", "formatDay", "", "getCurrent", "getTotal", "getUsageInfo", "hashCode", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MobileNetworkLimitationResponse {
    private final Integer billPeriodDay;
    private final Long limit;
    private final Long totalUsage;

    public MobileNetworkLimitationResponse() {
        this(null, null, null, 7, null);
    }

    public MobileNetworkLimitationResponse(Integer num, Long l, Long l2) {
        this.billPeriodDay = num;
        this.limit = l;
        this.totalUsage = l2;
    }

    public MobileNetworkLimitationResponse(Integer num, Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0 : num, (i & 2) != 0 ? 0L : l, (i & 4) != 0 ? 0L : l2);
    }

    public static MobileNetworkLimitationResponse copy$default(MobileNetworkLimitationResponse mobileNetworkLimitationResponse, Integer num, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = mobileNetworkLimitationResponse.billPeriodDay;
        }
        if ((i & 2) != 0) {
            l = mobileNetworkLimitationResponse.limit;
        }
        if ((i & 4) != 0) {
            l2 = mobileNetworkLimitationResponse.totalUsage;
        }
        return mobileNetworkLimitationResponse.copy(num, l, l2);
    }

    public final Integer getBillPeriodDay() {
        return this.billPeriodDay;
    }

    public final Long getLimit() {
        return this.limit;
    }

    public final Long getTotalUsage() {
        return this.totalUsage;
    }

    public final MobileNetworkLimitationResponse copy(Integer billPeriodDay, Long limit, Long totalUsage) {
        return new MobileNetworkLimitationResponse(billPeriodDay, limit, totalUsage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileNetworkLimitationResponse)) {
            return false;
        }
        MobileNetworkLimitationResponse mobileNetworkLimitationResponse = (MobileNetworkLimitationResponse) other;
        return Intrinsics.areEqual(this.billPeriodDay, mobileNetworkLimitationResponse.billPeriodDay) && Intrinsics.areEqual(this.limit, mobileNetworkLimitationResponse.limit) && Intrinsics.areEqual(this.totalUsage, mobileNetworkLimitationResponse.totalUsage);
    }

    public final String formatDay() {
        Integer num = this.billPeriodDay;
        if (num == null) {
            return "- 日";
        }
        num.intValue();
        return this.billPeriodDay + " 日";
    }

    public final Integer getBillPeriodDay() {
        return this.billPeriodDay;
    }

    public final Long getCurrent() {
        DateTimeUtils dateTimeUtils = DateTimeUtils.INSTANCE;
        Integer num = this.billPeriodDay;
        long supportBeginDayOfMonth = dateTimeUtils.getSupportBeginDayOfMonth(num != null ? num.intValue() : 1);
        DateTimeUtils dateTimeUtils2 = DateTimeUtils.INSTANCE;
        Integer num2 = this.billPeriodDay;
        long supportBeginDayOfNextMonth = dateTimeUtils2.getSupportBeginDayOfNextMonth(num2 != null ? num2.intValue() : 1);
        if (supportBeginDayOfMonth > System.currentTimeMillis()) {
            DateTimeUtils dateTimeUtils3 = DateTimeUtils.INSTANCE;
            Integer num3 = this.billPeriodDay;
            supportBeginDayOfMonth = dateTimeUtils3.getSupportBeginDayOfLastMonth(num3 != null ? num3.intValue() : 1);
            DateTimeUtils dateTimeUtils4 = DateTimeUtils.INSTANCE;
            Integer num4 = this.billPeriodDay;
            supportBeginDayOfNextMonth = dateTimeUtils4.getSupportBeginDayOfMonth(num4 != null ? num4.intValue() : 1);
        }
        TrafficInfo trafficInfoQueryTrafficDetailBySummary = ModelFactory.getMdmModel().queryTrafficDetailBySummary(0, null, supportBeginDayOfMonth, supportBeginDayOfNextMonth);
        if (trafficInfoQueryTrafficDetailBySummary != null) {
            return Long.valueOf(trafficInfoQueryTrafficDetailBySummary.getTotalData());
        }
        return null;
    }

    public final Long getLimit() {
        return this.limit;
    }

    public final Long getTotal() {
        return this.limit;
    }

    public final Long getTotalUsage() {
        return this.totalUsage;
    }

    public final String getUsageInfo() {
        String strByteFormat;
        Long total = getTotal();
        if (total == null) {
            return "";
        }
        total.longValue();
        Long total2 = getTotal();
        String strKbFormat = total2 != null ? TrafficBeanKt.kbFormat(total2.longValue()) : null;
        Long current = getCurrent();
        if (current == null || (strByteFormat = TrafficBeanKt.byteFormat(current.longValue())) == null) {
            strByteFormat = "0MB";
        }
        return strByteFormat + '/' + strKbFormat;
    }

    public int hashCode() {
        Integer num = this.billPeriodDay;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.limit;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.totalUsage;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "MobileNetworkLimitationResponse(billPeriodDay=" + this.billPeriodDay + ", limit=" + this.limit + ", totalUsage=" + this.totalUsage + ')';
    }
}
