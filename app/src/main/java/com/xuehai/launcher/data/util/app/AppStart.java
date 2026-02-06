package com.xuehai.launcher.data.util.app;

import android.net.Uri;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BU\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003JW\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0006HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/xuehai/launcher/data/util/app/AppStart;", "", "appName", "", "packageName", "programType", "", "bundle", "Landroid/os/Bundle;", "flag", "url", "dataUri", "Landroid/net/Uri;", "(Ljava/lang/String;Ljava/lang/String;ILandroid/os/Bundle;ILjava/lang/String;Landroid/net/Uri;)V", "getAppName", "()Ljava/lang/String;", "getBundle", "()Landroid/os/Bundle;", "getDataUri", "()Landroid/net/Uri;", "setDataUri", "(Landroid/net/Uri;)V", "getFlag", "()I", "setFlag", "(I)V", "getPackageName", "getProgramType", "setProgramType", "getUrl", "setUrl", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppStart {
    private final String appName;
    private final Bundle bundle;
    private Uri dataUri;
    private int flag;
    private final String packageName;
    private int programType;
    private String url;

    public AppStart() {
        this(null, null, 0, null, 0, null, null, 127, null);
    }

    public AppStart(String str) {
        this(str, null, 0, null, 0, null, null, 126, null);
    }

    public AppStart(String str, String str2) {
        this(str, str2, 0, null, 0, null, null, 124, null);
    }

    public AppStart(String str, String str2, int i) {
        this(str, str2, i, null, 0, null, null, 120, null);
    }

    public AppStart(String str, String str2, int i, Bundle bundle) {
        this(str, str2, i, bundle, 0, null, null, 112, null);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public AppStart(String str, String str2, int i, Bundle bundle, int i2) {
        this(str, str2, i, bundle, i2, null, null, 96, null);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public AppStart(String str, String str2, int i, Bundle bundle, int i2, String str3) {
        this(str, str2, i, bundle, i2, str3, null, 64, null);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public AppStart(String str, String str2, int i, Bundle bundle, int i2, String str3, Uri uri) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.appName = str;
        this.packageName = str2;
        this.programType = i;
        this.bundle = bundle;
        this.flag = i2;
        this.url = str3;
        this.dataUri = uri;
    }

    public AppStart(String str, String str2, int i, Bundle bundle, int i2, String str3, Uri uri, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? new Bundle() : bundle, (i3 & 16) != 0 ? 270532608 : i2, (i3 & 32) != 0 ? null : str3, (i3 & 64) != 0 ? null : uri);
    }

    public static AppStart copy$default(AppStart appStart, String str, String str2, int i, Bundle bundle, int i2, String str3, Uri uri, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = appStart.appName;
        }
        if ((i3 & 2) != 0) {
            str2 = appStart.packageName;
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            i = appStart.programType;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            bundle = appStart.bundle;
        }
        Bundle bundle2 = bundle;
        if ((i3 & 16) != 0) {
            i2 = appStart.flag;
        }
        int i5 = i2;
        if ((i3 & 32) != 0) {
            str3 = appStart.url;
        }
        String str5 = str3;
        if ((i3 & 64) != 0) {
            uri = appStart.dataUri;
        }
        return appStart.copy(str, str4, i4, bundle2, i5, str5, uri);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getProgramType() {
        return this.programType;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final int getFlag() {
        return this.flag;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Uri getDataUri() {
        return this.dataUri;
    }

    public final AppStart copy(String appName, String packageName, int programType, Bundle bundle, int flag, String url, Uri dataUri) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return new AppStart(appName, packageName, programType, bundle, flag, url, dataUri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppStart)) {
            return false;
        }
        AppStart appStart = (AppStart) other;
        return Intrinsics.areEqual(this.appName, appStart.appName) && Intrinsics.areEqual(this.packageName, appStart.packageName) && this.programType == appStart.programType && Intrinsics.areEqual(this.bundle, appStart.bundle) && this.flag == appStart.flag && Intrinsics.areEqual(this.url, appStart.url) && Intrinsics.areEqual(this.dataUri, appStart.dataUri);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final Uri getDataUri() {
        return this.dataUri;
    }

    public final int getFlag() {
        return this.flag;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getProgramType() {
        return this.programType;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.appName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.packageName;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.programType) * 31) + this.bundle.hashCode()) * 31) + this.flag) * 31;
        String str3 = this.url;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Uri uri = this.dataUri;
        return iHashCode3 + (uri != null ? uri.hashCode() : 0);
    }

    public final void setDataUri(Uri uri) {
        this.dataUri = uri;
    }

    public final void setFlag(int i) {
        this.flag = i;
    }

    public final void setProgramType(int i) {
        this.programType = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "AppStart(appName=" + this.appName + ", packageName=" + this.packageName + ", programType=" + this.programType + ", bundle=" + this.bundle + ", flag=" + this.flag + ", url=" + this.url + ", dataUri=" + this.dataUri + ')';
    }
}
