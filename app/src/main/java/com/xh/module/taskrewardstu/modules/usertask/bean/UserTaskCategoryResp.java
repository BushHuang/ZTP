package com.xh.module.taskrewardstu.modules.usertask.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u0013\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u0010\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR(\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\n\"\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryResp;", "", "userTaskList", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "taskLabelInfoList", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;", "(Ljava/util/List;Ljava/util/List;)V", "getTaskLabelInfoList", "()Ljava/util/List;", "getUserTaskList", "setUserTaskList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserTaskCategoryResp {
    private final List<TaskLabelInfo> taskLabelInfoList;

    @SerializedName(alternate = {"xhTaskList"}, value = "userTaskList")
    private List<UserTaskBean> userTaskList;

    public UserTaskCategoryResp(List<UserTaskBean> list, List<TaskLabelInfo> list2) {
        this.userTaskList = list;
        this.taskLabelInfoList = list2;
    }

    public UserTaskCategoryResp(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : list2);
    }

    public static UserTaskCategoryResp copy$default(UserTaskCategoryResp userTaskCategoryResp, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = userTaskCategoryResp.userTaskList;
        }
        if ((i & 2) != 0) {
            list2 = userTaskCategoryResp.taskLabelInfoList;
        }
        return userTaskCategoryResp.copy(list, list2);
    }

    public final List<UserTaskBean> component1() {
        return this.userTaskList;
    }

    public final List<TaskLabelInfo> component2() {
        return this.taskLabelInfoList;
    }

    public final UserTaskCategoryResp copy(List<UserTaskBean> userTaskList, List<TaskLabelInfo> taskLabelInfoList) {
        return new UserTaskCategoryResp(userTaskList, taskLabelInfoList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserTaskCategoryResp)) {
            return false;
        }
        UserTaskCategoryResp userTaskCategoryResp = (UserTaskCategoryResp) other;
        return Intrinsics.areEqual(this.userTaskList, userTaskCategoryResp.userTaskList) && Intrinsics.areEqual(this.taskLabelInfoList, userTaskCategoryResp.taskLabelInfoList);
    }

    public final List<TaskLabelInfo> getTaskLabelInfoList() {
        return this.taskLabelInfoList;
    }

    public final List<UserTaskBean> getUserTaskList() {
        return this.userTaskList;
    }

    public int hashCode() {
        List<UserTaskBean> list = this.userTaskList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<TaskLabelInfo> list2 = this.taskLabelInfoList;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setUserTaskList(List<UserTaskBean> list) {
        this.userTaskList = list;
    }

    public String toString() {
        return "UserTaskCategoryResp(userTaskList=" + this.userTaskList + ", taskLabelInfoList=" + this.taskLabelInfoList + ')';
    }
}
