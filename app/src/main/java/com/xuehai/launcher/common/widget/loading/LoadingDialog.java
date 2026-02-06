package com.xuehai.launcher.common.widget.loading;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.xuehai.launcher.common.R;
import com.xuehai.launcher.data.util.ScreenUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010\u0010\u001a\u00020\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/common/widget/loading/LoadingDialog;", "", "context", "Landroid/content/Context;", "loadingView", "Lcom/xuehai/launcher/common/widget/loading/LoadingView;", "(Landroid/content/Context;Lcom/xuehai/launcher/common/widget/loading/LoadingView;)V", "dismissRunnable", "Ljava/lang/Runnable;", "loadingDialog", "Landroid/app/Dialog;", "dismiss", "", "setText", "text", "", "show", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoadingDialog {
    private final Runnable dismissRunnable;
    private final Dialog loadingDialog;
    private final LoadingView loadingView;

    public LoadingDialog(Context context, LoadingView loadingView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        this.loadingView = loadingView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.addView(this.loadingView);
        Dialog dialog = new Dialog(context, R.style.LoadingDialog);
        dialog.setContentView(linearLayout);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        this.loadingDialog = dialog;
        final Window window = dialog.getWindow();
        if (window != null) {
            final int iAddLayoutFullScreen = ScreenUtils.INSTANCE.addLayoutFullScreen(window, false);
            window.getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
                @Override
                public final void onSystemUiVisibilityChange(int i) {
                    LoadingDialog.m565lambda3$lambda2(window, iAddLayoutFullScreen, i);
                }
            });
        }
        this.dismissRunnable = new Runnable() {
            @Override
            public final void run() {
                LoadingDialog.m564_init_$lambda5(this.f$0);
            }
        };
    }

    public LoadingDialog(Context context, LoadingView loadingView, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? LoadingView.INSTANCE.createVerticalLoading(context) : loadingView);
    }

    private static final void m564_init_$lambda5(LoadingDialog loadingDialog) {
        Intrinsics.checkNotNullParameter(loadingDialog, "this$0");
        if (loadingDialog.loadingDialog.getWindow() != null) {
            loadingDialog.loadingView.stopAnimation();
            loadingDialog.loadingDialog.dismiss();
        }
    }

    private static final void m565lambda3$lambda2(Window window, int i, int i2) {
        Intrinsics.checkNotNullParameter(window, "$window");
        window.getDecorView().setSystemUiVisibility(i);
    }

    public final void dismiss() {
        this.dismissRunnable.run();
    }

    public final LoadingDialog setText(String text) {
        if (this.loadingDialog.getWindow() != null) {
            this.loadingView.setText(text);
        }
        return this;
    }

    public final void show() {
        if (this.loadingDialog.isShowing()) {
            return;
        }
        this.loadingView.startAnimation();
        Window window = this.loadingDialog.getWindow();
        if (window != null) {
            window.addFlags(8);
        }
        this.loadingDialog.show();
        Window window2 = this.loadingDialog.getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.width = -1;
            window2.setAttributes(attributes);
            window2.clearFlags(8);
        }
    }
}
