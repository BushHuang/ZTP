package com.xuehai.launcher.common.widget.dialog;

import android.app.Dialog;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.xuehai.launcher.common.R;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.data.util.ScreenUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u0012\u0010\u0012\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/common/widget/dialog/DialogViewHolder;", "", "builder", "Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;", "(Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;)V", "getBuilder", "()Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;", "measure", "", "dialog", "Landroid/app/Dialog;", "onCreateDialog", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class DialogViewHolder {
    private final DialogProvider.Builder builder;

    public DialogViewHolder(DialogProvider.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
    }

    private static final void m563onCreateDialog$lambda1$lambda0(Window window, int i, int i2) {
        Intrinsics.checkNotNullParameter(window, "$window");
        window.getDecorView().setSystemUiVisibility(i);
    }

    public final DialogProvider.Builder getBuilder() {
        return this.builder;
    }

    public void measure(Dialog dialog) {
        Window window;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout((int) dialog.getContext().getResources().getDimension(R.dimen.dialog_width), -2);
    }

    public void onCreateDialog(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.setCancelable(this.builder.getCancelable());
        final Window window = dialog.getWindow();
        if (window != null) {
            final int iAddLayoutFullScreen = ScreenUtils.INSTANCE.addLayoutFullScreen(window, true);
            window.getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
                @Override
                public final void onSystemUiVisibilityChange(int i) {
                    DialogViewHolder.m563onCreateDialog$lambda1$lambda0(window, iAddLayoutFullScreen, i);
                }
            });
            if (this.builder.getApplicationOverlay()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    window.setType(2038);
                } else {
                    window.setType(2003);
                }
                window.setGravity(17);
            }
        }
    }

    public abstract View onCreateView(LayoutInflater inflater, ViewGroup container);

    public abstract void onViewCreated(Dialog dialog);
}
