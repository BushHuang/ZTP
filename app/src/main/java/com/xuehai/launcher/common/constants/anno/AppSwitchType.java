package com.xuehai.launcher.common.constants.anno;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AppSwitchType {
    public static final int LONG = 1;
    public static final int NULL = 0;
    public static final int TEMP = 2;
}
