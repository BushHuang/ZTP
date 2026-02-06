package com.xh.module.taskrewardstu.modules.usertask.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0012JJ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0014\u0010\f¨\u0006 "}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/bean/GradeBean;", "", "gradeName", "", "gradeId", "", "grade", "semester", "instructed", "", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getGrade", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGradeId", "getGradeName", "()Ljava/lang/String;", "getInstructed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSemester", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/xh/module/taskrewardstu/modules/usertask/bean/GradeBean;", "equals", "other", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GradeBean {
    private final Integer grade;

    @SerializedName(alternate = {"section"}, value = "gradeId")
    private final Integer gradeId;

    @SerializedName(alternate = {"sectionName"}, value = "gradeName")
    private final String gradeName;
    private final Boolean instructed;
    private final Integer semester;

    public GradeBean(String str, Integer num, Integer num2, Integer num3, Boolean bool) {
        this.gradeName = str;
        this.gradeId = num;
        this.grade = num2;
        this.semester = num3;
        this.instructed = bool;
    }

    public GradeBean(String str, Integer num, Integer num2, Integer num3, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : num3, (i & 16) != 0 ? null : bool);
    }

    public static GradeBean copy$default(GradeBean gradeBean, String str, Integer num, Integer num2, Integer num3, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gradeBean.gradeName;
        }
        if ((i & 2) != 0) {
            num = gradeBean.gradeId;
        }
        Integer num4 = num;
        if ((i & 4) != 0) {
            num2 = gradeBean.grade;
        }
        Integer num5 = num2;
        if ((i & 8) != 0) {
            num3 = gradeBean.semester;
        }
        Integer num6 = num3;
        if ((i & 16) != 0) {
            bool = gradeBean.instructed;
        }
        return gradeBean.copy(str, num4, num5, num6, bool);
    }

    public final String getGradeName() {
        return this.gradeName;
    }

    public final Integer getGradeId() {
        return this.gradeId;
    }

    public final Integer getGrade() {
        return this.grade;
    }

    public final Integer getSemester() {
        return this.semester;
    }

    public final Boolean getInstructed() {
        return this.instructed;
    }

    public final GradeBean copy(String gradeName, Integer gradeId, Integer grade, Integer semester, Boolean instructed) {
        return new GradeBean(gradeName, gradeId, grade, semester, instructed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GradeBean)) {
            return false;
        }
        GradeBean gradeBean = (GradeBean) other;
        return Intrinsics.areEqual(this.gradeName, gradeBean.gradeName) && Intrinsics.areEqual(this.gradeId, gradeBean.gradeId) && Intrinsics.areEqual(this.grade, gradeBean.grade) && Intrinsics.areEqual(this.semester, gradeBean.semester) && Intrinsics.areEqual(this.instructed, gradeBean.instructed);
    }

    public final Integer getGrade() {
        return this.grade;
    }

    public final Integer getGradeId() {
        return this.gradeId;
    }

    public final String getGradeName() {
        return this.gradeName;
    }

    public final Boolean getInstructed() {
        return this.instructed;
    }

    public final Integer getSemester() {
        return this.semester;
    }

    public int hashCode() {
        String str = this.gradeName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.gradeId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.grade;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.semester;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.instructed;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "GradeBean(gradeName=" + ((Object) this.gradeName) + ", gradeId=" + this.gradeId + ", grade=" + this.grade + ", semester=" + this.semester + ", instructed=" + this.instructed + ')';
    }
}
