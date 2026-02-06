package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.xh.module.taskrewardstu.modules.taskwards.dialog.TaskTimeEditDialog;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryBean;
import com.xh.module.taskrewardstu.modules.usertask.dialog.ChooseDateDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0007J0\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u0011H\u0007J(\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\fH\u0007J'\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0002\u0010\u001bJ.\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00040\u0011H\u0007J'\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00182\u0006\u0010!\u001a\u00020\"H\u0007¢\u0006\u0002\u0010#¨\u0006$"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/DialogUtils;", "", "()V", "showAddTaskDialog", "", "context", "Landroid/content/Context;", "allTasks", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "checkTaskBean", "chooseTaskCallBackListener", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseTaskCallBackListener;", "showChooseDateDialog", "def", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog$Result;", "result", "Lkotlin/Function1;", "showChooseTaskDialog", "fm", "Landroidx/fragment/app/FragmentManager;", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryBean;", "showStartTimeDialog", "defaultTimeStampFromZero", "", "onStartTimeCallBackListener", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnStartTimeCallBackListener;", "(Landroid/content/Context;Ljava/lang/Long;Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnStartTimeCallBackListener;)V", "showTaskTimeEditDialog", "defResult", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;", "showTimeLongDialog", "defaultTimeLong", "onTimeLongCallBackListener", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnTimeLongCallBackListener;", "(Landroid/content/Context;Ljava/lang/Long;Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnTimeLongCallBackListener;)V", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DialogUtils {
    public static final DialogUtils INSTANCE = new DialogUtils();

    private DialogUtils() {
    }

    @JvmStatic
    public static final void showAddTaskDialog(Context context, List<UserTaskBean> allTasks, UserTaskBean checkTaskBean, OnChooseTaskCallBackListener chooseTaskCallBackListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chooseTaskCallBackListener, "chooseTaskCallBackListener");
        new ChooseTaskDialog1(context, allTasks, checkTaskBean, chooseTaskCallBackListener).show();
    }

    @JvmStatic
    public static final void showChooseDateDialog(Context context, ChooseDateDialog.Result def, final Function1<? super ChooseDateDialog.Result, Unit> result) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(result, "result");
        ChooseDateDialog chooseDateDialog = new ChooseDateDialog(context);
        chooseDateDialog.setDefResult(def);
        chooseDateDialog.setCallBack(new Function1<ChooseDateDialog.Result, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(ChooseDateDialog.Result result2) {
                invoke2(result2);
                return Unit.INSTANCE;
            }

            public final void invoke2(ChooseDateDialog.Result result2) {
                Intrinsics.checkNotNullParameter(result2, "it");
                result.invoke(result2);
            }
        });
        chooseDateDialog.show();
    }

    public static void showChooseDateDialog$default(Context context, ChooseDateDialog.Result result, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            result = null;
        }
        showChooseDateDialog(context, result, function1);
    }

    @JvmStatic
    public static final void showChooseTaskDialog(FragmentManager fm, List<UserTaskCategoryBean> allTasks, OnChooseTaskCallBackListener chooseTaskCallBackListener) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(chooseTaskCallBackListener, "chooseTaskCallBackListener");
        ChooseTaskDialog.INSTANCE.newInstance(allTasks, chooseTaskCallBackListener).show(fm);
    }

    @JvmStatic
    public static final void showStartTimeDialog(Context context, Long defaultTimeStampFromZero, OnStartTimeCallBackListener onStartTimeCallBackListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onStartTimeCallBackListener, "onStartTimeCallBackListener");
        new StartTimeDialog(context, defaultTimeStampFromZero, onStartTimeCallBackListener).show();
    }

    @JvmStatic
    public static final void showTaskTimeEditDialog(FragmentManager fm, TaskTimeEditDialog.Result defResult, Function1<? super TaskTimeEditDialog.Result, Unit> result) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(result, "result");
        if (defResult == null) {
            return;
        }
        TaskTimeEditDialog.INSTANCE.newInstance(defResult, result).show(fm);
    }

    @JvmStatic
    public static final void showTimeLongDialog(Context context, Long defaultTimeLong, OnTimeLongCallBackListener onTimeLongCallBackListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onTimeLongCallBackListener, "onTimeLongCallBackListener");
        new TimeLongDialog(context, defaultTimeLong, onTimeLongCallBackListener).show();
    }
}
