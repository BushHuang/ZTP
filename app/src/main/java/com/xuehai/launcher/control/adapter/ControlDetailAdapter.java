package com.xuehai.launcher.control.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xh.view.util.DisplayUtil;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.ControlDetailEntity;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.conflict.ConflictViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001a\u001bB'\b\u0016\u0012\u001e\u0010\u0003\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u00050\u0004¢\u0006\u0002\u0010\bB\u0005¢\u0006\u0002\u0010\tJ\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\u0018\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000eH\u0016J(\u0010\u0019\u001a\u00020\u00132 \u0010\u0003\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0005\u0018\u00010\u0004R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/control/adapter/ControlDetailAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "list", "", "", "", "Lcom/xuehai/launcher/common/data/entity/ControlDetailEntity$FullPeriodsBean;", "(Ljava/util/List;)V", "()V", "datas", "", "", "firstPositionList", "", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "", "holder", "onCreateViewHolder", "p0", "Landroid/view/ViewGroup;", "p1", "setDatas", "ControlDetailViewHolder", "ControlDetailViewHolder2", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlDetailAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final List<Object> datas;
    private final List<Integer> firstPositionList;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/control/adapter/ControlDetailAdapter$ControlDetailViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "tvControlSection", "Landroid/widget/TextView;", "getTvControlSection", "()Landroid/widget/TextView;", "tvControlStatus", "getTvControlStatus", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ControlDetailViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvControlSection;
        private final TextView tvControlStatus;

        public ControlDetailViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R.id.tvControlSection);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.tvControlSection)");
            this.tvControlSection = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tvControlStatus);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.tvControlStatus)");
            this.tvControlStatus = (TextView) viewFindViewById2;
        }

        public final TextView getTvControlSection() {
            return this.tvControlSection;
        }

        public final TextView getTvControlStatus() {
            return this.tvControlStatus;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/control/adapter/ControlDetailAdapter$ControlDetailViewHolder2;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "tvClassName", "Landroid/widget/TextView;", "getTvClassName", "()Landroid/widget/TextView;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ControlDetailViewHolder2 extends RecyclerView.ViewHolder {
        private final TextView tvClassName;

        public ControlDetailViewHolder2(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R.id.controlMoreClassTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.controlMoreClassTv)");
            this.tvClassName = (TextView) viewFindViewById;
        }

        public final TextView getTvClassName() {
            return this.tvClassName;
        }
    }

    public ControlDetailAdapter() {
        this.firstPositionList = new ArrayList();
        this.datas = new ArrayList();
    }

    public ControlDetailAdapter(List<? extends Map.Entry<String, ? extends List<? extends ControlDetailEntity.FullPeriodsBean>>> list) {
        this();
        Intrinsics.checkNotNullParameter(list, "list");
        setDatas(list);
    }

    @Override
    public int getLength() {
        return this.datas.size();
    }

    @Override
    public int getItemViewType(int position) {
        return this.datas.get(position) instanceof ControlDetailEntity.FullPeriodsBean ? 1 : 2;
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.datas.get(position);
        if (!(holder instanceof ControlDetailViewHolder)) {
            if ((holder instanceof ControlDetailViewHolder2) && (obj instanceof String)) {
                ((ControlDetailViewHolder2) holder).getTvClassName().setText((CharSequence) obj);
                return;
            }
            return;
        }
        if (obj instanceof ControlDetailEntity.FullPeriodsBean) {
            ControlDetailViewHolder controlDetailViewHolder = (ControlDetailViewHolder) holder;
            ControlDetailEntity.FullPeriodsBean fullPeriodsBean = (ControlDetailEntity.FullPeriodsBean) obj;
            controlDetailViewHolder.getTvControlSection().setText(ConflictViewModel.INSTANCE.getTimeRegion(fullPeriodsBean.getBeginTime(), fullPeriodsBean.getEndTime()));
            controlDetailViewHolder.getTvControlStatus().setText(fullPeriodsBean.getStatus() == 1 ? "管控开启" : "管控关闭");
            if (position == getLength() - 1 || (position < getLength() - 1 && getItemViewType(position + 1) == 2)) {
                controlDetailViewHolder.getTvControlSection().setPadding(0, 0, 0, DisplayUtil.dp2px(BaseApplication.INSTANCE.getInstance(), 12.0f));
            } else {
                controlDetailViewHolder.getTvControlSection().setPadding(0, 0, 0, 0);
            }
        }
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        if (p1 == 1) {
            View viewInflate = LayoutInflater.from(p0.getContext()).inflate(R.layout.control_detail_item, p0, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(p0.context).inflate…l_detail_item, p0, false)");
            return new ControlDetailViewHolder(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(p0.getContext()).inflate(R.layout.control_detail_item2, p0, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(p0.context).inflate…_detail_item2, p0, false)");
        return new ControlDetailViewHolder2(viewInflate2);
    }

    public final void setDatas(List<? extends Map.Entry<String, ? extends List<? extends ControlDetailEntity.FullPeriodsBean>>> list) {
        if (list == null) {
            list = new ArrayList();
        }
        this.datas.clear();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            this.datas.add(entry.getKey());
            this.datas.addAll((Collection) entry.getValue());
        }
        notifyDataSetChanged();
    }
}
