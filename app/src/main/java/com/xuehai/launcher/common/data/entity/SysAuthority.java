package com.xuehai.launcher.common.data.entity;

import com.xuehai.launcher.common.config.ClientConfig;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u0093\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u0010,\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0010HÖ\u0001J\t\u0010/\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0015R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015¨\u00060"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/SysAuthority;", "", "isEyeShieldEnable", "", "isSceneControlEnable", "isTimeControlEnable", "isAppLockEnable", "isPushMessageEnable", "isMessageNotificationEnable", "supportAppRollback", "autoUninstallApp", "preDownloadApp", "uploadAppStatus", "userRegisterEnable", "loginTypeFlags", "", "", "serviceVersionCode", "", "(ZZZZZZZZZZZLjava/util/Set;Ljava/lang/String;)V", "getAutoUninstallApp", "()Z", "getLoginTypeFlags", "()Ljava/util/Set;", "getPreDownloadApp", "getServiceVersionCode", "()Ljava/lang/String;", "getSupportAppRollback", "getUploadAppStatus", "getUserRegisterEnable", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SysAuthority {
    private final boolean autoUninstallApp;
    private final boolean isAppLockEnable;
    private final boolean isEyeShieldEnable;
    private final boolean isMessageNotificationEnable;
    private final boolean isPushMessageEnable;
    private final boolean isSceneControlEnable;
    private final boolean isTimeControlEnable;
    private final Set<Integer> loginTypeFlags;
    private final boolean preDownloadApp;
    private final String serviceVersionCode;
    private final boolean supportAppRollback;
    private final boolean uploadAppStatus;
    private final boolean userRegisterEnable;

    public SysAuthority() {
        this(false, false, false, false, false, false, false, false, false, false, false, null, null, 8191, null);
    }

    public SysAuthority(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, Set<Integer> set, String str) {
        Intrinsics.checkNotNullParameter(set, "loginTypeFlags");
        this.isEyeShieldEnable = z;
        this.isSceneControlEnable = z2;
        this.isTimeControlEnable = z3;
        this.isAppLockEnable = z4;
        this.isPushMessageEnable = z5;
        this.isMessageNotificationEnable = z6;
        this.supportAppRollback = z7;
        this.autoUninstallApp = z8;
        this.preDownloadApp = z9;
        this.uploadAppStatus = z10;
        this.userRegisterEnable = z11;
        this.loginTypeFlags = set;
        this.serviceVersionCode = str;
    }

    public SysAuthority(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, Set set, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ClientConfig.INSTANCE.isStudentClient() : z, (i & 2) != 0 ? ClientConfig.INSTANCE.isStudentClient() : z2, (i & 4) != 0 ? ClientConfig.INSTANCE.isStudentClient() : z3, (i & 8) != 0 ? ClientConfig.INSTANCE.isStudentClient() : z4, (i & 16) != 0 ? true : z5, (i & 32) != 0 ? true : z6, (i & 64) != 0 ? true : z7, (i & 128) != 0 ? true : z8, (i & 256) != 0 ? true : z9, (i & 512) == 0 ? z10 : true, (i & 1024) != 0 ? false : z11, (i & 2048) != 0 ? SetsKt.emptySet() : set, (i & 4096) != 0 ? null : str);
    }

    public final boolean getIsEyeShieldEnable() {
        return this.isEyeShieldEnable;
    }

    public final boolean getUploadAppStatus() {
        return this.uploadAppStatus;
    }

    public final boolean getUserRegisterEnable() {
        return this.userRegisterEnable;
    }

    public final Set<Integer> component12() {
        return this.loginTypeFlags;
    }

    public final String getServiceVersionCode() {
        return this.serviceVersionCode;
    }

    public final boolean getIsSceneControlEnable() {
        return this.isSceneControlEnable;
    }

    public final boolean getIsTimeControlEnable() {
        return this.isTimeControlEnable;
    }

    public final boolean getIsAppLockEnable() {
        return this.isAppLockEnable;
    }

    public final boolean getIsPushMessageEnable() {
        return this.isPushMessageEnable;
    }

    public final boolean getIsMessageNotificationEnable() {
        return this.isMessageNotificationEnable;
    }

    public final boolean getSupportAppRollback() {
        return this.supportAppRollback;
    }

    public final boolean getAutoUninstallApp() {
        return this.autoUninstallApp;
    }

    public final boolean getPreDownloadApp() {
        return this.preDownloadApp;
    }

    public final SysAuthority copy(boolean isEyeShieldEnable, boolean isSceneControlEnable, boolean isTimeControlEnable, boolean isAppLockEnable, boolean isPushMessageEnable, boolean isMessageNotificationEnable, boolean supportAppRollback, boolean autoUninstallApp, boolean preDownloadApp, boolean uploadAppStatus, boolean userRegisterEnable, Set<Integer> loginTypeFlags, String serviceVersionCode) {
        Intrinsics.checkNotNullParameter(loginTypeFlags, "loginTypeFlags");
        return new SysAuthority(isEyeShieldEnable, isSceneControlEnable, isTimeControlEnable, isAppLockEnable, isPushMessageEnable, isMessageNotificationEnable, supportAppRollback, autoUninstallApp, preDownloadApp, uploadAppStatus, userRegisterEnable, loginTypeFlags, serviceVersionCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SysAuthority)) {
            return false;
        }
        SysAuthority sysAuthority = (SysAuthority) other;
        return this.isEyeShieldEnable == sysAuthority.isEyeShieldEnable && this.isSceneControlEnable == sysAuthority.isSceneControlEnable && this.isTimeControlEnable == sysAuthority.isTimeControlEnable && this.isAppLockEnable == sysAuthority.isAppLockEnable && this.isPushMessageEnable == sysAuthority.isPushMessageEnable && this.isMessageNotificationEnable == sysAuthority.isMessageNotificationEnable && this.supportAppRollback == sysAuthority.supportAppRollback && this.autoUninstallApp == sysAuthority.autoUninstallApp && this.preDownloadApp == sysAuthority.preDownloadApp && this.uploadAppStatus == sysAuthority.uploadAppStatus && this.userRegisterEnable == sysAuthority.userRegisterEnable && Intrinsics.areEqual(this.loginTypeFlags, sysAuthority.loginTypeFlags) && Intrinsics.areEqual(this.serviceVersionCode, sysAuthority.serviceVersionCode);
    }

    public final boolean getAutoUninstallApp() {
        return this.autoUninstallApp;
    }

    public final Set<Integer> getLoginTypeFlags() {
        return this.loginTypeFlags;
    }

    public final boolean getPreDownloadApp() {
        return this.preDownloadApp;
    }

    public final String getServiceVersionCode() {
        return this.serviceVersionCode;
    }

    public final boolean getSupportAppRollback() {
        return this.supportAppRollback;
    }

    public final boolean getUploadAppStatus() {
        return this.uploadAppStatus;
    }

    public final boolean getUserRegisterEnable() {
        return this.userRegisterEnable;
    }

    public int hashCode() {
        boolean z = this.isEyeShieldEnable;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r2 = this.isSceneControlEnable;
        int i2 = r2;
        if (r2 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        ?? r22 = this.isTimeControlEnable;
        int i4 = r22;
        if (r22 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        ?? r23 = this.isAppLockEnable;
        int i6 = r23;
        if (r23 != 0) {
            i6 = 1;
        }
        int i7 = (i5 + i6) * 31;
        ?? r24 = this.isPushMessageEnable;
        int i8 = r24;
        if (r24 != 0) {
            i8 = 1;
        }
        int i9 = (i7 + i8) * 31;
        ?? r25 = this.isMessageNotificationEnable;
        int i10 = r25;
        if (r25 != 0) {
            i10 = 1;
        }
        int i11 = (i9 + i10) * 31;
        ?? r26 = this.supportAppRollback;
        int i12 = r26;
        if (r26 != 0) {
            i12 = 1;
        }
        int i13 = (i11 + i12) * 31;
        ?? r27 = this.autoUninstallApp;
        int i14 = r27;
        if (r27 != 0) {
            i14 = 1;
        }
        int i15 = (i13 + i14) * 31;
        ?? r28 = this.preDownloadApp;
        int i16 = r28;
        if (r28 != 0) {
            i16 = 1;
        }
        int i17 = (i15 + i16) * 31;
        ?? r29 = this.uploadAppStatus;
        int i18 = r29;
        if (r29 != 0) {
            i18 = 1;
        }
        int i19 = (i17 + i18) * 31;
        boolean z2 = this.userRegisterEnable;
        int iHashCode = (((i19 + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.loginTypeFlags.hashCode()) * 31;
        String str = this.serviceVersionCode;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isAppLockEnable() {
        return this.isAppLockEnable;
    }

    public final boolean isEyeShieldEnable() {
        return this.isEyeShieldEnable;
    }

    public final boolean isMessageNotificationEnable() {
        return this.isMessageNotificationEnable;
    }

    public final boolean isPushMessageEnable() {
        return this.isPushMessageEnable;
    }

    public final boolean isSceneControlEnable() {
        return this.isSceneControlEnable;
    }

    public final boolean isTimeControlEnable() {
        return this.isTimeControlEnable;
    }

    public String toString() {
        return "SysAuthority(isEyeShieldEnable=" + this.isEyeShieldEnable + ", isSceneControlEnable=" + this.isSceneControlEnable + ", isTimeControlEnable=" + this.isTimeControlEnable + ", isAppLockEnable=" + this.isAppLockEnable + ", isPushMessageEnable=" + this.isPushMessageEnable + ", isMessageNotificationEnable=" + this.isMessageNotificationEnable + ", supportAppRollback=" + this.supportAppRollback + ", autoUninstallApp=" + this.autoUninstallApp + ", preDownloadApp=" + this.preDownloadApp + ", uploadAppStatus=" + this.uploadAppStatus + ", userRegisterEnable=" + this.userRegisterEnable + ", loginTypeFlags=" + this.loginTypeFlags + ", serviceVersionCode=" + this.serviceVersionCode + ')';
    }
}
