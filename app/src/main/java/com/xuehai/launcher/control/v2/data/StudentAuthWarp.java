package com.xuehai.launcher.control.v2.data;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.xuehai.launcher.common.data.entity.StudentAuthDto;
import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J\u001e\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050#2\u0006\u0010$\u001a\u00020\u000eH\u0002J\u0006\u0010%\u001a\u00020!J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003Ja\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010/\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\u0006\u00102\u001a\u00020\u0005J\u0006\u00103\u001a\u00020\u000eJ\t\u00104\u001a\u00020\u0003HÖ\u0001J\u001e\u0010\r\u001a\u00020\u000e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050#2\u0006\u0010$\u001a\u00020\u000eH\u0002J\u0006\u00105\u001a\u00020\u000eJ\u0006\u00106\u001a\u00020\u0003J\t\u00107\u001a\u00020\u0007HÖ\u0001R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00068"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/StudentAuthWarp;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "level", "", "classId", "", "className", "", "student", "Lcom/xuehai/launcher/common/data/entity/StudentAuthDto;", "children", "", "index", "isSelect", "", "itemType", "(IJLjava/lang/String;Lcom/xuehai/launcher/common/data/entity/StudentAuthDto;Ljava/util/List;IZI)V", "getChildren", "()Ljava/util/List;", "getClassId", "()J", "getClassName", "()Ljava/lang/String;", "getIndex", "()I", "()Z", "setSelect", "(Z)V", "getItemType", "getLevel", "getStudent", "()Lcom/xuehai/launcher/common/data/entity/StudentAuthDto;", "bindSelect", "", "select", "", "supAll", "bindSelectWithChild", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "getSortIndex", "hasSon", "hashCode", "isTopLevel", "sonCount", "toString", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentAuthWarp implements MultiItemEntity {
    private final List<StudentAuthWarp> children;
    private final long classId;
    private final String className;
    private final int index;
    private boolean isSelect;
    private final int itemType;
    private final int level;
    private final StudentAuthDto student;

    public StudentAuthWarp(int i, long j, String str, StudentAuthDto studentAuthDto, List<StudentAuthWarp> list, int i2, boolean z, int i3) {
        Intrinsics.checkNotNullParameter(str, "className");
        Intrinsics.checkNotNullParameter(studentAuthDto, "student");
        this.level = i;
        this.classId = j;
        this.className = str;
        this.student = studentAuthDto;
        this.children = list;
        this.index = i2;
        this.isSelect = z;
        this.itemType = i3;
    }

    public StudentAuthWarp(int i, long j, String str, StudentAuthDto studentAuthDto, List list, int i2, boolean z, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, str, studentAuthDto, (i4 & 16) != 0 ? null : list, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? false : z, (i4 & 128) != 0 ? i : i3);
    }

    private final void bindSelect(List<Long> select, boolean supAll) {
        this.isSelect = isSelect(select, supAll);
    }

    private final boolean isSelect(List<Long> select, boolean supAll) {
        if (!isTopLevel()) {
            return select.contains(Long.valueOf(this.classId));
        }
        if (!supAll) {
            return false;
        }
        List<StudentAuthWarp> list = this.children;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<T> it = this.children.iterator();
        while (it.hasNext()) {
            ((StudentAuthWarp) it.next()).bindSelect(select, supAll);
        }
        List<StudentAuthWarp> list2 = this.children;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!((StudentAuthWarp) it2.next()).isSelect) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void bindSelectWithChild() {
        if (isTopLevel()) {
            List<StudentAuthWarp> list = this.children;
            boolean z = false;
            if (list != null) {
                List<StudentAuthWarp> list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    z = true;
                } else {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (!((StudentAuthWarp) it.next()).isSelect) {
                            break;
                        }
                    }
                    z = true;
                }
            }
            this.isSelect = z;
        }
    }

    public final int getLevel() {
        return this.level;
    }

    public final long getClassId() {
        return this.classId;
    }

    public final String getClassName() {
        return this.className;
    }

    public final StudentAuthDto getStudent() {
        return this.student;
    }

    public final List<StudentAuthWarp> component5() {
        return this.children;
    }

    public final int getIndex() {
        return this.index;
    }

    public final boolean getIsSelect() {
        return this.isSelect;
    }

    public final int component8() {
        return getItemType();
    }

    public final StudentAuthWarp copy(int level, long classId, String className, StudentAuthDto student, List<StudentAuthWarp> children, int index, boolean isSelect, int itemType) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(student, "student");
        return new StudentAuthWarp(level, classId, className, student, children, index, isSelect, itemType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudentAuthWarp)) {
            return false;
        }
        StudentAuthWarp studentAuthWarp = (StudentAuthWarp) other;
        return this.level == studentAuthWarp.level && this.classId == studentAuthWarp.classId && Intrinsics.areEqual(this.className, studentAuthWarp.className) && Intrinsics.areEqual(this.student, studentAuthWarp.student) && Intrinsics.areEqual(this.children, studentAuthWarp.children) && this.index == studentAuthWarp.index && this.isSelect == studentAuthWarp.isSelect && getItemType() == studentAuthWarp.getItemType();
    }

    public final List<StudentAuthWarp> getChildren() {
        return this.children;
    }

    public final long getClassId() {
        return this.classId;
    }

    public final String getClassName() {
        return this.className;
    }

    public final int getIndex() {
        return this.index;
    }

    @Override
    public int getItemType() {
        return this.itemType;
    }

    public final int getLevel() {
        return this.level;
    }

    public final long getSortIndex() {
        return this.classId;
    }

    public final StudentAuthDto getStudent() {
        return this.student;
    }

    public final boolean hasSon() {
        List<StudentAuthWarp> list = this.children;
        return !(list == null || list.isEmpty());
    }

    public int hashCode() {
        int iHashCode = ((((((this.level * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.classId)) * 31) + this.className.hashCode()) * 31) + this.student.hashCode()) * 31;
        List<StudentAuthWarp> list = this.children;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.index) * 31;
        boolean z = this.isSelect;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((iHashCode2 + i) * 31) + getItemType();
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final boolean isTopLevel() {
        return this.level == 0;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public final int sonCount() {
        List<StudentAuthWarp> list = this.children;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public String toString() {
        return "StudentAuthWarp(level=" + this.level + ", classId=" + this.classId + ", className=" + this.className + ", student=" + this.student + ", children=" + this.children + ", index=" + this.index + ", isSelect=" + this.isSelect + ", itemType=" + getItemType() + ')';
    }
}
