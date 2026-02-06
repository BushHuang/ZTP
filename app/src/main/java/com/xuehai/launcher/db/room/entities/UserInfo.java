package com.xuehai.launcher.db.room.entities;

import com.xuehai.launcher.common.constants.UserType;
import com.xuehai.launcher.common.data.entity.Account;
import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001,BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003JO\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010)\u001a\u00020\u0005J\t\u0010*\u001a\u00020\u0007HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000e¨\u0006-"}, d2 = {"Lcom/xuehai/launcher/db/room/entities/UserInfo;", "", "userId", "", "username", "", "userType", "", "schoolId", "schoolName", "avatarUrl", "avatarMd5", "(JLjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvatarMd5", "()Ljava/lang/String;", "setAvatarMd5", "(Ljava/lang/String;)V", "getAvatarUrl", "setAvatarUrl", "getSchoolId", "()I", "setSchoolId", "(I)V", "getSchoolName", "setSchoolName", "getUserId", "()J", "getUserType", "setUserType", "getUsername", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "getUserTypeName", "hashCode", "toString", "Companion", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserInfo {

    public static final Companion INSTANCE = new Companion(null);
    private String avatarMd5;
    private String avatarUrl;
    private int schoolId;
    private String schoolName;
    private final long userId;
    private int userType;
    private final String username;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/db/room/entities/UserInfo$Companion;", "", "()V", "obtain", "Lcom/xuehai/launcher/db/room/entities/UserInfo;", "account", "Lcom/xuehai/launcher/common/data/entity/Account;", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UserInfo obtain(Account account) {
            Intrinsics.checkNotNullParameter(account, "account");
            long userId = account.getUserId();
            String userName = account.getUserName();
            String str = userName == null ? "" : userName;
            int userType = account.getUserType();
            int schoolId = account.getSchoolId();
            String uISchoolName = account.getUISchoolName();
            String str2 = uISchoolName == null ? "" : uISchoolName;
            String avatarPath = account.getAvatarPath();
            String str3 = avatarPath == null ? "" : avatarPath;
            String avatarMd5 = account.getAvatarMd5();
            if (avatarMd5 == null) {
                avatarMd5 = "";
            }
            return new UserInfo(userId, str, userType, schoolId, str2, str3, avatarMd5);
        }
    }

    public UserInfo(long j, String str, int i, int i2, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "username");
        Intrinsics.checkNotNullParameter(str2, "schoolName");
        Intrinsics.checkNotNullParameter(str3, "avatarUrl");
        Intrinsics.checkNotNullParameter(str4, "avatarMd5");
        this.userId = j;
        this.username = str;
        this.userType = i;
        this.schoolId = i2;
        this.schoolName = str2;
        this.avatarUrl = str3;
        this.avatarMd5 = str4;
    }

    public UserInfo(long j, String str, int i, int i2, String str2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? -1 : i2, (i3 & 16) != 0 ? "" : str2, (i3 & 32) != 0 ? "" : str3, (i3 & 64) != 0 ? "" : str4);
    }

    public final long getUserId() {
        return this.userId;
    }

    public final String getUsername() {
        return this.username;
    }

    public final int getUserType() {
        return this.userType;
    }

    public final int getSchoolId() {
        return this.schoolId;
    }

    public final String getSchoolName() {
        return this.schoolName;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getAvatarMd5() {
        return this.avatarMd5;
    }

    public final UserInfo copy(long userId, String username, int userType, int schoolId, String schoolName, String avatarUrl, String avatarMd5) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(schoolName, "schoolName");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(avatarMd5, "avatarMd5");
        return new UserInfo(userId, username, userType, schoolId, schoolName, avatarUrl, avatarMd5);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) other;
        return this.userId == userInfo.userId && Intrinsics.areEqual(this.username, userInfo.username) && this.userType == userInfo.userType && this.schoolId == userInfo.schoolId && Intrinsics.areEqual(this.schoolName, userInfo.schoolName) && Intrinsics.areEqual(this.avatarUrl, userInfo.avatarUrl) && Intrinsics.areEqual(this.avatarMd5, userInfo.avatarMd5);
    }

    public final String getAvatarMd5() {
        return this.avatarMd5;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final int getSchoolId() {
        return this.schoolId;
    }

    public final String getSchoolName() {
        return this.schoolName;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final int getUserType() {
        return this.userType;
    }

    public final String getUserTypeName() {
        String userTypeName = UserType.getUserTypeName(this.userType);
        Intrinsics.checkNotNullExpressionValue(userTypeName, "getUserTypeName(userType)");
        return userTypeName;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (((((((((((C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.userId) * 31) + this.username.hashCode()) * 31) + this.userType) * 31) + this.schoolId) * 31) + this.schoolName.hashCode()) * 31) + this.avatarUrl.hashCode()) * 31) + this.avatarMd5.hashCode();
    }

    public final void setAvatarMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatarMd5 = str;
    }

    public final void setAvatarUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatarUrl = str;
    }

    public final void setSchoolId(int i) {
        this.schoolId = i;
    }

    public final void setSchoolName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.schoolName = str;
    }

    public final void setUserType(int i) {
        this.userType = i;
    }

    public String toString() {
        return "UserInfo(userId=" + this.userId + ", username=" + this.username + ", userType=" + this.userType + ", schoolId=" + this.schoolId + ", schoolName=" + this.schoolName + ", avatarUrl=" + this.avatarUrl + ", avatarMd5=" + this.avatarMd5 + ')';
    }
}
