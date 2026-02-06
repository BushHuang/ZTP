package com.xuehai.launcher.common.constants;

public class UserType {
    public static final int ADMIN = 8;
    public static final int AGENT = 3;
    public static final int ASSISTANT = 2;
    public static final int DATA_CLERK = 9;
    public static final int PARENTS = 5;
    public static final int PROOFREADER = 10;
    public static final int SCHOOL_ADMIN = 6;
    public static final int SCHOOL_SUB_ADMIN = 11;
    public static final int STAFF = 7;
    public static final int STUDENT = 1;
    public static final int TEACHER = 4;
    public static final int UNKNOWN = 0;

    public static String getUserTypeName(int i) {
        return i != 1 ? i != 4 ? "其他" : "教师" : "学生";
    }

    public static String role(int i) {
        switch (i) {
            case 1:
                return "student";
            case 2:
                return "assistant";
            case 3:
                return "agent";
            case 4:
                return "teacher";
            case 5:
                return "parents";
            case 6:
                return "school_admin";
            case 7:
                return "staff";
            case 8:
                return "admin";
            case 9:
                return "data_clerk";
            case 10:
            case 11:
                return "proofreader";
            default:
                return "unknown";
        }
    }
}
