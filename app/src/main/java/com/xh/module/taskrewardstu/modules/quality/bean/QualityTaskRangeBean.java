package com.xh.module.taskrewardstu.modules.quality.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ2\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/bean/QualityTaskRangeBean;", "", "range", "", "grade", "semester", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getGrade", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRange", "getSemester", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/xh/module/taskrewardstu/modules/quality/bean/QualityTaskRangeBean;", "equals", "", "other", "hashCode", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskRangeBean {
    private final Integer grade;
    private final Integer range;
    private final Integer semester;

    public QualityTaskRangeBean() {
        this(null, null, null, 7, null);
    }

    public QualityTaskRangeBean(Integer num, Integer num2, Integer num3) {
        this.range = num;
        this.grade = num2;
        this.semester = num3;
    }

    public QualityTaskRangeBean(Integer num, Integer num2, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3);
    }

    public static QualityTaskRangeBean copy$default(QualityTaskRangeBean qualityTaskRangeBean, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = qualityTaskRangeBean.range;
        }
        if ((i & 2) != 0) {
            num2 = qualityTaskRangeBean.grade;
        }
        if ((i & 4) != 0) {
            num3 = qualityTaskRangeBean.semester;
        }
        return qualityTaskRangeBean.copy(num, num2, num3);
    }

    public final Integer getRange() {
        return this.range;
    }

    public final Integer getGrade() {
        return this.grade;
    }

    public final Integer getSemester() {
        return this.semester;
    }

    public final QualityTaskRangeBean copy(Integer range, Integer grade, Integer semester) {
        return new QualityTaskRangeBean(range, grade, semester);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QualityTaskRangeBean)) {
            return false;
        }
        QualityTaskRangeBean qualityTaskRangeBean = (QualityTaskRangeBean) other;
        return Intrinsics.areEqual(this.range, qualityTaskRangeBean.range) && Intrinsics.areEqual(this.grade, qualityTaskRangeBean.grade) && Intrinsics.areEqual(this.semester, qualityTaskRangeBean.semester);
    }

    public final Integer getGrade() {
        return this.grade;
    }

    public final Integer getRange() {
        return this.range;
    }

    public final Integer getSemester() {
        return this.semester;
    }

    public int hashCode() {
        Integer num = this.range;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.grade;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.semester;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "QualityTaskRangeBean(range=" + this.range + ", grade=" + this.grade + ", semester=" + this.semester + ')';
    }
}
