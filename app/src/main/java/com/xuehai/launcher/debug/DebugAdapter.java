package com.xuehai.launcher.debug;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.R;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/debug/DebugAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/debug/DebugBean;", "Lcom/xuehai/launcher/debug/DebugAdapter$DebugHolder;", "context", "Landroid/content/Context;", "data", "", "(Landroid/content/Context;Ljava/util/Collection;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "", "onBindView", "", "holder", "value", "position", "DebugHolder", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DebugAdapter extends BaseRecyclerAdapter<DebugBean, DebugHolder> {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/debug/DebugAdapter$DebugHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "debugItemContent", "Landroid/widget/TextView;", "getDebugItemContent", "()Landroid/widget/TextView;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class DebugHolder extends RecyclerView.ViewHolder {
        private final TextView debugItemContent;

        public DebugHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.debugItemContent);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.debugItemContent)");
            this.debugItemContent = (TextView) viewFindViewById;
        }

        public final TextView getDebugItemContent() {
            return this.debugItemContent;
        }
    }

    public DebugAdapter(Context context, Collection<DebugBean> collection) {
        super(context, collection);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private static final void m963onBindView$lambda0(DebugBean debugBean, View view) {
        Intrinsics.checkNotNullParameter(debugBean, "$value");
        MyLog.i("[Lc]::Debug", debugBean.getName() + " start");
        Function1<View, Unit> click = debugBean.getClick();
        Intrinsics.checkNotNullExpressionValue(view, "it");
        click.invoke(view);
        MyLog.i("[Lc]::Debug", debugBean.getName() + " end");
    }

    @Override
    public DebugHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new DebugHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.debug_item;
    }

    @Override
    public void onBindView(DebugHolder holder, final DebugBean value, int position) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getDebugItemContent().setText((position + 1) + ": " + value.getName());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DebugAdapter.m963onBindView$lambda0(value, view);
            }
        });
        int[] intArray = getContext().getResources().getIntArray(R.array.debug_colors);
        Intrinsics.checkNotNullExpressionValue(intArray, "context.resources.getInt…ray(R.array.debug_colors)");
        holder.itemView.setBackgroundColor(intArray[value.getType() % intArray.length]);
    }
}
