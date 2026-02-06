package com.xuehai.message.sdk.entity;

public class MessageStyle {
    private static final int CALCULATE_UNABLE = 1;

    public static boolean isCalculate(int i) {
        return (i & 1) <= 0;
    }
}
