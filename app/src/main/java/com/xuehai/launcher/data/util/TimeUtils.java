package com.xuehai.launcher.data.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class TimeUtils {
    private static final SimpleDateFormat deviceReturnReceiveTime = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    public static String formatTime(long j) {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        calendar.setTimeInMillis(j);
        int i4 = calendar.get(1);
        int i5 = calendar.get(2);
        int i6 = calendar.get(5);
        Date date = new Date(j);
        return (i4 == i && i5 == i2 && i6 == i3) ? new SimpleDateFormat("HH:mm", Locale.getDefault()).format(date) : new SimpleDateFormat("MM-dd", Locale.getDefault()).format(date);
    }

    public static String getDeviceReturnReceiveTime(long j) {
        return deviceReturnReceiveTime.format(new Date(j));
    }
}
