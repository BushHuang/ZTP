package com.xh.module.taskrewardstu.modules.usertask.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/adapter/MyTaskChildAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MyTaskChildAdapter extends BaseQuickAdapter<UserTaskBean, BaseViewHolder> {
    public MyTaskChildAdapter() {
        super(R.layout.taskrewardstu_user_task_item_layout, null, 2, 0 == true ? 1 : 0);
    }

    @Override
    protected void convert(BaseViewHolder holder, UserTaskBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((TextView) holder.getView(R.id.item_tv_task_name)).setText(item == null ? null : item.getTaskName());
        holder.setText(R.id.item_star_num, Intrinsics.stringPlus("x", item != null ? Integer.valueOf(item.getRewardStar()) : null));
    }
}
