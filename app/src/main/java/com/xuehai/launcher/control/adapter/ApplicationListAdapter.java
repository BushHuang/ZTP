package com.xuehai.launcher.control.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.control.R;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u001fB'\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000bH\u0016J,\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00042\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u001a\u001a\u00020\u000bH\u0016J,\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u001a\u001a\u00020\u000bH\u0014J\u001c\u0010\u001d\u001a\u00020\u000e2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R4\u0010\f\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/xuehai/launcher/control/adapter/ApplicationListAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "", "", "Lcom/xuehai/launcher/control/adapter/ApplicationListAdapter$ApplicationListViewHolder;", "context", "Landroid/content/Context;", "list", "", "(Landroid/content/Context;Ljava/util/List;)V", "choiceIndex", "", "onChoiceListener", "Lkotlin/Function1;", "", "getOnChoiceListener", "()Lkotlin/jvm/functions/Function1;", "setOnChoiceListener", "(Lkotlin/jvm/functions/Function1;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "onBindView", "holder", "value", "position", "onItemClickListener", "v", "setChoice", "data", "ApplicationListViewHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApplicationListAdapter extends BaseRecyclerAdapter<Map.Entry<? extends String, ? extends String>, ApplicationListViewHolder> {
    private int choiceIndex;
    private Function1<? super Map.Entry<String, String>, Unit> onChoiceListener;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/control/adapter/ApplicationListAdapter$ApplicationListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "tvAppName", "Landroid/widget/TextView;", "getTvAppName", "()Landroid/widget/TextView;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ApplicationListViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvAppName;

        public ApplicationListViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R.id.tvAppName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.tvAppName)");
            this.tvAppName = (TextView) viewFindViewById;
        }

        public final TextView getTvAppName() {
            return this.tvAppName;
        }
    }

    public ApplicationListAdapter(Context context, List<? extends Map.Entry<String, String>> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        this.choiceIndex = -1;
    }

    @Override
    public ApplicationListViewHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new ApplicationListViewHolder(convertView);
    }

    public final Function1<Map.Entry<String, String>, Unit> getOnChoiceListener() {
        return this.onChoiceListener;
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.control_item_application_name;
    }

    @Override
    public void onBindView(RecyclerView.ViewHolder viewHolder, Map.Entry<? extends String, ? extends String> entry, int i) {
        onBindView((ApplicationListViewHolder) viewHolder, (Map.Entry<String, String>) entry, i);
    }

    public void onBindView(ApplicationListViewHolder holder, Map.Entry<String, String> value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getTvAppName().setText(value.getValue());
        holder.getTvAppName().setSelected(position == this.choiceIndex);
    }

    @Override
    public void onItemClickListener(View view, Map.Entry<? extends String, ? extends String> entry, int i) {
        onItemClickListener2(view, (Map.Entry<String, String>) entry, i);
    }

    protected void onItemClickListener2(View v, Map.Entry<String, String> value, int position) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = this.choiceIndex;
        if (position != i) {
            this.choiceIndex = position;
            notifyItemChanged(i);
            notifyItemChanged(position);
            Function1<? super Map.Entry<String, String>, Unit> function1 = this.onChoiceListener;
            if (function1 != null) {
                function1.invoke(value);
            }
        }
        super.onItemClickListener(v, (View) value, position);
    }

    public final void setChoice(Map.Entry<String, String> data) {
        int i = this.choiceIndex;
        this.choiceIndex = getDataList().indexOf(data);
        notifyItemChanged(i);
        notifyItemChanged(this.choiceIndex);
    }

    public final void setOnChoiceListener(Function1<? super Map.Entry<String, String>, Unit> function1) {
        this.onChoiceListener = function1;
    }
}
