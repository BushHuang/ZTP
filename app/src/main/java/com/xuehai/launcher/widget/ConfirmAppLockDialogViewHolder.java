package com.xuehai.launcher.widget;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.xh.xhcore.common.util.DensityUtil;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.common.widget.dialog.DialogViewHolder;
import com.xuehai.launcher.component.ext.ViewExt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010\n¢\u0006\u0002\u0010\fJ\u0012\u0010\u0013\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u001a\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010\u001c\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/widget/ConfirmAppLockDialogViewHolder;", "Lcom/xuehai/launcher/common/widget/dialog/DialogViewHolder;", "builder", "Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;", "canLockAlways", "", "cancelListener", "Lkotlin/Function0;", "", "changeListener", "Lkotlin/Function1;", "", "(Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "appLockAlwaysRoot", "Landroid/view/View;", "appLockDefRoot", "cancelAppLockTv", "Landroid/widget/TextView;", "disableAppLockTv", "measure", "dialog", "Landroid/app/Dialog;", "onCreateDialog", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ConfirmAppLockDialogViewHolder extends DialogViewHolder {
    private View appLockAlwaysRoot;
    private View appLockDefRoot;
    private boolean canLockAlways;
    private TextView cancelAppLockTv;
    private Function0<Unit> cancelListener;
    private Function1<? super Integer, Unit> changeListener;
    private TextView disableAppLockTv;

    public ConfirmAppLockDialogViewHolder(DialogProvider.Builder builder, boolean z, Function0<Unit> function0, Function1<? super Integer, Unit> function1) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.canLockAlways = z;
        this.cancelListener = function0;
        this.changeListener = function1;
    }

    public ConfirmAppLockDialogViewHolder(DialogProvider.Builder builder, boolean z, Function0 function0, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder, z, (i & 4) != 0 ? null : function0, (i & 8) != 0 ? null : function1);
    }

    @Override
    public void measure(Dialog dialog) {
        Window window;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, DensityUtil.dp2px(320.0f));
    }

    @Override
    public void onCreateDialog(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCreateDialog(dialog);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setGravity(80);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.dialog_confirm_app_lock, container, false);
        this.disableAppLockTv = (TextView) viewInflate.findViewById(R.id.disableAppLockTv);
        this.appLockDefRoot = viewInflate.findViewById(R.id.appLockDefRoot);
        this.appLockAlwaysRoot = viewInflate.findViewById(R.id.appLockAlwaysRoot);
        this.cancelAppLockTv = (TextView) viewInflate.findViewById(R.id.cancelAppLockTv);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        return viewInflate;
    }

    @Override
    public void onViewCreated(final Dialog dialog) {
        TextView textView = this.cancelAppLockTv;
        if (textView != null) {
            ViewExt.setRippleColor$default(textView, null, 1, null);
        }
        TextView textView2 = this.cancelAppLockTv;
        if (textView2 != null) {
            ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    Dialog dialog2 = dialog;
                    if (dialog2 != null && dialog2.isShowing()) {
                        dialog.dismiss();
                    }
                    Function0 function0 = this.cancelListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
        TextView textView3 = this.disableAppLockTv;
        if (textView3 != null) {
            ViewExt.setRippleColor$default(textView3, null, 1, null);
        }
        TextView textView4 = this.disableAppLockTv;
        if (textView4 != null) {
            ViewExtKt.onClick(textView4, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    Dialog dialog2 = dialog;
                    if (dialog2 != null && dialog2.isShowing()) {
                        dialog.dismiss();
                    }
                    Function1 function1 = this.changeListener;
                    if (function1 != null) {
                        function1.invoke(0);
                    }
                }
            });
        }
        View view = this.appLockDefRoot;
        if (view != null) {
            ViewExt.setRippleColor$default(view, null, 1, null);
        }
        View view2 = this.appLockDefRoot;
        if (view2 != null) {
            ViewExtKt.onClick(view2, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view3) {
                    invoke2(view3);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view3) {
                    Intrinsics.checkNotNullParameter(view3, "it");
                    Dialog dialog2 = dialog;
                    boolean z = false;
                    if (dialog2 != null && dialog2.isShowing()) {
                        z = true;
                    }
                    if (z) {
                        dialog.dismiss();
                    }
                    Function1 function1 = this.changeListener;
                    if (function1 != null) {
                        function1.invoke(1);
                    }
                }
            });
        }
        if (this.canLockAlways) {
            View view3 = this.appLockAlwaysRoot;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        } else {
            View view4 = this.appLockAlwaysRoot;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        View view5 = this.appLockAlwaysRoot;
        if (view5 != null) {
            ViewExt.setRippleColor$default(view5, null, 1, null);
        }
        View view6 = this.appLockAlwaysRoot;
        if (view6 != null) {
            ViewExtKt.onClick(view6, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view7) {
                    invoke2(view7);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view7) {
                    Intrinsics.checkNotNullParameter(view7, "it");
                    Dialog dialog2 = dialog;
                    if (dialog2 != null && dialog2.isShowing()) {
                        dialog.dismiss();
                    }
                    Function1 function1 = this.changeListener;
                    if (function1 != null) {
                        function1.invoke(2);
                    }
                }
            });
        }
    }
}
