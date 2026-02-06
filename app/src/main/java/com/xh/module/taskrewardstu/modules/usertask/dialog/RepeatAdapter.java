package com.xh.module.taskrewardstu.modules.usertask.dialog;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¨\u0006\u000b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/RepeatAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/RepeatBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "listData", "", "(Ljava/util/List;)V", "convert", "", "holder", "item", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RepeatAdapter extends BaseQuickAdapter<RepeatBean, BaseViewHolder> {
    public RepeatAdapter(List<RepeatBean> list) {
        super(R.layout.taskrewardstu_item_repeat_layout, list);
        Intrinsics.checkNotNullParameter(list, "listData");
    }

    @Override
    protected void convert(BaseViewHolder holder, RepeatBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ((FontAdjustTextView) holder.getView(R.id.item_tv_name)).setText(item.getText());
        ((FontAdjustTextView) holder.getView(R.id.item_tv_tip)).setText(item.getTip());
        holder.setGone(R.id.item_line, holder.getLayoutPosition() == getLength() - 1);
    }
}
