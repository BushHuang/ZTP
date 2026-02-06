package com.xuehai.launcher.common.constants.anno;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface UpdateStatus {
    public static final int DOWNLOADING = 13;
    public static final int DOWNLOAD_FAILED = 15;
    public static final int DOWNLOAD_FINISH = 14;
    public static final int DOWNLOAD_PAUSE = 16;
    public static final int DOWNLOAD_START = 12;
    public static final int FINISH = 101;
    public static final int INSTALLING = 21;
    public static final int INSTALL_FAILED = 24;
    public static final int INSTALL_PAUSE = 25;
    public static final int INSTALL_WAITING = 23;
    public static final int NEED_DOWNLOAD = 11;
    public static final int RESULT_PRE_DOWN = 201;
    public static final int UN_KNOW = 0;
    public static final int WAITING = 1;
}
