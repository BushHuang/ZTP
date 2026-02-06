package com.xuehai.launcher.common.constants.anno;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ProgramType {
    public static final int APP = 0;
    public static final int LINK_PARTY = 3;
    public static final int PERSONAL_APP = 4;
    public static final int PLUG = 1;
    public static final int THIRD_PARTY_APP = 2;
}
