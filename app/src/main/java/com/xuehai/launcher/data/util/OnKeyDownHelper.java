package com.xuehai.launcher.data.util;

import android.os.SystemClock;
import android.view.KeyEvent;

public class OnKeyDownHelper {
    private static long clickTime = 0;
    private static volatile OnKeyDownHelper instance = null;
    private static long intervalTime = 2000;

    public interface OnBackCallback {
        void onFirstClick();

        void onSecondClick();
    }

    public static boolean doubleClickBack(int i, KeyEvent keyEvent, OnBackCallback onBackCallback) {
        if (i != 4) {
            return true;
        }
        if (SystemClock.uptimeMillis() - clickTime > intervalTime) {
            if (onBackCallback != null) {
                onBackCallback.onFirstClick();
            }
            clickTime = SystemClock.uptimeMillis();
        } else if (onBackCallback != null) {
            onBackCallback.onSecondClick();
        }
        return true;
    }

    public void setIntervalTime(long j) {
        intervalTime = j;
    }
}
