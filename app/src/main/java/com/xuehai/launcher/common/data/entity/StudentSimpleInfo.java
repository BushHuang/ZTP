package com.xuehai.launcher.common.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J>\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/xuehai/launcher/common/data/entity/StudentSimpleInfo;", "", "id", "", "name", "", "customer", "", "brandIcon", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getBrandIcon", "()Ljava/lang/String;", "getCustomer", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getName", "setName", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/xuehai/launcher/common/data/entity/StudentSimpleInfo;", "equals", "other", "hashCode", "", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentSimpleInfo {
    private final String brandIcon;
    private final Boolean customer;
    private Long id;
    private String name;

    public StudentSimpleInfo(Long l, String str, Boolean bool, String str2) {
        this.id = l;
        this.name = str;
        this.customer = bool;
        this.brandIcon = str2;
    }

    public StudentSimpleInfo(Long l, String str, Boolean bool, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(l, str, (i & 4) != 0 ? false : bool, str2);
    }

    public static StudentSimpleInfo copy$default(StudentSimpleInfo studentSimpleInfo, Long l, String str, Boolean bool, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            l = studentSimpleInfo.id;
        }
        if ((i & 2) != 0) {
            str = studentSimpleInfo.name;
        }
        if ((i & 4) != 0) {
            bool = studentSimpleInfo.customer;
        }
        if ((i & 8) != 0) {
            str2 = studentSimpleInfo.brandIcon;
        }
        return studentSimpleInfo.copy(l, str, bool, str2);
    }

    public final Long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getCustomer() {
        return this.customer;
    }

    public final String getBrandIcon() {
        return this.brandIcon;
    }

    public final StudentSimpleInfo copy(Long id, String name, Boolean customer, String brandIcon) {
        return new StudentSimpleInfo(id, name, customer, brandIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudentSimpleInfo)) {
            return false;
        }
        StudentSimpleInfo studentSimpleInfo = (StudentSimpleInfo) other;
        return Intrinsics.areEqual(this.id, studentSimpleInfo.id) && Intrinsics.areEqual(this.name, studentSimpleInfo.name) && Intrinsics.areEqual(this.customer, studentSimpleInfo.customer) && Intrinsics.areEqual(this.brandIcon, studentSimpleInfo.brandIcon);
    }

    public final String getBrandIcon() {
        return this.brandIcon;
    }

    public final Boolean getCustomer() {
        return this.customer;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.customer;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.brandIcon;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public String toString() {
        return "StudentSimpleInfo(id=" + this.id + ", name=" + this.name + ", customer=" + this.customer + ", brandIcon=" + this.brandIcon + ')';
    }
}
