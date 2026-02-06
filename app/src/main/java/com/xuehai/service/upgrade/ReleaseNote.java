package com.xuehai.service.upgrade;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u001d\u001a\u00020\u001aJ\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/xuehai/service/upgrade/ReleaseNote;", "", "versionCode", "", "reminded", "url", "", "historyUrl", "(IILjava/lang/String;Ljava/lang/String;)V", "getHistoryUrl", "()Ljava/lang/String;", "setHistoryUrl", "(Ljava/lang/String;)V", "getReminded", "()I", "setReminded", "(I)V", "getUrl", "getVersionCode", "setVersionCode", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "shouldRemind", "toString", "business_release"}, k = 1, mv = {1, 1, 15})
public final class ReleaseNote {
    private String historyUrl;
    private int reminded;
    private final String url;
    private int versionCode;

    public ReleaseNote(int i, int i2, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "url");
        this.versionCode = i;
        this.reminded = i2;
        this.url = str;
        this.historyUrl = str2;
    }

    public ReleaseNote(int i, int i2, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, (i3 & 8) != 0 ? (String) null : str2);
    }

    public static ReleaseNote copy$default(ReleaseNote releaseNote, int i, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = releaseNote.versionCode;
        }
        if ((i3 & 2) != 0) {
            i2 = releaseNote.reminded;
        }
        if ((i3 & 4) != 0) {
            str = releaseNote.url;
        }
        if ((i3 & 8) != 0) {
            str2 = releaseNote.historyUrl;
        }
        return releaseNote.copy(i, i2, str, str2);
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final int getReminded() {
        return this.reminded;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getHistoryUrl() {
        return this.historyUrl;
    }

    public final ReleaseNote copy(int versionCode, int reminded, String url, String historyUrl) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        return new ReleaseNote(versionCode, reminded, url, historyUrl);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof ReleaseNote) {
                ReleaseNote releaseNote = (ReleaseNote) other;
                if (this.versionCode == releaseNote.versionCode) {
                    if (!(this.reminded == releaseNote.reminded) || !Intrinsics.areEqual(this.url, releaseNote.url) || !Intrinsics.areEqual(this.historyUrl, releaseNote.historyUrl)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final String getHistoryUrl() {
        return this.historyUrl;
    }

    public final int getReminded() {
        return this.reminded;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public int hashCode() {
        int i = ((this.versionCode * 31) + this.reminded) * 31;
        String str = this.url;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.historyUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setHistoryUrl(String str) {
        this.historyUrl = str;
    }

    public final void setReminded(int i) {
        this.reminded = i;
    }

    public final void setVersionCode(int i) {
        this.versionCode = i;
    }

    public final boolean shouldRemind() {
        return this.reminded == 1;
    }

    public String toString() {
        return "ReleaseNote(versionCode=" + this.versionCode + ", reminded=" + this.reminded + ", url=" + this.url + ", historyUrl=" + this.historyUrl + ")";
    }
}
