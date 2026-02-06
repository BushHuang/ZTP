package com.xuehai.launcher.common.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.zaze.utils.ZOnClickHelper;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004B\u0017\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J%\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0002\u0010\u001aRa\u0010\b\u001aI\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/common/adapter/ClickRecyclerAdapter;", "V", "H", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xuehai/launcher/common/adapter/DataRecyclerAdapter;", "list", "", "(Ljava/util/Collection;)V", "onItemClick", "Lkotlin/Function3;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "view", "", "position", "value", "", "getOnItemClick", "()Lkotlin/jvm/functions/Function3;", "setOnItemClick", "(Lkotlin/jvm/functions/Function3;)V", "onBindView", "holder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;)V", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class ClickRecyclerAdapter<V, H extends RecyclerView.ViewHolder> extends DataRecyclerAdapter<V, H> {
    private Function3<? super View, ? super Integer, ? super V, Unit> onItemClick;

    public ClickRecyclerAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ClickRecyclerAdapter(Collection<? extends V> collection) {
        super(collection);
    }

    public ClickRecyclerAdapter(Collection collection, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : collection);
    }

    private static final void m497onBindViewHolder$lambda0(ClickRecyclerAdapter clickRecyclerAdapter, int i, Object obj, View view) {
        Intrinsics.checkNotNullParameter(clickRecyclerAdapter, "this$0");
        Function3<? super View, ? super Integer, ? super V, Unit> function3 = clickRecyclerAdapter.onItemClick;
        if (function3 != null) {
            Intrinsics.checkNotNullExpressionValue(view, "it");
            function3.invoke(view, Integer.valueOf(i), obj);
        }
    }

    public final Function3<View, Integer, V, Unit> getOnItemClick() {
        return this.onItemClick;
    }

    public abstract void onBindView(H holder, int position, V value);

    @Override
    public void onBindViewHolder(H holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final V item = getItem(position);
        if (item == null) {
            return;
        }
        ZOnClickHelper.setOnClickListener(holder.itemView, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ClickRecyclerAdapter.m497onBindViewHolder$lambda0(this.f$0, position, item, view);
            }
        });
        onBindView(holder, position, item);
    }

    public final void setOnItemClick(Function3<? super View, ? super Integer, ? super V, Unit> function3) {
        this.onItemClick = function3;
    }
}
