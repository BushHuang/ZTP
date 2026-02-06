package com.xuehai.launcher.common.widget.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import com.xuehai.launcher.component.MyLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/common/widget/dialog/CustomDialog;", "", "context", "Landroid/content/Context;", "customDialogHolder", "Lcom/xuehai/launcher/common/widget/dialog/DialogViewHolder;", "(Landroid/content/Context;Lcom/xuehai/launcher/common/widget/dialog/DialogViewHolder;)V", "dialog", "Landroid/app/Dialog;", "dismiss", "", "isShowing", "", "show", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CustomDialog {
    private final DialogViewHolder customDialogHolder;
    private final Dialog dialog;

    public CustomDialog(Context context, DialogViewHolder dialogViewHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogViewHolder, "customDialogHolder");
        this.customDialogHolder = dialogViewHolder;
        Dialog dialog = new Dialog(context, this.customDialogHolder.getBuilder().getTheme());
        this.dialog = dialog;
        this.customDialogHolder.onCreateDialog(dialog);
        DialogViewHolder dialogViewHolder2 = this.customDialogHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(context)");
        View viewOnCreateView = dialogViewHolder2.onCreateView(layoutInflaterFrom, null);
        this.customDialogHolder.onViewCreated(this.dialog);
        this.dialog.setContentView(viewOnCreateView);
    }

    public final void dismiss() {
        this.dialog.dismiss();
    }

    public final boolean isShowing() {
        return this.dialog.isShowing();
    }

    public final void show() {
        Context context = this.dialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "dialog.context");
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            MyLog.w("[Lc]::Error", "Activity isFinishing return it!");
            return;
        }
        Window window = this.dialog.getWindow();
        if (window != null) {
            window.addFlags(8);
        }
        this.dialog.show();
        Window window2 = this.dialog.getWindow();
        if (window2 != null) {
            window2.clearFlags(8);
        }
        this.customDialogHolder.measure(this.dialog);
    }
}
