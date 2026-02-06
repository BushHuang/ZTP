package com.xh.module.taskrewardstu.utils;

import android.util.Log;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.joda.time.DateTime;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 12\u00020\u0001:\u00011B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006J\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\bJ\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\bJ\u0011\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0016¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019J9\u0010\u001c\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010!\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\bJ\u0016\u0010\"\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bJ\u000e\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\bJ\u0006\u0010&\u001a\u00020\bJ\u000e\u0010'\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010(\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\bJ\u000e\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\bJ\u000e\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\bJ\u0015\u0010,\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010.J\u000e\u0010/\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u00100\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019¨\u00062"}, d2 = {"Lcom/xh/module/taskrewardstu/utils/CalendarTimeUtil;", "", "()V", "checkIsLeapYear", "", "year", "", "compareWithNow", "", "timeInMillis", "formatTime", "", "startDateTime", "startClockTime", "getCurHourMinTime", "hour", "min", "noon", "getDate", "timestamp", "getDateOnlyToday", "getDefaultTime", "", "()[Ljava/lang/Long;", "getFirstDayOfMonth", "Lorg/joda/time/DateTime;", "dateTime", "getFirstDayOfWeek", "getHourMinTime", "month", "day", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;II)J", "getLastDayOfMonth", "getLastDayOfWeek", "getRemindTime", "remind", "getStartOfDay", "times", "getStartOfToday", "getTime", "getWeekIndex", "getYearOfTime", "time", "getYearOffsetOfTime", "isRemindTimeExpired", "remindTime", "(Ljava/lang/Long;)Z", "isThisMonth", "isThisYear", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CalendarTimeUtil {
    private static final int DAY;
    private static final int HOUR;

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<CalendarTimeUtil> instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<CalendarTimeUtil>() {
        @Override
        public final CalendarTimeUtil invoke() {
            return new CalendarTimeUtil();
        }
    });
    private static final int MIN = 60000;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/xh/module/taskrewardstu/utils/CalendarTimeUtil$Companion;", "", "()V", "DAY", "", "getDAY", "()I", "HOUR", "getHOUR", "MIN", "getMIN", "instance", "Lcom/xh/module/taskrewardstu/utils/CalendarTimeUtil;", "getInstance", "()Lcom/xh/module/taskrewardstu/utils/CalendarTimeUtil;", "instance$delegate", "Lkotlin/Lazy;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getDAY() {
            return CalendarTimeUtil.DAY;
        }

        public final int getHOUR() {
            return CalendarTimeUtil.HOUR;
        }

        public final CalendarTimeUtil getInstance() {
            return (CalendarTimeUtil) CalendarTimeUtil.instance$delegate.getValue();
        }

        public final int getMIN() {
            return CalendarTimeUtil.MIN;
        }
    }

    static {
        int i = 60000 * 60;
        HOUR = i;
        DAY = i * 24;
    }

    public final boolean checkIsLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    public final long compareWithNow(long timeInMillis) {
        return timeInMillis - System.currentTimeMillis();
    }

    public final String formatTime(long startDateTime, long startClockTime) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(startDateTime + startClockTime);
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        if (12 == i) {
            StringBuilder sb = new StringBuilder();
            sb.append("中午 ");
            sb.append(i);
            sb.append(':');
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            sb.append(str);
            return sb.toString();
        }
        String strStringPlus = i == 0 ? Intrinsics.stringPlus("", "凌晨 ") : i / 12 > 0 ? Intrinsics.stringPlus("", "下午 ") : Intrinsics.stringPlus("", "上午 ");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strStringPlus);
        sb2.append(i % 12);
        sb2.append(':');
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        sb2.append(str2);
        return sb2.toString();
    }

    public final long getCurHourMinTime(int hour, int min) {
        return getHourMinTime(null, null, null, hour, min);
    }

    public final long getCurHourMinTime(int noon, int hour, int min) {
        return (((noon * 12) + hour) * HOUR) + (min * MIN);
    }

    public final String getDate(long timestamp) {
        String string;
        Calendar calendar = Calendar.getInstance();
        long startOfToday = getStartOfToday();
        int i = DAY;
        if (timestamp - (i * 3) >= startOfToday) {
            calendar.setTimeInMillis(timestamp);
        } else {
            if (timestamp - (i * 2) >= startOfToday) {
                return "后天";
            }
            if (timestamp - i >= startOfToday) {
                return "明天";
            }
            if (timestamp >= startOfToday) {
                return "今天";
            }
            calendar.setTimeInMillis(timestamp);
        }
        if (Calendar.getInstance().get(1) != calendar.get(1)) {
            StringBuilder sb = new StringBuilder();
            sb.append(calendar.get(1));
            sb.append((char) 24180);
            string = sb.toString();
        } else {
            string = "";
        }
        return string + (calendar.get(2) + 1) + (char) 26376 + calendar.get(5) + (char) 26085;
    }

    public final String getDateOnlyToday(long timestamp) {
        String string;
        Calendar calendar = Calendar.getInstance();
        long startOfToday = getStartOfToday();
        if (timestamp - DAY < startOfToday && timestamp >= startOfToday) {
            return "今天";
        }
        calendar.setTimeInMillis(timestamp);
        if (Calendar.getInstance().get(1) != calendar.get(1)) {
            StringBuilder sb = new StringBuilder();
            sb.append(calendar.get(1));
            sb.append((char) 24180);
            string = sb.toString();
        } else {
            string = "";
        }
        return string + (calendar.get(2) + 1) + (char) 26376 + calendar.get(5) + (char) 26085;
    }

    public final Long[] getDefaultTime() {
        Calendar calendar = Calendar.getInstance();
        int i = 30;
        calendar.add(12, 30);
        int i2 = calendar.get(11);
        if (calendar.get(12) > 30) {
            if (i2 >= 23) {
                i = 59;
                i2 = 23;
            } else {
                i2++;
                i = 0;
            }
        }
        calendar.set(11, i2);
        calendar.set(12, i);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(11, 0);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis2 = calendar.getTimeInMillis();
        return new Long[]{Long.valueOf(timeInMillis2), Long.valueOf(timeInMillis - timeInMillis2)};
    }

    public final DateTime getFirstDayOfMonth(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        DateTime dateTimeWithMillisOfSecond = dateTime.dayOfMonth().withMinimumValue().withHourOfDay(0).withMinuteOfHour(0).withSecondOfMinute(0).withMillisOfSecond(0);
        Intrinsics.checkNotNullExpressionValue(dateTimeWithMillisOfSecond, "dateTime.dayOfMonth()\n  …   .withMillisOfSecond(0)");
        return dateTimeWithMillisOfSecond;
    }

    public final DateTime getFirstDayOfWeek(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        DateTime dateTimeWithMillisOfSecond = dateTime.dayOfWeek().withMinimumValue().withHourOfDay(0).withMinuteOfHour(0).withSecondOfMinute(0).withMillisOfSecond(0);
        Intrinsics.checkNotNullExpressionValue(dateTimeWithMillisOfSecond, "dateTime.dayOfWeek()\n   …   .withMillisOfSecond(0)");
        return dateTimeWithMillisOfSecond;
    }

    public final long getHourMinTime(Integer year, Integer month, Integer day, int hour, int min) {
        Calendar calendar = Calendar.getInstance();
        if (year != null) {
            calendar.set(1, year.intValue());
        }
        if (month != null) {
            calendar.set(2, month.intValue());
        }
        if (day != null) {
            calendar.set(5, day.intValue());
        }
        calendar.set(11, hour);
        calendar.set(12, min);
        return calendar.getTimeInMillis();
    }

    public final DateTime getLastDayOfMonth(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        DateTime dateTimeWithMillisOfSecond = dateTime.dayOfMonth().withMaximumValue().withHourOfDay(23).withMinuteOfHour(59).withSecondOfMinute(59).withMillisOfSecond(0);
        Intrinsics.checkNotNullExpressionValue(dateTimeWithMillisOfSecond, "dateTime.dayOfMonth()\n  …   .withMillisOfSecond(0)");
        return dateTimeWithMillisOfSecond;
    }

    public final DateTime getLastDayOfWeek(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        DateTime dateTimeWithMillisOfSecond = dateTime.dayOfWeek().withMaximumValue().withHourOfDay(23).withMinuteOfHour(59).withSecondOfMinute(59).withMillisOfSecond(0);
        Intrinsics.checkNotNullExpressionValue(dateTimeWithMillisOfSecond, "dateTime.dayOfWeek()\n   …   .withMillisOfSecond(0)");
        return dateTimeWithMillisOfSecond;
    }

    public final long getRemindTime(long timeInMillis, long remind) {
        return timeInMillis - remind;
    }

    public final String getRemindTime(long timestamp) {
        if (0 == timestamp) {
            return "准时";
        }
        String str = "提前";
        long j = timestamp / 60000;
        long j2 = 60;
        long j3 = j / j2;
        long j4 = j % j2;
        if (0 != j3) {
            str = "提前" + j3 + "小时";
        }
        if (0 == j4) {
            return str;
        }
        return str + j4 + "分钟";
    }

    public final long getStartOfDay(long times) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(times));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public final long getStartOfToday() {
        return getStartOfDay(System.currentTimeMillis());
    }

    public final String getTime(long timeInMillis) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(getStartOfToday() + timeInMillis);
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        if (12 == i) {
            StringBuilder sb = new StringBuilder();
            sb.append("中午 ");
            sb.append(i);
            sb.append(':');
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            sb.append(str);
            return sb.toString();
        }
        String strStringPlus = i == 0 ? Intrinsics.stringPlus("", "凌晨 ") : i / 12 > 0 ? Intrinsics.stringPlus("", "下午 ") : Intrinsics.stringPlus("", "上午 ");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strStringPlus);
        sb2.append(i % 12);
        sb2.append(':');
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        sb2.append(str2);
        return sb2.toString();
    }

    public final int getWeekIndex(long timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp);
        return (calendar.get(7) + 5) % 7;
    }

    public final int getYearOfTime(long time) {
        if (time <= 0) {
            time = System.currentTimeMillis();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time);
        return calendar.get(1);
    }

    public final int getYearOffsetOfTime(long time) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = i - calendar.get(1);
        Log.d("calendar", Intrinsics.stringPlus("minusYear---->", Integer.valueOf(i2)));
        return i2;
    }

    public final boolean isRemindTimeExpired(Long remindTime) {
        return remindTime != null && remindTime.longValue() < System.currentTimeMillis();
    }

    public final boolean isThisMonth(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        DateTime dateTime2 = new DateTime(System.currentTimeMillis());
        return dateTime2.getMonthOfYear() == dateTime.getMonthOfYear() && dateTime2.getYear() == dateTime.getYear();
    }

    public final boolean isThisYear(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return new DateTime(System.currentTimeMillis()).getYear() == dateTime.getYear();
    }
}
