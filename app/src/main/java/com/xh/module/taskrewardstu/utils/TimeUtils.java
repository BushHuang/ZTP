package com.xh.module.taskrewardstu.utils;

import com.xh.module.taskrewardstu.ext.TimeExtKt;
import com.xh.module.taskrewardstu.modules.quality.dialog.TaskAddChoiceDateAndTimeDialog;
import com.xh.module.taskrewardstu.modules.taskwards.dialog.TaskTimeEditDialog;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0004J\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0004J\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010 \u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004J\u0006\u0010!\u001a\u00020\u0004J\u0016\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eR\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006¨\u0006%"}, d2 = {"Lcom/xh/module/taskrewardstu/utils/TimeUtils;", "", "()V", "DAY", "", "getDAY", "()J", "HOUR", "getHOUR", "MIN", "getMIN", "SECOND", "getSECOND", "SIXTY", "getSIXTY", "TWENTYFOUR", "getTWENTYFOUR", "formatChoiceDateAndTimeText", "", "choiceDateResult", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$Result;", "formatChoiceTimeText", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;", "formatMessageDateTimeText", "stamp", "formatMessageTimeText", "getContinueTime", "times", "getHourAndMinite", "getHourInt", "", "getMinuteInt", "getStartOfDay", "getStartOfToday", "toTimeStamp", "hour", "min", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TimeUtils {
    private static final long DAY;
    private static final long HOUR;
    private static final long MIN;
    public static final TimeUtils INSTANCE = new TimeUtils();
    private static final long SIXTY = 60;
    private static final long TWENTYFOUR = 24;
    private static final long SECOND = 1000;

    static {
        long j = 1000 * 60;
        MIN = j;
        long j2 = 60 * j;
        HOUR = j2;
        DAY = 24 * j2;
    }

    private TimeUtils() {
    }

    public final String formatChoiceDateAndTimeText(TaskAddChoiceDateAndTimeDialog.Result choiceDateResult) {
        Intrinsics.checkNotNullParameter(choiceDateResult, "choiceDateResult");
        List<LocalDate> dateList = choiceDateResult.getDateList();
        LocalDate localDate = (LocalDate) CollectionsKt.minOrNull((Iterable) dateList);
        if (localDate == null) {
            return null;
        }
        String stringDate = TimeExtKt.toStringDate(localDate);
        int size = dateList.size();
        boolean z = size > 1;
        if (z) {
            stringDate = stringDate + " 等" + size + (char) 22825;
        }
        TaskAddChoiceDateAndTimeDialog.TimeResult startTime = choiceDateResult.getStartTime();
        TaskAddChoiceDateAndTimeDialog.TimeResult endTime = choiceDateResult.getEndTime();
        if (startTime == null || endTime == null) {
            return stringDate;
        }
        String strStringPlus = getHourAndMinite(startTime.toTime()) + '~' + getHourAndMinite(endTime.toTime());
        if (z) {
            strStringPlus = Intrinsics.stringPlus("；", strStringPlus);
        }
        return Intrinsics.stringPlus(stringDate, strStringPlus);
    }

    public final String formatChoiceTimeText(TaskTimeEditDialog.Result choiceDateResult) {
        Intrinsics.checkNotNullParameter(choiceDateResult, "choiceDateResult");
        List<LocalDate> dateList = choiceDateResult.getDateList();
        LocalDate localDate = (LocalDate) CollectionsKt.minOrNull((Iterable) dateList);
        if (localDate == null) {
            return null;
        }
        String stringDate = TimeExtKt.toStringDate(localDate);
        int size = dateList.size();
        if (size > 1) {
            stringDate = stringDate + " 等" + size + (char) 22825;
        }
        TaskTimeEditDialog.TimeResult startTime = choiceDateResult.getStartTime();
        TaskTimeEditDialog.TimeResult continueTime = choiceDateResult.getContinueTime();
        if (startTime != null && continueTime != null) {
            long time = startTime.toTime();
            return stringDate + (char) 65307 + (getHourAndMinite(time) + '-' + getHourAndMinite(continueTime.toTime() + time));
        }
        if (startTime != null) {
            return stringDate + (char) 65307 + getHourAndMinite(startTime.toTime());
        }
        if (continueTime == null) {
            return stringDate;
        }
        return stringDate + (char) 65307 + continueTime.toShow();
    }

    public final String formatMessageDateTimeText(long stamp) {
        if (getStartOfToday() == getStartOfDay(stamp)) {
            return getHourAndMinite(stamp - getStartOfDay(stamp));
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(stamp));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        StringBuilder sb = new StringBuilder();
        sb.append(calendar.get(1));
        sb.append('.');
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(2) + 1)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        sb.append(str);
        sb.append('.');
        sb.append(calendar.get(5));
        sb.append("日 ");
        sb.append(getHourAndMinite(stamp - getStartOfDay(stamp)));
        return sb.toString();
    }

    public final String formatMessageTimeText(long stamp) {
        return (getStartOfToday() != getStartOfDay(stamp) || System.currentTimeMillis() - stamp >= MIN * ((long) 5)) ? getHourAndMinite(stamp - getStartOfDay(stamp)) : "刚刚";
    }

    public final String getContinueTime(long times) {
        return (times / MIN) + "分钟";
    }

    public final long getDAY() {
        return DAY;
    }

    public final long getHOUR() {
        return HOUR;
    }

    public final String getHourAndMinite(long times) {
        long j = times / MIN;
        long j2 = j / SIXTY;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j % SIXTY)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        if (j2 > 23) {
            return "23:59";
        }
        return j2 + ':' + str;
    }

    public final int getHourInt(long times) {
        return (int) ((times / MIN) / SIXTY);
    }

    public final long getMIN() {
        return MIN;
    }

    public final int getMinuteInt(long times) {
        return (int) ((times / MIN) % SIXTY);
    }

    public final long getSECOND() {
        return SECOND;
    }

    public final long getSIXTY() {
        return SIXTY;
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

    public final long getTWENTYFOUR() {
        return TWENTYFOUR;
    }

    public final long toTimeStamp(int hour, int min) {
        return (hour * HOUR) + (min * MIN);
    }
}
