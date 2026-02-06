package com.xuehai.launcher.common.constants.anno;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface DispenseType {
    public static final int DELETE = 1;
    public static final int INSTALL_OR_UPDATE = 0;
}
