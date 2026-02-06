package com.xuehai.service.control;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
final class ControlRealTimeManager$sam$java_lang_Runnable$0 implements Runnable {
    private final Function0 function;

    ControlRealTimeManager$sam$java_lang_Runnable$0(Function0 function0) {
        this.function = function0;
    }

    @Override
    public final void run() {
        Intrinsics.checkExpressionValueIsNotNull(this.function.invoke(), "invoke(...)");
    }
}
