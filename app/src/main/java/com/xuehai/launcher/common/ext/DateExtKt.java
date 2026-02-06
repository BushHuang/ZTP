package com.xuehai.launcher.common.ext;

import android.graphics.Point;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a\u0012\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007\u001a\n\u0010\b\u001a\u00020\u0006*\u00020\u0001\u001a\u0016\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0001\u001a\n\u0010\f\u001a\u00020\u0006*\u00020\u0001\u001a\n\u0010\r\u001a\u00020\u0006*\u00020\u0001\u001a\n\u0010\u000e\u001a\u00020\u0006*\u00020\u0001\u001a\u0016\u0010\u000f\u001a\u00020\u0006*\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007\u001a\n\u0010\u0010\u001a\u00020\u0011*\u00020\u0001\u001a\u0014\u0010\u0012\u001a\u00020\u0006*\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u001a\u0014\u0010\u0012\u001a\u00020\u0006*\u00020\u00152\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u001a\n\u0010\u0016\u001a\u00020\u0006*\u00020\u0015\u001a#\u0010\u0017\u001a\u00020\u0014*\u0004\u0018\u00010\u00012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019¢\u0006\u0002\u0010\u001a\u001a\u001e\u0010\u0017\u001a\u00020\u0014*\u0004\u0018\u00010\u001b2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019\u001a\n\u0010\u001c\u001a\u00020\u0014*\u00020\u0015\u001a\n\u0010\u001d\u001a\u00020\u0014*\u00020\u0001\u001a\n\u0010\u001d\u001a\u00020\u0014*\u00020\u001b\u001a\n\u0010\u001e\u001a\u00020\u0014*\u00020\u0001\u001a\n\u0010\u001e\u001a\u00020\u0014*\u00020\u001b\u001a\n\u0010\u001f\u001a\u00020\u0014*\u00020\u0001\u001a\n\u0010\u001f\u001a\u00020\u0014*\u00020\u001b\u001a\n\u0010 \u001a\u00020\u0014*\u00020\u0015\u001a\n\u0010!\u001a\u00020\u0014*\u00020\u0015\u001a\u001b\u0010\"\u001a\u00020\u0014*\u0004\u0018\u00010\u00012\b\u0010#\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010$\u001a\u0016\u0010\"\u001a\u00020\u0014*\u0004\u0018\u00010\u001b2\b\u0010#\u001a\u0004\u0018\u00010\u001b\u001a\n\u0010%\u001a\u00020\u0014*\u00020\u0001\u001a\n\u0010%\u001a\u00020\u0014*\u00020\u001b\u001a\n\u0010&\u001a\u00020\u0014*\u00020\u0015\u001a\n\u0010'\u001a\u00020\u0014*\u00020\u0001\u001a\f\u0010'\u001a\u00020\u0014*\u0004\u0018\u00010\u0015\u001a\n\u0010'\u001a\u00020\u0014*\u00020\u001b\u001a\n\u0010(\u001a\u00020\u0014*\u00020\u0001\u001a\n\u0010(\u001a\u00020\u0014*\u00020\u001b\u001a\n\u0010)\u001a\u00020\u0014*\u00020\u0001\u001a\n\u0010)\u001a\u00020\u0014*\u00020\u001b\u001a\n\u0010*\u001a\u00020\u0014*\u00020\u0001\u001a\n\u0010*\u001a\u00020\u0014*\u00020\u001b\u001a\n\u0010+\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010,\u001a\u00020\u0006*\u00020\u0001\u001a\n\u0010,\u001a\u00020\u0006*\u00020\u0015\u001a%\u0010-\u001a\u00020\u0006*\u0004\u0018\u00010\u00012\b\b\u0002\u0010.\u001a\u00020\u00062\b\b\u0002\u0010/\u001a\u00020\u0006¢\u0006\u0002\u00100\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"DAY_TIME", "", "HOUR_OF_DAY", "MIN", "MIN_OF_HOUR", "formatToNowDateStr", "", "pattern", "formatMillisecondToHourAndMinute", "formatMillisecondToHourAndMinutePair", "Lkotlin/Pair;", "", "formatMillisecondToMinute", "formatMillisecondToTime", "formatSecondToTime", "formatToDateStr", "getTimeHourAndMinute", "Landroid/graphics/Point;", "getWeekText", "isOnlyNumber", "", "Lorg/joda/time/DateTime;", "getWeekTitle", "hasAfterDay", "days", "", "(Ljava/lang/Long;Ljava/util/List;)Z", "Lorg/joda/time/LocalDate;", "inThisWeek", "isAfterDay", "isBeforeDay", "isDayAfterTomorrow", "isNextWeek", "isPreviousWeek", "isSameDay", "other", "(Ljava/lang/Long;Ljava/lang/Long;)Z", "isTheDayBeforeYesterday", "isThisMonth", "isThisYear", "isToday", "isTomorrow", "isYesterday", "millisecondToMinute", "toCloseTemporaryText", "toMonthWithYearNothingDateStr", "monthPattern", "monthWithYearPattern", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "common_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class DateExtKt {
    public static final long DAY_TIME = 86400000;
    public static final long HOUR_OF_DAY = 24;
    public static final long MIN = 60000;
    public static final long MIN_OF_HOUR = 60;

    public static final String formatMillisecondToHourAndMinute(long j) {
        long jMillisecondToMinute = millisecondToMinute(j);
        long j2 = jMillisecondToMinute / 60;
        if (j2 > 23) {
            return "23:59";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(jMillisecondToMinute % 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return j2 + ':' + str;
    }

    public static final Pair<Integer, Integer> formatMillisecondToHourAndMinutePair(long j) {
        long jMillisecondToMinute = millisecondToMinute(j);
        return new Pair<>(Integer.valueOf((int) (jMillisecondToMinute / 60)), Integer.valueOf((int) (jMillisecondToMinute % 60)));
    }

    public static final String formatMillisecondToMinute(long j) {
        long jMillisecondToMinute = millisecondToMinute(j);
        long j2 = jMillisecondToMinute / 60;
        long j3 = jMillisecondToMinute % 60;
        if (j2 < 1) {
            return jMillisecondToMinute + "分钟";
        }
        if (j3 <= 0) {
            return j2 + "小时";
        }
        return j2 + "小时" + j3 + (char) 20998;
    }

    public static final String formatMillisecondToTime(long j) {
        return formatSecondToTime(j / 1000);
    }

    public static final String formatSecondToTime(long j) {
        if (j == 0) {
            return "0秒";
        }
        long j2 = j / 60;
        long j3 = j % 60;
        long j4 = j / 3600;
        if (j2 <= 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(j3);
            sb.append((char) 31186);
            return sb.toString();
        }
        if (j3 == 0) {
            return j2 + "分钟";
        }
        if (j4 <= 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(j2);
            sb2.append((char) 20998);
            sb2.append(j3);
            sb2.append((char) 31186);
            return sb2.toString();
        }
        return j4 + "小时" + j2 + (char) 20998 + j3 + (char) 31186;
    }

    public static final String formatToDateStr(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "pattern");
        String str2 = new SimpleDateFormat(str).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str2, "format.format(date)");
        return str2;
    }

    public static String formatToDateStr$default(long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "yyyy-MM-dd HH:mm:ss";
        }
        return formatToDateStr(j, str);
    }

    public static final String formatToNowDateStr(String str) {
        Intrinsics.checkNotNullParameter(str, "pattern");
        String str2 = new SimpleDateFormat(str).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str2, "format.format(date)");
        return str2;
    }

    public static String formatToNowDateStr$default(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "yyyy-MM-dd HH:mm:ss";
        }
        return formatToNowDateStr(str);
    }

    public static final Point getTimeHourAndMinute(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        return new Point(calendar.get(11), calendar.get(12));
    }

    public static final String getWeekText(long j, boolean z) {
        return getWeekText(new DateTime(j), z);
    }

    public static final String getWeekText(DateTime dateTime, boolean z) {
        Intrinsics.checkNotNullParameter(dateTime, "<this>");
        switch (dateTime.getDayOfWeek()) {
            case 1:
                return z ? "一" : "周一";
            case 2:
                return z ? "二" : "周二";
            case 3:
                return z ? "三" : "周三";
            case 4:
                return z ? "四" : "周四";
            case 5:
                return z ? "五" : "周五";
            case 6:
                return z ? "六" : "周六";
            case 7:
                return z ? "日" : "周日";
            default:
                return "";
        }
    }

    public static String getWeekText$default(long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return getWeekText(j, z);
    }

    public static String getWeekText$default(DateTime dateTime, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return getWeekText(dateTime, z);
    }

    public static final String getWeekTitle(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "<this>");
        if (inThisWeek(dateTime)) {
            return "本周";
        }
        if (isPreviousWeek(dateTime)) {
            return "上周";
        }
        if (isNextWeek(dateTime)) {
            return "下周";
        }
        DateTime dateTimeWithMinimumValue = dateTime.dayOfWeek().withMinimumValue();
        DateTime dateTimeWithMaximumValue = dateTime.dayOfWeek().withMaximumValue();
        if (dateTimeWithMinimumValue.getMonthOfYear() == dateTimeWithMaximumValue.getMonthOfYear() && dateTimeWithMinimumValue.getYear() == dateTimeWithMaximumValue.getYear()) {
            return dateTimeWithMinimumValue.toString("M月d日") + '-' + dateTimeWithMaximumValue.toString("d日");
        }
        return dateTimeWithMinimumValue.toString("M月d日") + '-' + dateTimeWithMaximumValue.toString("M月d日");
    }

    public static final boolean hasAfterDay(Long l, List<Long> list) {
        ArrayList arrayList;
        if (l == null) {
            return false;
        }
        LocalDate localDate = new LocalDate(l.longValue());
        if (list != null) {
            List<Long> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(new LocalDate(((Number) it.next()).longValue()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return hasAfterDay(localDate, arrayList);
    }

    public static final boolean hasAfterDay(LocalDate localDate, List<LocalDate> list) {
        if (localDate == null) {
            return false;
        }
        List<LocalDate> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return false;
        }
        List<LocalDate> list3 = list;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            return false;
        }
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            if (((LocalDate) it.next()).isAfter(localDate)) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasAfterDay$default(Long l, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        return hasAfterDay(l, (List<Long>) list);
    }

    public static boolean hasAfterDay$default(LocalDate localDate, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        return hasAfterDay(localDate, (List<LocalDate>) list);
    }

    public static final boolean inThisWeek(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "<this>");
        DateTime dateTimeWithMillisOfSecond = new DateTime(dateTime).withHourOfDay(0).withMinuteOfHour(0).withSecondOfMinute(0).withMillisOfSecond(0);
        DateTime dateTimeNow = DateTime.now();
        return dateTimeNow.dayOfWeek().withMinimumValue().withHourOfDay(0).withMinuteOfHour(0).withSecondOfMinute(0).withMillisOfSecond(0).getMillis() <= dateTimeWithMillisOfSecond.getMillis() && dateTimeWithMillisOfSecond.getMillis() <= dateTimeNow.dayOfWeek().withMaximumValue().withHourOfDay(23).withMinuteOfHour(59).withSecondOfMinute(59).withMillisOfSecond(0).getMillis();
    }

    public static final boolean isAfterDay(long j) {
        return isAfterDay(new LocalDate(j));
    }

    public static final boolean isAfterDay(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.isAfter(LocalDate.now());
    }

    public static final boolean isBeforeDay(long j) {
        return isBeforeDay(new LocalDate(j));
    }

    public static final boolean isBeforeDay(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.isBefore(LocalDate.now());
    }

    public static final boolean isDayAfterTomorrow(long j) {
        return isDayAfterTomorrow(new LocalDate(j));
    }

    public static final boolean isDayAfterTomorrow(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.isEqual(LocalDate.now().plusDays(2));
    }

    public static final boolean isNextWeek(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "<this>");
        DateTime dateTimeWithMillisOfSecond = new DateTime(dateTime).withHourOfDay(0).withMinuteOfHour(0).withSecondOfMinute(0).withMillisOfSecond(0);
        DateTime dateTimeNow = DateTime.now();
        return dateTimeNow.dayOfWeek().withMinimumValue().plusWeeks(1).withHourOfDay(0).withMinuteOfHour(0).withSecondOfMinute(0).withMillisOfSecond(0).getMillis() <= dateTimeWithMillisOfSecond.getMillis() && dateTimeWithMillisOfSecond.getMillis() <= dateTimeNow.dayOfWeek().withMaximumValue().plusWeeks(1).withHourOfDay(23).withMinuteOfHour(59).withSecondOfMinute(59).withMillisOfSecond(0).getMillis();
    }

    public static final boolean isPreviousWeek(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "<this>");
        DateTime dateTimeWithMillisOfSecond = new DateTime(dateTime).withHourOfDay(0).withMinuteOfHour(0).withSecondOfMinute(0).withMillisOfSecond(0);
        DateTime dateTimeNow = DateTime.now();
        DateTime dateTimeWithMillisOfSecond2 = dateTimeNow.dayOfWeek().withMinimumValue().minusWeeks(1).withHourOfDay(0).withMinuteOfHour(0).withSecondOfMinute(0).withMillisOfSecond(0);
        Intrinsics.checkNotNullExpressionValue(dateTimeWithMillisOfSecond2, "today.dayOfWeek()\n      …   .withMillisOfSecond(0)");
        DateTime dateTimeWithMillisOfSecond3 = dateTimeNow.dayOfWeek().withMaximumValue().minusWeeks(1).withHourOfDay(23).withMinuteOfHour(59).withSecondOfMinute(59).withMillisOfSecond(0);
        Intrinsics.checkNotNullExpressionValue(dateTimeWithMillisOfSecond3, "today.dayOfWeek()\n      …   .withMillisOfSecond(0)");
        return dateTimeWithMillisOfSecond2.getMillis() <= dateTimeWithMillisOfSecond.getMillis() && dateTimeWithMillisOfSecond.getMillis() <= dateTimeWithMillisOfSecond3.getMillis();
    }

    public static final boolean isSameDay(Long l, Long l2) {
        if (l == null || l2 == null) {
            return false;
        }
        if (Intrinsics.areEqual(l, l2)) {
            return true;
        }
        return isSameDay(new LocalDate(l.longValue()), new LocalDate(l2.longValue()));
    }

    public static final boolean isSameDay(LocalDate localDate, LocalDate localDate2) {
        if (localDate == null || localDate2 == null) {
            return false;
        }
        if (Intrinsics.areEqual(localDate, localDate2)) {
            return true;
        }
        return localDate.isEqual(localDate2);
    }

    public static final boolean isTheDayBeforeYesterday(long j) {
        return isTheDayBeforeYesterday(new LocalDate(j));
    }

    public static final boolean isTheDayBeforeYesterday(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.isEqual(LocalDate.now().minusDays(2));
    }

    public static final boolean isThisMonth(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "<this>");
        DateTime dateTimeNow = DateTime.now();
        return dateTimeNow.getMonthOfYear() == dateTime.getMonthOfYear() && dateTimeNow.getYear() == dateTime.getYear();
    }

    public static final boolean isThisYear(long j) {
        return isThisYear(new LocalDate(j));
    }

    public static final boolean isThisYear(DateTime dateTime) {
        return dateTime != null && new DateTime(System.currentTimeMillis()).getYear() == dateTime.getYear();
    }

    public static final boolean isThisYear(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.getYear() == LocalDate.now().getYear();
    }

    public static final boolean isToday(long j) {
        return isToday(new LocalDate(j));
    }

    public static final boolean isToday(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.isEqual(LocalDate.now());
    }

    public static final boolean isTomorrow(long j) {
        return isTomorrow(new LocalDate(j));
    }

    public static final boolean isTomorrow(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.isEqual(LocalDate.now().plusDays(1));
    }

    public static final boolean isYesterday(long j) {
        return isYesterday(new LocalDate(j));
    }

    public static final boolean isYesterday(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.isEqual(LocalDate.now().minusDays(1));
    }

    public static final long millisecondToMinute(long j) {
        return j / 60000;
    }

    public static final String toCloseTemporaryText(long j) {
        return toCloseTemporaryText(new DateTime(j));
    }

    public static final String toCloseTemporaryText(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "<this>");
        LocalDate localDate = new LocalDate(dateTime);
        String string = dateTime.toString("HH:mm");
        String weekText$default = getWeekText$default(dateTime, false, 1, (Object) null);
        if (isToday(localDate)) {
            Intrinsics.checkNotNullExpressionValue(string, "strHourMin");
            return string;
        }
        if (isTomorrow(localDate)) {
            return "次日" + string;
        }
        if (inThisWeek(dateTime)) {
            return weekText$default + string;
        }
        if (!isNextWeek(dateTime)) {
            String string2 = dateTime.toString("M月d日 HH:mm");
            Intrinsics.checkNotNullExpressionValue(string2, "{\n            dateTime.t…g(\"M月d日 HH:mm\")\n        }");
            return string2;
        }
        return (char) 19979 + weekText$default + string;
    }

    public static final String toMonthWithYearNothingDateStr(Long l, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "monthPattern");
        Intrinsics.checkNotNullParameter(str2, "monthWithYearPattern");
        if (l == null) {
            return "";
        }
        DateTime dateTime = new DateTime(l.longValue());
        if (isThisYear(dateTime)) {
            String string = dateTime.toString(str);
            Intrinsics.checkNotNullExpressionValue(string, "{ // 如果是当前年的直接使用当前格式\n   …tring(monthPattern)\n    }");
            return string;
        }
        String string2 = dateTime.toString(str2);
        Intrinsics.checkNotNullExpressionValue(string2, "{\n        date.toString(…nthWithYearPattern)\n    }");
        return string2;
    }

    public static String toMonthWithYearNothingDateStr$default(Long l, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "M月";
        }
        if ((i & 2) != 0) {
            str2 = "yyyy年MM月";
        }
        return toMonthWithYearNothingDateStr(l, str, str2);
    }
}
