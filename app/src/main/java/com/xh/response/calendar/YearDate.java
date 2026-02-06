package com.xh.response.calendar;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/xh/response/calendar/YearDate;", "", "year", "Lorg/joda/time/LocalDate;", "months", "", "Lcom/xh/response/calendar/MonthDate;", "(Lorg/joda/time/LocalDate;Ljava/util/List;)V", "getMonths", "()Ljava/util/List;", "getYear", "()Lorg/joda/time/LocalDate;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class YearDate {
    private final List<MonthDate> months;
    private final LocalDate year;

    public YearDate(LocalDate localDate, List<MonthDate> list) {
        Intrinsics.checkNotNullParameter(localDate, "year");
        Intrinsics.checkNotNullParameter(list, "months");
        this.year = localDate;
        this.months = list;
    }

    public static YearDate copy$default(YearDate yearDate, LocalDate localDate, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = yearDate.year;
        }
        if ((i & 2) != 0) {
            list = yearDate.months;
        }
        return yearDate.copy(localDate, list);
    }

    public final LocalDate getYear() {
        return this.year;
    }

    public final List<MonthDate> component2() {
        return this.months;
    }

    public final YearDate copy(LocalDate year, List<MonthDate> months) {
        Intrinsics.checkNotNullParameter(year, "year");
        Intrinsics.checkNotNullParameter(months, "months");
        return new YearDate(year, months);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YearDate)) {
            return false;
        }
        YearDate yearDate = (YearDate) other;
        return Intrinsics.areEqual(this.year, yearDate.year) && Intrinsics.areEqual(this.months, yearDate.months);
    }

    public final List<MonthDate> getMonths() {
        return this.months;
    }

    public final LocalDate getYear() {
        return this.year;
    }

    public int hashCode() {
        return (this.year.hashCode() * 31) + this.months.hashCode();
    }

    public String toString() {
        return "YearDate(year=" + this.year + ", months=" + this.months + ')';
    }
}
