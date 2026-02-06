package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.bean.TaskLabelInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0005J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u000f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseCategoryAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "checkTask", "(Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;)V", "getCheckTask", "()Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;", "setCheckTask", "changeCheckTask", "", "taskId", "convert", "holder", "item", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChooseCategoryAdapter extends BaseQuickAdapter<TaskLabelInfo, BaseViewHolder> {
    private TaskLabelInfo checkTask;

    public ChooseCategoryAdapter(TaskLabelInfo taskLabelInfo) {
        super(R.layout.taskrewardstu_item_choose_task_layout, null, 2, null);
        this.checkTask = taskLabelInfo;
    }

    public final void changeCheckTask(TaskLabelInfo taskId) {
        this.checkTask = taskId;
        notifyDataSetChanged();
    }

    @Override
    protected void convert(BaseViewHolder holder, TaskLabelInfo item) {
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        TextView textView = (TextView) holder.getView(R.id.item_tv_name);
        ImageView imageView = (ImageView) holder.getView(R.id.item_radio_btn);
        textView.setText(item == null ? null : item.getLabelName());
        TaskLabelInfo taskLabelInfo = this.checkTask;
        if (taskLabelInfo == null) {
            z = false;
        } else {
            if (Integer.valueOf(taskLabelInfo.getLabelId()).equals(item != null ? Integer.valueOf(item.getLabelId()) : null)) {
                z = true;
            }
        }
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        holder.setGone(R.id.tv_bottom_line, holder.getLayoutPosition() == getLength() - 1);
    }

    public final TaskLabelInfo getCheckTask() {
        return this.checkTask;
    }

    public final void setCheckTask(TaskLabelInfo taskLabelInfo) {
        this.checkTask = taskLabelInfo;
    }
}
