package com.xh.response.libcommon.extension;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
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

@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0012\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007\u001a\n\u0010\b\u001a\u00020\u0006*\u00020\u0001\u001a\u0016\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0001\u001a\n\u0010\f\u001a\u00020\u0006*\u00020\u0001\u001a\u0016\u0010\r\u001a\u00020\u0006*\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007\u001a#\u0010\u000e\u001a\u00020\u000f*\u0004\u0018\u00010\u00012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012\u001a\u001e\u0010\u000e\u001a\u00020\u000f*\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011\u001a\n\u0010\u0014\u001a\u00020\u000f*\u00020\u0001\u001a\n\u0010\u0014\u001a\u00020\u000f*\u00020\u0013\u001a\n\u0010\u0015\u001a\u00020\u000f*\u00020\u0001\u001a\n\u0010\u0015\u001a\u00020\u000f*\u00020\u0013\u001a\n\u0010\u0016\u001a\u00020\u000f*\u00020\u0001\u001a\n\u0010\u0016\u001a\u00020\u000f*\u00020\u0013\u001a\u001b\u0010\u0017\u001a\u00020\u000f*\u0004\u0018\u00010\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0019\u001a\u0016\u0010\u0017\u001a\u00020\u000f*\u0004\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u001a\n\u0010\u001a\u001a\u00020\u000f*\u00020\u0001\u001a\n\u0010\u001a\u001a\u00020\u000f*\u00020\u0013\u001a\n\u0010\u001b\u001a\u00020\u000f*\u00020\u0001\u001a\f\u0010\u001b\u001a\u00020\u000f*\u0004\u0018\u00010\u001c\u001a\n\u0010\u001b\u001a\u00020\u000f*\u00020\u0013\u001a\n\u0010\u001d\u001a\u00020\u000f*\u00020\u0001\u001a\n\u0010\u001d\u001a\u00020\u000f*\u00020\u0013\u001a\n\u0010\u001e\u001a\u00020\u000f*\u00020\u0001\u001a\n\u0010\u001e\u001a\u00020\u000f*\u00020\u0013\u001a\n\u0010\u001f\u001a\u00020\u000f*\u00020\u0001\u001a\n\u0010\u001f\u001a\u00020\u000f*\u00020\u0013\u001a\n\u0010 \u001a\u00020\u0001*\u00020\u0001\u001a%\u0010!\u001a\u00020\u0006*\u0004\u0018\u00010\u00012\b\b\u0002\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u0006¢\u0006\u0002\u0010$\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"DAY_TIME", "", "HOUR_OF_DAY", "MIN", "MIN_OF_HOUR", "formatToNowDateStr", "", "pattern", "formatMillisecondToHourAndMinute", "formatMillisecondToHourAndMinutePair", "Lkotlin/Pair;", "", "formatMillisecondToMinute", "formatToDateStr", "hasAfterDay", "", "days", "", "(Ljava/lang/Long;Ljava/util/List;)Z", "Lorg/joda/time/LocalDate;", "isAfterDay", "isBeforeDay", "isDayAfterTomorrow", "isSameDay", "other", "(Ljava/lang/Long;Ljava/lang/Long;)Z", "isTheDayBeforeYesterday", "isThisYear", "Lorg/joda/time/DateTime;", "isToday", "isTomorrow", "isYesterday", "millisecondToMinute", "toMonthWithYearNothingDateStr", "monthPattern", "monthWithYearPattern", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class DateExtendKt {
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
        return j2 + "小时" + j3 + "分钟";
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

    public static final boolean hasAfterDay(Long l, List<Long> list) {
        ArrayList arrayList;
        if (l == null) {
            return false;
        }
        LocalDate localDate = new LocalDate(l.longValue());
        if (list == null) {
            arrayList = null;
        } else {
            List<Long> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(new LocalDate(((Number) it.next()).longValue()));
            }
            arrayList = arrayList2;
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
