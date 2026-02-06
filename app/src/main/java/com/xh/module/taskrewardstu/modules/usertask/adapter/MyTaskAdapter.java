package com.xh.module.taskrewardstu.modules.usertask.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryBean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/adapter/MyTaskAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "onChildClickListener", "Lcom/xh/module/taskrewardstu/modules/usertask/adapter/OnChildItemClickListener;", "convert", "", "holder", "item", "setChildClickListener", "onItemChildClickListener", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MyTaskAdapter extends BaseQuickAdapter<UserTaskCategoryBean, BaseViewHolder> {
    private OnChildItemClickListener onChildClickListener;

    public MyTaskAdapter() {
        super(R.layout.taskrewardstu_item_user_task, null, 2, 0 == true ? 1 : 0);
    }

    private static final void m192convert$lambda1(MyTaskChildAdapter myTaskChildAdapter, MyTaskAdapter myTaskAdapter, BaseViewHolder baseViewHolder, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        OnChildItemClickListener onChildItemClickListener;
        Intrinsics.checkNotNullParameter(myTaskChildAdapter, "$userTaskAdapter");
        Intrinsics.checkNotNullParameter(myTaskAdapter, "this$0");
        Intrinsics.checkNotNullParameter(baseViewHolder, "$holder");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "$noName_0");
        Intrinsics.checkNotNullParameter(view, "view");
        UserTaskBean item = myTaskChildAdapter.getItem(i);
        if (item == null) {
            return;
        }
        int id = view.getId();
        if (id == R.id.tag_edit || id == R.id.ivEdit) {
            OnChildItemClickListener onChildItemClickListener2 = myTaskAdapter.onChildClickListener;
            if (onChildItemClickListener2 == null) {
                return;
            }
            onChildItemClickListener2.onCreateCallBack(1, baseViewHolder.getLayoutPosition(), item);
            return;
        }
        if (!(id == R.id.tag_delete || id == R.id.ivDelete) || (onChildItemClickListener = myTaskAdapter.onChildClickListener) == null) {
            return;
        }
        onChildItemClickListener.onCreateCallBack(2, baseViewHolder.getLayoutPosition(), item);
    }

    @Override
    protected void convert(final BaseViewHolder holder, UserTaskCategoryBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ((TextView) holder.getView(R.id.item_category_name)).setText(item.getTaskLabelName());
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m1512constructorimpl(Glide.with(getContext()).load(item.getImgUrl()).into((ImageView) holder.getView(R.id.item_iv_pic)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        RecyclerView recyclerView = (RecyclerView) holder.getView(R.id.recycle_view_category_task);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        final MyTaskChildAdapter myTaskChildAdapter = new MyTaskChildAdapter();
        myTaskChildAdapter.addChildClickViewIds(R.id.tag_edit, R.id.ivEdit, R.id.tag_delete, R.id.ivDelete);
        myTaskChildAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MyTaskAdapter.m192convert$lambda1(myTaskChildAdapter, this, holder, baseQuickAdapter, view, i);
            }
        });
        recyclerView.setAdapter(myTaskChildAdapter);
        myTaskChildAdapter.setNewInstance(item.getUserTasks());
    }

    public final void setChildClickListener(OnChildItemClickListener onItemChildClickListener) {
        Intrinsics.checkNotNullParameter(onItemChildClickListener, "onItemChildClickListener");
        this.onChildClickListener = onItemChildClickListener;
    }
}
