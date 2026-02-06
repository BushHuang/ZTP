package com.xuehai.launcher.common.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0006\u0010\u0012\u001a\u00020\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/MyQrCode;", "", "showResponseParentQrCode", "", "url", "", "(ZLjava/lang/String;)V", "getShowResponseParentQrCode", "()Z", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "isShow", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MyQrCode {
    private final boolean showResponseParentQrCode;
    private final String url;

    public MyQrCode() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public MyQrCode(boolean z, String str) {
        this.showResponseParentQrCode = z;
        this.url = str;
    }

    public MyQrCode(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str);
    }

    public static MyQrCode copy$default(MyQrCode myQrCode, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = myQrCode.showResponseParentQrCode;
        }
        if ((i & 2) != 0) {
            str = myQrCode.url;
        }
        return myQrCode.copy(z, str);
    }

    public final boolean getShowResponseParentQrCode() {
        return this.showResponseParentQrCode;
    }

    public final String getUrl() {
        return this.url;
    }

    public final MyQrCode copy(boolean showResponseParentQrCode, String url) {
        return new MyQrCode(showResponseParentQrCode, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyQrCode)) {
            return false;
        }
        MyQrCode myQrCode = (MyQrCode) other;
        return this.showResponseParentQrCode == myQrCode.showResponseParentQrCode && Intrinsics.areEqual(this.url, myQrCode.url);
    }

    public final boolean getShowResponseParentQrCode() {
        return this.showResponseParentQrCode;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        boolean z = this.showResponseParentQrCode;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.url;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final boolean isShow() {
        return this.showResponseParentQrCode;
    }

    public String toString() {
        return "MyQrCode(showResponseParentQrCode=" + this.showResponseParentQrCode + ", url=" + this.url + ')';
    }
}
