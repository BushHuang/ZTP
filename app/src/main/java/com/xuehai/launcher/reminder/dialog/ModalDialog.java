package com.xuehai.launcher.reminder.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.reminder.dialog.internal.DialogLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0017J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/reminder/dialog/ModalDialog;", "Lcom/xuehai/launcher/reminder/dialog/DialogBehavior;", "()V", "createView", "Landroid/view/ViewGroup;", "creatingContext", "Landroid/content/Context;", "layoutInflater", "Landroid/view/LayoutInflater;", "dialog", "Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "getDialogLayout", "Lcom/xuehai/launcher/reminder/dialog/internal/DialogLayout;", "root", "getThemeRes", "", "isDark", "", "onDismiss", "onPostShow", "", "onPreShow", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class ModalDialog implements DialogBehavior {
    private static final void m1169onPostShow$lambda0(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$positiveBtn");
        textView.requestFocus();
    }

    @Override
    public ViewGroup createView(Context creatingContext, LayoutInflater layoutInflater, MaterialDialog dialog) {
        Intrinsics.checkNotNullParameter(creatingContext, "creatingContext");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        View viewInflate = layoutInflater.inflate(R.layout.material_dialog_layout, (ViewGroup) null, false);
        if (viewInflate != null) {
            return (ViewGroup) viewInflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override
    public DialogLayout getDialogLayout(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return (DialogLayout) root;
    }

    @Override
    public int getThemeRes(boolean isDark) {
        return R.style.MaterialDialog_Translucent_Fullscreen;
    }

    @Override
    public boolean onDismiss() {
        return false;
    }

    @Override
    public void onPostShow(MaterialDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        final TextView actionButton = dialog.getActionButton();
        if (actionButton.getVisibility() == 0) {
            actionButton.post(new Runnable() {
                @Override
                public final void run() {
                    ModalDialog.m1169onPostShow$lambda0(actionButton);
                }
            });
        }
    }

    @Override
    public void onPreShow(MaterialDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }
}
