package com.xuehai.launcher.control.v2.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.ClassInfoEntity;
import com.xuehai.launcher.control.R;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\nR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/TabMoreAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/ClassInfoEntity;", "Lcom/xuehai/launcher/control/v2/adapter/TabMoreAdapter$TabMoreHolder;", "context", "Landroid/content/Context;", "data", "", "(Landroid/content/Context;Ljava/util/Collection;)V", "selectPos", "", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "onBindView", "", "holder", "value", "position", "setSelect", "TabMoreHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TabMoreAdapter extends BaseRecyclerAdapter<ClassInfoEntity, TabMoreHolder> {
    private int selectPos;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/TabMoreAdapter$TabMoreHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "tvClassName", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getTvClassName", "()Landroid/widget/TextView;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class TabMoreHolder extends RecyclerView.ViewHolder {
        private final TextView tvClassName;

        public TabMoreHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.tvClassName = (TextView) view.findViewById(R.id.tv_class_name);
        }

        public final TextView getTvClassName() {
            return this.tvClassName;
        }
    }

    public TabMoreAdapter(Context context, Collection<ClassInfoEntity> collection) {
        super(context, collection);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override
    public TabMoreHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new TabMoreHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_tab_class_more;
    }

    @Override
    public void onBindView(TabMoreHolder holder, ClassInfoEntity value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getTvClassName().setText(value.getTempClassName());
        holder.getTvClassName().setSelected(position == this.selectPos);
    }

    public final void setSelect(int position) {
        this.selectPos = position;
        notifyDataSetChanged();
    }
}
