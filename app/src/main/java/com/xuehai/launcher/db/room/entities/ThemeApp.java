package com.xuehai.launcher.db.room.entities;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012¨\u0006%"}, d2 = {"Lcom/xuehai/launcher/db/room/entities/ThemeApp;", "", "id", "", "packageName", "", "themeId", "appName", "displaySize", "beautifyIcon", "fontColor", "backgroundColor", "(ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppName", "()Ljava/lang/String;", "getBackgroundColor", "getBeautifyIcon", "getDisplaySize", "()I", "getFontColor", "getId", "getPackageName", "getThemeId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ThemeApp {
    private final String appName;
    private final String backgroundColor;
    private final String beautifyIcon;
    private final int displaySize;
    private final String fontColor;
    private final int id;
    private final String packageName;
    private final int themeId;

    public ThemeApp(int i, String str, int i2, String str2, int i3, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(str2, "appName");
        Intrinsics.checkNotNullParameter(str3, "beautifyIcon");
        Intrinsics.checkNotNullParameter(str4, "fontColor");
        Intrinsics.checkNotNullParameter(str5, "backgroundColor");
        this.id = i;
        this.packageName = str;
        this.themeId = i2;
        this.appName = str2;
        this.displaySize = i3;
        this.beautifyIcon = str3;
        this.fontColor = str4;
        this.backgroundColor = str5;
    }

    public ThemeApp(int i, String str, int i2, String str2, int i3, String str3, String str4, String str5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? -1 : i2, (i4 & 8) != 0 ? "" : str2, (i4 & 16) != 0 ? 1 : i3, (i4 & 32) != 0 ? "" : str3, (i4 & 64) != 0 ? "" : str4, (i4 & 128) == 0 ? str5 : "");
    }

    public final int getId() {
        return this.id;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getThemeId() {
        return this.themeId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final int getDisplaySize() {
        return this.displaySize;
    }

    public final String getBeautifyIcon() {
        return this.beautifyIcon;
    }

    public final String getFontColor() {
        return this.fontColor;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final ThemeApp copy(int id, String packageName, int themeId, String appName, int displaySize, String beautifyIcon, String fontColor, String backgroundColor) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(beautifyIcon, "beautifyIcon");
        Intrinsics.checkNotNullParameter(fontColor, "fontColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        return new ThemeApp(id, packageName, themeId, appName, displaySize, beautifyIcon, fontColor, backgroundColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeApp)) {
            return false;
        }
        ThemeApp themeApp = (ThemeApp) other;
        return this.id == themeApp.id && Intrinsics.areEqual(this.packageName, themeApp.packageName) && this.themeId == themeApp.themeId && Intrinsics.areEqual(this.appName, themeApp.appName) && this.displaySize == themeApp.displaySize && Intrinsics.areEqual(this.beautifyIcon, themeApp.beautifyIcon) && Intrinsics.areEqual(this.fontColor, themeApp.fontColor) && Intrinsics.areEqual(this.backgroundColor, themeApp.backgroundColor);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBeautifyIcon() {
        return this.beautifyIcon;
    }

    public final int getDisplaySize() {
        return this.displaySize;
    }

    public final String getFontColor() {
        return this.fontColor;
    }

    public final int getId() {
        return this.id;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getThemeId() {
        return this.themeId;
    }

    public int hashCode() {
        return (((((((((((((this.id * 31) + this.packageName.hashCode()) * 31) + this.themeId) * 31) + this.appName.hashCode()) * 31) + this.displaySize) * 31) + this.beautifyIcon.hashCode()) * 31) + this.fontColor.hashCode()) * 31) + this.backgroundColor.hashCode();
    }

    public String toString() {
        return "ThemeApp(id=" + this.id + ", packageName=" + this.packageName + ", themeId=" + this.themeId + ", appName=" + this.appName + ", displaySize=" + this.displaySize + ", beautifyIcon=" + this.beautifyIcon + ", fontColor=" + this.fontColor + ", backgroundColor=" + this.backgroundColor + ')';
    }
}
