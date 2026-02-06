package com.xuehai.launcher.control.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.control.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\nH\u0016J \u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\nH\u0014J\u0010\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/control/adapter/ChoiceClassAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "Lcom/xuehai/launcher/control/adapter/ChoiceClassAdapter$ChoiceClassViewHolder;", "context", "Landroid/content/Context;", "datas", "", "(Landroid/content/Context;Ljava/util/List;)V", "choicedItem", "", "getChoicedItem", "()I", "setChoicedItem", "(I)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "onBindView", "", "holder", "value", "position", "onItemClickListener", "v", "tryToSetChoice", "item", "ChoiceClassViewHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChoiceClassAdapter extends BaseRecyclerAdapter<ClassEntity, ChoiceClassViewHolder> {
    private int choicedItem;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/control/adapter/ChoiceClassAdapter$ChoiceClassViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "tvClassName", "Landroid/widget/TextView;", "getTvClassName", "()Landroid/widget/TextView;", "viewDivider", "getViewDivider", "()Landroid/view/View;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ChoiceClassViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvClassName;
        private final View viewDivider;

        public ChoiceClassViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R.id.controlMoreClassTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.controlMoreClassTv)");
            this.tvClassName = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.controlMoreClassDivider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.controlMoreClassDivider)");
            this.viewDivider = viewFindViewById2;
        }

        public final TextView getTvClassName() {
            return this.tvClassName;
        }

        public final View getViewDivider() {
            return this.viewDivider;
        }
    }

    public ChoiceClassAdapter(Context context, List<? extends ClassEntity> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "datas");
        this.choicedItem = -1;
    }

    @Override
    public ChoiceClassViewHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new ChoiceClassViewHolder(convertView);
    }

    public final int getChoicedItem() {
        return this.choicedItem;
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.control_item_item;
    }

    @Override
    public void onBindView(ChoiceClassViewHolder holder, ClassEntity value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getTvClassName().setText(value.getClassName());
        holder.getTvClassName().setSelected(this.choicedItem == position);
        if (position == getDataList().size() - 1) {
            holder.getViewDivider().setVisibility(8);
        } else {
            holder.getViewDivider().setVisibility(0);
        }
    }

    @Override
    protected void onItemClickListener(View v, ClassEntity value, int position) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = this.choicedItem;
        if (i != position) {
            notifyItemChanged(i);
            notifyItemChanged(position);
            this.choicedItem = position;
        }
        super.onItemClickListener(v, (View) value, position);
    }

    public final void setChoicedItem(int i) {
        this.choicedItem = i;
    }

    public final void tryToSetChoice(ClassEntity item) {
        if (item == null) {
            return;
        }
        this.choicedItem = getDataList().indexOf(item);
    }
}
