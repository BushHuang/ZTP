package com.xuehai.launcher.common.data.entity;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012R\u001e\u0010 \u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\bR\u001c\u0010#\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0012R\u001e\u0010&\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R\u001c\u0010)\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010\u0012¨\u0006,"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/ClassInfoEntity;", "", "()V", "clazzCreatedDate", "", "getClazzCreatedDate", "()Ljava/lang/Long;", "setClazzCreatedDate", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "clazzId", "getClazzId", "setClazzId", "clazzName", "", "getClazzName", "()Ljava/lang/String;", "setClazzName", "(Ljava/lang/String;)V", "clazzType", "", "getClazzType", "()Ljava/lang/Integer;", "setClazzType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "enrollYear", "getEnrollYear", "setEnrollYear", "grade", "getGrade", "setGrade", "schoolId", "getSchoolId", "setSchoolId", "schoolName", "getSchoolName", "setSchoolName", "subject", "getSubject", "setSubject", "tempClassName", "getTempClassName", "setTempClassName", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClassInfoEntity {
    private Long clazzCreatedDate;
    private Long clazzId;
    private String clazzName;
    private Integer clazzType;
    private String enrollYear;
    private String grade;
    private Long schoolId;
    private String schoolName;
    private Integer subject;
    private String tempClassName;

    public final Long getClazzCreatedDate() {
        return this.clazzCreatedDate;
    }

    public final Long getClazzId() {
        return this.clazzId;
    }

    public final String getClazzName() {
        return this.clazzName;
    }

    public final Integer getClazzType() {
        return this.clazzType;
    }

    public final String getEnrollYear() {
        return this.enrollYear;
    }

    public final String getGrade() {
        return this.grade;
    }

    public final Long getSchoolId() {
        return this.schoolId;
    }

    public final String getSchoolName() {
        return this.schoolName;
    }

    public final Integer getSubject() {
        return this.subject;
    }

    public final String getTempClassName() {
        return this.tempClassName;
    }

    public final void setClazzCreatedDate(Long l) {
        this.clazzCreatedDate = l;
    }

    public final void setClazzId(Long l) {
        this.clazzId = l;
    }

    public final void setClazzName(String str) {
        this.clazzName = str;
    }

    public final void setClazzType(Integer num) {
        this.clazzType = num;
    }

    public final void setEnrollYear(String str) {
        this.enrollYear = str;
    }

    public final void setGrade(String str) {
        this.grade = str;
    }

    public final void setSchoolId(Long l) {
        this.schoolId = l;
    }

    public final void setSchoolName(String str) {
        this.schoolName = str;
    }

    public final void setSubject(Integer num) {
        this.subject = num;
    }

    public final void setTempClassName(String str) {
        this.tempClassName = str;
    }
}
