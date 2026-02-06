package com.xuehai.launcher.data.util;

import java.util.Calendar;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/data/util/DateTimeUtils;", "", "()V", "getSupportBeginDayOfLastMonth", "", "day", "", "getSupportBeginDayOfMonth", "getSupportBeginDayOfNextMonth", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DateTimeUtils {
    public static final DateTimeUtils INSTANCE = new DateTimeUtils();

    private DateTimeUtils() {
    }

    public static long getSupportBeginDayOfLastMonth$default(DateTimeUtils dateTimeUtils, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return dateTimeUtils.getSupportBeginDayOfLastMonth(i);
    }

    public static long getSupportBeginDayOfMonth$default(DateTimeUtils dateTimeUtils, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return dateTimeUtils.getSupportBeginDayOfMonth(i);
    }

    public static long getSupportBeginDayOfNextMonth$default(DateTimeUtils dateTimeUtils, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return dateTimeUtils.getSupportBeginDayOfNextMonth(i);
    }

    public final long getSupportBeginDayOfLastMonth(int day) {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2) - 1;
        calendar.set(1, i);
        calendar.set(2, i2);
        calendar.set(5, day);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        return calendar.getTime().getTime();
    }

    public final long getSupportBeginDayOfMonth(int day) {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        calendar.set(1, i);
        calendar.set(2, i2);
        calendar.set(5, day);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        return calendar.getTime().getTime();
    }

    public final long getSupportBeginDayOfNextMonth(int day) {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        calendar.set(1, i);
        calendar.set(2, i2);
        calendar.set(5, day);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        return calendar.getTime().getTime();
    }
}
