package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.bean.TaskLabelInfo;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.utils.KeyBoardUtils;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.module.taskrewardstu.widget.FontEditText;
import com.xh.module.taskrewardstu.widget.InputStatView1;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.view.ToastUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0018H\u0014J\b\u0010\u001a\u001a\u00020\u0018H\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/AddCustomTaskDialog;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/BaseDialog;", "context", "Landroid/content/Context;", "categoryBeans", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;", "taskBean", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "onAddCustomTaskCallBack", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnAddCustomTaskCallBack;", "(Landroid/content/Context;Ljava/util/List;Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnAddCustomTaskCallBack;)V", "tvDelete", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getTvDelete", "()Landroid/widget/TextView;", "tvDelete$delegate", "Lkotlin/Lazy;", "getContentResId", "", "getTitle", "", "initListener", "", "initView", "onConfirmClick", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AddCustomTaskDialog extends BaseDialog {
    private final List<TaskLabelInfo> categoryBeans;
    private final OnAddCustomTaskCallBack onAddCustomTaskCallBack;
    private UserTaskBean taskBean;

    private final Lazy tvDelete;

    public AddCustomTaskDialog(Context context, List<TaskLabelInfo> list, UserTaskBean userTaskBean, OnAddCustomTaskCallBack onAddCustomTaskCallBack) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "categoryBeans");
        Intrinsics.checkNotNullParameter(userTaskBean, "taskBean");
        Intrinsics.checkNotNullParameter(onAddCustomTaskCallBack, "onAddCustomTaskCallBack");
        this.categoryBeans = list;
        this.taskBean = userTaskBean;
        this.onAddCustomTaskCallBack = onAddCustomTaskCallBack;
        this.tvDelete = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tv_right);
            }
        });
    }

    private final TextView getTvDelete() {
        return (TextView) this.tvDelete.getValue();
    }

    private static final void m195initListener$lambda0(final AddCustomTaskDialog addCustomTaskDialog, View view) {
        Intrinsics.checkNotNullParameter(addCustomTaskDialog, "this$0");
        Context context = addCustomTaskDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        new ChooseCategoryDialog(context, addCustomTaskDialog.categoryBeans, new OnChooseCategoryListener() {
            @Override
            public void onChooseCategoryCallBack(TaskLabelInfo labelInfo) {
                Intrinsics.checkNotNullParameter(labelInfo, "labelInfo");
                this.this$0.taskBean.setTaskLabelId(labelInfo.getLabelId());
                this.this$0.taskBean.setTaskLabelName(labelInfo.getLabelName());
                ((FontAdjustTextView) this.this$0.findViewById(R.id.tv_choose_category)).setText(labelInfo.getLabelName());
                ((FontAdjustTextView) this.this$0.findViewById(R.id.tv_choose_category)).setTextColor(ContextCompat.getColor(this.this$0.getContext(), R.color.taskrewardstu_000000_80));
            }
        }).show();
    }

    @Override
    protected int getContentResId() {
        return R.layout.taskrewardstu_dialog_add_custom;
    }

    @Override
    protected String getTitle() {
        String taskName = this.taskBean.getTaskName();
        return !(taskName == null || StringsKt.isBlank(taskName)) ? "编辑常用任务" : "添加常用任务";
    }

    @Override
    protected void initListener() {
        super.initListener();
        ((ConstraintLayout) findViewById(R.id.cl_category)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AddCustomTaskDialog.m195initListener$lambda0(this.f$0, view);
            }
        });
        ViewExtendKt.shakeClickNoMsg(getTvDelete(), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                AddCustomTaskDialog.this.onAddCustomTaskCallBack.onDelete(AddCustomTaskDialog.this.taskBean);
                KeyBoardUtils.INSTANCE.close(AddCustomTaskDialog.this.getOwnerActivity());
                AddCustomTaskDialog.this.dismiss();
            }
        });
    }

    @Override
    protected void initView() {
        super.initView();
        String string = getContext().getString(R.string.taskrewardstu_save);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.taskrewardstu_save)");
        setConfirmText(string);
        String taskLabelName = this.taskBean.getTaskLabelName();
        if (!(taskLabelName == null || StringsKt.isBlank(taskLabelName))) {
            ((FontAdjustTextView) findViewById(R.id.tv_choose_category)).setText(this.taskBean.getTaskLabelName());
            ((FontAdjustTextView) findViewById(R.id.tv_choose_category)).setTextColor(ContextCompat.getColor(getContext(), R.color.taskrewardstu_000000_80));
        }
        String taskName = this.taskBean.getTaskName();
        if (!(taskName == null || StringsKt.isBlank(taskName))) {
            ((FontEditText) findViewById(R.id.et_content)).setText(this.taskBean.getTaskName());
        }
        if (this.taskBean.getRewardStar() > 0) {
            if (this.taskBean.getRewardStar() > 3) {
                ((InputStatView1) findViewById(R.id.input_star)).setMaxStar(10);
            }
            ((InputStatView1) findViewById(R.id.input_star)).setText(this.taskBean.getRewardStar());
        }
    }

    @Override
    protected void onConfirmClick() {
        if (this.taskBean.getTaskLabelName() == null) {
            ToastUtil.showLong(getContext(), "请选择分类");
            return;
        }
        String string = StringsKt.trim((CharSequence) String.valueOf(((FontEditText) findViewById(R.id.et_content)).getText())).toString();
        if (string.length() == 0) {
            ToastUtil.showLong(getContext(), getContext().getString(R.string.taskrewardstu_input_task_name_empty));
            return;
        }
        this.taskBean.setTaskName(string);
        this.taskBean.setRewardStar(((InputStatView1) findViewById(R.id.input_star)).getCurrent());
        this.onAddCustomTaskCallBack.onAddCustomConfirm(this.taskBean);
        KeyBoardUtils.INSTANCE.close(getOwnerActivity());
        super.onConfirmClick();
    }
}
