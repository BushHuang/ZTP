package com.xuehai.launcher.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.widget.AppOperateView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0016J\u0010\u0010\u001c\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/widget/AppOperateWindow;", "Lcom/xuehai/launcher/widget/AppOperateView$OperateCallback;", "context", "Landroid/content/Context;", "appShortcut", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "(Landroid/content/Context;Lcom/xuehai/launcher/data/entity/AppShortcut;)V", "appOperateView", "Lcom/xuehai/launcher/widget/AppOperateView;", "callback", "getCallback", "()Lcom/xuehai/launcher/widget/AppOperateView$OperateCallback;", "setCallback", "(Lcom/xuehai/launcher/widget/AppOperateView$OperateCallback;)V", "popupWindow", "Landroid/widget/PopupWindow;", "dismiss", "", "onCancel", "onClearEnd", "isClearCache", "", "onClearStart", "onClearUpdateProgress", "strProgress", "", "onDeleteEnd", "onDeleteStart", "show", "parentView", "Landroid/view/View;", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppOperateWindow implements AppOperateView.OperateCallback {
    private final AppOperateView appOperateView;
    private AppOperateView.OperateCallback callback;
    private PopupWindow popupWindow;

    public AppOperateWindow(Context context, AppShortcut appShortcut) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appShortcut, "appShortcut");
        this.appOperateView = new AppOperateView(context, appShortcut, this);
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

    public final AppOperateView.OperateCallback getCallback() {
        return this.callback;
    }

    @Override
    public void onCancel() {
        dismiss();
        AppOperateView.OperateCallback operateCallback = this.callback;
        if (operateCallback != null) {
            operateCallback.onCancel();
        }
    }

    @Override
    public void onClearEnd(boolean isClearCache) {
        dismiss();
        AppOperateView.OperateCallback operateCallback = this.callback;
        if (operateCallback != null) {
            operateCallback.onClearEnd(isClearCache);
        }
    }

    @Override
    public void onClearStart(boolean isClearCache) {
        String str = isClearCache ? "缓存" : "数据";
        this.appOperateView.showProgress("正在清除" + str + ", 请稍后...");
        AppOperateView.OperateCallback operateCallback = this.callback;
        if (operateCallback != null) {
            operateCallback.onClearStart(isClearCache);
        }
    }

    @Override
    public void onClearUpdateProgress(String strProgress, boolean isClearCache) {
        Intrinsics.checkNotNullParameter(strProgress, "strProgress");
        String str = isClearCache ? "缓存" : "数据";
        this.appOperateView.setPercentProgress("正在清除" + str + strProgress + ", 请稍后...");
        AppOperateView.OperateCallback operateCallback = this.callback;
        if (operateCallback != null) {
            operateCallback.onClearUpdateProgress(strProgress, isClearCache);
        }
    }

    @Override
    public void onDeleteEnd() {
        dismiss();
        AppOperateView.OperateCallback operateCallback = this.callback;
        if (operateCallback != null) {
            operateCallback.onDeleteEnd();
        }
    }

    @Override
    public void onDeleteStart() {
        this.appOperateView.showProgress("正在删除应用, 请稍后...");
        AppOperateView.OperateCallback operateCallback = this.callback;
        if (operateCallback != null) {
            operateCallback.onDeleteStart();
        }
    }

    public final void setCallback(AppOperateView.OperateCallback operateCallback) {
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
