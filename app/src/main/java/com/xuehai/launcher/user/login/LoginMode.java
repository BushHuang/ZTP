package com.xuehai.launcher.user.login;

import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/user/login/LoginMode;", "", "loginType", "", "resId", "fragment", "Landroidx/fragment/app/Fragment;", "(IILandroidx/fragment/app/Fragment;)V", "getFragment", "()Landroidx/fragment/app/Fragment;", "getLoginType", "()I", "getResId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoginMode {
    private final Fragment fragment;
    private final int loginType;
    private final int resId;

    public LoginMode(int i, int i2, Fragment fragment) {
        this.loginType = i;
        this.resId = i2;
        this.fragment = fragment;
    }

    public static LoginMode copy$default(LoginMode loginMode, int i, int i2, Fragment fragment, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = loginMode.loginType;
        }
        if ((i3 & 2) != 0) {
            i2 = loginMode.resId;
        }
        if ((i3 & 4) != 0) {
            fragment = loginMode.fragment;
        }
        return loginMode.copy(i, i2, fragment);
    }

    public final int getLoginType() {
        return this.loginType;
    }

    public final int getResId() {
        return this.resId;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final LoginMode copy(int loginType, int resId, Fragment fragment) {
        return new LoginMode(loginType, resId, fragment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginMode)) {
            return false;
        }
        LoginMode loginMode = (LoginMode) other;
        return this.loginType == loginMode.loginType && this.resId == loginMode.resId && Intrinsics.areEqual(this.fragment, loginMode.fragment);
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final int getLoginType() {
        return this.loginType;
    }

    public final int getResId() {
        return this.resId;
    }

    public int hashCode() {
        int i = ((this.loginType * 31) + this.resId) * 31;
        Fragment fragment = this.fragment;
        return i + (fragment == null ? 0 : fragment.hashCode());
    }

    public String toString() {
        return "LoginMode(loginType=" + this.loginType + ", resId=" + this.resId + ", fragment=" + this.fragment + ')';
    }
}
