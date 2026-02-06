package com.xuehai.launcher.data.util;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;

public final class VibrateUtils {
    public static final String VIBRATE = "android.permission.VIBRATE";
    private static long[] sPattern = {0, 20, 20, 30};
    private static VibrationEffect sVibrationEffect;
    private static Vibrator sVibrator;

    private VibrateUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void cancel() {
        Vibrator vibrator = sVibrator;
        if (vibrator == null) {
            return;
        }
        vibrator.cancel();
    }

    public static void init(Context context) {
        if (sVibrator == null) {
            sVibrator = (Vibrator) context.getSystemService("vibrator");
        }
    }

    public static void vibrate() {
        vibrate(sPattern, -1);
    }

    public static void vibrate(long j) {
        vibrate(j, -1);
    }

    public static void vibrate(long j, int i) {
        if (sVibrator == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            sVibrator.vibrate(j);
        } else {
            sVibrator.vibrate(VibrationEffect.createOneShot(j, i));
        }
    }

    public static void vibrate(long[] jArr, int i) {
        if (sVibrator == null) {
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            sVibrator.vibrate(jArr, i);
            return;
        }
        if (sVibrationEffect == null) {
            if (i2 >= 29) {
                sVibrationEffect = VibrationEffect.createPredefined(2);
            } else {
                sVibrationEffect = VibrationEffect.createWaveform(jArr, i);
            }
        }
        sVibrator.vibrate(sVibrationEffect);
    }
}
