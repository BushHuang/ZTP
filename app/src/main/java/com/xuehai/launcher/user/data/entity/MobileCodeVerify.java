package com.xuehai.launcher.user.data.entity;

import com.xuehai.launcher.data.cache.SessionData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/user/data/entity/MobileCodeVerify;", "", "mobile", "", "smsCode", "codeUsage", "", "tenantCode", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getCodeUsage", "()I", "getMobile", "()Ljava/lang/String;", "getSmsCode", "getTenantCode", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MobileCodeVerify {
    private final int codeUsage;
    private final String mobile;
    private final String smsCode;
    private final String tenantCode;

    public MobileCodeVerify(String str, String str2, int i, String str3) {
        Intrinsics.checkNotNullParameter(str, "mobile");
        Intrinsics.checkNotNullParameter(str2, "smsCode");
        Intrinsics.checkNotNullParameter(str3, "tenantCode");
        this.mobile = str;
        this.smsCode = str2;
        this.codeUsage = i;
        this.tenantCode = str3;
    }

    public MobileCodeVerify(String str, String str2, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, (i2 & 8) != 0 ? SessionData.getPlatformMode() : str3);
    }

    public static MobileCodeVerify copy$default(MobileCodeVerify mobileCodeVerify, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mobileCodeVerify.mobile;
        }
        if ((i2 & 2) != 0) {
            str2 = mobileCodeVerify.smsCode;
        }
        if ((i2 & 4) != 0) {
            i = mobileCodeVerify.codeUsage;
        }
        if ((i2 & 8) != 0) {
            str3 = mobileCodeVerify.tenantCode;
        }
        return mobileCodeVerify.copy(str, str2, i, str3);
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getSmsCode() {
        return this.smsCode;
    }

    public final int getCodeUsage() {
        return this.codeUsage;
    }

    public final String getTenantCode() {
        return this.tenantCode;
    }

    public final MobileCodeVerify copy(String mobile, String smsCode, int codeUsage, String tenantCode) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(smsCode, "smsCode");
        Intrinsics.checkNotNullParameter(tenantCode, "tenantCode");
        return new MobileCodeVerify(mobile, smsCode, codeUsage, tenantCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileCodeVerify)) {
            return false;
        }
        MobileCodeVerify mobileCodeVerify = (MobileCodeVerify) other;
        return Intrinsics.areEqual(this.mobile, mobileCodeVerify.mobile) && Intrinsics.areEqual(this.smsCode, mobileCodeVerify.smsCode) && this.codeUsage == mobileCodeVerify.codeUsage && Intrinsics.areEqual(this.tenantCode, mobileCodeVerify.tenantCode);
    }

    public final int getCodeUsage() {
        return this.codeUsage;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getSmsCode() {
        return this.smsCode;
    }

    public final String getTenantCode() {
        return this.tenantCode;
    }

    public int hashCode() {
        return (((((this.mobile.hashCode() * 31) + this.smsCode.hashCode()) * 31) + this.codeUsage) * 31) + this.tenantCode.hashCode();
    }

    public String toString() {
        return "MobileCodeVerify(mobile=" + this.mobile + ", smsCode=" + this.smsCode + ", codeUsage=" + this.codeUsage + ", tenantCode=" + this.tenantCode + ')';
    }
}
