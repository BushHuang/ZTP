package com.xuehai.launcher.control.v2.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/StudentAuthResWarp;", "", "controlList", "", "Lcom/xuehai/launcher/control/v2/data/StudentAuthWarp;", "disabledList", "temporaryDisabledList", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getControlList", "()Ljava/util/List;", "getDisabledList", "getTemporaryDisabledList", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentAuthResWarp {
    private final List<StudentAuthWarp> controlList;
    private final List<StudentAuthWarp> disabledList;
    private final List<StudentAuthWarp> temporaryDisabledList;

    public StudentAuthResWarp() {
        this(null, null, null, 7, null);
    }

    public StudentAuthResWarp(List<StudentAuthWarp> list, List<StudentAuthWarp> list2, List<StudentAuthWarp> list3) {
        this.controlList = list;
        this.disabledList = list2;
        this.temporaryDisabledList = list3;
    }

    public StudentAuthResWarp(List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : list3);
    }

    public static StudentAuthResWarp copy$default(StudentAuthResWarp studentAuthResWarp, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = studentAuthResWarp.controlList;
        }
        if ((i & 2) != 0) {
            list2 = studentAuthResWarp.disabledList;
        }
        if ((i & 4) != 0) {
            list3 = studentAuthResWarp.temporaryDisabledList;
        }
        return studentAuthResWarp.copy(list, list2, list3);
    }

    public final List<StudentAuthWarp> component1() {
        return this.controlList;
    }

    public final List<StudentAuthWarp> component2() {
        return this.disabledList;
    }

    public final List<StudentAuthWarp> component3() {
        return this.temporaryDisabledList;
    }

    public final StudentAuthResWarp copy(List<StudentAuthWarp> controlList, List<StudentAuthWarp> disabledList, List<StudentAuthWarp> temporaryDisabledList) {
        return new StudentAuthResWarp(controlList, disabledList, temporaryDisabledList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudentAuthResWarp)) {
            return false;
        }
        StudentAuthResWarp studentAuthResWarp = (StudentAuthResWarp) other;
        return Intrinsics.areEqual(this.controlList, studentAuthResWarp.controlList) && Intrinsics.areEqual(this.disabledList, studentAuthResWarp.disabledList) && Intrinsics.areEqual(this.temporaryDisabledList, studentAuthResWarp.temporaryDisabledList);
    }

    public final List<StudentAuthWarp> getControlList() {
        return this.controlList;
    }

    public final List<StudentAuthWarp> getDisabledList() {
        return this.disabledList;
    }

    public final List<StudentAuthWarp> getTemporaryDisabledList() {
        return this.temporaryDisabledList;
    }

    public int hashCode() {
        List<StudentAuthWarp> list = this.controlList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<StudentAuthWarp> list2 = this.disabledList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<StudentAuthWarp> list3 = this.temporaryDisabledList;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "StudentAuthResWarp(controlList=" + this.controlList + ", disabledList=" + this.disabledList + ", temporaryDisabledList=" + this.temporaryDisabledList + ')';
    }
}
