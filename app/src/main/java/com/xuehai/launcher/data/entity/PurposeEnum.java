package com.xuehai.launcher.data.entity;

import com.xuehai.launcher.common.config.KeepConfig;

public class PurposeEnum {
    public static final int BACKUP_USE = 1;
    public static final int COOPERATION_ZS = 6;
    public static final int ORG_BORROW = 5;
    public static final int QI_WANG = 9;
    public static final int SCHOOL_USE = 2;
    public static final int STAFF_USE = 0;
    public static final int STUDENT_USE = 4;
    public static final int TEACHER_USE = 3;

    public static boolean isCooperationZS(int i) {
        if (i != 6) {
            return isCooperationZSLogo();
        }
        return true;
    }

    public static boolean isCooperationZSLogo() {
        return "6".equals(KeepConfig.getInstance().getPurpose());
    }

    public static boolean isQiWang(int i) {
        if (i != 9) {
            return isQiWangLogo();
        }
        return true;
    }

    public static boolean isQiWangLogo() {
        return "9".equals(KeepConfig.getInstance().getPurpose());
    }

    public static boolean isTrusteeship(int i) {
        return i == 5;
    }
}
