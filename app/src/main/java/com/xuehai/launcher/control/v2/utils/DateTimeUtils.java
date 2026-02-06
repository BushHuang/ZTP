package com.xuehai.launcher.control.v2.utils;

import com.xuehai.launcher.common.ext.DateExtKt;
import com.xuehai.launcher.data.util.DayUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002J\u0006\u0010\u0011\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bJ\u0006\u0010\u0015\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bJ\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\bJ\u0010\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0013J\u000e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\bJ\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130!2\u0006\u0010\"\u001a\u00020\bJ\u000e\u0010#\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\bJ\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130%2\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010&\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010'\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0013J\u000e\u0010)\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/xuehai/launcher/control/v2/utils/DateTimeUtils;", "", "()V", "DAY_END_MINUTES", "", "DAY_START_MINUTES", "HOUR_VALUE", "ONE_DAY", "", "sdf", "Ljava/text/SimpleDateFormat;", "updateSdf", "updateTransSdf", "checkSameWeek", "", "time1", "time2", "getCurWeekStartTime", "getCurrentDay", "", "time", "getCurrentDayTime", "getMinutesFromDayStart", "timeMillis", "getStrFromMin", "tempMin", "getTime", "dateText", "getTimeFromStr", "dateStr", "getTimeMonday", "getUserTimeText", "getWeekDataInfo", "", "startTime", "getWeekIndex", "getWeekTimeFromTime", "Lkotlin/Pair;", "transFormDateCompetorCurrentTime", "transformDateText", "updateTime", "transformDateTextToHHmm", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DateTimeUtils {
    public static final int DAY_END_MINUTES = 1440;
    public static final int DAY_START_MINUTES = 0;
    public static final DateTimeUtils INSTANCE = new DateTimeUtils();
    private static final long ONE_DAY = 86400000;
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    private static final SimpleDateFormat updateSdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static final SimpleDateFormat updateTransSdf = new SimpleDateFormat("HH:mm");
    private static final int HOUR_VALUE = 60;

    private DateTimeUtils() {
    }

    private final boolean checkSameWeek(long time1, long time2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(time2);
        calendar.setFirstDayOfWeek(2);
        calendar2.setFirstDayOfWeek(2);
        return calendar.get(3) == calendar2.get(3);
    }

    public final long getCurWeekStartTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(7, 2);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public final String getCurrentDay(long time) {
        String str = sdf.format(new Date(time));
        Intrinsics.checkNotNullExpressionValue(str, "sdf.format(Date(time))");
        return str;
    }

    public final long getCurrentDayTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public final long getMinutesFromDayStart(long timeMillis) {
        return TimeUnit.MILLISECONDS.toMinutes(timeMillis - DayUtils.floorToDayStart(System.currentTimeMillis()));
    }

    public final String getStrFromMin(long tempMin) {
        String strValueOf;
        String strValueOf2;
        StringBuilder sb = new StringBuilder();
        int i = HOUR_VALUE;
        long j = tempMin / i;
        long j2 = tempMin % i;
        if (j < 10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('0');
            sb2.append(j);
            strValueOf = sb2.toString();
        } else {
            strValueOf = String.valueOf(j);
        }
        sb.append(strValueOf);
        sb.append(":");
        if (j2 < 10) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append('0');
            sb3.append(j2);
            strValueOf2 = sb3.toString();
        } else {
            strValueOf2 = String.valueOf(j2);
        }
        sb.append(strValueOf2);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "str.append(realMin).toString()");
        return string;
    }

    public final long getTime(String dateText) {
        Date date;
        String str = dateText;
        if ((str == null || StringsKt.isBlank(str)) || (date = sdf.parse(dateText)) == null) {
            return 0L;
        }
        return date.getTime();
    }

    public final long getTimeFromStr(String dateStr) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Date date = updateSdf.parse(dateStr);
        if (date != null) {
            return date.getTime();
        }
        return 0L;
    }

    public final long getTimeMonday(long time) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time);
        calendar.setFirstDayOfWeek(2);
        calendar.set(7, 2);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public final String getUserTimeText(long tempMin) {
        int i = HOUR_VALUE;
        long j = tempMin / i;
        long j2 = tempMin % i;
        if (j == 0) {
            return j2 + "分钟";
        }
        if (j2 == 0) {
            return j + "小时";
        }
        return j + "小时" + j2 + "分钟";
    }

    public final Map<String, String> getWeekDataInfo(long startTime) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (checkSameWeek(startTime, jCurrentTimeMillis)) {
            long timeMonday = getTimeMonday(startTime);
            Date date = new Date(timeMonday);
            String str = sdf.format(date);
            date.setTime(timeMonday + 518400000);
            String str2 = sdf.format(date);
            Intrinsics.checkNotNullExpressionValue(str, "monday");
            Intrinsics.checkNotNullExpressionValue(str2, "sunday");
            linkedHashMap.put(str, str2);
        } else {
            long timeMonday2 = getTimeMonday(jCurrentTimeMillis);
            long j = timeMonday2 + 518400000;
            for (long timeMonday3 = getTimeMonday(startTime); timeMonday3 < timeMonday2; timeMonday3 += 604800000) {
                String str3 = sdf.format(Long.valueOf(timeMonday3));
                String str4 = sdf.format(Long.valueOf(timeMonday3 + 518400000));
                Intrinsics.checkNotNullExpressionValue(str3, "mondayText");
                Intrinsics.checkNotNullExpressionValue(str4, "sundayText");
                linkedHashMap.put(str3, str4);
            }
            String str5 = sdf.format(Long.valueOf(timeMonday2));
            Intrinsics.checkNotNullExpressionValue(str5, "curMondayText");
            String str6 = sdf.format(Long.valueOf(j));
            Intrinsics.checkNotNullExpressionValue(str6, "sdf.format(curSunday)");
            linkedHashMap.put(str5, str6);
        }
        return linkedHashMap;
    }

    public final int getWeekIndex(long time) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time);
        int i = calendar.get(7);
        if (i == 1) {
            return 6;
        }
        return i - 2;
    }

    public final Pair<String, String> getWeekTimeFromTime(long time) {
        long timeMonday = getTimeMonday(time);
        Date date = new Date(timeMonday);
        String str = sdf.format(date);
        date.setTime(timeMonday + 518400000);
        return new Pair<>(str, sdf.format(date));
    }

    public final String transFormDateCompetorCurrentTime(long time) {
        return DateExtKt.toCloseTemporaryText(time);
    }

    public final String transformDateText(long time) {
        String str = updateSdf.format(new Date(time));
        Intrinsics.checkNotNullExpressionValue(str, "updateSdf.format(Date(time))");
        return str;
    }

    public final String transformDateText(String updateTime) {
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        Date date = updateSdf.parse(updateTime);
        if (date == null) {
            return updateTime;
        }
        return "今日 " + updateTransSdf.format(date);
    }

    public final String transformDateTextToHHmm(long time) {
        String str = updateTransSdf.format(new Date(time));
        Intrinsics.checkNotNullExpressionValue(str, "updateTransSdf.format(Date(time))");
        return str;
    }
}
