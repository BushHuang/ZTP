package com.xuehai.launcher.common.data.entity;

import com.xuehai.launcher.data.cache.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\u0003\u0012\b\b\u0003\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/PageTheme;", "", "main", "", "night", "userCenter", "login", "home", "lockScreen", "reminder", "(IIIIIII)V", "getHome", "()I", "getLockScreen", "getLogin", "getMain", "getNight", "getReminder", "getUserCenter", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PageTheme {
    private final int home;
    private final int lockScreen;
    private final int login;
    private final int main;
    private final int night;
    private final int reminder;
    private final int userCenter;

    public PageTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.main = i;
        this.night = i2;
        this.userCenter = i3;
        this.login = i4;
        this.home = i5;
        this.lockScreen = i6;
        this.reminder = i7;
    }

    public PageTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, i5, (i8 & 32) != 0 ? R.style.XHAppTheme : i6, (i8 & 64) != 0 ? R.style.DialogTheme : i7);
    }

    public static PageTheme copy$default(PageTheme pageTheme, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i = pageTheme.main;
        }
        if ((i8 & 2) != 0) {
            i2 = pageTheme.night;
        }
        int i9 = i2;
        if ((i8 & 4) != 0) {
            i3 = pageTheme.userCenter;
        }
        int i10 = i3;
        if ((i8 & 8) != 0) {
            i4 = pageTheme.login;
        }
        int i11 = i4;
        if ((i8 & 16) != 0) {
            i5 = pageTheme.home;
        }
        int i12 = i5;
        if ((i8 & 32) != 0) {
            i6 = pageTheme.lockScreen;
        }
        int i13 = i6;
        if ((i8 & 64) != 0) {
            i7 = pageTheme.reminder;
        }
        return pageTheme.copy(i, i9, i10, i11, i12, i13, i7);
    }

    public final int getMain() {
        return this.main;
    }

    public final int getNight() {
        return this.night;
    }

    public final int getUserCenter() {
        return this.userCenter;
    }

    public final int getLogin() {
        return this.login;
    }

    public final int getHome() {
        return this.home;
    }

    public final int getLockScreen() {
        return this.lockScreen;
    }

    public final int getReminder() {
        return this.reminder;
    }

    public final PageTheme copy(int main, int night, int userCenter, int login, int home, int lockScreen, int reminder) {
        return new PageTheme(main, night, userCenter, login, home, lockScreen, reminder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageTheme)) {
            return false;
        }
        PageTheme pageTheme = (PageTheme) other;
        return this.main == pageTheme.main && this.night == pageTheme.night && this.userCenter == pageTheme.userCenter && this.login == pageTheme.login && this.home == pageTheme.home && this.lockScreen == pageTheme.lockScreen && this.reminder == pageTheme.reminder;
    }

    public final int getHome() {
        return this.home;
    }

    public final int getLockScreen() {
        return this.lockScreen;
    }

    public final int getLogin() {
        return this.login;
    }

    public final int getMain() {
        return this.main;
    }

    public final int getNight() {
        return this.night;
    }

    public final int getReminder() {
        return this.reminder;
    }

    public final int getUserCenter() {
        return this.userCenter;
    }

    public int hashCode() {
        return (((((((((((this.main * 31) + this.night) * 31) + this.userCenter) * 31) + this.login) * 31) + this.home) * 31) + this.lockScreen) * 31) + this.reminder;
    }

    public String toString() {
        return "PageTheme(main=" + this.main + ", night=" + this.night + ", userCenter=" + this.userCenter + ", login=" + this.login + ", home=" + this.home + ", lockScreen=" + this.lockScreen + ", reminder=" + this.reminder + ')';
    }
}
