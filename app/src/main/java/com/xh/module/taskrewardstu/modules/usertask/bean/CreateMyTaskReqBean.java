package com.xh.module.taskrewardstu.modules.usertask.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/bean/CreateMyTaskReqBean;", "", "taskCreateInfo", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "(Ljava/util/List;)V", "getTaskCreateInfo", "()Ljava/util/List;", "setTaskCreateInfo", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CreateMyTaskReqBean {
    private List<UserTaskBean> taskCreateInfo;

    public CreateMyTaskReqBean(List<UserTaskBean> list) {
        Intrinsics.checkNotNullParameter(list, "taskCreateInfo");
        this.taskCreateInfo = list;
    }

    public static CreateMyTaskReqBean copy$default(CreateMyTaskReqBean createMyTaskReqBean, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = createMyTaskReqBean.taskCreateInfo;
        }
        return createMyTaskReqBean.copy(list);
    }

    public final List<UserTaskBean> component1() {
        return this.taskCreateInfo;
    }

    public final CreateMyTaskReqBean copy(List<UserTaskBean> taskCreateInfo) {
        Intrinsics.checkNotNullParameter(taskCreateInfo, "taskCreateInfo");
        return new CreateMyTaskReqBean(taskCreateInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CreateMyTaskReqBean) && Intrinsics.areEqual(this.taskCreateInfo, ((CreateMyTaskReqBean) other).taskCreateInfo);
    }

    public final List<UserTaskBean> getTaskCreateInfo() {
        return this.taskCreateInfo;
    }

    public int hashCode() {
        return this.taskCreateInfo.hashCode();
    }

    public final void setTaskCreateInfo(List<UserTaskBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.taskCreateInfo = list;
    }

    public String toString() {
        return "CreateMyTaskReqBean(taskCreateInfo=" + this.taskCreateInfo + ')';
    }
}
