package com.xh.module.taskrewardstu.helper;

import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0005J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0010"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/CalendarHelper;", "", "()V", "getMainDateInterval", "Lkotlin/Triple;", "Lorg/joda/time/LocalDate;", "date", "getMainDateStart", "isBetweenDateRanges", "", "start", "end", "cur", "toDateIntervalText", "", "toMainText", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CalendarHelper {
    public static final CalendarHelper INSTANCE = new CalendarHelper();

    private CalendarHelper() {
    }

    public static Triple getMainDateInterval$default(CalendarHelper calendarHelper, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDate, "now()");
        }
        return calendarHelper.getMainDateInterval(localDate);
    }

    @JvmStatic
    public static final boolean isBetweenDateRanges(LocalDate start, LocalDate end, LocalDate cur) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(cur, "cur");
        LocalDate localDate = cur;
        if (start.isEqual(localDate) || end.isEqual(localDate)) {
            return true;
        }
        return cur.isAfter(start) && cur.isBefore(end);
    }

    public final Triple<LocalDate, LocalDate, LocalDate> getMainDateInterval(LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return new Triple<>(getMainDateStart(), date, date.plusYears(10).monthOfYear().withMaximumValue());
    }

    public final LocalDate getMainDateStart() {
        return new LocalDate(2020, 1, 1);
    }

    public final String toDateIntervalText(LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String string = date.toString("yyyy-MM-dd");
        Intrinsics.checkNotNullExpressionValue(string, "date.toString(\"yyyy-MM-dd\")");
        return string;
    }

    public final String toMainText(LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String string = date.toString("yyyy年MM月dd日");
        Intrinsics.checkNotNullExpressionValue(string, "date.toString(\"yyyy年MM月dd日\")");
        return string;
    }
}
