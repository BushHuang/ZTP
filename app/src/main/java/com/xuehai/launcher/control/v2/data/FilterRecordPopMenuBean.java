package com.xuehai.launcher.control.v2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JF\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\bHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006#"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/FilterRecordPopMenuBean;", "", "desc", "", "packageName", "classId", "", "classType", "", "isSelected", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Z)V", "getClassId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getClassType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDesc", "()Ljava/lang/String;", "()Z", "setSelected", "(Z)V", "getPackageName", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Z)Lcom/xuehai/launcher/control/v2/data/FilterRecordPopMenuBean;", "equals", "other", "hashCode", "toString", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FilterRecordPopMenuBean {
    private final Long classId;
    private final Integer classType;
    private final String desc;
    private boolean isSelected;
    private final String packageName;

    public FilterRecordPopMenuBean(String str, String str2, Long l, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(str, "desc");
        this.desc = str;
        this.packageName = str2;
        this.classId = l;
        this.classType = num;
        this.isSelected = z;
    }

    public FilterRecordPopMenuBean(String str, String str2, Long l, Integer num, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : num, (i & 16) != 0 ? false : z);
    }

    public static FilterRecordPopMenuBean copy$default(FilterRecordPopMenuBean filterRecordPopMenuBean, String str, String str2, Long l, Integer num, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = filterRecordPopMenuBean.desc;
        }
        if ((i & 2) != 0) {
            str2 = filterRecordPopMenuBean.packageName;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            l = filterRecordPopMenuBean.classId;
        }
        Long l2 = l;
        if ((i & 8) != 0) {
            num = filterRecordPopMenuBean.classType;
        }
        Integer num2 = num;
        if ((i & 16) != 0) {
            z = filterRecordPopMenuBean.isSelected;
        }
        return filterRecordPopMenuBean.copy(str, str3, l2, num2, z);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Long getClassId() {
        return this.classId;
    }

    public final Integer getClassType() {
        return this.classType;
    }

    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final FilterRecordPopMenuBean copy(String desc, String packageName, Long classId, Integer classType, boolean isSelected) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new FilterRecordPopMenuBean(desc, packageName, classId, classType, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterRecordPopMenuBean)) {
            return false;
        }
        FilterRecordPopMenuBean filterRecordPopMenuBean = (FilterRecordPopMenuBean) other;
        return Intrinsics.areEqual(this.desc, filterRecordPopMenuBean.desc) && Intrinsics.areEqual(this.packageName, filterRecordPopMenuBean.packageName) && Intrinsics.areEqual(this.classId, filterRecordPopMenuBean.classId) && Intrinsics.areEqual(this.classType, filterRecordPopMenuBean.classType) && this.isSelected == filterRecordPopMenuBean.isSelected;
    }

    public final Long getClassId() {
        return this.classId;
    }

    public final Integer getClassType() {
        return this.classType;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        int iHashCode = this.desc.hashCode() * 31;
        String str = this.packageName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.classId;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.classType;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        boolean z = this.isSelected;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode4 + i;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String toString() {
        return "FilterRecordPopMenuBean(desc=" + this.desc + ", packageName=" + this.packageName + ", classId=" + this.classId + ", classType=" + this.classType + ", isSelected=" + this.isSelected + ')';
    }
}
