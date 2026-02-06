package com.xh.module.taskrewardstu.widget.webview;

import android.app.Activity;
import android.view.Window;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\b\u0010\r\u001a\u00020\u000eH\u0002J\u0006\u0010\u000f\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/webview/FullScreenHelper;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "getActivity", "()Landroid/app/Activity;", "mOriginalOrientation", "", "mSystemUiVisibility", "exitFullScreen", "", "fullScreen", "isFull", "", "onBack", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FullScreenHelper {
    private final Activity activity;
    private int mOriginalOrientation;
    private int mSystemUiVisibility;

    public FullScreenHelper(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.mSystemUiVisibility = 1;
    }

    private final boolean isFull() {
        return this.mOriginalOrientation == 0;
    }

    public final void exitFullScreen() {
        this.activity.setRequestedOrientation(this.mOriginalOrientation);
        this.activity.getWindow().getDecorView().setSystemUiVisibility(this.mSystemUiVisibility);
    }

    public final void fullScreen() {
        this.mOriginalOrientation = this.activity.getRequestedOrientation();
        this.activity.setRequestedOrientation(0);
        Window window = this.activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "activity.window");
        this.mSystemUiVisibility = window.getDecorView().getSystemUiVisibility();
        window.getDecorView().setSystemUiVisibility(4102);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final boolean onBack() {
        if (!isFull()) {
            return false;
        }
        exitFullScreen();
        return true;
    }
}
