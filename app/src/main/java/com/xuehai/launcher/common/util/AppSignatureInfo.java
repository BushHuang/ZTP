package com.xuehai.launcher.common.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/common/util/AppSignatureInfo;", "", "packageName", "", "signature", "(Ljava/lang/String;Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "getSignature", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppSignatureInfo {
    private final String packageName;
    private final String signature;

    public AppSignatureInfo(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(str2, "signature");
        this.packageName = str;
        this.signature = str2;
    }

    public static AppSignatureInfo copy$default(AppSignatureInfo appSignatureInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appSignatureInfo.packageName;
        }
        if ((i & 2) != 0) {
            str2 = appSignatureInfo.signature;
        }
        return appSignatureInfo.copy(str, str2);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final AppSignatureInfo copy(String packageName, String signature) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(signature, "signature");
        return new AppSignatureInfo(packageName, signature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppSignatureInfo)) {
            return false;
        }
        AppSignatureInfo appSignatureInfo = (AppSignatureInfo) other;
        return Intrinsics.areEqual(this.packageName, appSignatureInfo.packageName) && Intrinsics.areEqual(this.signature, appSignatureInfo.signature);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getSignature() {
        return this.signature;
    }

    public int hashCode() {
        return (this.packageName.hashCode() * 31) + this.signature.hashCode();
    }

    public String toString() {
        return "AppSignatureInfo(packageName=" + this.packageName + ", signature=" + this.signature + ')';
    }
}
