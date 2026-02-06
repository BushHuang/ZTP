package com.xh.response.ext;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0012\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0012\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002\u001a\n\u0010\n\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\f"}, d2 = {"isAfterMonth", "", "Lorg/joda/time/LocalDate;", "localDate", "isAfterNow", "isAfterYear", "isBeforeMonth", "isBeforeNow", "isBeforeYear", "isEqualMonth", "isEqualNow", "isEqualYear", "libcalendar_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class LocalDateExtKt {
    public static final boolean isAfterMonth(LocalDate localDate, LocalDate localDate2) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(localDate2, "localDate");
        return localDate.dayOfMonth().withMinimumValue().isAfter(localDate2.dayOfMonth().withMinimumValue());
    }

    public static final boolean isAfterNow(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.isAfter(LocalDate.now());
    }

    public static final boolean isAfterYear(LocalDate localDate, LocalDate localDate2) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(localDate2, "localDate");
        return localDate.getYear() > localDate2.getYear();
    }

    public static final boolean isBeforeMonth(LocalDate localDate, LocalDate localDate2) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(localDate2, "localDate");
        return localDate.dayOfMonth().withMinimumValue().isBefore(localDate2.dayOfMonth().withMinimumValue());
    }

    public static final boolean isBeforeNow(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.isBefore(LocalDate.now());
    }

    public static final boolean isBeforeYear(LocalDate localDate, LocalDate localDate2) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(localDate2, "localDate");
        return localDate.getYear() < localDate2.getYear();
    }

    public static final boolean isEqualMonth(LocalDate localDate, LocalDate localDate2) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(localDate2, "localDate");
        return localDate.dayOfMonth().withMinimumValue().isEqual(localDate2.dayOfMonth().withMinimumValue());
    }

    public static final boolean isEqualNow(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.isEqual(LocalDate.now());
    }

    public static final boolean isEqualYear(LocalDate localDate, LocalDate localDate2) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(localDate2, "localDate");
        return localDate.getYear() == localDate2.getYear();
    }
}
