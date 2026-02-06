package com.xuehai.service.date;

import android.text.TextUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class DateUtil {
    public static final long DAY = 86400000;
    public static final TimeZone GMT8 = TimeZone.getTimeZone("GMT+08:00");
    public static final long HALF_YEAR = 15768000000L;
    public static final long HOUR = 3600000;
    public static final long MINUTE = 60000;
    public static final long SECOND = 1000;
    public static final long WEEK = 604800000;
    public static final long YEAR = 31536000000L;

    public static long calculateMonth(long j, int i) {
        Calendar calendar = getCalendar(new Date(j));
        calendar.set(2, calendar.get(2) + i);
        return calendar.getTimeInMillis();
    }

    public static String dateToString(Date date, String str) {
        return date != null ? getDateFormat(str).format(date) : "";
    }

    private static Calendar getCalendar(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar;
    }

    public static int getDSTSavings(long j) {
        TimeZone timeZone = TimeZone.getDefault();
        if (timeZone.inDaylightTime(new Date(j))) {
            return timeZone.getDSTSavings();
        }
        return 0;
    }

    private static SimpleDateFormat getDateFormat(String str) {
        return new SimpleDateFormat(str, Locale.getDefault());
    }

    public static int getDay(Date date) {
        return getInteger(date, 5);
    }

    public static long getDayEnd(long j) {
        Calendar calendar = getCalendar(new Date(j));
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 59);
        return calendar.getTimeInMillis();
    }

    public static long getDayStart(long j) {
        return getDayStart(j, TimeZone.getDefault());
    }

    public static long getDayStart(long j, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static long getDayTimeMillis() {
        return 86400000L;
    }

    public static int getHour(Date date) {
        return getInteger(date, 11);
    }

    public static String getHourAndMin(long j) {
        return timeMillisToString(j, "HH:mm");
    }

    private static int getInteger(long j, int i) {
        if (j <= 0) {
            return 0;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        return calendar.get(i);
    }

    private static int getInteger(Date date, int i) {
        if (date != null) {
            return getCalendar(date).get(i);
        }
        return 0;
    }

    public static String getMinAndSec(long j) {
        return String.format(Locale.getDefault(), "%02d' %02d'%s ", Integer.valueOf(getMinute(j)), Integer.valueOf(getSecond(j)), "'");
    }

    public static int getMinute(long j) {
        return getInteger(j, 12);
    }

    public static int getMinute(Date date) {
        return getInteger(date, 12);
    }

    public static Month getMonth(Date date) {
        switch (getInteger(date, 2)) {
        }
        return Month.JANUARY;
    }

    public static int getSecond(long j) {
        return getInteger(j, 13);
    }

    public static int getSecond(Date date) {
        return getInteger(date, 13);
    }

    public static long getTimeMillisByHM(long j) {
        Date dateTimeMillisToDate = timeMillisToDate(j);
        return ((getHour(dateTimeMillisToDate) * 3600) + (getMinute(dateTimeMillisToDate) * 60)) * 1000;
    }

    public static long getTimeMillisByHM(String str) {
        Date dateStringToDate = stringToDate(str, "HH:mm");
        return ((getHour(dateStringToDate) * 3600) + (getMinute(dateStringToDate) * 60)) * 1000;
    }

    public static Week getWeek(long j) {
        return getWeek(new Date(j));
    }

    public static Week getWeek(String str, String str2) {
        return getWeek(stringToDate(str, str2));
    }

    public static Week getWeek(Date date) {
        switch (getInteger(date, 7)) {
            case 1:
                return Week.SUNDAY;
            case 2:
                return Week.MONDAY;
            case 3:
                return Week.TUESDAY;
            case 4:
                return Week.WEDNESDAY;
            case 5:
                return Week.THURSDAY;
            case 6:
                return Week.FRIDAY;
            case 7:
                return Week.SATURDAY;
            default:
                return Week.MONDAY;
        }
    }

    public static long getWeekEnd(long j) {
        return getDayEnd(j) + ((7 - getWeek(j).getNumber()) * 86400000);
    }

    public static long getWeekStart(long j) {
        return getDayStart(j - ((getWeek(j).getNumber() - 1) * 86400000));
    }

    public static long getWeekTimeMillis() {
        return 604800000L;
    }

    public static int getYear(Date date) {
        return getInteger(date, 1);
    }

    public static void setGMTTimeZone() {
        TimeZone.setDefault(TimeZone.getTimeZone("GMT"));
    }

    public static Date stringToDate(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return getDateFormat(str2).parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Date timeMillisToDate(long j) {
        return new Date(j);
    }

    public static String timeMillisToString(long j, String str) {
        return dateToString(new Date(j), str);
    }

    public static long transTimeZoneFrom8(long j) {
        return ((j - getDSTSavings(j)) - TimeZone.getDefault().getRawOffset()) + GMT8.getRawOffset();
    }

    public static long transTimeZoneTo8(long j) {
        return ((j + getDSTSavings(j)) + TimeZone.getDefault().getRawOffset()) - GMT8.getRawOffset();
    }

    public static long transTodayMillis(long j) {
        return (j - getDayStart(j)) + getDayStart(System.currentTimeMillis());
    }

    public static long transTodayMillis(long j, TimeZone timeZone, int i) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(11, calendar.get(11));
        calendar2.set(12, calendar.get(12));
        calendar2.set(13, calendar.get(13));
        calendar2.set(14, calendar.get(14));
        calendar2.add(6, i);
        return calendar2.getTimeInMillis();
    }
}
