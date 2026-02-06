package com.xh.module.taskrewardstu.modules.taskwards.bean;

import com.xh.module.taskrewardstu.http.response.QuickMultipleEntity;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/bean/PlanDividingLineBean;", "Lcom/xh/module/taskrewardstu/http/response/QuickMultipleEntity;", "()V", "itemType", "", "getItemType", "()I", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PlanDividingLineBean extends QuickMultipleEntity {
    public static final PlanDividingLineBean INSTANCE = new PlanDividingLineBean();

    private PlanDividingLineBean() {
    }

    @Override
    public int getItemType() {
        return 2;
    }
}
