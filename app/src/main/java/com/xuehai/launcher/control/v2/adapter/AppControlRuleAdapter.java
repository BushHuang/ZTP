package com.xuehai.launcher.control.v2.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.data.entity.AppDetailBean;
import com.xuehai.launcher.control.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0016R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/AppControlRuleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "()V", "dataList", "", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean$Configs;", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "isOpenControl", "", "()Z", "setOpenControl", "(Z)V", "isShowSkip", "setShowSkip", "clear", "", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "ControlRuleHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppControlRuleAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<AppDetailBean.Configs> dataList = new ArrayList();
    private boolean isOpenControl = true;
    private boolean isShowSkip;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/AppControlRuleAdapter$ControlRuleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "dateInfo", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "forbidTime", "itemLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ivToDetail", "Landroid/widget/ImageView;", "setContentData", "", "bean", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean$Configs;", "isOpenControl", "", "isShowSkip", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ControlRuleHolder extends RecyclerView.ViewHolder {
        private final TextView dateInfo;
        private final TextView forbidTime;
        private final ConstraintLayout itemLayout;
        private final ImageView ivToDetail;

        public ControlRuleHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.dateInfo = (TextView) view.findViewById(R.id.tv_date_info);
            this.forbidTime = (TextView) view.findViewById(R.id.tv_forbid_time);
            this.ivToDetail = (ImageView) view.findViewById(R.id.iv_rule_detail);
            this.itemLayout = (ConstraintLayout) view.findViewById(R.id.cl_layout);
        }

        public final void setContentData(AppDetailBean.Configs bean, boolean isOpenControl, boolean isShowSkip) {
            Intrinsics.checkNotNullParameter(bean, "bean");
            this.dateInfo.setText(bean.getWeekText());
            this.forbidTime.setText(bean.getForbidText());
            Context context = this.itemView.getContext();
            this.ivToDetail.setVisibility(isShowSkip ? 0 : 8);
            this.itemView.setBackground(!isShowSkip ? null : ContextCompat.getDrawable(context, R.drawable.ripple_item));
            if (isOpenControl) {
                this.dateInfo.setTextColor(ContextCompat.getColor(context, R.color.black));
                this.forbidTime.setTextColor(ContextCompat.getColor(context, R.color.black_opaque_60));
            } else {
                this.dateInfo.setTextColor(Color.parseColor("#BBBBBB"));
                this.forbidTime.setTextColor(Color.parseColor("#BBBBBB"));
            }
        }
    }

    public final void clear() {
        this.dataList.clear();
        notifyDataSetChanged();
    }

    public final List<AppDetailBean.Configs> getDataList() {
        return this.dataList;
    }

    @Override
    public int getItemCount() {
        return this.dataList.size();
    }

    public final boolean getIsOpenControl() {
        return this.isOpenControl;
    }

    public final boolean getIsShowSkip() {
        return this.isShowSkip;
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ControlRuleHolder) {
            ((ControlRuleHolder) holder).setContentData(this.dataList.get(position), this.isOpenControl, this.isShowSkip);
        }
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rule, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…item_rule, parent, false)");
        return new ControlRuleHolder(viewInflate);
    }

    public final void setDataList(List<AppDetailBean.Configs> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dataList = list;
    }

    public final void setOpenControl(boolean z) {
        this.isOpenControl = z;
    }

    public final void setShowSkip(boolean z) {
        this.isShowSkip = z;
    }
}
