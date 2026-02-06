package com.xh.inputmethod.constant;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.CLASS)
public @interface KeyboardTypeLevel {
    public static final String KEY = "KeyboardTypeLevel";
    public static final int LEVEL_CONSTRAINT = 1;
    public static final int LEVEL_LAST_CHOICE = 2;
    public static final int LEVEL_SEMI_COMPULSORY = 0;
}
