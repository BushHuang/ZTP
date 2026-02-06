package com.xh.module.taskrewardstu.modules.usertask.adapter;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/adapter/StandardTaskChildAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "checkTaskBeans", "", "(Ljava/util/List;)V", "convert", "", "holder", "item", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StandardTaskChildAdapter extends BaseQuickAdapter<UserTaskBean, BaseViewHolder> {
    private final List<UserTaskBean> checkTaskBeans;

    public StandardTaskChildAdapter(List<UserTaskBean> list) {
        super(R.layout.taskrewardstu_standard_task_item_layout, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(list, "checkTaskBeans");
        this.checkTaskBeans = list;
    }

    @Override
    protected void convert(BaseViewHolder holder, UserTaskBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((TextView) holder.getView(R.id.item_tv_task_name)).setText(item == null ? null : item.getTaskName());
        holder.setText(R.id.item_star_num, Intrinsics.stringPlus("x", item != null ? Integer.valueOf(item.getRewardStar()) : null));
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.item_root_view);
        boolean zContains = this.checkTaskBeans.contains(item);
        constraintLayout.setSelected(zContains);
        holder.setGone(R.id.item_iv_check, !zContains);
    }
}
