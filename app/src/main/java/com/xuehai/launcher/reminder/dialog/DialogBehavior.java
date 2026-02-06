package com.xuehai.launcher.reminder.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xuehai.launcher.reminder.dialog.internal.DialogLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H'J\b\u0010\u0011\u001a\u00020\u0010H&J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\tH&¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/reminder/dialog/DialogBehavior;", "", "createView", "Landroid/view/ViewGroup;", "creatingContext", "Landroid/content/Context;", "layoutInflater", "Landroid/view/LayoutInflater;", "dialog", "Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "getDialogLayout", "Lcom/xuehai/launcher/reminder/dialog/internal/DialogLayout;", "root", "getThemeRes", "", "isDark", "", "onDismiss", "onPostShow", "", "onPreShow", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface DialogBehavior {
    ViewGroup createView(Context creatingContext, LayoutInflater layoutInflater, MaterialDialog dialog);

    DialogLayout getDialogLayout(ViewGroup root);

    int getThemeRes(boolean isDark);

    boolean onDismiss();

    void onPostShow(MaterialDialog dialog);

    void onPreShow(MaterialDialog dialog);
}
