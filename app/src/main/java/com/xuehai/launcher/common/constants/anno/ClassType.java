package com.xuehai.launcher.common.constants.anno;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ClassType {
    public static final int ADMIN = 0;
    public static final int EXCELLENT = 1;
}
