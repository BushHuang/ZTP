package com.xh.response.calendar;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/xh/response/calendar/MonthDate;", "", "month", "Lorg/joda/time/LocalDate;", "dates", "", "Lcom/xh/response/calendar/DayDate;", "(Lorg/joda/time/LocalDate;Ljava/util/List;)V", "getDates", "()Ljava/util/List;", "getMonth", "()Lorg/joda/time/LocalDate;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MonthDate {
    private final List<DayDate> dates;
    private final LocalDate month;

    public MonthDate(LocalDate localDate, List<DayDate> list) {
        Intrinsics.checkNotNullParameter(localDate, "month");
        Intrinsics.checkNotNullParameter(list, "dates");
        this.month = localDate;
        this.dates = list;
    }

    public static MonthDate copy$default(MonthDate monthDate, LocalDate localDate, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = monthDate.month;
        }
        if ((i & 2) != 0) {
            list = monthDate.dates;
        }
        return monthDate.copy(localDate, list);
    }

    public final LocalDate getMonth() {
        return this.month;
    }

    public final List<DayDate> component2() {
        return this.dates;
    }

    public final MonthDate copy(LocalDate month, List<DayDate> dates) {
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(dates, "dates");
        return new MonthDate(month, dates);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonthDate)) {
            return false;
        }
        MonthDate monthDate = (MonthDate) other;
        return Intrinsics.areEqual(this.month, monthDate.month) && Intrinsics.areEqual(this.dates, monthDate.dates);
    }

    public final List<DayDate> getDates() {
        return this.dates;
    }

    public final LocalDate getMonth() {
        return this.month;
    }

    public int hashCode() {
        return (this.month.hashCode() * 31) + this.dates.hashCode();
    }

    public String toString() {
        return "MonthDate(month=" + this.month + ", dates=" + this.dates + ')';
    }
}
