package com.xuehai.launcher.common.data.entity;

public class LongForbidWhite {
    private int classId;
    private int longForbidTimeId;
    private int longForbidWhiteId;
    private String packageName;
    private int schoolId;

    public int getClassId() {
        return this.classId;
    }

    public int getLongForbidTimeId() {
        return this.longForbidTimeId;
    }

    public int getLongForbidWhiteId() {
        return this.longForbidWhiteId;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getSchoolId() {
        return this.schoolId;
    }

    public void setClassId(int i) {
        this.classId = i;
    }

    public void setLongForbidTimeId(int i) {
        this.longForbidTimeId = i;
    }

    public void setLongForbidWhiteId(int i) {
        this.longForbidWhiteId = i;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setSchoolId(int i) {
        this.schoolId = i;
    }
}
