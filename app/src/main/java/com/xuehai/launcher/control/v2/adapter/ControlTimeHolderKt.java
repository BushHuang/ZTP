package com.xuehai.launcher.control.v2.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xuehai.launcher.control.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001d\u0010\u0004\u001a\u0019\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"controlTimeHolder", "Lcom/xuehai/launcher/control/v2/adapter/ControlTimeHolder;", "view", "Landroid/view/ViewGroup;", "init", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "module-control_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ControlTimeHolderKt {
    public static final ControlTimeHolder controlTimeHolder(ViewGroup viewGroup, Function2<? super ControlTimeHolder, ? super ControlTimeHolder, Unit> function2) {
        Intrinsics.checkNotNullParameter(viewGroup, "view");
        Intrinsics.checkNotNullParameter(function2, "init");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.control_time_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(view.context).infla…l_time_item, view, false)");
        ControlTimeHolder controlTimeHolder = new ControlTimeHolder(viewInflate);
        function2.invoke(controlTimeHolder, controlTimeHolder);
        return controlTimeHolder;
    }
}
