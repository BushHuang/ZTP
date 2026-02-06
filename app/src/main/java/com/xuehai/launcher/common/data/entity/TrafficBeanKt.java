package com.xuehai.launcher.common.data.entity;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\b\u001a\u00020\u0005*\u00020\u0001\u001a\n\u0010\b\u001a\u00020\u0005*\u00020\u0002¨\u0006\t"}, d2 = {"byte2Kb", "", "", "byte2MB", "byteFormat", "", "dateFormat", "kb2MB", "kbFormat", "module-data_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class TrafficBeanKt {
    public static final float byte2Kb(long j) {
        return j / 1024.0f;
    }

    public static final long byte2MB(long j) {
        return j / (1024 * 1024);
    }

    public static final String byteFormat(long j) {
        String str;
        float f = j;
        long j2 = 1024;
        long j3 = j2 * 1024;
        float f2 = j2 * j3;
        if (f >= f2) {
            f /= f2;
            str = "GB";
        } else {
            float f3 = j3;
            if (f >= f3) {
                f /= f3;
                str = "MB";
            } else {
                float f4 = 1024L;
                if (f > f4) {
                    f /= f4;
                    str = "KB";
                } else {
                    str = "B";
                }
            }
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
        return decimalFormat.format(Float.valueOf(f)) + str;
    }

    public static final String dateFormat(long j) {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "sdf.format(Date(this))");
        return str;
    }

    public static final float kb2MB(float f) {
        return f / 1024.0f;
    }

    public static final float kb2MB(long j) {
        return j / 1024.0f;
    }

    public static final String kbFormat(float f) {
        String str;
        long j = 1024;
        long j2 = j * 1;
        float f2 = j * j2;
        if (f >= f2) {
            f /= f2;
            str = "GB";
        } else {
            float f3 = j2;
            if (f >= f3) {
                f /= f3;
                str = "MB";
            } else {
                float f4 = 1L;
                if (f > f4) {
                    f /= f4;
                    str = "KB";
                } else {
                    str = "B";
                }
            }
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
        return decimalFormat.format(Float.valueOf(f)) + str;
    }

    public static final String kbFormat(long j) {
        String str;
        float f = j;
        long j2 = 1024;
        long j3 = j2 * 1;
        float f2 = j2 * j3;
        if (f >= f2) {
            f /= f2;
            str = "GB";
        } else {
            float f3 = j3;
            if (f >= f3) {
                f /= f3;
                str = "MB";
            } else {
                float f4 = 1L;
                if (f > f4) {
                    f /= f4;
                    str = "KB";
                } else {
                    str = "B";
                }
            }
        }
        return new DecimalFormat("0.##").format(Float.valueOf(f)) + str;
    }
}
