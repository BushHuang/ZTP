package com.xuehai.launcher.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/data/entity/UserJoinSchoolApplicationResponse;", "", "auditStatus", "", "currentSchoolId", "joinSchoolId", "joinSchoolName", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getAuditStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCurrentSchoolId", "getJoinSchoolId", "getJoinSchoolName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/xuehai/launcher/data/entity/UserJoinSchoolApplicationResponse;", "equals", "", "other", "hashCode", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserJoinSchoolApplicationResponse {
    private final Integer auditStatus;
    private final Integer currentSchoolId;
    private final Integer joinSchoolId;
    private final String joinSchoolName;

    public UserJoinSchoolApplicationResponse(Integer num, Integer num2, Integer num3, String str) {
        this.auditStatus = num;
        this.currentSchoolId = num2;
        this.joinSchoolId = num3;
        this.joinSchoolName = str;
    }

    public static UserJoinSchoolApplicationResponse copy$default(UserJoinSchoolApplicationResponse userJoinSchoolApplicationResponse, Integer num, Integer num2, Integer num3, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = userJoinSchoolApplicationResponse.auditStatus;
        }
        if ((i & 2) != 0) {
            num2 = userJoinSchoolApplicationResponse.currentSchoolId;
        }
        if ((i & 4) != 0) {
            num3 = userJoinSchoolApplicationResponse.joinSchoolId;
        }
        if ((i & 8) != 0) {
            str = userJoinSchoolApplicationResponse.joinSchoolName;
        }
        return userJoinSchoolApplicationResponse.copy(num, num2, num3, str);
    }

    public final Integer getAuditStatus() {
        return this.auditStatus;
    }

    public final Integer getCurrentSchoolId() {
        return this.currentSchoolId;
    }

    public final Integer getJoinSchoolId() {
        return this.joinSchoolId;
    }

    public final String getJoinSchoolName() {
        return this.joinSchoolName;
    }

    public final UserJoinSchoolApplicationResponse copy(Integer auditStatus, Integer currentSchoolId, Integer joinSchoolId, String joinSchoolName) {
        return new UserJoinSchoolApplicationResponse(auditStatus, currentSchoolId, joinSchoolId, joinSchoolName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserJoinSchoolApplicationResponse)) {
            return false;
        }
        UserJoinSchoolApplicationResponse userJoinSchoolApplicationResponse = (UserJoinSchoolApplicationResponse) other;
        return Intrinsics.areEqual(this.auditStatus, userJoinSchoolApplicationResponse.auditStatus) && Intrinsics.areEqual(this.currentSchoolId, userJoinSchoolApplicationResponse.currentSchoolId) && Intrinsics.areEqual(this.joinSchoolId, userJoinSchoolApplicationResponse.joinSchoolId) && Intrinsics.areEqual(this.joinSchoolName, userJoinSchoolApplicationResponse.joinSchoolName);
    }

    public final Integer getAuditStatus() {
        return this.auditStatus;
    }

    public final Integer getCurrentSchoolId() {
        return this.currentSchoolId;
    }

    public final Integer getJoinSchoolId() {
        return this.joinSchoolId;
    }

    public final String getJoinSchoolName() {
        return this.joinSchoolName;
    }

    public int hashCode() {
        Integer num = this.auditStatus;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.currentSchoolId;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.joinSchoolId;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.joinSchoolName;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "UserJoinSchoolApplicationResponse(auditStatus=" + this.auditStatus + ", currentSchoolId=" + this.currentSchoolId + ", joinSchoolId=" + this.joinSchoolId + ", joinSchoolName=" + this.joinSchoolName + ')';
    }
}
