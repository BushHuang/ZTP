package com.xuehai.launcher.common.data.entity;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.xuehai.launcher.common.constants.AppLayoutType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012#\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005\u0012!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u0012!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\u0002\u0010\u0011J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J&\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005HÆ\u0003J$\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J$\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J$\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u0005HÆ\u0003J©\u0001\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032%\b\u0002\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00052#\b\u0002\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00052#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00052#\b\u0002\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R,\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R,\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R,\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R.\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006%"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/HomePage;", "", "appLayoutType", "Lcom/xuehai/launcher/common/constants/AppLayoutType;", "top", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "index", "Landroidx/fragment/app/Fragment;", "content", "background", "indicator", "Landroid/content/Context;", "context", "Landroid/view/View;", "(Lcom/xuehai/launcher/common/constants/AppLayoutType;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getAppLayoutType", "()Lcom/xuehai/launcher/common/constants/AppLayoutType;", "getBackground", "()Lkotlin/jvm/functions/Function1;", "getContent", "getIndicator", "getTop", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HomePage {
    private final AppLayoutType appLayoutType;
    private final Function1<Integer, Fragment> background;
    private final Function1<Integer, Fragment> content;
    private final Function1<Context, View> indicator;
    private final Function1<Integer, Fragment> top;

    public HomePage(AppLayoutType appLayoutType, Function1<? super Integer, ? extends Fragment> function1, Function1<? super Integer, ? extends Fragment> function12, Function1<? super Integer, ? extends Fragment> function13, Function1<? super Context, ? extends View> function14) {
        Intrinsics.checkNotNullParameter(appLayoutType, "appLayoutType");
        Intrinsics.checkNotNullParameter(function1, "top");
        Intrinsics.checkNotNullParameter(function12, "content");
        Intrinsics.checkNotNullParameter(function13, "background");
        Intrinsics.checkNotNullParameter(function14, "indicator");
        this.appLayoutType = appLayoutType;
        this.top = function1;
        this.content = function12;
        this.background = function13;
        this.indicator = function14;
    }

    public static HomePage copy$default(HomePage homePage, AppLayoutType appLayoutType, Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i, Object obj) {
        if ((i & 1) != 0) {
            appLayoutType = homePage.appLayoutType;
        }
        if ((i & 2) != 0) {
            function1 = homePage.top;
        }
        Function1 function15 = function1;
        if ((i & 4) != 0) {
            function12 = homePage.content;
        }
        Function1 function16 = function12;
        if ((i & 8) != 0) {
            function13 = homePage.background;
        }
        Function1 function17 = function13;
        if ((i & 16) != 0) {
            function14 = homePage.indicator;
        }
        return homePage.copy(appLayoutType, function15, function16, function17, function14);
    }

    public final AppLayoutType getAppLayoutType() {
        return this.appLayoutType;
    }

    public final Function1<Integer, Fragment> component2() {
        return this.top;
    }

    public final Function1<Integer, Fragment> component3() {
        return this.content;
    }

    public final Function1<Integer, Fragment> component4() {
        return this.background;
    }

    public final Function1<Context, View> component5() {
        return this.indicator;
    }

    public final HomePage copy(AppLayoutType appLayoutType, Function1<? super Integer, ? extends Fragment> top, Function1<? super Integer, ? extends Fragment> content, Function1<? super Integer, ? extends Fragment> background, Function1<? super Context, ? extends View> indicator) {
        Intrinsics.checkNotNullParameter(appLayoutType, "appLayoutType");
        Intrinsics.checkNotNullParameter(top, "top");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        return new HomePage(appLayoutType, top, content, background, indicator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomePage)) {
            return false;
        }
        HomePage homePage = (HomePage) other;
        return Intrinsics.areEqual(this.appLayoutType, homePage.appLayoutType) && Intrinsics.areEqual(this.top, homePage.top) && Intrinsics.areEqual(this.content, homePage.content) && Intrinsics.areEqual(this.background, homePage.background) && Intrinsics.areEqual(this.indicator, homePage.indicator);
    }

    public final AppLayoutType getAppLayoutType() {
        return this.appLayoutType;
    }

    public final Function1<Integer, Fragment> getBackground() {
        return this.background;
    }

    public final Function1<Integer, Fragment> getContent() {
        return this.content;
    }

    public final Function1<Context, View> getIndicator() {
        return this.indicator;
    }

    public final Function1<Integer, Fragment> getTop() {
        return this.top;
    }

    public int hashCode() {
        return (((((((this.appLayoutType.hashCode() * 31) + this.top.hashCode()) * 31) + this.content.hashCode()) * 31) + this.background.hashCode()) * 31) + this.indicator.hashCode();
    }

    public String toString() {
        return "HomePage(appLayoutType=" + this.appLayoutType + ", top=" + this.top + ", content=" + this.content + ", background=" + this.background + ", indicator=" + this.indicator + ')';
    }
}
