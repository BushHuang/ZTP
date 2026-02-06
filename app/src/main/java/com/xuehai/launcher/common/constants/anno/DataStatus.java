package com.xuehai.launcher.common.constants.anno;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface DataStatus {
    public static final int DELETE = 0;
    public static final int OK = 1;
}
