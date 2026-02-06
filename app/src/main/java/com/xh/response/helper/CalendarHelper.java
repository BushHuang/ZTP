package com.xh.response.helper;

import com.necer.entity.Lunar;
import com.necer.utils.CalendarUtil;
import com.necer.utils.LunarUtil;
import com.xh.response.calendar.DayDate;
import com.xh.response.calendar.MonthDate;
import com.xh.response.calendar.YearDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u0014"}, d2 = {"Lcom/xh/response/helper/CalendarHelper;", "", "()V", "getDayDate", "Lcom/xh/response/calendar/DayDate;", "localDate", "Lorg/joda/time/LocalDate;", "getMonthCalendar", "Lcom/xh/response/calendar/MonthDate;", "month", "weekType", "", "isAllMonthSixLine", "", "getYear", "Lcom/xh/response/calendar/YearDate;", "year", "", "form", "end", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CalendarHelper {
    public static final CalendarHelper INSTANCE = new CalendarHelper();

    private CalendarHelper() {
    }

    public final DayDate getDayDate(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        Lunar lunar = LunarUtil.getLunar(localDate.getYear(), localDate.getMonthOfYear(), localDate.getDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(lunar, "lunar");
        return new DayDate(localDate, lunar);
    }

    public final MonthDate getMonthCalendar(LocalDate month, int weekType, boolean isAllMonthSixLine) {
        Intrinsics.checkNotNullParameter(month, "month");
        List<LocalDate> monthCalendar = CalendarUtil.getMonthCalendar(month, weekType, isAllMonthSixLine);
        Intrinsics.checkNotNullExpressionValue(monthCalendar, "getMonthCalendar(month, …kType, isAllMonthSixLine)");
        List<LocalDate> list = monthCalendar;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (LocalDate localDate : list) {
            CalendarHelper calendarHelper = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(localDate, "it");
            arrayList.add(calendarHelper.getDayDate(localDate));
        }
        return new MonthDate(month, arrayList);
    }

    public final YearDate getYear(int year, int weekType, boolean isAllMonthSixLine) {
        return getYear(new LocalDate(year, 1, 1), weekType, isAllMonthSixLine);
    }

    public final YearDate getYear(LocalDate year, int weekType, boolean isAllMonthSixLine) {
        Intrinsics.checkNotNullParameter(year, "year");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < 12) {
            int i2 = i + 1;
            LocalDate localDatePlusMonths = year.plusMonths(i);
            CalendarHelper calendarHelper = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "month");
            arrayList.add(calendarHelper.getMonthCalendar(localDatePlusMonths, weekType, isAllMonthSixLine));
            i = i2;
        }
        return new YearDate(year, arrayList);
    }

    public final List<YearDate> getYear(LocalDate form, LocalDate end, int weekType, boolean isAllMonthSixLine) {
        Intrinsics.checkNotNullParameter(form, "form");
        Intrinsics.checkNotNullParameter(end, "end");
        ArrayList arrayList = new ArrayList();
        do {
            arrayList.add(getYear(form, weekType, isAllMonthSixLine));
            form = form.plusYears(1);
            Intrinsics.checkNotNullExpressionValue(form, "year.plusYears(1)");
        } while (!form.isAfter(end));
        return arrayList;
    }
}
