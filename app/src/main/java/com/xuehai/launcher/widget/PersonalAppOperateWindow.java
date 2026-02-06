package com.xuehai.launcher.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.widget.PersonalAppOperateView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/widget/PersonalAppOperateWindow;", "Lcom/xuehai/launcher/widget/PersonalAppOperateView$OperateCallback;", "context", "Landroid/content/Context;", "appShortcut", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "(Landroid/content/Context;Lcom/xuehai/launcher/data/entity/AppShortcut;)V", "appOperateView", "Lcom/xuehai/launcher/widget/PersonalAppOperateView;", "callback", "getCallback", "()Lcom/xuehai/launcher/widget/PersonalAppOperateView$OperateCallback;", "setCallback", "(Lcom/xuehai/launcher/widget/PersonalAppOperateView$OperateCallback;)V", "popupWindow", "Landroid/widget/PopupWindow;", "dismiss", "", "onCancel", "onDeleteEnd", "onDeleteStart", "onRemoveEnd", "onRemoveStart", "show", "parentView", "Landroid/view/View;", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonalAppOperateWindow implements PersonalAppOperateView.OperateCallback {
    private final PersonalAppOperateView appOperateView;
    private PersonalAppOperateView.OperateCallback callback;
    private PopupWindow popupWindow;

    public PersonalAppOperateWindow(Context context, AppShortcut appShortcut) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appShortcut, "appShortcut");
        this.appOperateView = new PersonalAppOperateView(context, appShortcut, this);
        PopupWindow popupWindow = new PopupWindow(this.appOperateView.getOperateView(), -1, -1, true);
        this.popupWindow = popupWindow;
        popupWindow.setClippingEnabled(false);
        this.popupWindow.getContentView().setFitsSystemWindows(true);
        this.popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.popupWindow.setFocusable(false);
    }

    public final void dismiss() {
        this.appOperateView.hideProgress();
        if (this.popupWindow.isShowing()) {
            this.popupWindow.dismiss();
        }
    }

    public final PersonalAppOperateView.OperateCallback getCallback() {
        return this.callback;
    }

    @Override
    public void onCancel() {
        dismiss();
        PersonalAppOperateView.OperateCallback operateCallback = this.callback;
        if (operateCallback != null) {
            operateCallback.onCancel();
        }
    }

    @Override
    public void onDeleteEnd() {
        dismiss();
        PersonalAppOperateView.OperateCallback operateCallback = this.callback;
        if (operateCallback != null) {
            operateCallback.onDeleteEnd();
        }
    }

    @Override
    public void onDeleteStart() {
        this.appOperateView.showProgress("正在删除应用, 请稍后...");
        PersonalAppOperateView.OperateCallback operateCallback = this.callback;
        if (operateCallback != null) {
            operateCallback.onDeleteStart();
        }
    }

    @Override
    public void onRemoveEnd() {
        dismiss();
        PersonalAppOperateView.OperateCallback operateCallback = this.callback;
        if (operateCallback != null) {
            operateCallback.onRemoveEnd();
        }
    }

    @Override
    public void onRemoveStart() {
        this.appOperateView.showProgress("正在从桌面移除, 请稍后...");
        PersonalAppOperateView.OperateCallback operateCallback = this.callback;
        if (operateCallback != null) {
            operateCallback.onDeleteStart();
        }
    }

    public final void setCallback(PersonalAppOperateView.OperateCallback operateCallback) {
        this.callback = operateCallback;
    }

    public final void show(View parentView) {
        this.appOperateView.hideProgress();
        if (parentView == null || this.popupWindow.isShowing()) {
            return;
        }
        this.popupWindow.showAtLocation(parentView, 80, 0, 0);
    }
}
