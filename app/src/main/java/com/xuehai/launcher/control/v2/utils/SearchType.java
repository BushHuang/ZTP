package com.xuehai.launcher.control.v2.utils;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface SearchType {
    public static final int SEARCH_BATCH_CONTROL_LIST = 3;
    public static final int SEARCH_CONTROL_LIST = 0;
    public static final int SEARCH_TIME_LIST = 1;
}
