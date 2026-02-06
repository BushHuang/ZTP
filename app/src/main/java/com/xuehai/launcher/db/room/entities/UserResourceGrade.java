package com.xuehai.launcher.db.room.entities;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/db/room/entities/UserResourceGrade;", "", "gradeId", "", "gradeName", "", "(ILjava/lang/String;)V", "getGradeId", "()I", "getGradeName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserResourceGrade {
    private final int gradeId;
    private final String gradeName;

    public UserResourceGrade(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "gradeName");
        this.gradeId = i;
        this.gradeName = str;
    }

    public static UserResourceGrade copy$default(UserResourceGrade userResourceGrade, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = userResourceGrade.gradeId;
        }
        if ((i2 & 2) != 0) {
            str = userResourceGrade.gradeName;
        }
        return userResourceGrade.copy(i, str);
    }

    public final int getGradeId() {
        return this.gradeId;
    }

    public final String getGradeName() {
        return this.gradeName;
    }

    public final UserResourceGrade copy(int gradeId, String gradeName) {
        Intrinsics.checkNotNullParameter(gradeName, "gradeName");
        return new UserResourceGrade(gradeId, gradeName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserResourceGrade)) {
            return false;
        }
        UserResourceGrade userResourceGrade = (UserResourceGrade) other;
        return this.gradeId == userResourceGrade.gradeId && Intrinsics.areEqual(this.gradeName, userResourceGrade.gradeName);
    }

    public final int getGradeId() {
        return this.gradeId;
    }

    public final String getGradeName() {
        return this.gradeName;
    }

    public int hashCode() {
        return (this.gradeId * 31) + this.gradeName.hashCode();
    }

    public String toString() {
        return "UserResourceGrade(gradeId=" + this.gradeId + ", gradeName=" + this.gradeName + ')';
    }
}
