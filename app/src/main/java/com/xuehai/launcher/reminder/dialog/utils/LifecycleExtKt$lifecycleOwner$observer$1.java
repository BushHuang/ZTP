package com.xuehai.launcher.reminder.dialog.utils;

import com.xuehai.launcher.reminder.dialog.MaterialDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
class LifecycleExtKt$lifecycleOwner$observer$1 extends FunctionReferenceImpl implements Function0<Unit> {
    LifecycleExtKt$lifecycleOwner$observer$1(Object obj) {
        super(0, obj, MaterialDialog.class, "dismiss", "dismiss()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((MaterialDialog) this.receiver).dismiss();
    }
}
