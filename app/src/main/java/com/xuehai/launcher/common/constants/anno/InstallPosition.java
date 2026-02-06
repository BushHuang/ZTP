package com.xuehai.launcher.common.constants.anno;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface InstallPosition {
    public static final int INSTALL_SDCARD = 1;
    public static final int INSTALL_SYSTEM = 2;
}
