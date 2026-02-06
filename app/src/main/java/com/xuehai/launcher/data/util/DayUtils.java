package com.xuehai.launcher.data.util;

import com.zaze.utils.date.DateUtil;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0004H\u0007J:\u0010\u0011\u001a\u00020\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/data/util/DayUtils;", "", "()V", "OneDayMills", "", "enableZeroOClockMock", "", "mockTimeAsZeroClock", "getMockTimeAsZeroClock", "()J", "monthAndDay", "Ljava/text/SimpleDateFormat;", "adjustTime", "timeMills", "floorToDayStart", "formatMonthAndDay", "", "getDayStart", "year", "", "month", "day", "addDay", "timeZone", "Ljava/util/TimeZone;", "roundToDayEnd", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DayUtils {
    private static final long OneDayMills = 86400000;
    private static final boolean enableZeroOClockMock = false;
    public static final DayUtils INSTANCE = new DayUtils();
    private static final SimpleDateFormat monthAndDay = new SimpleDateFormat("MM月dd日");

    private DayUtils() {
    }

    @JvmStatic
    public static final long adjustTime(long timeMills) {
        return timeMills;
    }

    @JvmStatic
    public static final long floorToDayStart(long timeMills) {
        return DateUtil.getDayStart(timeMills);
    }

    @JvmStatic
    public static final String formatMonthAndDay(long timeMills) {
        String str = monthAndDay.format(new Date(timeMills));
        Intrinsics.checkNotNullExpressionValue(str, "monthAndDay.format(Date(timeMills))");
        return str;
    }

    @JvmStatic
    public static final long getDayStart(int year, int month, int day, int addDay, TimeZone timeZone) {
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(timeZone);
        calendar.set(1, year);
        calendar.set(2, month - 1);
        calendar.set(5, day);
        calendar.add(5, addDay);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static long getDayStart$default(int i, int i2, int i3, int i4, TimeZone timeZone, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        if ((i5 & 16) != 0) {
            timeZone = TimeZone.getDefault();
            Intrinsics.checkNotNullExpressionValue(timeZone, "getDefault()");
        }
        return getDayStart(i, i2, i3, i4, timeZone);
    }

    private final long getMockTimeAsZeroClock() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        calendar.setTime(new Date(System.currentTimeMillis()));
        calendar.set(11, 18);
        calendar.set(12, 20);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    @JvmStatic
    public static final long roundToDayEnd(long timeMills) {
        return DateUtil.getDayEnd(timeMills);
    }
}
