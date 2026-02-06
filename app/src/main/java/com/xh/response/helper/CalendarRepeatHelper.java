package com.xh.response.helper;

import com.xh.response.helper.CalendarRepeatModel;
import com.xh.response.month.RepeatMonthCalendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0010\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0006J\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000e¨\u0006\u0011"}, d2 = {"Lcom/xh/response/helper/CalendarRepeatHelper;", "", "()V", "createRepeatModelData", "Lcom/xh/response/month/RepeatMonthCalendar$RepeatModelData;", "curDate", "Lorg/joda/time/LocalDate;", "getAllModel", "", "Lcom/xh/response/helper/CalendarRepeatModel;", "getWeekText", "", "date", "isWeekEnd", "", "logTime", "withWeek", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CalendarRepeatHelper {
    public static final CalendarRepeatHelper INSTANCE = new CalendarRepeatHelper();

    private CalendarRepeatHelper() {
    }

    public static RepeatMonthCalendar.RepeatModelData createRepeatModelData$default(CalendarRepeatHelper calendarRepeatHelper, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDate, "now()");
        }
        return calendarRepeatHelper.createRepeatModelData(localDate);
    }

    public static String logTime$default(CalendarRepeatHelper calendarRepeatHelper, LocalDate localDate, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return calendarRepeatHelper.logTime(localDate, z);
    }

    public final RepeatMonthCalendar.RepeatModelData createRepeatModelData() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now()");
        LocalDate localDateNow2 = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow2, "now()");
        LocalDate localDatePlusYears = localDateNow2.plusYears(1);
        Intrinsics.checkNotNullExpressionValue(localDatePlusYears, "startDate.plusYears(1)");
        return new RepeatMonthCalendar.RepeatModelData(localDateNow, localDateNow2, localDatePlusYears, null, 8, null);
    }

    public final RepeatMonthCalendar.RepeatModelData createRepeatModelData(LocalDate curDate) {
        Intrinsics.checkNotNullParameter(curDate, "curDate");
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now()");
        LocalDate localDatePlusYears = localDateNow.plusYears(1);
        Intrinsics.checkNotNullExpressionValue(localDatePlusYears, "startDate.plusYears(1)");
        return new RepeatMonthCalendar.RepeatModelData(curDate, localDateNow, localDatePlusYears, null, 8, null);
    }

    public final List<CalendarRepeatModel> getAllModel() {
        return CollectionsKt.arrayListOf(CalendarRepeatModel.JustOne.INSTANCE, CalendarRepeatModel.TodayModel.INSTANCE, CalendarRepeatModel.Weekend.INSTANCE, CalendarRepeatModel.Weekdays.INSTANCE, CalendarRepeatModel.EveryDay.INSTANCE, CalendarRepeatModel.EveryWeek.INSTANCE, CalendarRepeatModel.EveryMonth.INSTANCE);
    }

    public final String getWeekText(LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        int dayOfWeek = date.getDayOfWeek();
        return dayOfWeek != 1 ? dayOfWeek != 2 ? dayOfWeek != 3 ? dayOfWeek != 4 ? dayOfWeek != 5 ? dayOfWeek != 7 ? "星期六" : "星期日" : "星期五" : "星期四" : "星期三" : "星期二" : "星期一";
    }

    public final boolean isWeekEnd(LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        int dayOfWeek = date.getDayOfWeek();
        return dayOfWeek == 7 || dayOfWeek == 6;
    }

    public final String logTime(LocalDate date, boolean withWeek) {
        Intrinsics.checkNotNullParameter(date, "date");
        String string = date.toString(Intrinsics.stringPlus("yyyy-MM-dd ", withWeek ? getWeekText(date) : ""));
        Intrinsics.checkNotNullExpressionValue(string, "date.toString(\"yyyy-MM-d…WeekText(date) else \"\"}\")");
        return string;
    }
}
