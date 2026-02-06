package com.xuehai.launcher.user.data.entity;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/user/data/entity/ResetAccount;", "", "account", "", "credential", "nativeAccountType", "", "userId", "", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "getAccount", "()Ljava/lang/String;", "getCredential", "getNativeAccountType", "()I", "getUserId", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ResetAccount {
    private final String account;
    private final String credential;
    private final int nativeAccountType;
    private final long userId;

    public ResetAccount(String str, String str2, int i, long j) {
        Intrinsics.checkNotNullParameter(str, "account");
        Intrinsics.checkNotNullParameter(str2, "credential");
        this.account = str;
        this.credential = str2;
        this.nativeAccountType = i;
        this.userId = j;
    }

    public static ResetAccount copy$default(ResetAccount resetAccount, String str, String str2, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = resetAccount.account;
        }
        if ((i2 & 2) != 0) {
            str2 = resetAccount.credential;
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            i = resetAccount.nativeAccountType;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            j = resetAccount.userId;
        }
        return resetAccount.copy(str, str3, i3, j);
    }

    public final String getAccount() {
        return this.account;
    }

    public final String getCredential() {
        return this.credential;
    }

    public final int getNativeAccountType() {
        return this.nativeAccountType;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final ResetAccount copy(String account, String credential, int nativeAccountType, long userId) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(credential, "credential");
        return new ResetAccount(account, credential, nativeAccountType, userId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResetAccount)) {
            return false;
        }
        ResetAccount resetAccount = (ResetAccount) other;
        return Intrinsics.areEqual(this.account, resetAccount.account) && Intrinsics.areEqual(this.credential, resetAccount.credential) && this.nativeAccountType == resetAccount.nativeAccountType && this.userId == resetAccount.userId;
    }

    public final String getAccount() {
        return this.account;
    }

    public final String getCredential() {
        return this.credential;
    }

    public final int getNativeAccountType() {
        return this.nativeAccountType;
    }

    public final long getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (((((this.account.hashCode() * 31) + this.credential.hashCode()) * 31) + this.nativeAccountType) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.userId);
    }

    public String toString() {
        return "ResetAccount(account=" + this.account + ", credential=" + this.credential + ", nativeAccountType=" + this.nativeAccountType + ", userId=" + this.userId + ')';
    }
}
