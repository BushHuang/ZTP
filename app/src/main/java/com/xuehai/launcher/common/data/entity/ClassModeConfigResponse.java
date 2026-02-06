package com.xuehai.launcher.common.data.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b.\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011Jf\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\t2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0007HÖ\u0001J\t\u00107\u001a\u00020\u0005HÖ\u0001J\u000e\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020\u0000R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\r\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010\u0013¨\u0006:"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/ClassModeConfigResponse;", "", "classId", "", "className", "", "classType", "", "locked", "", "periodConfigs", "", "Lcom/xuehai/launcher/common/data/entity/PeriodConfig;", "holidayCancel", "unlockUntil", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Long;)V", "getClassId", "()Ljava/lang/Long;", "setClassId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getClassName", "()Ljava/lang/String;", "setClassName", "(Ljava/lang/String;)V", "getClassType", "()Ljava/lang/Integer;", "setClassType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getHolidayCancel", "()Ljava/lang/Boolean;", "setHolidayCancel", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getLocked", "setLocked", "getPeriodConfigs", "()Ljava/util/List;", "setPeriodConfigs", "(Ljava/util/List;)V", "getUnlockUntil", "setUnlockUntil", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Long;)Lcom/xuehai/launcher/common/data/entity/ClassModeConfigResponse;", "equals", "other", "hashCode", "toString", "update", "ccr", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClassModeConfigResponse {
    private Long classId;
    private String className;
    private Integer classType;
    private Boolean holidayCancel;
    private Boolean locked;
    private List<PeriodConfig> periodConfigs;
    private Long unlockUntil;

    public ClassModeConfigResponse() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public ClassModeConfigResponse(Long l, String str, Integer num, Boolean bool, List<PeriodConfig> list, Boolean bool2, Long l2) {
        Intrinsics.checkNotNullParameter(list, "periodConfigs");
        this.classId = l;
        this.className = str;
        this.classType = num;
        this.locked = bool;
        this.periodConfigs = list;
        this.holidayCancel = bool2;
        this.unlockUntil = l2;
    }

    public ClassModeConfigResponse(Long l, String str, Integer num, Boolean bool, List list, Boolean bool2, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : num, (i & 8) != 0 ? false : bool, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? false : bool2, (i & 64) != 0 ? null : l2);
    }

    public static ClassModeConfigResponse copy$default(ClassModeConfigResponse classModeConfigResponse, Long l, String str, Integer num, Boolean bool, List list, Boolean bool2, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            l = classModeConfigResponse.classId;
        }
        if ((i & 2) != 0) {
            str = classModeConfigResponse.className;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            num = classModeConfigResponse.classType;
        }
        Integer num2 = num;
        if ((i & 8) != 0) {
            bool = classModeConfigResponse.locked;
        }
        Boolean bool3 = bool;
        if ((i & 16) != 0) {
            list = classModeConfigResponse.periodConfigs;
        }
        List list2 = list;
        if ((i & 32) != 0) {
            bool2 = classModeConfigResponse.holidayCancel;
        }
        Boolean bool4 = bool2;
        if ((i & 64) != 0) {
            l2 = classModeConfigResponse.unlockUntil;
        }
        return classModeConfigResponse.copy(l, str2, num2, bool3, list2, bool4, l2);
    }

    public final Long getClassId() {
        return this.classId;
    }

    public final String getClassName() {
        return this.className;
    }

    public final Integer getClassType() {
        return this.classType;
    }

    public final Boolean getLocked() {
        return this.locked;
    }

    public final List<PeriodConfig> component5() {
        return this.periodConfigs;
    }

    public final Boolean getHolidayCancel() {
        return this.holidayCancel;
    }

    public final Long getUnlockUntil() {
        return this.unlockUntil;
    }

    public final ClassModeConfigResponse copy(Long classId, String className, Integer classType, Boolean locked, List<PeriodConfig> periodConfigs, Boolean holidayCancel, Long unlockUntil) {
        Intrinsics.checkNotNullParameter(periodConfigs, "periodConfigs");
        return new ClassModeConfigResponse(classId, className, classType, locked, periodConfigs, holidayCancel, unlockUntil);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassModeConfigResponse)) {
            return false;
        }
        ClassModeConfigResponse classModeConfigResponse = (ClassModeConfigResponse) other;
        return Intrinsics.areEqual(this.classId, classModeConfigResponse.classId) && Intrinsics.areEqual(this.className, classModeConfigResponse.className) && Intrinsics.areEqual(this.classType, classModeConfigResponse.classType) && Intrinsics.areEqual(this.locked, classModeConfigResponse.locked) && Intrinsics.areEqual(this.periodConfigs, classModeConfigResponse.periodConfigs) && Intrinsics.areEqual(this.holidayCancel, classModeConfigResponse.holidayCancel) && Intrinsics.areEqual(this.unlockUntil, classModeConfigResponse.unlockUntil);
    }

    public final Long getClassId() {
        return this.classId;
    }

    public final String getClassName() {
        return this.className;
    }

    public final Integer getClassType() {
        return this.classType;
    }

    public final Boolean getHolidayCancel() {
        return this.holidayCancel;
    }

    public final Boolean getLocked() {
        return this.locked;
    }

    public final List<PeriodConfig> getPeriodConfigs() {
        return this.periodConfigs;
    }

    public final Long getUnlockUntil() {
        return this.unlockUntil;
    }

    public int hashCode() {
        Long l = this.classId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.className;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.classType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.locked;
        int iHashCode4 = (((iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31) + this.periodConfigs.hashCode()) * 31;
        Boolean bool2 = this.holidayCancel;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l2 = this.unlockUntil;
        return iHashCode5 + (l2 != null ? l2.hashCode() : 0);
    }

    public final void setClassId(Long l) {
        this.classId = l;
    }

    public final void setClassName(String str) {
        this.className = str;
    }

    public final void setClassType(Integer num) {
        this.classType = num;
    }

    public final void setHolidayCancel(Boolean bool) {
        this.holidayCancel = bool;
    }

    public final void setLocked(Boolean bool) {
        this.locked = bool;
    }

    public final void setPeriodConfigs(List<PeriodConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.periodConfigs = list;
    }

    public final void setUnlockUntil(Long l) {
        this.unlockUntil = l;
    }

    public String toString() {
        return "ClassModeConfigResponse(classId=" + this.classId + ", className=" + this.className + ", classType=" + this.classType + ", locked=" + this.locked + ", periodConfigs=" + this.periodConfigs + ", holidayCancel=" + this.holidayCancel + ", unlockUntil=" + this.unlockUntil + ')';
    }

    public final ClassModeConfigResponse update(ClassModeConfigResponse ccr) {
        Intrinsics.checkNotNullParameter(ccr, "ccr");
        this.locked = ccr.locked;
        this.holidayCancel = ccr.holidayCancel;
        this.unlockUntil = ccr.unlockUntil;
        this.periodConfigs = ccr.periodConfigs;
        return this;
    }
}
