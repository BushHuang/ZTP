package com.xh.module.taskrewardstu.modules.usertask.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u0013\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0013\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J[\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R$\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R$\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010¨\u0006)"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryBean;", "", "taskLabelName", "", "taskLabelId", "", "userTasks", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "imgUrl", "filterTasks", "sort", "(Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/util/List;I)V", "getFilterTasks", "()Ljava/util/List;", "setFilterTasks", "(Ljava/util/List;)V", "getImgUrl", "()Ljava/lang/String;", "setImgUrl", "(Ljava/lang/String;)V", "getSort", "()I", "setSort", "(I)V", "getTaskLabelId", "getTaskLabelName", "getUserTasks", "setUserTasks", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserTaskCategoryBean {
    private List<UserTaskBean> filterTasks;
    private String imgUrl;
    private int sort;
    private final int taskLabelId;
    private final String taskLabelName;
    private List<UserTaskBean> userTasks;

    public UserTaskCategoryBean(String str, int i, List<UserTaskBean> list, String str2, List<UserTaskBean> list2, int i2) {
        Intrinsics.checkNotNullParameter(str2, "imgUrl");
        this.taskLabelName = str;
        this.taskLabelId = i;
        this.userTasks = list;
        this.imgUrl = str2;
        this.filterTasks = list2;
        this.sort = i2;
    }

    public UserTaskCategoryBean(String str, int i, List list, String str2, ArrayList arrayList, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, list, str2, (i3 & 16) != 0 ? new ArrayList() : arrayList, (i3 & 32) != 0 ? 0 : i2);
    }

    public static UserTaskCategoryBean copy$default(UserTaskCategoryBean userTaskCategoryBean, String str, int i, List list, String str2, List list2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = userTaskCategoryBean.taskLabelName;
        }
        if ((i3 & 2) != 0) {
            i = userTaskCategoryBean.taskLabelId;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            list = userTaskCategoryBean.userTasks;
        }
        List list3 = list;
        if ((i3 & 8) != 0) {
            str2 = userTaskCategoryBean.imgUrl;
        }
        String str3 = str2;
        if ((i3 & 16) != 0) {
            list2 = userTaskCategoryBean.filterTasks;
        }
        List list4 = list2;
        if ((i3 & 32) != 0) {
            i2 = userTaskCategoryBean.sort;
        }
        return userTaskCategoryBean.copy(str, i4, list3, str3, list4, i2);
    }

    public final String getTaskLabelName() {
        return this.taskLabelName;
    }

    public final int getTaskLabelId() {
        return this.taskLabelId;
    }

    public final List<UserTaskBean> component3() {
        return this.userTasks;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final List<UserTaskBean> component5() {
        return this.filterTasks;
    }

    public final int getSort() {
        return this.sort;
    }

    public final UserTaskCategoryBean copy(String taskLabelName, int taskLabelId, List<UserTaskBean> userTasks, String imgUrl, List<UserTaskBean> filterTasks, int sort) {
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        return new UserTaskCategoryBean(taskLabelName, taskLabelId, userTasks, imgUrl, filterTasks, sort);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserTaskCategoryBean)) {
            return false;
        }
        UserTaskCategoryBean userTaskCategoryBean = (UserTaskCategoryBean) other;
        return Intrinsics.areEqual(this.taskLabelName, userTaskCategoryBean.taskLabelName) && this.taskLabelId == userTaskCategoryBean.taskLabelId && Intrinsics.areEqual(this.userTasks, userTaskCategoryBean.userTasks) && Intrinsics.areEqual(this.imgUrl, userTaskCategoryBean.imgUrl) && Intrinsics.areEqual(this.filterTasks, userTaskCategoryBean.filterTasks) && this.sort == userTaskCategoryBean.sort;
    }

    public final List<UserTaskBean> getFilterTasks() {
        return this.filterTasks;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final int getSort() {
        return this.sort;
    }

    public final int getTaskLabelId() {
        return this.taskLabelId;
    }

    public final String getTaskLabelName() {
        return this.taskLabelName;
    }

    public final List<UserTaskBean> getUserTasks() {
        return this.userTasks;
    }

    public int hashCode() {
        String str = this.taskLabelName;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.taskLabelId) * 31;
        List<UserTaskBean> list = this.userTasks;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.imgUrl.hashCode()) * 31;
        List<UserTaskBean> list2 = this.filterTasks;
        return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.sort;
    }

    public final void setFilterTasks(List<UserTaskBean> list) {
        this.filterTasks = list;
    }

    public final void setImgUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imgUrl = str;
    }

    public final void setSort(int i) {
        this.sort = i;
    }

    public final void setUserTasks(List<UserTaskBean> list) {
        this.userTasks = list;
    }

    public String toString() {
        return "UserTaskCategoryBean(taskLabelName=" + ((Object) this.taskLabelName) + ", taskLabelId=" + this.taskLabelId + ", userTasks=" + this.userTasks + ", imgUrl=" + this.imgUrl + ", filterTasks=" + this.filterTasks + ", sort=" + this.sort + ')';
    }
}
