package com.xuehai.launcher.ext;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\u0006\u0010\u0013\u001a\u00020\u0006J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/ext/NetworkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorCode", "", "errorMsg", "", "(ILjava/lang/String;)V", "getErrorCode", "()I", "getErrorMsg", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "formatErrorMessage", "hashCode", "toString", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NetworkException extends Exception {
    private final int errorCode;
    private final String errorMsg;

    public NetworkException(int i, String str) {
        super(str == null ? String.valueOf(i) : str);
        this.errorCode = i;
        this.errorMsg = str;
    }

    public static NetworkException copy$default(NetworkException networkException, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = networkException.errorCode;
        }
        if ((i2 & 2) != 0) {
            str = networkException.errorMsg;
        }
        return networkException.copy(i, str);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final NetworkException copy(int errorCode, String errorMsg) {
        return new NetworkException(errorCode, errorMsg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkException)) {
            return false;
        }
        NetworkException networkException = (NetworkException) other;
        return this.errorCode == networkException.errorCode && Intrinsics.areEqual(this.errorMsg, networkException.errorMsg);
    }

    public final String formatErrorMessage() {
        return this.errorCode + this.errorMsg;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public int hashCode() {
        int i = this.errorCode * 31;
        String str = this.errorMsg;
        return i + (str == null ? 0 : str.hashCode());
    }

    @Override
    public String toString() {
        return "NetworkException(errorCode=" + this.errorCode + ", errorMsg=" + this.errorMsg + ')';
    }
}
