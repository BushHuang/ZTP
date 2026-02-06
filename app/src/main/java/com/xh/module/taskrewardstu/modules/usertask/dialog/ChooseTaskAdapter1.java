package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.response.libcommon.extension.ViewExtendKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0005J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0007J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u000f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseTaskAdapter1;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "checkTask", "(Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;)V", "getCheckTask", "()Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "setCheckTask", "changeCheckTask", "", "taskId", "convert", "holder", "item", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChooseTaskAdapter1 extends BaseMultiItemQuickAdapter<UserTaskBean, BaseViewHolder> {
    private UserTaskBean checkTask;

    public ChooseTaskAdapter1(UserTaskBean userTaskBean) {
        super(null, 1, null);
        this.checkTask = userTaskBean;
        addItemType(0, R.layout.taskrewardstu_item_dialog_user_task_header);
        addItemType(1, R.layout.taskrewardstu_item_dialog_user_task);
    }

    public final void changeCheckTask(UserTaskBean taskId) {
        this.checkTask = taskId;
        notifyDataSetChanged();
    }

    @Override
    protected void convert(BaseViewHolder holder, UserTaskBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int itemViewType = holder.getItemViewType();
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                return;
            }
            ((TextView) holder.getView(R.id.item_tv_task_name)).setText(item.getTaskName());
            holder.setText(R.id.item_star_num, Intrinsics.stringPlus("x", Integer.valueOf(item.getRewardStar())));
            ImageView imageView = (ImageView) holder.getView(R.id.iv_state);
            UserTaskBean userTaskBean = this.checkTask;
            imageView.setSelected(StringsKt.equals$default(userTaskBean == null ? null : userTaskBean.getTaskId(), item.getTaskId(), false, 2, null));
            return;
        }
        ((TextView) holder.getView(R.id.item_category_name)).setText(item.getTaskName());
        if (holder.getLayoutPosition() != 0) {
            ViewExtendKt.visible(holder.getView(R.id.line));
        } else {
            ViewExtendKt.gone(holder.getView(R.id.line));
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m1512constructorimpl(Glide.with(getContext()).load(item.getImgUrl()).into((ImageView) holder.getView(R.id.item_iv_pic)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final UserTaskBean getCheckTask() {
        return this.checkTask;
    }

    public final void setCheckTask(UserTaskBean userTaskBean) {
        this.checkTask = userTaskBean;
    }
}
