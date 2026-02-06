package com.xh.module.taskrewardstu.modules.usertask.dialog;

import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnAddCustomTaskCallBack;", "", "onAddCustomConfirm", "", "userTaskBean", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "onDelete", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface OnAddCustomTaskCallBack {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onDelete(OnAddCustomTaskCallBack onAddCustomTaskCallBack, UserTaskBean userTaskBean) {
            Intrinsics.checkNotNullParameter(onAddCustomTaskCallBack, "this");
            Intrinsics.checkNotNullParameter(userTaskBean, "userTaskBean");
        }
    }

    void onAddCustomConfirm(UserTaskBean userTaskBean);

    void onDelete(UserTaskBean userTaskBean);
}
