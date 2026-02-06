package com.xuehai.launcher.common.constants.anno;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AppSwitchStatus {
    public static final int CLOSE = 2;
    public static final int NULL = 0;
    public static final int OPEN = 1;
}
