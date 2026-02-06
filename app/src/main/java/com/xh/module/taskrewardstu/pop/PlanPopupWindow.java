package com.xh.module.taskrewardstu.pop;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.pop.BasePopupWindow;
import com.xh.module.taskrewardstu.modules.plan.http.res.KvItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/xh/module/taskrewardstu/pop/PlanPopupWindow;", "Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow;", "context", "Landroid/content/Context;", "planGoals", "", "Lcom/xh/module/taskrewardstu/modules/plan/http/res/KvItem;", "(Landroid/content/Context;Ljava/util/List;)V", "getPlanGoals", "()Ljava/util/List;", "onPopupWindowViewCreated", "", "contentView", "Landroid/view/View;", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class PlanPopupWindow extends BasePopupWindow {

    public static final Companion INSTANCE = new Companion(null);
    private final List<KvItem> planGoals;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/pop/PlanPopupWindow$Companion;", "", "()V", "of", "Lcom/xh/module/taskrewardstu/pop/PlanPopupWindow;", "context", "Landroid/content/Context;", "planGoals", "", "Lcom/xh/module/taskrewardstu/modules/plan/http/res/KvItem;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PlanPopupWindow of(Context context, List<KvItem> planGoals) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(planGoals, "planGoals");
            return new PlanPopupWindow(context, planGoals);
        }
    }

    public PlanPopupWindow(Context context, List<KvItem> list) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "planGoals");
        this.planGoals = list;
        setMLayoutId(R.layout.taskrewardstu_pop_plan);
    }

    public final List<KvItem> getPlanGoals() {
        return this.planGoals;
    }

    @Override
    public void onPopupWindowViewCreated(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        super.onPopupWindowViewCreated(contentView);
        RecyclerView recyclerView = (RecyclerView) contentView.findViewById(R.id.recycler_view);
        final int i = R.layout.taskrewardstu_item_pop_plan;
        final List<KvItem> list = this.planGoals;
        BaseQuickAdapter<KvItem, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<KvItem, BaseViewHolder>(i, list) {
            @Override
            protected void convert(BaseViewHolder holder, KvItem item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.setText(R.id.tvName, item.getKey());
                holder.setGone(R.id.doneState, !Intrinsics.areEqual("1", item.getValue()));
            }
        };
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(baseQuickAdapter);
    }
}
