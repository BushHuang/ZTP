package com.xuehai.launcher.component.utils;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

public class PasswordCheckUtil {
    private static final int BASIC_TYPE_PLUS = 2;
    private static final int FAIL_LIMIT = 40;
    private static final int LENGTH_PLUS = 4;
    private static final int LOWER_CHAR_COUNT_PLUS = 2;
    private static final int MAX_LENGTH = 18;
    private static final int MIN_LENGTH = 6;
    private static final int MIN_TYPE_COUNT = 3;
    private static final int NUM_CHAR_COUNT_PLUS = 4;
    private static final int NUM_SPEC_INSERT_COUNT_PLUS = 2;
    private static final int REPEAT_MINUS = -1;
    private static final int SERIES_CHAR_MINUS = -3;
    private static final int SERIES_MINUS = -2;
    private static final int SERIES_NUM_MINUS = -3;
    private static final int SPECIAL_CHAR_COUNT_PLUS = 6;
    private static final int UPPER_CHAR_COUNT_PLUS = 2;
    private static final Pattern CHAR_PATTERN = Pattern.compile("[a-z]");
    private static final Pattern NUM_PATTERN = Pattern.compile("[0-9]");

    public static class IllegalPasswordException extends RuntimeException {
        private final PasswordFailReason reason;

        IllegalPasswordException(PasswordFailReason passwordFailReason) {
            this.reason = passwordFailReason;
        }

        public PasswordFailReason getReason() {
            return this.reason;
        }
    }

    public enum PasswordFailReason {
        LENGTH_FAIL("长度不符合要求"),
        TYPE_FAIL("类型数量不符合要求"),
        EMPTY_STRING("空字符串"),
        TOO_WEEK("强度太弱");

        private final String message;

        PasswordFailReason(String str) {
            this.message = str;
        }

        public String getMessage() {
            return this.message;
        }
    }

    private static int charBasicPoints(int i, int i2, int i3, int i4) {
        int i5 = i > 0 ? 2 : 1;
        if (i2 > 0) {
            i5++;
        }
        if (i3 > 0) {
            i5++;
        }
        if (i4 > 0) {
            i5++;
        }
        if (i5 > 4) {
            return i5 * 2;
        }
        return 0;
    }

    private static int charCountPoints(int i, int i2, int i3, int i4, int i5) {
        return (i2 > 0 ? (i - i2) * 2 : 0) + (i3 > 0 ? (i - i3) * 2 : 0) + (i4 * 4) + (i5 * 6);
    }

    private static int checkChar(String str, boolean z) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        char c = 0;
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = str.charAt(i8);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                if (i2 == 0) {
                    i++;
                }
                i2++;
                if (c == 1) {
                    i7++;
                }
                c = 1;
            } else if (cCharAt >= 'a' && cCharAt <= 'z') {
                if (i3 == 0) {
                    i++;
                }
                i3++;
                if (c == 2) {
                    i7++;
                }
                c = 2;
            } else if (cCharAt < '0' || cCharAt > '9') {
                if (i5 == 0) {
                    i++;
                }
                i5++;
                if (c != 0 && c != 4) {
                    i6++;
                }
                c = 4;
            } else {
                if (i4 == 0) {
                    i++;
                }
                i4++;
                if (c == 3) {
                    i7++;
                } else if (c != 0) {
                    i6++;
                }
                c = 3;
            }
        }
        int length2 = str.length();
        if (i < 3) {
            throw new IllegalPasswordException(PasswordFailReason.TYPE_FAIL);
        }
        if (z) {
            return charCountPoints(length2, i2, i3, i4, i5) + (i6 * 2) + charBasicPoints(i2, i3, i4, i5) + checkSeries(i7);
        }
        return 0;
    }

    private static int checkLength(int i, boolean z) {
        if (i < 6 || i > 18) {
            throw new IllegalPasswordException(PasswordFailReason.LENGTH_FAIL);
        }
        if (z) {
            return i * 4;
        }
        return 0;
    }

    private static int checkRepeat(String str) {
        char[] charArray = str.toLowerCase().toCharArray();
        HashMap map = new HashMap();
        int i = 0;
        for (int i2 = 0; i2 < charArray.length; i2++) {
            if (map.containsKey(Character.valueOf(charArray[i2]))) {
                map.put(Character.valueOf(charArray[i2]), Integer.valueOf(((Integer) map.get(Character.valueOf(charArray[i2]))).intValue() + 1));
            } else {
                map.put(Character.valueOf(charArray[i2]), 1);
            }
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
            if (iIntValue > 0) {
                i += iIntValue * (iIntValue - 1);
            }
        }
        return i * (-1);
    }

    private static int checkSeries(int i) {
        return i * (-2);
    }

    public static boolean isBlank(CharSequence charSequence) {
        int length;
        if (charSequence != null && (length = charSequence.length()) != 0) {
            for (int i = 0; i < length; i++) {
                if (!Character.isWhitespace(charSequence.charAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    private static int seriesAlp2Three(String str) {
        char[] charArray = str.toLowerCase(Locale.CHINA).toCharArray();
        int i = 0;
        for (int i2 = 0; i2 < charArray.length - 2; i2++) {
            if (CHAR_PATTERN.matcher(charArray[i2] + "").find() && charArray[i2 + 1] == charArray[i2] + 1 && charArray[i2 + 2] == charArray[i2] + 2) {
                i++;
            }
        }
        return i * (-3);
    }

    private static int seriesNum2Three(String str) {
        char[] charArray = str.toLowerCase(Locale.CHINA).toCharArray();
        int i = 0;
        for (int i2 = 0; i2 < charArray.length - 2; i2++) {
            if (NUM_PATTERN.matcher(charArray[i2] + "").find() && charArray[i2 + 1] == charArray[i2] + 1 && charArray[i2 + 2] == charArray[i2] + 2) {
                i++;
            }
        }
        return i * (-3);
    }

    public static int validate(String str) throws IllegalPasswordException {
        int iValidate = validate(str, true);
        String strTrim = str.trim();
        int iCheckRepeat = iValidate + checkRepeat(strTrim) + seriesAlp2Three(strTrim) + seriesNum2Three(strTrim);
        if (iCheckRepeat >= 40) {
            return iCheckRepeat;
        }
        throw new IllegalPasswordException(PasswordFailReason.TOO_WEEK);
    }

    private static int validate(String str, boolean z) {
        if (isBlank(str)) {
            throw new IllegalPasswordException(PasswordFailReason.EMPTY_STRING);
        }
        String strTrim = str.trim();
        return checkLength(strTrim.length(), z) + checkChar(strTrim, z);
    }

    public static boolean validateSimple(String str) {
        try {
            validate(str, false);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
