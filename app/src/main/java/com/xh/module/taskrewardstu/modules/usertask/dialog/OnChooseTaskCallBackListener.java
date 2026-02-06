package com.xh.module.taskrewardstu.modules.usertask.dialog;

import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseTaskCallBackListener;", "", "onChooseTask", "", "task", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "onDismiss", "onModifyTask", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface OnChooseTaskCallBackListener {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onDismiss(OnChooseTaskCallBackListener onChooseTaskCallBackListener) {
            Intrinsics.checkNotNullParameter(onChooseTaskCallBackListener, "this");
        }
    }

    void onChooseTask(UserTaskBean task);

    void onDismiss();

    void onModifyTask();
}
