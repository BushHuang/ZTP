package com.xh.module.taskrewardstu.modules.usertask.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryBean;
import com.xh.module.taskrewardstu.modules.usertask.divider.RecycleGridDivider;
import com.xh.response.libcommon.extension.CommonExtendKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0014R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/adapter/StandardTaskAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "onCheckChangeListener", "Lcom/xh/module/taskrewardstu/modules/usertask/adapter/StandardTaskAdapter$OnCheckChangeListener;", "(Lcom/xh/module/taskrewardstu/modules/usertask/adapter/StandardTaskAdapter$OnCheckChangeListener;)V", "checkTaskBeans", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "getCheckTaskBeans", "()Ljava/util/List;", "getOnCheckChangeListener", "()Lcom/xh/module/taskrewardstu/modules/usertask/adapter/StandardTaskAdapter$OnCheckChangeListener;", "setOnCheckChangeListener", "convert", "", "holder", "item", "OnCheckChangeListener", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StandardTaskAdapter extends BaseQuickAdapter<UserTaskCategoryBean, BaseViewHolder> {
    private final List<UserTaskBean> checkTaskBeans;
    private OnCheckChangeListener onCheckChangeListener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/adapter/StandardTaskAdapter$OnCheckChangeListener;", "", "onCheckChange", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface OnCheckChangeListener {
        void onCheckChange();
    }

    public StandardTaskAdapter(OnCheckChangeListener onCheckChangeListener) {
        super(R.layout.taskrewardstu_item_standard_task, null, 2, null);
        Intrinsics.checkNotNullParameter(onCheckChangeListener, "onCheckChangeListener");
        this.onCheckChangeListener = onCheckChangeListener;
        this.checkTaskBeans = new ArrayList();
    }

    private static final void m193convert$lambda1(StandardTaskChildAdapter standardTaskChildAdapter, StandardTaskAdapter standardTaskAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(standardTaskChildAdapter, "$userTaskAdapter");
        Intrinsics.checkNotNullParameter(standardTaskAdapter, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "$noName_0");
        Intrinsics.checkNotNullParameter(view, "$noName_1");
        UserTaskBean item = standardTaskChildAdapter.getItem(i);
        if (standardTaskAdapter.checkTaskBeans.contains(item)) {
            standardTaskAdapter.checkTaskBeans.remove(item);
        } else {
            standardTaskAdapter.checkTaskBeans.add(item);
        }
        standardTaskAdapter.onCheckChangeListener.onCheckChange();
        standardTaskChildAdapter.notifyItemChanged(i);
    }

    @Override
    protected void convert(BaseViewHolder holder, UserTaskCategoryBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ((TextView) holder.getView(R.id.item_category_name)).setText(item.getTaskLabelName());
        RecyclerView recyclerView = (RecyclerView) holder.getView(R.id.recycle_view_category_task);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new RecycleGridDivider(CommonExtendKt.dp2px((Number) 16), 0, 2, null));
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m1512constructorimpl(Glide.with(getContext()).load(item.getImgUrl()).error(R.mipmap.taskrewardstu_taskrewardstfu_ic_task_study).into((ImageView) holder.getView(R.id.item_iv_pic)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        final StandardTaskChildAdapter standardTaskChildAdapter = new StandardTaskChildAdapter(this.checkTaskBeans);
        recyclerView.setAdapter(standardTaskChildAdapter);
        standardTaskChildAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                StandardTaskAdapter.m193convert$lambda1(standardTaskChildAdapter, this, baseQuickAdapter, view, i);
            }
        });
        standardTaskChildAdapter.setNewInstance(item.getFilterTasks());
    }

    public final List<UserTaskBean> getCheckTaskBeans() {
        return this.checkTaskBeans;
    }

    public final OnCheckChangeListener getOnCheckChangeListener() {
        return this.onCheckChangeListener;
    }

    public final void setOnCheckChangeListener(OnCheckChangeListener onCheckChangeListener) {
        Intrinsics.checkNotNullParameter(onCheckChangeListener, "<set-?>");
        this.onCheckChangeListener = onCheckChangeListener;
    }
}
