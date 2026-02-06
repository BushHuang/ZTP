package com.xuehai.launcher.control.v2.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.RecordContentBean;
import com.xuehai.launcher.control.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/ModifyRecordAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/RecordContentBean;", "Lcom/xuehai/launcher/control/v2/adapter/ModifyRecordAdapter$ModifyRecordHolder;", "context", "Landroid/content/Context;", "data", "", "(Landroid/content/Context;Ljava/util/List;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "", "onBindView", "", "holder", "value", "position", "ModifyRecordHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ModifyRecordAdapter extends BaseRecyclerAdapter<RecordContentBean, ModifyRecordHolder> {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/ModifyRecordAdapter$ModifyRecordHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "line1", "getLine1", "()Landroid/view/View;", "tvContent", "Landroid/widget/TextView;", "getTvContent", "()Landroid/widget/TextView;", "tvTime", "getTvTime", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ModifyRecordHolder extends RecyclerView.ViewHolder {
        private final View line1;
        private final TextView tvContent;
        private final TextView tvTime;

        public ModifyRecordHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.line_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.line_1)");
            this.line1 = viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.tv_time)");
            this.tvTime = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tv_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.tv_content)");
            this.tvContent = (TextView) viewFindViewById3;
        }

        public final View getLine1() {
            return this.line1;
        }

        public final TextView getTvContent() {
            return this.tvContent;
        }

        public final TextView getTvTime() {
            return this.tvTime;
        }
    }

    public ModifyRecordAdapter(Context context, List<RecordContentBean> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public ModifyRecordAdapter(Context context, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : list);
    }

    @Override
    public ModifyRecordHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new ModifyRecordHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_modify_record;
    }

    @Override
    public void onBindView(ModifyRecordHolder holder, RecordContentBean value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        if (position == 0) {
            holder.getLine1().setVisibility(4);
        } else {
            holder.getLine1().setVisibility(0);
        }
        holder.getTvTime().setText(value.getDateTime());
        TextView tvContent = holder.getTvContent();
        String traceDisplayContentString = value.getTraceDisplayContentString();
        if (traceDisplayContentString == null) {
            traceDisplayContentString = "";
        }
        tvContent.setText(traceDisplayContentString);
    }
}
