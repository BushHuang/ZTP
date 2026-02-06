package com.xuehai.launcher.reminder.dialog.utils;

import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.xuehai.launcher.data.util.ScreenUtils;
import com.xuehai.launcher.reminder.dialog.DialogCallbackExtKt;
import com.xuehai.launcher.reminder.dialog.MaterialDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001aQ\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0003\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\u0010\u000e\u001a\f\u0010\u000f\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a:\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u001a&\u0010\u0017\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012¨\u0006\u0019"}, d2 = {"hideKeyboard", "", "Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "populateText", "textView", "Landroid/widget/TextView;", "textRes", "", "text", "", "fallback", "typeface", "Landroid/graphics/Typeface;", "textColor", "(Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;Landroid/widget/TextView;Ljava/lang/Integer;Ljava/lang/CharSequence;ILandroid/graphics/Typeface;Ljava/lang/Integer;)V", "preShow", "setImmersion", "isFullScreen", "", "isLayoutFullScreen", "isLighting", "statusBarColor", "navBarColor", "setImmersionOnWindowFocusChanged", "hasFocus", "component_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class DialogsKt {
    public static final void hideKeyboard(MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        Object systemService = materialDialog.getWindowContext().getSystemService("input_method");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        }
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View currentFocus = materialDialog.getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : materialDialog.getView().getWindowToken(), 0);
    }

    public static final void populateText(MaterialDialog materialDialog, TextView textView, Integer num, CharSequence charSequence, int i, Typeface typeface, Integer num2) {
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (charSequence == null) {
            charSequence = MDUtil.resolveString$default(MDUtil.INSTANCE, materialDialog, num, Integer.valueOf(i), false, 8, (Object) null);
        }
        if (charSequence == null) {
            textView.setVisibility(8);
            return;
        }
        Object parent = textView.getParent();
        if (parent == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.View");
        }
        ((View) parent).setVisibility(0);
        textView.setVisibility(0);
        textView.setText(charSequence);
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
        MDUtil.maybeSetTextColor$default(MDUtil.INSTANCE, textView, materialDialog.getWindowContext(), num2, null, 4, null);
    }

    public static final void preShow(MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        DialogCallbackExtKt.invokeAll(materialDialog.getPreShowListeners$component_studentToBRelease(), materialDialog);
    }

    public static final void setImmersion(MaterialDialog materialDialog, boolean z, boolean z2, boolean z3, int i, int i2) {
        int layoutFullScreenFlag$default;
        Window window;
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (Build.VERSION.SDK_INT < 21) {
            Window window2 = materialDialog.getWindow();
            if (window2 != null) {
                window2.addFlags(67108864);
                return;
            }
            return;
        }
        if (z2) {
            layoutFullScreenFlag$default = ScreenUtils.getLayoutFullScreenFlag$default(ScreenUtils.INSTANCE, false, 1, null);
        } else {
            layoutFullScreenFlag$default = 4352;
            Window window3 = materialDialog.getWindow();
            if (window3 != null) {
                window3.addFlags(Integer.MIN_VALUE);
            }
        }
        if (z) {
            layoutFullScreenFlag$default |= 4;
        }
        if (i2 > 0) {
            Window window4 = materialDialog.getWindow();
            if (window4 != null) {
                window4.setNavigationBarColor(ContextCompat.getColor(materialDialog.getWindowContext(), i2));
            }
        } else if (z2 && (window = materialDialog.getWindow()) != null) {
            window.setNavigationBarColor(0);
        }
        if (z3 && Build.VERSION.SDK_INT >= 23) {
            layoutFullScreenFlag$default |= 8192;
        }
        Window window5 = materialDialog.getWindow();
        if (window5 != null) {
            window5.setStatusBarColor(z2 ? 0 : ContextCompat.getColor(materialDialog.getWindowContext(), i));
        }
        Window window6 = materialDialog.getWindow();
        View decorView = window6 != null ? window6.getDecorView() : null;
        if (decorView == null) {
            return;
        }
        decorView.setSystemUiVisibility(layoutFullScreenFlag$default);
    }

    public static final void setImmersionOnWindowFocusChanged(MaterialDialog materialDialog, boolean z, boolean z2, boolean z3) {
        Window window;
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        if (!z3 || Build.VERSION.SDK_INT < 19 || (window = materialDialog.getWindow()) == null) {
            return;
        }
        if (z2) {
            ScreenUtils.addLayoutFullScreen$default(ScreenUtils.INSTANCE, window, false, 2, null);
        }
        if (z) {
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 4);
        }
    }

    public static void setImmersionOnWindowFocusChanged$default(MaterialDialog materialDialog, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        setImmersionOnWindowFocusChanged(materialDialog, z, z2, z3);
    }
}
