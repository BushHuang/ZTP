package com.xh.response.calendar;

import com.necer.entity.Lunar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/xh/response/calendar/DayDate;", "", "localDate", "Lorg/joda/time/LocalDate;", "lunar", "Lcom/necer/entity/Lunar;", "(Lorg/joda/time/LocalDate;Lcom/necer/entity/Lunar;)V", "getLocalDate", "()Lorg/joda/time/LocalDate;", "getLunar", "()Lcom/necer/entity/Lunar;", "setLunar", "(Lcom/necer/entity/Lunar;)V", "component1", "component2", "copy", "equals", "", "other", "getDay", "", "hashCode", "toString", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DayDate {
    private final LocalDate localDate;
    private Lunar lunar;

    public DayDate(LocalDate localDate, Lunar lunar) {
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        Intrinsics.checkNotNullParameter(lunar, "lunar");
        this.localDate = localDate;
        this.lunar = lunar;
    }

    public static DayDate copy$default(DayDate dayDate, LocalDate localDate, Lunar lunar, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = dayDate.localDate;
        }
        if ((i & 2) != 0) {
            lunar = dayDate.lunar;
        }
        return dayDate.copy(localDate, lunar);
    }

    public final LocalDate getLocalDate() {
        return this.localDate;
    }

    public final Lunar getLunar() {
        return this.lunar;
    }

    public final DayDate copy(LocalDate localDate, Lunar lunar) {
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        Intrinsics.checkNotNullParameter(lunar, "lunar");
        return new DayDate(localDate, lunar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DayDate)) {
            return false;
        }
        DayDate dayDate = (DayDate) other;
        return Intrinsics.areEqual(this.localDate, dayDate.localDate) && Intrinsics.areEqual(this.lunar, dayDate.lunar);
    }

    public final int getDay() {
        return this.localDate.getDayOfMonth();
    }

    public final LocalDate getLocalDate() {
        return this.localDate;
    }

    public final Lunar getLunar() {
        return this.lunar;
    }

    public int hashCode() {
        return (this.localDate.hashCode() * 31) + this.lunar.hashCode();
    }

    public final void setLunar(Lunar lunar) {
        Intrinsics.checkNotNullParameter(lunar, "<set-?>");
        this.lunar = lunar;
    }

    public String toString() {
        return "DayDate(localDate=" + this.localDate + ", lunar=" + this.lunar + ')';
    }
}
