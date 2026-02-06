package com.xuehai.launcher.data.entity;

import com.xuehai.launcher.common.http.LResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/data/entity/LoginResult;", "", "accountName", "", "password", "loginType", "", "response", "Lcom/xuehai/launcher/common/http/LResponse;", "(Ljava/lang/String;Ljava/lang/String;ILcom/xuehai/launcher/common/http/LResponse;)V", "getAccountName", "()Ljava/lang/String;", "getLoginType", "()I", "getPassword", "getResponse", "()Lcom/xuehai/launcher/common/http/LResponse;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoginResult {
    private final String accountName;
    private final int loginType;
    private final String password;
    private final LResponse response;

    public LoginResult(String str, String str2, int i, LResponse lResponse) {
        Intrinsics.checkNotNullParameter(str, "accountName");
        Intrinsics.checkNotNullParameter(str2, "password");
        Intrinsics.checkNotNullParameter(lResponse, "response");
        this.accountName = str;
        this.password = str2;
        this.loginType = i;
        this.response = lResponse;
    }

    public static LoginResult copy$default(LoginResult loginResult, String str, String str2, int i, LResponse lResponse, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = loginResult.accountName;
        }
        if ((i2 & 2) != 0) {
            str2 = loginResult.password;
        }
        if ((i2 & 4) != 0) {
            i = loginResult.loginType;
        }
        if ((i2 & 8) != 0) {
            lResponse = loginResult.response;
        }
        return loginResult.copy(str, str2, i, lResponse);
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final String getPassword() {
        return this.password;
    }

    public final int getLoginType() {
        return this.loginType;
    }

    public final LResponse getResponse() {
        return this.response;
    }

    public final LoginResult copy(String accountName, String password, int loginType, LResponse response) {
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(response, "response");
        return new LoginResult(accountName, password, loginType, response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginResult)) {
            return false;
        }
        LoginResult loginResult = (LoginResult) other;
        return Intrinsics.areEqual(this.accountName, loginResult.accountName) && Intrinsics.areEqual(this.password, loginResult.password) && this.loginType == loginResult.loginType && Intrinsics.areEqual(this.response, loginResult.response);
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final int getLoginType() {
        return this.loginType;
    }

    public final String getPassword() {
        return this.password;
    }

    public final LResponse getResponse() {
        return this.response;
    }

    public int hashCode() {
        return (((((this.accountName.hashCode() * 31) + this.password.hashCode()) * 31) + this.loginType) * 31) + this.response.hashCode();
    }

    public String toString() {
        return "LoginResult(accountName=" + this.accountName + ", password=" + this.password + ", loginType=" + this.loginType + ", response=" + this.response + ')';
    }
}
