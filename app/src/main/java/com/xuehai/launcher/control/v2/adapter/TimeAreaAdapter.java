package com.xuehai.launcher.control.v2.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.OnItemClickListener;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.data.TimeAreaBean;
import com.zaze.utils.ZOnClickHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u001c\u0010\u0014\u001a\u00020\u000e2\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u001c\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0012H\u0016J\u0016\u0010\u001b\u001a\u00020\u000e2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fJ\u0016\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/TimeAreaAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/xuehai/launcher/control/v2/adapter/TimeAreaAdapter$TimeAreaHolder;", "()V", "dataList", "", "Lcom/xuehai/launcher/control/v2/data/TimeAreaBean;", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "itemClickListener", "Lcom/xuehai/launcher/common/adapter/OnItemClickListener;", "appendData", "", "bean", "delData", "index", "", "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setOnItemClickListener", "updateData", "TimeAreaHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TimeAreaAdapter extends RecyclerView.Adapter<TimeAreaHolder> {
    private List<TimeAreaBean> dataList = new ArrayList();
    private OnItemClickListener<TimeAreaBean> itemClickListener;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/TimeAreaAdapter$TimeAreaHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/xuehai/launcher/control/v2/adapter/TimeAreaAdapter;Landroid/view/View;)V", "ivArea", "Landroid/widget/ImageView;", "iv_delete_rule", "getIv_delete_rule", "()Landroid/widget/ImageView;", "line_2", "getLine_2", "()Landroid/view/View;", "timeAreaText", "Landroid/widget/TextView;", "titleAreaText", "setData", "", "bean", "Lcom/xuehai/launcher/control/v2/data/TimeAreaBean;", "pos", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class TimeAreaHolder extends RecyclerView.ViewHolder {
        private final ImageView ivArea;
        private final ImageView iv_delete_rule;
        private final View line_2;
        final TimeAreaAdapter this$0;
        private final TextView timeAreaText;
        private final TextView titleAreaText;

        public TimeAreaHolder(TimeAreaAdapter timeAreaAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = timeAreaAdapter;
            View viewFindViewById = view.findViewById(R.id.tv_time_area);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.tv_time_area)");
            this.timeAreaText = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_pos);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.tv_pos)");
            this.titleAreaText = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.iv_skip);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.iv_skip)");
            this.ivArea = (ImageView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.iv_delete_rule);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "view.findViewById(R.id.iv_delete_rule)");
            this.iv_delete_rule = (ImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.line_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "view.findViewById(R.id.line_2)");
            this.line_2 = viewFindViewById5;
        }

        public final ImageView getIv_delete_rule() {
            return this.iv_delete_rule;
        }

        public final View getLine_2() {
            return this.line_2;
        }

        public final void setData(TimeAreaBean bean, int pos) {
            Intrinsics.checkNotNullParameter(bean, "bean");
            this.timeAreaText.setText(bean.getStartStr() + " - " + bean.getOverStr());
            this.titleAreaText.setText("时段" + (pos + 1));
        }
    }

    private static final void m756onBindViewHolder$lambda0(TimeAreaAdapter timeAreaAdapter, int i, View view) {
        Intrinsics.checkNotNullParameter(timeAreaAdapter, "this$0");
        OnItemClickListener<TimeAreaBean> onItemClickListener = timeAreaAdapter.itemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(view, timeAreaAdapter.dataList.get(i), i);
        }
    }

    private static final void m757onBindViewHolder$lambda1(TimeAreaAdapter timeAreaAdapter, int i, View view) {
        Intrinsics.checkNotNullParameter(timeAreaAdapter, "this$0");
        OnItemClickListener<TimeAreaBean> onItemClickListener = timeAreaAdapter.itemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(view, timeAreaAdapter.dataList.get(i), i);
        }
    }

    public final void appendData(TimeAreaBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.dataList.add(bean);
        notifyDataSetChanged();
    }

    public final void delData(int index) {
        if (index >= this.dataList.size()) {
            return;
        }
        this.dataList.remove(index);
        notifyDataSetChanged();
    }

    public final List<TimeAreaBean> getDataList() {
        return this.dataList;
    }

    @Override
    public int getItemCount() {
        return this.dataList.size();
    }

    @Override
    public void onBindViewHolder(TimeAreaHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.setData(this.dataList.get(position), position);
        ZOnClickHelper.setOnClickListener(holder.itemView, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TimeAreaAdapter.m756onBindViewHolder$lambda0(this.f$0, position, view);
            }
        });
        ZOnClickHelper.setOnClickListener(holder.getIv_delete_rule(), new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TimeAreaAdapter.m757onBindViewHolder$lambda1(this.f$0, position, view);
            }
        });
        ViewExtKt.showView(holder.getLine_2(), Boolean.valueOf(position != getItemCount() - 1));
    }

    @Override
    public TimeAreaHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_time_area, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…time_area, parent, false)");
        return new TimeAreaHolder(this, viewInflate);
    }

    public final void setDataList(List<TimeAreaBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dataList = list;
    }

    public final void setOnItemClickListener(OnItemClickListener<TimeAreaBean> itemClickListener) {
        this.itemClickListener = itemClickListener;
    }

    public final void updateData(TimeAreaBean bean, int index) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.dataList.set(index, bean);
        notifyDataSetChanged();
    }
}
