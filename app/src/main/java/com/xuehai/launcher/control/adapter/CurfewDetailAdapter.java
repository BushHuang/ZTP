package com.xuehai.launcher.control.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.ControlDetailEntity;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.conflict.ConflictViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/control/adapter/CurfewDetailAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/ControlDetailEntity$FullCurfewsBean;", "Lcom/xuehai/launcher/control/adapter/CurfewDetailAdapter$CurfewDetailViewHolder;", "context", "Landroid/content/Context;", "list", "", "(Landroid/content/Context;Ljava/util/List;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "", "onBindView", "", "holder", "value", "position", "CurfewDetailViewHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CurfewDetailAdapter extends BaseRecyclerAdapter<ControlDetailEntity.FullCurfewsBean, CurfewDetailViewHolder> {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/control/adapter/CurfewDetailAdapter$CurfewDetailViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "tvClassName", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getTvClassName", "()Landroid/widget/TextView;", "tvTime", "getTvTime", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class CurfewDetailViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvClassName;
        private final TextView tvTime;

        public CurfewDetailViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.tvClassName = (TextView) view.findViewById(R.id.controlMoreClassTv);
            this.tvTime = (TextView) view.findViewById(R.id.tvTime);
        }

        public final TextView getTvClassName() {
            return this.tvClassName;
        }

        public final TextView getTvTime() {
            return this.tvTime;
        }
    }

    public CurfewDetailAdapter(Context context, List<? extends ControlDetailEntity.FullCurfewsBean> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override
    public CurfewDetailViewHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new CurfewDetailViewHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.control_item_curfew_detail;
    }

    @Override
    public void onBindView(CurfewDetailViewHolder holder, ControlDetailEntity.FullCurfewsBean value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getTvClassName().setText(value.getClassName());
        holder.getTvTime().setText(ConflictViewModel.INSTANCE.getTimeRegion(value.getBeginTime(), value.getEndTime()));
    }
}
