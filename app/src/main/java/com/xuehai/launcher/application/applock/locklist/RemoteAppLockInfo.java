package com.xuehai.launcher.application.applock.locklist;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/RemoteAppLockInfo;", "", "packageName", "", "versionCode", "", "versionName", "privateVersionCode", "privateVersionName", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "getPrivateVersionCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPrivateVersionName", "getVersionCode", "getVersionName", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/xuehai/launcher/application/applock/locklist/RemoteAppLockInfo;", "equals", "", "other", "hashCode", "toString", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RemoteAppLockInfo {
    private final String packageName;
    private final Integer privateVersionCode;
    private final String privateVersionName;
    private final Integer versionCode;
    private final String versionName;

    public RemoteAppLockInfo(String str, Integer num, String str2, Integer num2, String str3) {
        this.packageName = str;
        this.versionCode = num;
        this.versionName = str2;
        this.privateVersionCode = num2;
        this.privateVersionName = str3;
    }

    public static RemoteAppLockInfo copy$default(RemoteAppLockInfo remoteAppLockInfo, String str, Integer num, String str2, Integer num2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = remoteAppLockInfo.packageName;
        }
        if ((i & 2) != 0) {
            num = remoteAppLockInfo.versionCode;
        }
        Integer num3 = num;
        if ((i & 4) != 0) {
            str2 = remoteAppLockInfo.versionName;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            num2 = remoteAppLockInfo.privateVersionCode;
        }
        Integer num4 = num2;
        if ((i & 16) != 0) {
            str3 = remoteAppLockInfo.privateVersionName;
        }
        return remoteAppLockInfo.copy(str, num3, str4, num4, str3);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Integer getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final Integer getPrivateVersionCode() {
        return this.privateVersionCode;
    }

    public final String getPrivateVersionName() {
        return this.privateVersionName;
    }

    public final RemoteAppLockInfo copy(String packageName, Integer versionCode, String versionName, Integer privateVersionCode, String privateVersionName) {
        return new RemoteAppLockInfo(packageName, versionCode, versionName, privateVersionCode, privateVersionName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteAppLockInfo)) {
            return false;
        }
        RemoteAppLockInfo remoteAppLockInfo = (RemoteAppLockInfo) other;
        return Intrinsics.areEqual(this.packageName, remoteAppLockInfo.packageName) && Intrinsics.areEqual(this.versionCode, remoteAppLockInfo.versionCode) && Intrinsics.areEqual(this.versionName, remoteAppLockInfo.versionName) && Intrinsics.areEqual(this.privateVersionCode, remoteAppLockInfo.privateVersionCode) && Intrinsics.areEqual(this.privateVersionName, remoteAppLockInfo.privateVersionName);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Integer getPrivateVersionCode() {
        return this.privateVersionCode;
    }

    public final String getPrivateVersionName() {
        return this.privateVersionName;
    }

    public final Integer getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        String str = this.packageName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.versionCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.versionName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.privateVersionCode;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.privateVersionName;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "RemoteAppLockInfo(packageName=" + this.packageName + ", versionCode=" + this.versionCode + ", versionName=" + this.versionName + ", privateVersionCode=" + this.privateVersionCode + ", privateVersionName=" + this.privateVersionName + ')';
    }
}
