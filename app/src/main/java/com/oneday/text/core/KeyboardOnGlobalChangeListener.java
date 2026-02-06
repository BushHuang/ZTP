package com.oneday.text.core;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.oneday.text.listener.KeyboardLayoutListener;
import com.oneday.text.utils.ActivityUtils;
import com.oneday.text.utils.SizeUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\fJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/oneday/text/core/KeyboardOnGlobalChangeListener;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "isKeyboardShown", "", "()Z", "setKeyboardShown", "(Z)V", "mDecorView", "mFocusY", "", "mKeyboardChangeListener", "Lcom/oneday/text/listener/KeyboardLayoutListener;", "mScreenHeight", "", "rect", "Landroid/graphics/Rect;", "getRect$power_text_core_release", "()Landroid/graphics/Rect;", "setRect$power_text_core_release", "(Landroid/graphics/Rect;)V", "onGlobalLayout", "", "setFocusY", "focusY", "setKeyboardLayoutListener", "keyboardLayoutListener", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class KeyboardOnGlobalChangeListener implements ViewTreeObserver.OnGlobalLayoutListener {
    private boolean isKeyboardShown;
    private final View mDecorView;
    private float mFocusY;
    private KeyboardLayoutListener mKeyboardChangeListener;
    private int mScreenHeight;
    private Rect rect;

    public KeyboardOnGlobalChangeListener(View view) {
        Window window;
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.rect = new Rect();
        this.mScreenHeight = SizeUtils.INSTANCE.getScreenHeight();
        Activity activityScanForActivity = ActivityUtils.INSTANCE.scanForActivity(view.getContext());
        this.mDecorView = (activityScanForActivity == null || (window = activityScanForActivity.getWindow()) == null) ? null : window.getDecorView();
    }

    public final Rect getRect() {
        return this.rect;
    }

    public final boolean getIsKeyboardShown() {
        return this.isKeyboardShown;
    }

    @Override
    public void onGlobalLayout() {
        View view = this.mDecorView;
        if (view != null) {
            view.getWindowVisibleDisplayFrame(this.rect);
            int i = this.mScreenHeight - this.rect.bottom;
            boolean z = Math.abs(i) > this.mScreenHeight / 5;
            this.isKeyboardShown = z;
            KeyboardLayoutListener keyboardLayoutListener = this.mKeyboardChangeListener;
            if (keyboardLayoutListener != null) {
                keyboardLayoutListener.onKeyboardStateChanged(z, this.mFocusY, i);
            }
        }
    }

    public final void setFocusY(float focusY) {
        this.mFocusY = focusY;
    }

    public final void setKeyboardLayoutListener(KeyboardLayoutListener keyboardLayoutListener) {
        Intrinsics.checkParameterIsNotNull(keyboardLayoutListener, "keyboardLayoutListener");
        this.mKeyboardChangeListener = keyboardLayoutListener;
    }

    public final void setKeyboardShown(boolean z) {
        this.isKeyboardShown = z;
    }

    public final void setRect$power_text_core_release(Rect rect) {
        Intrinsics.checkParameterIsNotNull(rect, "<set-?>");
        this.rect = rect;
    }
}
