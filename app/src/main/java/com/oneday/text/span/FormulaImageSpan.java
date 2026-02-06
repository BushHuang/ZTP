package com.oneday.text.span;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oneday/text/span/FormulaImageSpan;", "Lcom/oneday/text/span/AlignCenterImageSpan;", "d", "Landroid/graphics/drawable/Drawable;", "source", "", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class FormulaImageSpan extends AlignCenterImageSpan {
    public FormulaImageSpan(Drawable drawable, String str) {
        super(drawable, str);
        Intrinsics.checkParameterIsNotNull(drawable, "d");
        Intrinsics.checkParameterIsNotNull(str, "source");
    }
}
