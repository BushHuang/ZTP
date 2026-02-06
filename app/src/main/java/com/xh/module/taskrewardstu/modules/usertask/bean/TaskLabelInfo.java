package com.xh.module.taskrewardstu.modules.usertask.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;", "", "imgUrl", "", "labelId", "", "labelName", "sort", "(Ljava/lang/String;ILjava/lang/String;I)V", "getImgUrl", "()Ljava/lang/String;", "getLabelId", "()I", "getLabelName", "getSort", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskLabelInfo {
    private final String imgUrl;
    private final int labelId;
    private final String labelName;
    private final int sort;

    public TaskLabelInfo() {
        this(null, 0, null, 0, 15, null);
    }

    public TaskLabelInfo(String str, int i, String str2, int i2) {
        this.imgUrl = str;
        this.labelId = i;
        this.labelName = str2;
        this.sort = i2;
    }

    public TaskLabelInfo(String str, int i, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? 0 : i2);
    }

    public static TaskLabelInfo copy$default(TaskLabelInfo taskLabelInfo, String str, int i, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = taskLabelInfo.imgUrl;
        }
        if ((i3 & 2) != 0) {
            i = taskLabelInfo.labelId;
        }
        if ((i3 & 4) != 0) {
            str2 = taskLabelInfo.labelName;
        }
        if ((i3 & 8) != 0) {
            i2 = taskLabelInfo.sort;
        }
        return taskLabelInfo.copy(str, i, str2, i2);
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final int getLabelId() {
        return this.labelId;
    }

    public final String getLabelName() {
        return this.labelName;
    }

    public final int getSort() {
        return this.sort;
    }

    public final TaskLabelInfo copy(String imgUrl, int labelId, String labelName, int sort) {
        return new TaskLabelInfo(imgUrl, labelId, labelName, sort);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskLabelInfo)) {
            return false;
        }
        TaskLabelInfo taskLabelInfo = (TaskLabelInfo) other;
        return Intrinsics.areEqual(this.imgUrl, taskLabelInfo.imgUrl) && this.labelId == taskLabelInfo.labelId && Intrinsics.areEqual(this.labelName, taskLabelInfo.labelName) && this.sort == taskLabelInfo.sort;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final int getLabelId() {
        return this.labelId;
    }

    public final String getLabelName() {
        return this.labelName;
    }

    public final int getSort() {
        return this.sort;
    }

    public int hashCode() {
        String str = this.imgUrl;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.labelId) * 31;
        String str2 = this.labelName;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.sort;
    }

    public String toString() {
        return "TaskLabelInfo(imgUrl=" + ((Object) this.imgUrl) + ", labelId=" + this.labelId + ", labelName=" + ((Object) this.labelName) + ", sort=" + this.sort + ')';
    }
}
