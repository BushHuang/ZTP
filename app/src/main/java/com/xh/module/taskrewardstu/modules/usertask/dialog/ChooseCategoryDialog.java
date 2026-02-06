package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.bean.TaskLabelInfo;
import com.xh.response.libcommon.extension.ToastExtendKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0018H\u0014J\b\u0010\u001a\u001a\u00020\u0018H\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseCategoryDialog;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/BaseDialog;", "context", "Landroid/content/Context;", "tasks", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;", "onChooseCategoryListener", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseCategoryListener;", "(Landroid/content/Context;Ljava/util/List;Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseCategoryListener;)V", "checkTask", "getCheckTask", "()Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;", "setCheckTask", "(Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;)V", "chooseCategoryAdapter", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseCategoryAdapter;", "getOnChooseCategoryListener", "()Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseCategoryListener;", "getContentResId", "", "getTitle", "", "initListener", "", "initView", "onConfirmClick", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChooseCategoryDialog extends BaseDialog {
    private TaskLabelInfo checkTask;
    private ChooseCategoryAdapter chooseCategoryAdapter;
    private final OnChooseCategoryListener onChooseCategoryListener;
    private final List<TaskLabelInfo> tasks;

    public ChooseCategoryDialog(Context context, List<TaskLabelInfo> list, OnChooseCategoryListener onChooseCategoryListener) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "tasks");
        Intrinsics.checkNotNullParameter(onChooseCategoryListener, "onChooseCategoryListener");
        this.tasks = list;
        this.onChooseCategoryListener = onChooseCategoryListener;
    }

    private static final void m201initListener$lambda0(ChooseCategoryDialog chooseCategoryDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(chooseCategoryDialog, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        ChooseCategoryAdapter chooseCategoryAdapter = chooseCategoryDialog.chooseCategoryAdapter;
        ChooseCategoryAdapter chooseCategoryAdapter2 = null;
        if (chooseCategoryAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseCategoryAdapter");
            chooseCategoryAdapter = null;
        }
        ChooseCategoryAdapter chooseCategoryAdapter3 = chooseCategoryDialog.chooseCategoryAdapter;
        if (chooseCategoryAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseCategoryAdapter");
        } else {
            chooseCategoryAdapter2 = chooseCategoryAdapter3;
        }
        chooseCategoryAdapter.changeCheckTask(chooseCategoryAdapter2.getItem(i));
    }

    public final TaskLabelInfo getCheckTask() {
        return this.checkTask;
    }

    @Override
    protected int getContentResId() {
        return R.layout.taskrewardstu_dialog_choose_category;
    }

    public final OnChooseCategoryListener getOnChooseCategoryListener() {
        return this.onChooseCategoryListener;
    }

    @Override
    protected String getTitle() {
        String string = getContext().getString(R.string.taskrewardstu_choose_category);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…ewardstu_choose_category)");
        return string;
    }

    @Override
    protected void initListener() {
        super.initListener();
        ChooseCategoryAdapter chooseCategoryAdapter = this.chooseCategoryAdapter;
        if (chooseCategoryAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseCategoryAdapter");
            chooseCategoryAdapter = null;
        }
        chooseCategoryAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ChooseCategoryDialog.m201initListener$lambda0(this.f$0, baseQuickAdapter, view, i);
            }
        });
    }

    @Override
    protected void initView() {
        super.initView();
        ((RecyclerView) findViewById(R.id.recycle_view)).setLayoutManager(new LinearLayoutManager(getContext()));
        TaskLabelInfo taskLabelInfo = (TaskLabelInfo) CollectionsKt.firstOrNull((List) this.tasks);
        this.checkTask = taskLabelInfo;
        this.chooseCategoryAdapter = new ChooseCategoryAdapter(taskLabelInfo);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycle_view);
        ChooseCategoryAdapter chooseCategoryAdapter = this.chooseCategoryAdapter;
        ChooseCategoryAdapter chooseCategoryAdapter2 = null;
        if (chooseCategoryAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseCategoryAdapter");
            chooseCategoryAdapter = null;
        }
        recyclerView.setAdapter(chooseCategoryAdapter);
        ChooseCategoryAdapter chooseCategoryAdapter3 = this.chooseCategoryAdapter;
        if (chooseCategoryAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseCategoryAdapter");
        } else {
            chooseCategoryAdapter2 = chooseCategoryAdapter3;
        }
        chooseCategoryAdapter2.setList(this.tasks);
    }

    @Override
    protected void onConfirmClick() {
        super.onConfirmClick();
        ChooseCategoryAdapter chooseCategoryAdapter = this.chooseCategoryAdapter;
        if (chooseCategoryAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseCategoryAdapter");
            chooseCategoryAdapter = null;
        }
        TaskLabelInfo checkTask = chooseCategoryAdapter.getCheckTask();
        if (checkTask != null) {
            this.onChooseCategoryListener.onChooseCategoryCallBack(checkTask);
        } else {
            ToastExtendKt.toast$default("请选择分类", false, 1, (Object) null);
        }
    }

    public final void setCheckTask(TaskLabelInfo taskLabelInfo) {
        this.checkTask = taskLabelInfo;
    }
}
