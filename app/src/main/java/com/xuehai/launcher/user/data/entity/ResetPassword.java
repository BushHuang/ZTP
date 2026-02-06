package com.xuehai.launcher.user.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/user/data/entity/ResetPassword;", "", "logonName", "", "mobile", "newPassword", "tenantCode", "token", "type", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getLogonName", "()Ljava/lang/String;", "getMobile", "getNewPassword", "getTenantCode", "getToken", "getType", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ResetPassword {
    private final String logonName;
    private final String mobile;
    private final String newPassword;
    private final String tenantCode;
    private final String token;
    private final int type;

    public ResetPassword(String str, String str2, String str3, String str4, String str5, int i) {
        Intrinsics.checkNotNullParameter(str, "logonName");
        Intrinsics.checkNotNullParameter(str2, "mobile");
        Intrinsics.checkNotNullParameter(str3, "newPassword");
        Intrinsics.checkNotNullParameter(str4, "tenantCode");
        Intrinsics.checkNotNullParameter(str5, "token");
        this.logonName = str;
        this.mobile = str2;
        this.newPassword = str3;
        this.tenantCode = str4;
        this.token = str5;
        this.type = i;
    }

    public static ResetPassword copy$default(ResetPassword resetPassword, String str, String str2, String str3, String str4, String str5, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = resetPassword.logonName;
        }
        if ((i2 & 2) != 0) {
            str2 = resetPassword.mobile;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            str3 = resetPassword.newPassword;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            str4 = resetPassword.tenantCode;
        }
        String str8 = str4;
        if ((i2 & 16) != 0) {
            str5 = resetPassword.token;
        }
        String str9 = str5;
        if ((i2 & 32) != 0) {
            i = resetPassword.type;
        }
        return resetPassword.copy(str, str6, str7, str8, str9, i);
    }

    public final String getLogonName() {
        return this.logonName;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getNewPassword() {
        return this.newPassword;
    }

    public final String getTenantCode() {
        return this.tenantCode;
    }

    public final String getToken() {
        return this.token;
    }

    public final int getType() {
        return this.type;
    }

    public final ResetPassword copy(String logonName, String mobile, String newPassword, String tenantCode, String token, int type) {
        Intrinsics.checkNotNullParameter(logonName, "logonName");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(newPassword, "newPassword");
        Intrinsics.checkNotNullParameter(tenantCode, "tenantCode");
        Intrinsics.checkNotNullParameter(token, "token");
        return new ResetPassword(logonName, mobile, newPassword, tenantCode, token, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResetPassword)) {
            return false;
        }
        ResetPassword resetPassword = (ResetPassword) other;
        return Intrinsics.areEqual(this.logonName, resetPassword.logonName) && Intrinsics.areEqual(this.mobile, resetPassword.mobile) && Intrinsics.areEqual(this.newPassword, resetPassword.newPassword) && Intrinsics.areEqual(this.tenantCode, resetPassword.tenantCode) && Intrinsics.areEqual(this.token, resetPassword.token) && this.type == resetPassword.type;
    }

    public final String getLogonName() {
        return this.logonName;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getNewPassword() {
        return this.newPassword;
    }

    public final String getTenantCode() {
        return this.tenantCode;
    }

    public final String getToken() {
        return this.token;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((this.logonName.hashCode() * 31) + this.mobile.hashCode()) * 31) + this.newPassword.hashCode()) * 31) + this.tenantCode.hashCode()) * 31) + this.token.hashCode()) * 31) + this.type;
    }

    public String toString() {
        return "ResetPassword(logonName=" + this.logonName + ", mobile=" + this.mobile + ", newPassword=" + this.newPassword + ", tenantCode=" + this.tenantCode + ", token=" + this.token + ", type=" + this.type + ')';
    }
}
