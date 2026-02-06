package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.content.Context;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.widget.SizeFrameLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u000eH\u0014J\b\u0010\u0014\u001a\u00020\u000eH\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0014R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseTaskDialog1;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/BaseDialog;", "context", "Landroid/content/Context;", "tasks", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "checkTaskBean", "onChooseTaskCallBackListener", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseTaskCallBackListener;", "(Landroid/content/Context;Ljava/util/List;Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseTaskCallBackListener;)V", "chooseTaskAdapter", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseTaskAdapter1;", "dismiss", "", "getContentResId", "", "getTitle", "", "initListener", "initView", "newLayout", "", "onConfirmClick", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChooseTaskDialog1 extends BaseDialog {
    private UserTaskBean checkTaskBean;
    private ChooseTaskAdapter1 chooseTaskAdapter;
    private final OnChooseTaskCallBackListener onChooseTaskCallBackListener;
    private final List<UserTaskBean> tasks;

    public ChooseTaskDialog1(Context context, List<UserTaskBean> list, UserTaskBean userTaskBean, OnChooseTaskCallBackListener onChooseTaskCallBackListener) {
        super(context, R.style.TaskRewardStu_Dialog_Bottom);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onChooseTaskCallBackListener, "onChooseTaskCallBackListener");
        this.tasks = list;
        this.checkTaskBean = userTaskBean;
        this.onChooseTaskCallBackListener = onChooseTaskCallBackListener;
    }

    private static final void m207initListener$lambda1(ChooseTaskDialog1 chooseTaskDialog1, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(chooseTaskDialog1, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "$noName_0");
        Intrinsics.checkNotNullParameter(view, "$noName_1");
        ChooseTaskAdapter1 chooseTaskAdapter1 = chooseTaskDialog1.chooseTaskAdapter;
        ChooseTaskAdapter1 chooseTaskAdapter12 = null;
        if (chooseTaskAdapter1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTaskAdapter");
            chooseTaskAdapter1 = null;
        }
        UserTaskBean userTaskBean = (UserTaskBean) chooseTaskAdapter1.getItem(i);
        ChooseTaskAdapter1 chooseTaskAdapter13 = chooseTaskDialog1.chooseTaskAdapter;
        if (chooseTaskAdapter13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTaskAdapter");
        } else {
            chooseTaskAdapter12 = chooseTaskAdapter13;
        }
        chooseTaskAdapter12.changeCheckTask(userTaskBean);
    }

    @Override
    public void dismiss() {
        super.dismiss();
        this.onChooseTaskCallBackListener.onDismiss();
    }

    @Override
    protected int getContentResId() {
        return R.layout.taskrewardstu_dialog_choose_task1;
    }

    @Override
    protected String getTitle() {
        return "选择任务";
    }

    @Override
    protected void initListener() {
        boolean z = false;
        if (this.tasks != null && (!r0.isEmpty())) {
            z = true;
        }
        if (z) {
            ChooseTaskAdapter1 chooseTaskAdapter1 = this.chooseTaskAdapter;
            if (chooseTaskAdapter1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseTaskAdapter");
                chooseTaskAdapter1 = null;
            }
            chooseTaskAdapter1.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    ChooseTaskDialog1.m207initListener$lambda1(this.f$0, baseQuickAdapter, view, i);
                }
            });
            ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) findViewById(R.id.confirm), new Function1<View, Unit>() {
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
                    ChooseTaskDialog1.this.onConfirmClick();
                }
            });
        } else {
            ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) findViewById(R.id.confirm), new Function1<View, Unit>() {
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
                    ChooseTaskDialog1.this.dismiss();
                }
            });
        }
        ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) findViewById(R.id.cancel), new Function1<View, Unit>() {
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
                ChooseTaskDialog1.this.dismiss();
            }
        });
    }

    @Override
    protected void initView() {
        WindowManager windowManager;
        Display defaultDisplay;
        WindowManager windowManager2;
        Display defaultDisplay2;
        super.initView();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        Window window2 = getWindow();
        WindowManager.LayoutParams attributes = window2 == null ? null : window2.getAttributes();
        if (attributes != null) {
            Window window3 = getWindow();
            attributes.width = ((window3 == null || (windowManager2 = window3.getWindowManager()) == null || (defaultDisplay2 = windowManager2.getDefaultDisplay()) == null) ? null : Integer.valueOf(defaultDisplay2.getWidth())).intValue();
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setAttributes(attributes);
        }
        Window window5 = getWindow();
        boolean z = false;
        ((SizeFrameLayout) findViewById(R.id.sizeLayout)).setMaxHeight((int) ((0.8f * ((window5 == null || (windowManager = window5.getWindowManager()) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) ? 0 : defaultDisplay.getHeight())) - getContext().getResources().getDimensionPixelOffset(R.dimen.dp_86)));
        ((SizeFrameLayout) findViewById(R.id.sizeLayout)).setMinimumHeight(getContext().getResources().getDimensionPixelOffset(R.dimen.dp_326));
        ((RecyclerView) findViewById(R.id.recycle_view_task)).setLayoutManager(new LinearLayoutManager(getContext()));
        if (this.tasks != null && (!r0.isEmpty())) {
            z = true;
        }
        if (!z) {
            ViewExtendKt.gone((RecyclerView) findViewById(R.id.recycle_view_task));
            ViewExtendKt.visible((LinearLayout) findViewById(R.id.empty));
            return;
        }
        this.chooseTaskAdapter = new ChooseTaskAdapter1(this.checkTaskBean);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycle_view_task);
        ChooseTaskAdapter1 chooseTaskAdapter1 = this.chooseTaskAdapter;
        if (chooseTaskAdapter1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTaskAdapter");
            chooseTaskAdapter1 = null;
        }
        recyclerView.setAdapter(chooseTaskAdapter1);
        ArrayList arrayList = new ArrayList();
        List<UserTaskBean> list = this.tasks;
        if (list != null) {
            for (UserTaskBean userTaskBean : list) {
                if (userTaskBean != null) {
                    arrayList.add(userTaskBean);
                }
            }
        }
        ChooseTaskAdapter1 chooseTaskAdapter12 = this.chooseTaskAdapter;
        if (chooseTaskAdapter12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTaskAdapter");
            chooseTaskAdapter12 = null;
        }
        chooseTaskAdapter12.setNewInstance(arrayList);
        List<UserTaskBean> list2 = this.tasks;
        int iIntValue = (list2 != null ? Integer.valueOf(list2.indexOf(this.checkTaskBean)) : null).intValue();
        if (iIntValue > -1) {
            ((RecyclerView) findViewById(R.id.recycle_view_task)).scrollToPosition(iIntValue);
        }
    }

    @Override
    public boolean newLayout() {
        return true;
    }

    @Override
    protected void onConfirmClick() {
        super.onConfirmClick();
        OnChooseTaskCallBackListener onChooseTaskCallBackListener = this.onChooseTaskCallBackListener;
        ChooseTaskAdapter1 chooseTaskAdapter1 = this.chooseTaskAdapter;
        if (chooseTaskAdapter1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTaskAdapter");
            chooseTaskAdapter1 = null;
        }
        onChooseTaskCallBackListener.onChooseTask(chooseTaskAdapter1.getCheckTask());
    }
}
