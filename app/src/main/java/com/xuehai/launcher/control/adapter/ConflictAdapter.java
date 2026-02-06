package com.xuehai.launcher.control.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.ControlResponseEntity;
import com.xuehai.launcher.control.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/control/adapter/ConflictAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/ControlResponseEntity$StuListBean;", "Lcom/xuehai/launcher/control/adapter/ConflictAdapter$ConflictViewHolder;", "context", "Landroid/content/Context;", "list", "", "(Landroid/content/Context;Ljava/util/List;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "", "onBindView", "", "holder", "value", "position", "ConflictViewHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ConflictAdapter extends BaseRecyclerAdapter<ControlResponseEntity.StuListBean, ConflictViewHolder> {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/control/adapter/ConflictAdapter$ConflictViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "dividerHorizontal", "getDividerHorizontal", "()Landroid/view/View;", "dividerVertical", "getDividerVertical", "tvStuName", "Landroid/widget/TextView;", "getTvStuName", "()Landroid/widget/TextView;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ConflictViewHolder extends RecyclerView.ViewHolder {
        private final View dividerHorizontal;
        private final View dividerVertical;
        private final TextView tvStuName;

        public ConflictViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R.id.tvStuName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.tvStuName)");
            this.tvStuName = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.dividerHorizontal);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.dividerHorizontal)");
            this.dividerHorizontal = viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.dividerVertical);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.dividerVertical)");
            this.dividerVertical = viewFindViewById3;
        }

        public final View getDividerHorizontal() {
            return this.dividerHorizontal;
        }

        public final View getDividerVertical() {
            return this.dividerVertical;
        }

        public final TextView getTvStuName() {
            return this.tvStuName;
        }
    }

    public ConflictAdapter(Context context, List<ControlResponseEntity.StuListBean> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override
    public ConflictViewHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new ConflictViewHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.control_item_conflict;
    }

    @Override
    public void onBindView(ConflictViewHolder holder, ControlResponseEntity.StuListBean value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getTvStuName().setText(value.getName());
        int i = position + 1;
        if (i % 3 == 0) {
            holder.getDividerVertical().setVisibility(4);
        } else {
            holder.getDividerVertical().setVisibility(0);
        }
        if (i > getLength() - 3) {
            holder.getDividerHorizontal().setVisibility(4);
        } else {
            holder.getDividerVertical().setVisibility(0);
        }
    }
}
