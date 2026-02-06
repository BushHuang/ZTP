package com.xh.module.taskrewardstu.modules.quality.dialog;

import android.app.Dialog;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/CustomDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "themeResId", "", "cancelBlock", "Lkotlin/Function0;", "", "(Landroid/content/Context;ILkotlin/jvm/functions/Function0;)V", "cancel", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CustomDialog extends Dialog {
    private final Function0<Boolean> cancelBlock;

    public CustomDialog(Context context, int i, Function0<Boolean> function0) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cancelBlock = function0;
    }

    public CustomDialog(Context context, int i, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : function0);
    }

    @Override
    public void cancel() {
        Function0<Boolean> function0 = this.cancelBlock;
        if (function0 == null || function0.invoke().booleanValue()) {
            super.cancel();
        }
    }
}
