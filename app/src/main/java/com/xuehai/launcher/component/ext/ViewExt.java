package com.xuehai.launcher.component.ext;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.databinding.BindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.util.RippleUtil;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0005*\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\bH\u0007J\u001d\u0010\t\u001a\u00020\u0004*\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/component/ext/ViewExt;", "", "()V", "setData", "", "V", "Landroidx/recyclerview/widget/RecyclerView;", "items", "", "setRippleColor", "Landroid/view/View;", "colorId", "", "(Landroid/view/View;Ljava/lang/Integer;)V", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ViewExt {
    public static final ViewExt INSTANCE = new ViewExt();

    private ViewExt() {
    }

    @BindingAdapter({"items"})
    @JvmStatic
    public static final <V> void setData(RecyclerView recyclerView, Collection<? extends V> collection) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter == null || !(recyclerView.getAdapter() instanceof BaseRecyclerAdapter)) {
            return;
        }
        ((BaseRecyclerAdapter) adapter).setDataList(collection);
    }

    @BindingAdapter({"rippleColor"})
    @JvmStatic
    public static final void setRippleColor(View view, Integer num) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int iIntValue = (num == null || num.intValue() <= 0) ? R.color.ripple_color_white : num.intValue();
        if (view instanceof CardView) {
            return;
        }
        RippleUtil.convertToRippleDrawable(view, iIntValue);
    }

    public static void setRippleColor$default(View view, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = 0;
        }
        setRippleColor(view, num);
    }
}
