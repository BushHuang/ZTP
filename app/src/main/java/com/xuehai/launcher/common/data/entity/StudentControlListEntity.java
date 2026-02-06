package com.xuehai.launcher.common.data.entity;

import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/StudentControlListEntity;", "", "()V", "date", "", "getDate", "()Ljava/lang/String;", "setDate", "(Ljava/lang/String;)V", "students", "", "Lcom/xuehai/launcher/common/data/entity/StudentControlInfoEntity;", "getStudents", "()Ljava/util/List;", "setStudents", "(Ljava/util/List;)V", "updateTime", "getUpdateTime", "setUpdateTime", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentControlListEntity {
    private String date;
    private List<StudentControlInfoEntity> students;
    private String updateTime;

    public final String getDate() {
        return this.date;
    }

    public final List<StudentControlInfoEntity> getStudents() {
        return this.students;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final void setDate(String str) {
        this.date = str;
    }

    public final void setStudents(List<StudentControlInfoEntity> list) {
        this.students = list;
    }

    public final void setUpdateTime(String str) {
        this.updateTime = str;
    }
}
