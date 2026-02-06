package com.wwengine.hw;

import android.content.Context;

public class WWHandWrite {
    public static final int WWHW_RANGE_ASC_SYMBOL = 8;
    public static final int WWHW_RANGE_CHN_SYMBOL = 2048;
    public static final int WWHW_RANGE_GB2312 = 37888;
    public static final int WWHW_RANGE_LOWER_CHAR = 2;
    public static final int WWHW_RANGE_NUMBER = 1;
    public static final int WWHW_RANGE_UPPER_CHAR = 4;

    static {
        System.loadLibrary("dwEngineHw");
    }

    public static native int Authorization(char[] cArr);

    public static native int apkBinding(Context context);

    public static native int hwInit(byte[] bArr, int i);

    public static native int hwRecognize(short[] sArr, char[] cArr, int i, int i2);

    public static native int hwRecognizeMulti(short[] sArr, char[] cArr);
}
