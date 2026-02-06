package com.xh.response.libcommon.extension;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u00042!\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u0006\u001a\u001a\u0010\u000b\u001a\u00020\u0007*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\n\u001a\u00020\u0007¨\u0006\f"}, d2 = {"checkPositionContinue", "", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "viewHolder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "block", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "position", "getNotifyItemPosition", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class BaseQuickAdapterExtKt {
    public static final void checkPositionContinue(BaseQuickAdapter<?, ?> baseQuickAdapter, BaseViewHolder baseViewHolder, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<this>");
        Intrinsics.checkNotNullParameter(baseViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(function1, "block");
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition != -1) {
            function1.invoke(Integer.valueOf(bindingAdapterPosition - baseQuickAdapter.getHeaderLayoutCount()));
        }
    }

    public static final int getNotifyItemPosition(BaseQuickAdapter<?, ?> baseQuickAdapter, int i) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<this>");
        return baseQuickAdapter.hasHeaderLayout() ? i + baseQuickAdapter.getHeaderLayoutCount() : i;
    }
}
