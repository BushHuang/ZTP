package com.xuehai.launcher.data.entity;

import com.xuehai.launcher.data.cache.SessionData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J'\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006!"}, d2 = {"Lcom/xuehai/launcher/data/entity/MobileCodeRequest;", "", "mobile", "", "usage", "", "isParent", "", "(Ljava/lang/String;IZ)V", "captchaCode", "getCaptchaCode", "()Ljava/lang/String;", "setCaptchaCode", "(Ljava/lang/String;)V", "explosionProof", "getExplosionProof", "()Z", "setExplosionProof", "(Z)V", "getMobile", "tenantCode", "getTenantCode", "getUsage", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "Usage", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MobileCodeRequest {
    private String captchaCode;
    private boolean explosionProof;
    private final boolean isParent;
    private final String mobile;
    private final String tenantCode;
    private final int usage;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/data/entity/MobileCodeRequest$Usage;", "", "()V", "FORGOT_PASSWORD", "", "LOGIN", "PARENT_MOBILE_RESET_PASSWORD", "PHONE_VERIFY", "REGISTER", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Usage {
        public static final int FORGOT_PASSWORD = 2;
        public static final Usage INSTANCE = new Usage();
        public static final int LOGIN = 4;
        public static final int PARENT_MOBILE_RESET_PASSWORD = 7;
        public static final int PHONE_VERIFY = 3;
        public static final int REGISTER = 1;

        private Usage() {
        }
    }

    public MobileCodeRequest(String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "mobile");
        this.mobile = str;
        this.usage = i;
        this.isParent = z;
        this.tenantCode = SessionData.getPlatformMode();
    }

    public MobileCodeRequest(String str, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? false : z);
    }

    public static MobileCodeRequest copy$default(MobileCodeRequest mobileCodeRequest, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mobileCodeRequest.mobile;
        }
        if ((i2 & 2) != 0) {
            i = mobileCodeRequest.usage;
        }
        if ((i2 & 4) != 0) {
            z = mobileCodeRequest.isParent;
        }
        return mobileCodeRequest.copy(str, i, z);
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final int getUsage() {
        return this.usage;
    }

    public final boolean getIsParent() {
        return this.isParent;
    }

    public final MobileCodeRequest copy(String mobile, int usage, boolean isParent) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        return new MobileCodeRequest(mobile, usage, isParent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileCodeRequest)) {
            return false;
        }
        MobileCodeRequest mobileCodeRequest = (MobileCodeRequest) other;
        return Intrinsics.areEqual(this.mobile, mobileCodeRequest.mobile) && this.usage == mobileCodeRequest.usage && this.isParent == mobileCodeRequest.isParent;
    }

    public final String getCaptchaCode() {
        return this.captchaCode;
    }

    public final boolean getExplosionProof() {
        return this.explosionProof;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getTenantCode() {
        return this.tenantCode;
    }

    public final int getUsage() {
        return this.usage;
    }

    public int hashCode() {
        int iHashCode = ((this.mobile.hashCode() * 31) + this.usage) * 31;
        boolean z = this.isParent;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final boolean isParent() {
        return this.isParent;
    }

    public final void setCaptchaCode(String str) {
        this.captchaCode = str;
    }

    public final void setExplosionProof(boolean z) {
        this.explosionProof = z;
    }

    public String toString() {
        return "MobileCodeRequest(mobile=" + this.mobile + ", usage=" + this.usage + ", isParent=" + this.isParent + ')';
    }
}
