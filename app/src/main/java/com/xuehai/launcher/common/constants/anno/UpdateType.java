package com.xuehai.launcher.common.constants.anno;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface UpdateType {
    public static final int ADD = 1;
    public static final int DELETE = 3;
    public static final int NONE = 0;
    public static final int UPDATE = 2;
}
