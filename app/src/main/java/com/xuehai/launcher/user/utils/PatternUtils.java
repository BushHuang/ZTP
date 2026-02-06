package com.xuehai.launcher.user.utils;

public class PatternUtils {
    private static final String PATTERN = "(\\d{3})\\d{4}(\\d{4})";
    private static final String REPLACEMENT = "$1****$2";

    public static String convert(String str) {
        return str.replaceAll("(\\d{3})\\d{4}(\\d{4})", "$1****$2");
    }
}
