package com.xuehai.launcher.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.ScreenUtils;
import com.xuehai.launcher.widget.AppOperateView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0016J\u0006\u0010\u001c\u001a\u00020\u0011R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/widget/AppOperateDialog;", "Lcom/xuehai/launcher/widget/AppOperateView$OperateCallback;", "context", "Landroid/content/Context;", "appShortcut", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "(Landroid/content/Context;Lcom/xuehai/launcher/data/entity/AppShortcut;)V", "appOperateView", "Lcom/xuehai/launcher/widget/AppOperateView;", "callback", "getCallback", "()Lcom/xuehai/launcher/widget/AppOperateView$OperateCallback;", "setCallback", "(Lcom/xuehai/launcher/widget/AppOperateView$OperateCallback;)V", "dialog", "Landroid/app/Dialog;", "dismiss", "", "onCancel", "onClearEnd", "isClearCache", "", "onClearStart", "onClearUpdateProgress", "strProgress", "", "onDeleteEnd", "onDeleteStart", "show", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppOperateDialog implements AppOperateView.OperateCallback {
    private final AppOperateView appOperateView;
    private AppOperateView.OperateCallback callback;
    private final Dialog dialog;

    public AppOperateDialog(Context context, AppShortcut appShortcut) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appShortcut, "appShortcut");
        this.dialog = new Dialog(context, R.style.TransparentDialog);
        AppOperateView appOperateView = new AppOperateView(context, appShortcut, this);
        this.appOperateView = appOperateView;
        this.dialog.setContentView(appOperateView.getOperateView());
        final Window window = this.dialog.getWindow();
        if (window != null) {
            final int iAddLayoutFullScreen = ScreenUtils.INSTANCE.addLayoutFullScreen(window, true);
            window.getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
                @Override
                public final void onSystemUiVisibilityChange(int i) {
                    AppOperateDialog.m1475lambda1$lambda0(window, iAddLayoutFullScreen, i);
                }
            });
        }
    }

    private static final void m1475lambda1$lambda0(Window window, int i, int i2) {
        Intrinsics.checkNotNullParameter(window, "$window");
        window.getDecorView().setSystemUiVisibility(i);
    }

    public final void dismiss() {
        this.appOperateView.hideProgress();
        this.dialog.dismiss();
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

    public final void show() {
        this.appOperateView.hideProgress();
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
    }
}
