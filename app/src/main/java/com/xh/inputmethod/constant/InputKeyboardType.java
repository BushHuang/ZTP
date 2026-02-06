package com.xh.inputmethod.constant;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.CLASS)
public @interface InputKeyboardType {
    public static final String KEY = "InputKeyboardType";
    public static final int KEYBOARD_DEFAULT = -1;
    public static final int KEYBOARD_ENGLISH = 2;
    public static final int KEYBOARD_ENGLISH_RECOGNITION_ONLY = 4;
    public static final int KEYBOARD_HANDWRITING = 1;
    public static final int KEYBOARD_MATH_RECOGNITION = 3;
    public static final int KEYBOARD_ONLY_PINYIN = 5;
    public static final int KEYBOARD_ONLY_RECOGNITION = 6;
    public static final int KEYBOARD_PINYIN = 0;
}
