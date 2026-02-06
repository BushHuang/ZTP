package com.xuehai.launcher.common.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/TestUserQR;", "", "showResponseParentQrCode", "", "url", "", "(ZLjava/lang/String;)V", "getShowResponseParentQrCode", "()Z", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TestUserQR {
    private final boolean showResponseParentQrCode;
    private final String url;

    public TestUserQR(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "url");
        this.showResponseParentQrCode = z;
        this.url = str;
    }

    public static TestUserQR copy$default(TestUserQR testUserQR, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = testUserQR.showResponseParentQrCode;
        }
        if ((i & 2) != 0) {
            str = testUserQR.url;
        }
        return testUserQR.copy(z, str);
    }

    public final boolean getShowResponseParentQrCode() {
        return this.showResponseParentQrCode;
    }

    public final String getUrl() {
        return this.url;
    }

    public final TestUserQR copy(boolean showResponseParentQrCode, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new TestUserQR(showResponseParentQrCode, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestUserQR)) {
            return false;
        }
        TestUserQR testUserQR = (TestUserQR) other;
        return this.showResponseParentQrCode == testUserQR.showResponseParentQrCode && Intrinsics.areEqual(this.url, testUserQR.url);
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
        return (r0 * 31) + this.url.hashCode();
    }

    public String toString() {
        return "TestUserQR(showResponseParentQrCode=" + this.showResponseParentQrCode + ", url=" + this.url + ')';
    }
}
