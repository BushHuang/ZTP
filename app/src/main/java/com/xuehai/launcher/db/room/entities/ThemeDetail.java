package com.xuehai.launcher.db.room.entities;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\b¢\u0006\u0002\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\bHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J}\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\bHÆ\u0001J\u0013\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\t\u00100\u001a\u00020\u0005HÖ\u0001R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/xuehai/launcher/db/room/entities/ThemeDetail;", "", "id", "", "name", "", "publicity", "previews", "", "desktopBackground", "desktopBackgroundZjy", "personalCenter", "universal", "using", "", "appIcons", "Lcom/xuehai/launcher/db/room/entities/ThemeApp;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getAppIcons", "()Ljava/util/List;", "getDesktopBackground", "()Ljava/lang/String;", "getDesktopBackgroundZjy", "getId", "()I", "getName", "getPersonalCenter", "getPreviews", "getPublicity", "getUniversal", "getUsing", "()Z", "setUsing", "(Z)V", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ThemeDetail {
    private final List<ThemeApp> appIcons;
    private final String desktopBackground;
    private final String desktopBackgroundZjy;
    private final int id;
    private final String name;
    private final String personalCenter;
    private final List<String> previews;
    private final String publicity;
    private final String universal;
    private boolean using;

    public ThemeDetail() {
        this(0, null, null, null, null, null, null, null, false, null, 1023, null);
    }

    public ThemeDetail(int i, String str, String str2, List<String> list, String str3, String str4, String str5, String str6, boolean z, List<ThemeApp> list2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "publicity");
        Intrinsics.checkNotNullParameter(str3, "desktopBackground");
        Intrinsics.checkNotNullParameter(str4, "desktopBackgroundZjy");
        Intrinsics.checkNotNullParameter(str5, "personalCenter");
        Intrinsics.checkNotNullParameter(str6, "universal");
        this.id = i;
        this.name = str;
        this.publicity = str2;
        this.previews = list;
        this.desktopBackground = str3;
        this.desktopBackgroundZjy = str4;
        this.personalCenter = str5;
        this.universal = str6;
        this.using = z;
        this.appIcons = list2;
    }

    public ThemeDetail(int i, String str, String str2, List list, String str3, String str4, String str5, String str6, boolean z, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) == 0 ? str6 : "", (i2 & 256) != 0 ? false : z, (i2 & 512) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final int getId() {
        return this.id;
    }

    public final List<ThemeApp> component10() {
        return this.appIcons;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPublicity() {
        return this.publicity;
    }

    public final List<String> component4() {
        return this.previews;
    }

    public final String getDesktopBackground() {
        return this.desktopBackground;
    }

    public final String getDesktopBackgroundZjy() {
        return this.desktopBackgroundZjy;
    }

    public final String getPersonalCenter() {
        return this.personalCenter;
    }

    public final String getUniversal() {
        return this.universal;
    }

    public final boolean getUsing() {
        return this.using;
    }

    public final ThemeDetail copy(int id, String name, String publicity, List<String> previews, String desktopBackground, String desktopBackgroundZjy, String personalCenter, String universal, boolean using, List<ThemeApp> appIcons) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(publicity, "publicity");
        Intrinsics.checkNotNullParameter(desktopBackground, "desktopBackground");
        Intrinsics.checkNotNullParameter(desktopBackgroundZjy, "desktopBackgroundZjy");
        Intrinsics.checkNotNullParameter(personalCenter, "personalCenter");
        Intrinsics.checkNotNullParameter(universal, "universal");
        return new ThemeDetail(id, name, publicity, previews, desktopBackground, desktopBackgroundZjy, personalCenter, universal, using, appIcons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeDetail)) {
            return false;
        }
        ThemeDetail themeDetail = (ThemeDetail) other;
        return this.id == themeDetail.id && Intrinsics.areEqual(this.name, themeDetail.name) && Intrinsics.areEqual(this.publicity, themeDetail.publicity) && Intrinsics.areEqual(this.previews, themeDetail.previews) && Intrinsics.areEqual(this.desktopBackground, themeDetail.desktopBackground) && Intrinsics.areEqual(this.desktopBackgroundZjy, themeDetail.desktopBackgroundZjy) && Intrinsics.areEqual(this.personalCenter, themeDetail.personalCenter) && Intrinsics.areEqual(this.universal, themeDetail.universal) && this.using == themeDetail.using && Intrinsics.areEqual(this.appIcons, themeDetail.appIcons);
    }

    public final List<ThemeApp> getAppIcons() {
        return this.appIcons;
    }

    public final String getDesktopBackground() {
        return this.desktopBackground;
    }

    public final String getDesktopBackgroundZjy() {
        return this.desktopBackgroundZjy;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPersonalCenter() {
        return this.personalCenter;
    }

    public final List<String> getPreviews() {
        return this.previews;
    }

    public final String getPublicity() {
        return this.publicity;
    }

    public final String getUniversal() {
        return this.universal;
    }

    public final boolean getUsing() {
        return this.using;
    }

    public int hashCode() {
        int iHashCode = ((((this.id * 31) + this.name.hashCode()) * 31) + this.publicity.hashCode()) * 31;
        List<String> list = this.previews;
        int iHashCode2 = (((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.desktopBackground.hashCode()) * 31) + this.desktopBackgroundZjy.hashCode()) * 31) + this.personalCenter.hashCode()) * 31) + this.universal.hashCode()) * 31;
        boolean z = this.using;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode2 + i) * 31;
        List<ThemeApp> list2 = this.appIcons;
        return i2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setUsing(boolean z) {
        this.using = z;
    }

    public String toString() {
        return "ThemeDetail(id=" + this.id + ", name=" + this.name + ", publicity=" + this.publicity + ", previews=" + this.previews + ", desktopBackground=" + this.desktopBackground + ", desktopBackgroundZjy=" + this.desktopBackgroundZjy + ", personalCenter=" + this.personalCenter + ", universal=" + this.universal + ", using=" + this.using + ", appIcons=" + this.appIcons + ')';
    }
}
