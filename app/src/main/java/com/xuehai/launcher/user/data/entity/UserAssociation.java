package com.xuehai.launcher.user.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/user/data/entity/UserAssociation;", "", "relationTitle", "", "mobile", "(Ljava/lang/String;Ljava/lang/String;)V", "getMobile", "()Ljava/lang/String;", "getRelationTitle", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserAssociation {
    private final String mobile;
    private final String relationTitle;

    public UserAssociation() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public UserAssociation(String str, String str2) {
        this.relationTitle = str;
        this.mobile = str2;
    }

    public UserAssociation(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public static UserAssociation copy$default(UserAssociation userAssociation, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userAssociation.relationTitle;
        }
        if ((i & 2) != 0) {
            str2 = userAssociation.mobile;
        }
        return userAssociation.copy(str, str2);
    }

    public final String getRelationTitle() {
        return this.relationTitle;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final UserAssociation copy(String relationTitle, String mobile) {
        return new UserAssociation(relationTitle, mobile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAssociation)) {
            return false;
        }
        UserAssociation userAssociation = (UserAssociation) other;
        return Intrinsics.areEqual(this.relationTitle, userAssociation.relationTitle) && Intrinsics.areEqual(this.mobile, userAssociation.mobile);
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getRelationTitle() {
        return this.relationTitle;
    }

    public int hashCode() {
        String str = this.relationTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mobile;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "UserAssociation(relationTitle=" + this.relationTitle + ", mobile=" + this.mobile + ')';
    }
}
