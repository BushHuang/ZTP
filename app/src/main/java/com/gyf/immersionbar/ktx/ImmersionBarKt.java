package com.gyf.immersionbar.ktx;

import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.Fragment;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.gyf.immersionbar.ImmersionBar;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0012\u0010!\u001a\u00020\"*\u00020\u00062\u0006\u0010#\u001a\u00020$\u001a\u0012\u0010!\u001a\u00020\"*\u00020\t2\u0006\u0010#\u001a\u00020$\u001a\u0012\u0010!\u001a\u00020\"*\u00020\u000b2\u0006\u0010#\u001a\u00020$\u001a\u0012\u0010%\u001a\u00020\"*\u00020\u00062\u0006\u0010&\u001a\u00020\u000e\u001a\u0012\u0010%\u001a\u00020\"*\u00020\t2\u0006\u0010&\u001a\u00020\u000e\u001a\u0012\u0010%\u001a\u00020\"*\u00020\u000b2\u0006\u0010&\u001a\u00020\u000e\u001a#\u0010'\u001a\u00020\"*\u00020\u00062\u0012\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0(\"\u00020\u000e¢\u0006\u0002\u0010)\u001a#\u0010'\u001a\u00020\"*\u00020\t2\u0012\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0(\"\u00020\u000e¢\u0006\u0002\u0010*\u001a#\u0010'\u001a\u00020\"*\u00020\u000b2\u0012\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0(\"\u00020\u000e¢\u0006\u0002\u0010+\u001a#\u0010,\u001a\u00020\"*\u00020\u00062\u0012\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0(\"\u00020\u000e¢\u0006\u0002\u0010)\u001a#\u0010,\u001a\u00020\"*\u00020\t2\u0012\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0(\"\u00020\u000e¢\u0006\u0002\u0010*\u001a#\u0010,\u001a\u00020\"*\u00020\u000b2\u0012\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0(\"\u00020\u000e¢\u0006\u0002\u0010+\u001a\n\u0010-\u001a\u00020\"*\u00020\u0006\u001a\n\u0010-\u001a\u00020\"*\u00020\t\u001a\n\u0010-\u001a\u00020\"*\u00020\u000b\u001a\n\u0010.\u001a\u00020\"*\u00020\u0006\u001a\u0012\u0010.\u001a\u00020\"*\u00020\u00062\u0006\u0010#\u001a\u00020$\u001a.\u0010.\u001a\u00020\"*\u00020\u00062\u0006\u0010#\u001a\u00020$2\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\"00¢\u0006\u0002\b2H\u0086\b\u001a&\u0010.\u001a\u00020\"*\u00020\u00062\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\"00¢\u0006\u0002\b2H\u0086\b\u001a\u0012\u0010.\u001a\u00020\"*\u00020$2\u0006\u00103\u001a\u00020\u0006\u001a.\u0010.\u001a\u00020\"*\u00020$2\u0006\u00103\u001a\u00020\u00062\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\"00¢\u0006\u0002\b2H\u0086\b\u001a\n\u0010.\u001a\u00020\"*\u000204\u001a&\u0010.\u001a\u00020\"*\u0002042\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\"00¢\u0006\u0002\b2H\u0086\b\u001a\n\u0010.\u001a\u00020\"*\u00020\t\u001a\u0012\u0010.\u001a\u00020\"*\u00020\t2\u0006\u0010#\u001a\u00020$\u001a.\u0010.\u001a\u00020\"*\u00020\t2\u0006\u0010#\u001a\u00020$2\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\"00¢\u0006\u0002\b2H\u0086\b\u001a&\u0010.\u001a\u00020\"*\u00020\t2\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\"00¢\u0006\u0002\b2H\u0086\b\u001a\n\u0010.\u001a\u00020\"*\u000205\u001a&\u0010.\u001a\u00020\"*\u0002052\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\"00¢\u0006\u0002\b2H\u0086\b\u001a\n\u0010.\u001a\u00020\"*\u00020\u000b\u001a\u0012\u0010.\u001a\u00020\"*\u00020\u000b2\u0006\u0010#\u001a\u00020$\u001a.\u0010.\u001a\u00020\"*\u00020\u000b2\u0006\u0010#\u001a\u00020$2\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\"00¢\u0006\u0002\b2H\u0086\b\u001a&\u0010.\u001a\u00020\"*\u00020\u000b2\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\"00¢\u0006\u0002\b2H\u0086\b\u001a\n\u00106\u001a\u00020\"*\u00020\u0006\u001a\n\u00106\u001a\u00020\"*\u00020\t\u001a\n\u00106\u001a\u00020\"*\u00020\u000b\u001a\n\u00107\u001a\u00020\"*\u00020\u0006\u001a\n\u00107\u001a\u00020\"*\u00020\t\u001a\n\u00107\u001a\u00020\"*\u00020\u000b\"\u0011\u0010\u0000\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0002\"\u0011\u0010\u0003\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0002\"\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\n\"\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\f\"\u0015\u0010\r\u001a\u00020\u0001*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0011\u001a\u00020\u0001*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0011\u001a\u00020\u0001*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014\"\u0015\u0010\u0011\u001a\u00020\u0001*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0015\"\u0015\u0010\u0016\u001a\u00020\u0001*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013\"\u0015\u0010\u0016\u001a\u00020\u0001*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014\"\u0015\u0010\u0016\u001a\u00020\u0001*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015\"\u0015\u0010\u0016\u001a\u00020\u0001*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0010\"\u0015\u0010\u0018\u001a\u00020\u0001*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0013\"\u0015\u0010\u0018\u001a\u00020\u0001*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014\"\u0015\u0010\u0018\u001a\u00020\u0001*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0015\"\u0015\u0010\u0019\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\b\"\u0015\u0010\u0019\u001a\u00020\u0005*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\n\"\u0015\u0010\u0019\u001a\u00020\u0005*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\f\"\u0015\u0010\u001b\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\b\"\u0015\u0010\u001b\u001a\u00020\u0005*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\n\"\u0015\u0010\u001b\u001a\u00020\u0005*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\f\"\u0015\u0010\u001d\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\b\"\u0015\u0010\u001d\u001a\u00020\u0005*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\n\"\u0015\u0010\u001d\u001a\u00020\u0005*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\f\"\u0015\u0010\u001f\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b \u0010\b\"\u0015\u0010\u001f\u001a\u00020\u0005*\u00020\t8F¢\u0006\u0006\u001a\u0004\b \u0010\n\"\u0015\u0010\u001f\u001a\u00020\u0005*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b \u0010\f¨\u00068"}, d2 = {"isSupportNavigationIconDark", "", "()Z", "isSupportStatusBarDarkFont", "actionBarHeight", "", "Landroid/app/Activity;", "getActionBarHeight", "(Landroid/app/Activity;)I", "Landroid/app/Fragment;", "(Landroid/app/Fragment;)I", "Landroidx/fragment/app/Fragment;", "(Landroid/support/v4/app/Fragment;)I", "checkFitsSystemWindows", "Landroid/view/View;", "getCheckFitsSystemWindows", "(Landroid/view/View;)Z", "hasNavigationBar", "getHasNavigationBar", "(Landroid/app/Activity;)Z", "(Landroid/app/Fragment;)Z", "(Landroid/support/v4/app/Fragment;)Z", "hasNotchScreen", "getHasNotchScreen", "isNavigationAtBottom", "navigationBarHeight", "getNavigationBarHeight", "navigationBarWidth", "getNavigationBarWidth", "notchHeight", "getNotchHeight", "statusBarHeight", "getStatusBarHeight", "destroyImmersionBar", "", "dialog", "Landroid/app/Dialog;", "fitsStatusBarView", "view", "fitsTitleBar", "", "(Landroid/app/Activity;[Landroid/view/View;)V", "(Landroid/app/Fragment;[Landroid/view/View;)V", "(Landroid/support/v4/app/Fragment;[Landroid/view/View;)V", "fitsTitleBarMarginTop", "hideStatusBar", "immersionBar", "block", "Lkotlin/Function1;", "Lcom/gyf/immersionbar/ImmersionBar;", "Lkotlin/ExtensionFunctionType;", "activity", "Landroid/app/DialogFragment;", "Landroidx/fragment/app/DialogFragment;", "setFitsSystemWindows", "showStatusBar", "immersionbar-ktx_release"}, k = 2, mv = {1, 1, 15})
public final class ImmersionBarKt {
    public static final void destroyImmersionBar(Activity activity, Dialog dialog) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$destroyImmersionBar");
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        ImmersionBar.destroy(activity, dialog);
    }

    public static final void destroyImmersionBar(Fragment fragment, Dialog dialog) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$destroyImmersionBar");
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        Activity activity = fragment.getActivity();
        if (activity != null) {
            ImmersionBar.destroy(activity, dialog);
        }
    }

    public static final void destroyImmersionBar(androidx.fragment.app.Fragment fragment, Dialog dialog) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$destroyImmersionBar");
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            ImmersionBar.destroy(activity, dialog);
        }
    }

    public static final void fitsStatusBarView(Activity activity, View view) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$fitsStatusBarView");
        Intrinsics.checkParameterIsNotNull(view, "view");
        ImmersionBar.setStatusBarView(activity, view);
    }

    public static final void fitsStatusBarView(Fragment fragment, View view) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$fitsStatusBarView");
        Intrinsics.checkParameterIsNotNull(view, "view");
        ImmersionBar.setStatusBarView(fragment, view);
    }

    public static final void fitsStatusBarView(androidx.fragment.app.Fragment fragment, View view) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$fitsStatusBarView");
        Intrinsics.checkParameterIsNotNull(view, "view");
        ImmersionBar.setStatusBarView(fragment, view);
    }

    public static final void fitsTitleBar(Activity activity, View... viewArr) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$fitsTitleBar");
        Intrinsics.checkParameterIsNotNull(viewArr, "view");
        ImmersionBar.setTitleBar(activity, (View[]) Arrays.copyOf(viewArr, viewArr.length));
    }

    public static final void fitsTitleBar(Fragment fragment, View... viewArr) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$fitsTitleBar");
        Intrinsics.checkParameterIsNotNull(viewArr, "view");
        ImmersionBar.setTitleBar(fragment, (View[]) Arrays.copyOf(viewArr, viewArr.length));
    }

    public static final void fitsTitleBar(androidx.fragment.app.Fragment fragment, View... viewArr) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$fitsTitleBar");
        Intrinsics.checkParameterIsNotNull(viewArr, "view");
        ImmersionBar.setTitleBar(fragment, (View[]) Arrays.copyOf(viewArr, viewArr.length));
    }

    public static final void fitsTitleBarMarginTop(Activity activity, View... viewArr) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$fitsTitleBarMarginTop");
        Intrinsics.checkParameterIsNotNull(viewArr, "view");
        ImmersionBar.setTitleBarMarginTop(activity, (View[]) Arrays.copyOf(viewArr, viewArr.length));
    }

    public static final void fitsTitleBarMarginTop(Fragment fragment, View... viewArr) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$fitsTitleBarMarginTop");
        Intrinsics.checkParameterIsNotNull(viewArr, "view");
        ImmersionBar.setTitleBarMarginTop(fragment, (View[]) Arrays.copyOf(viewArr, viewArr.length));
    }

    public static final void fitsTitleBarMarginTop(androidx.fragment.app.Fragment fragment, View... viewArr) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$fitsTitleBarMarginTop");
        Intrinsics.checkParameterIsNotNull(viewArr, "view");
        ImmersionBar.setTitleBarMarginTop(fragment, (View[]) Arrays.copyOf(viewArr, viewArr.length));
    }

    public static final int getActionBarHeight(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$actionBarHeight");
        return ImmersionBar.getActionBarHeight(activity);
    }

    public static final int getActionBarHeight(Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$actionBarHeight");
        return ImmersionBar.getActionBarHeight(fragment);
    }

    public static final int getActionBarHeight(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$actionBarHeight");
        return ImmersionBar.getActionBarHeight(fragment);
    }

    public static final boolean getCheckFitsSystemWindows(View view) {
        Intrinsics.checkParameterIsNotNull(view, "$this$checkFitsSystemWindows");
        return ImmersionBar.checkFitsSystemWindows(view);
    }

    public static final boolean getHasNavigationBar(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$hasNavigationBar");
        return ImmersionBar.hasNavigationBar(activity);
    }

    public static final boolean getHasNavigationBar(Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$hasNavigationBar");
        return ImmersionBar.hasNavigationBar(fragment);
    }

    public static final boolean getHasNavigationBar(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$hasNavigationBar");
        return ImmersionBar.hasNavigationBar(fragment);
    }

    public static final boolean getHasNotchScreen(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$hasNotchScreen");
        return ImmersionBar.hasNotchScreen(activity);
    }

    public static final boolean getHasNotchScreen(Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$hasNotchScreen");
        return ImmersionBar.hasNotchScreen(fragment);
    }

    public static final boolean getHasNotchScreen(View view) {
        Intrinsics.checkParameterIsNotNull(view, "$this$hasNotchScreen");
        return ImmersionBar.hasNotchScreen(view);
    }

    public static final boolean getHasNotchScreen(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$hasNotchScreen");
        return ImmersionBar.hasNotchScreen(fragment);
    }

    public static final int getNavigationBarHeight(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$navigationBarHeight");
        return ImmersionBar.getNavigationBarHeight(activity);
    }

    public static final int getNavigationBarHeight(Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$navigationBarHeight");
        return ImmersionBar.getNavigationBarHeight(fragment);
    }

    public static final int getNavigationBarHeight(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$navigationBarHeight");
        return ImmersionBar.getNavigationBarHeight(fragment);
    }

    public static final int getNavigationBarWidth(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$navigationBarWidth");
        return ImmersionBar.getNavigationBarWidth(activity);
    }

    public static final int getNavigationBarWidth(Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$navigationBarWidth");
        return ImmersionBar.getNavigationBarWidth(fragment);
    }

    public static final int getNavigationBarWidth(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$navigationBarWidth");
        return ImmersionBar.getNavigationBarWidth(fragment);
    }

    public static final int getNotchHeight(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$notchHeight");
        return ImmersionBar.getNotchHeight(activity);
    }

    public static final int getNotchHeight(Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$notchHeight");
        return ImmersionBar.getNotchHeight(fragment);
    }

    public static final int getNotchHeight(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$notchHeight");
        return ImmersionBar.getNotchHeight(fragment);
    }

    public static final int getStatusBarHeight(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$statusBarHeight");
        return ImmersionBar.getStatusBarHeight(activity);
    }

    public static final int getStatusBarHeight(Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$statusBarHeight");
        return ImmersionBar.getStatusBarHeight(fragment);
    }

    public static final int getStatusBarHeight(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$statusBarHeight");
        return ImmersionBar.getStatusBarHeight(fragment);
    }

    public static final void hideStatusBar(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$hideStatusBar");
        ImmersionBar.hideStatusBar(activity.getWindow());
    }

    public static final void hideStatusBar(Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$hideStatusBar");
        Activity activity = fragment.getActivity();
        if (activity != null) {
            ImmersionBar.hideStatusBar(activity.getWindow());
        }
    }

    public static final void hideStatusBar(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$hideStatusBar");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            ImmersionBar.hideStatusBar(activity.getWindow());
        }
    }

    public static final void immersionBar(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$immersionBar");
        ImmersionBar immersionBarWith = ImmersionBar.with(activity);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        immersionBarWith.init();
    }

    public static final void immersionBar(Activity activity, Dialog dialog) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        ImmersionBar immersionBarWith = ImmersionBar.with(activity, dialog);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        immersionBarWith.init();
    }

    public static final void immersionBar(Activity activity, Dialog dialog, Function1<? super ImmersionBar, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        Intrinsics.checkParameterIsNotNull(function1, "block");
        ImmersionBar immersionBarWith = ImmersionBar.with(activity, dialog);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        function1.invoke(immersionBarWith);
        immersionBarWith.init();
    }

    public static final void immersionBar(Activity activity, Function1<? super ImmersionBar, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(function1, "block");
        ImmersionBar immersionBarWith = ImmersionBar.with(activity);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        function1.invoke(immersionBarWith);
        immersionBarWith.init();
    }

    public static final void immersionBar(Dialog dialog, Activity activity) {
        Intrinsics.checkParameterIsNotNull(dialog, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        ImmersionBar immersionBarWith = ImmersionBar.with(activity, dialog);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        immersionBarWith.init();
    }

    public static final void immersionBar(Dialog dialog, Activity activity, Function1<? super ImmersionBar, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(dialog, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(function1, "block");
        ImmersionBar immersionBarWith = ImmersionBar.with(activity, dialog);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        function1.invoke(immersionBarWith);
        immersionBarWith.init();
    }

    public static final void immersionBar(DialogFragment dialogFragment) {
        Intrinsics.checkParameterIsNotNull(dialogFragment, "$this$immersionBar");
        ImmersionBar immersionBarWith = ImmersionBar.with(dialogFragment);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        immersionBarWith.init();
    }

    public static final void immersionBar(DialogFragment dialogFragment, Function1<? super ImmersionBar, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(dialogFragment, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(function1, "block");
        ImmersionBar immersionBarWith = ImmersionBar.with(dialogFragment);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        function1.invoke(immersionBarWith);
        immersionBarWith.init();
    }

    public static final void immersionBar(Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$immersionBar");
        ImmersionBar immersionBarWith = ImmersionBar.with(fragment);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        immersionBarWith.init();
    }

    public static final void immersionBar(Fragment fragment, Dialog dialog) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        Activity activity = fragment.getActivity();
        if (activity != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity, dialog);
            Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
            immersionBarWith.init();
        }
    }

    public static final void immersionBar(Fragment fragment, Dialog dialog, Function1<? super ImmersionBar, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        Intrinsics.checkParameterIsNotNull(function1, "block");
        Activity activity = fragment.getActivity();
        if (activity != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity, dialog);
            Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
            function1.invoke(immersionBarWith);
            immersionBarWith.init();
        }
    }

    public static final void immersionBar(Fragment fragment, Function1<? super ImmersionBar, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(function1, "block");
        ImmersionBar immersionBarWith = ImmersionBar.with(fragment);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        function1.invoke(immersionBarWith);
        immersionBarWith.init();
    }

    public static final void immersionBar(androidx.fragment.app.DialogFragment dialogFragment) {
        Intrinsics.checkParameterIsNotNull(dialogFragment, "$this$immersionBar");
        ImmersionBar immersionBarWith = ImmersionBar.with(dialogFragment);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        immersionBarWith.init();
    }

    public static final void immersionBar(androidx.fragment.app.DialogFragment dialogFragment, Function1<? super ImmersionBar, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(dialogFragment, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(function1, "block");
        ImmersionBar immersionBarWith = ImmersionBar.with(dialogFragment);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        function1.invoke(immersionBarWith);
        immersionBarWith.init();
    }

    public static final void immersionBar(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$immersionBar");
        ImmersionBar immersionBarWith = ImmersionBar.with(fragment);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        immersionBarWith.init();
    }

    public static final void immersionBar(androidx.fragment.app.Fragment fragment, Dialog dialog) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity, dialog);
            Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
            immersionBarWith.init();
        }
    }

    public static final void immersionBar(androidx.fragment.app.Fragment fragment, Dialog dialog, Function1<? super ImmersionBar, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        Intrinsics.checkParameterIsNotNull(function1, "block");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity, dialog);
            Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
            function1.invoke(immersionBarWith);
            immersionBarWith.init();
        }
    }

    public static final void immersionBar(androidx.fragment.app.Fragment fragment, Function1<? super ImmersionBar, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$immersionBar");
        Intrinsics.checkParameterIsNotNull(function1, "block");
        ImmersionBar immersionBarWith = ImmersionBar.with(fragment);
        Intrinsics.checkExpressionValueIsNotNull(immersionBarWith, "this");
        function1.invoke(immersionBarWith);
        immersionBarWith.init();
    }

    public static final boolean isNavigationAtBottom(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$isNavigationAtBottom");
        return ImmersionBar.isNavigationAtBottom(activity);
    }

    public static final boolean isNavigationAtBottom(Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$isNavigationAtBottom");
        return ImmersionBar.isNavigationAtBottom(fragment);
    }

    public static final boolean isNavigationAtBottom(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$isNavigationAtBottom");
        return ImmersionBar.isNavigationAtBottom(fragment);
    }

    public static final boolean isSupportNavigationIconDark() {
        return ImmersionBar.isSupportNavigationIconDark();
    }

    public static final boolean isSupportStatusBarDarkFont() {
        return ImmersionBar.isSupportStatusBarDarkFont();
    }

    public static final void setFitsSystemWindows(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$setFitsSystemWindows");
        ImmersionBar.setFitsSystemWindows(activity);
    }

    public static final void setFitsSystemWindows(Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$setFitsSystemWindows");
        ImmersionBar.setFitsSystemWindows(fragment);
    }

    public static final void setFitsSystemWindows(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$setFitsSystemWindows");
        ImmersionBar.setFitsSystemWindows(fragment);
    }

    public static final void showStatusBar(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$showStatusBar");
        ImmersionBar.showStatusBar(activity.getWindow());
    }

    public static final void showStatusBar(Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$showStatusBar");
        Activity activity = fragment.getActivity();
        if (activity != null) {
            ImmersionBar.showStatusBar(activity.getWindow());
        }
    }

    public static final void showStatusBar(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "$this$showStatusBar");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            ImmersionBar.showStatusBar(activity.getWindow());
        }
    }
}
