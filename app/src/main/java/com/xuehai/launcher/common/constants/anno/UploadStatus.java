package com.xuehai.launcher.common.constants.anno;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface UploadStatus {
    public static final int NEED_UPLOAD = 1;
    public static final int UN_KNOW = 0;
    public static final int UPLOADED = 3;
    public static final int UPLOADING = 2;
}
