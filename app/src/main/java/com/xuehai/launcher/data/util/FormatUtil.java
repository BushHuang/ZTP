package com.xuehai.launcher.data.util;

import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.zaze.utils.ZStringUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rJ\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\tJ\u001a\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u0016H\u0007¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/data/util/FormatUtil;", "", "()V", "appendWidth0", "", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "time", "", "timeStr", "", "width0", "", "millis2DayHour", "millis", "millis2Hm", "millis2TimeStr", "remainTimeStr", "evaluateUntil", "secToHHmm2", "second", "", "secToHm", "secToHms", "secToHourOrMin", "toByteUnit", "byteLength", "precision", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FormatUtil {
    public static final FormatUtil INSTANCE = new FormatUtil();

    private FormatUtil() {
    }

    private final void appendWidth0(StringBuilder sb, long time, String timeStr, boolean width0) {
        Object objValueOf;
        if (time == 0) {
            return;
        }
        if (time >= 10) {
            sb.append(time);
            sb.append(timeStr);
            return;
        }
        if (width0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('0');
            sb2.append(time);
            objValueOf = sb2.toString();
        } else {
            objValueOf = Long.valueOf(time);
        }
        sb.append(objValueOf);
        sb.append(timeStr);
    }

    public static String millis2DayHour$default(FormatUtil formatUtil, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return formatUtil.millis2DayHour(j, z);
    }

    public static String millis2Hm$default(FormatUtil formatUtil, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return formatUtil.millis2Hm(j, z);
    }

    public static String millis2TimeStr$default(FormatUtil formatUtil, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return formatUtil.millis2TimeStr(j, z);
    }

    public static String remainTimeStr$default(FormatUtil formatUtil, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return formatUtil.remainTimeStr(j, z);
    }

    @JvmStatic
    public static final String toByteUnit(long byteLength, int precision) {
        long j = byteLength >> 10;
        long j2 = byteLength >> 20;
        if ((byteLength >> 30) > 0) {
            String str = ZStringUtil.format("%." + precision + "fGB", Float.valueOf(j2 / 1024.0f));
            Intrinsics.checkNotNullExpressionValue(str, "format(\"%.${precision}fGB\", mb / 1024F)");
            return str;
        }
        if (j2 > 0) {
            String str2 = ZStringUtil.format("%." + precision + "fMB", Float.valueOf(j / 1024.0f));
            Intrinsics.checkNotNullExpressionValue(str2, "format(\"%.${precision}fMB\", kb / 1024F)");
            return str2;
        }
        if (j > 0) {
            String str3 = ZStringUtil.format("%." + precision + "fKB", Float.valueOf(j * 1.0f));
            Intrinsics.checkNotNullExpressionValue(str3, "format(\"%.${precision}fKB\", kb * 1.0F)");
            return str3;
        }
        String str4 = ZStringUtil.format("%." + precision + "fB", Float.valueOf(byteLength * 1.0f));
        Intrinsics.checkNotNullExpressionValue(str4, "format(\"%.${precision}fB\", byteLength * 1.0F)");
        return str4;
    }

    public static String toByteUnit$default(long j, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        return toByteUnit(j, i);
    }

    public final String millis2DayHour(long millis, boolean width0) {
        long j = millis / 86400000;
        long j2 = (millis % 86400000) / 3600000;
        StringBuilder sb = new StringBuilder();
        if (j == 0) {
            appendWidth0(sb, j2, "小时", width0);
        } else {
            appendWidth0(sb, j, "天", width0);
            appendWidth0(sb, j2, "小时", width0);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public final String millis2Hm(long millis, boolean width0) {
        long j = millis / 3600000;
        long j2 = millis % 3600000;
        long j3 = j2 / 60000;
        StringBuilder sb = new StringBuilder();
        if (j == 0 && j3 == 0) {
            appendWidth0(sb, (j2 % 60000) / 1000, "秒", width0);
        } else {
            appendWidth0(sb, j, "小时", width0);
            appendWidth0(sb, j3, "分钟", width0);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public final String millis2TimeStr(long millis, boolean width0) {
        return millis > 86400000 ? millis2DayHour(millis, width0) : millis2Hm(millis, width0);
    }

    public final String remainTimeStr(long evaluateUntil, boolean width0) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return evaluateUntil <= jCurrentTimeMillis ? "" : millis2TimeStr(evaluateUntil - jCurrentTimeMillis, width0);
    }

    public final String secToHHmm2(int second) {
        if (second <= 0) {
            return "0小时0分";
        }
        return UtilExtKt.formatTime$default(second / 3600, 0, 1, null) + "小时" + UtilExtKt.formatTime$default((second % 3600) / 60, 0, 1, null) + (char) 20998;
    }

    public final String secToHm(int second) {
        if (second <= 0) {
            return "00:00";
        }
        return UtilExtKt.formatTime$default(second / 3600, 0, 1, null) + ':' + UtilExtKt.formatTime$default((second % 3600) / 60, 0, 1, null);
    }

    public final String secToHms(int second) {
        if (second <= 0) {
            return "00:00:00";
        }
        return UtilExtKt.formatTime$default(second / 3600, 0, 1, null) + ':' + UtilExtKt.formatTime$default((second % 3600) / 60, 0, 1, null) + ':' + UtilExtKt.formatTime$default(second % 60, 0, 1, null);
    }

    public final String secToHourOrMin(long second) {
        long j = 3600;
        long j2 = second / j;
        long j3 = (second % j) / 60;
        if (j2 <= 0) {
            return j3 + "分钟";
        }
        if (j3 <= 0) {
            return j2 + "小时";
        }
        return j2 + "小时" + j3 + "分钟";
    }
}
