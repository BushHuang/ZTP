package com.xh.module.taskrewardstu.modules.taskwards.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0019Jh\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/bean/TaskDetailResponse;", "", "actualRewardStar", "", "evaluationSelf", "grandTotal", "name", "", "pictureUrlList", "", "parentsMessage", "studentFinishTaskTime", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;)V", "getActualRewardStar", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEvaluationSelf", "getGrandTotal", "getName", "()Ljava/lang/String;", "getParentsMessage", "getPictureUrlList", "()Ljava/util/List;", "getStudentFinishTaskTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;)Lcom/xh/module/taskrewardstu/modules/taskwards/bean/TaskDetailResponse;", "equals", "", "other", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskDetailResponse {
    private final Integer actualRewardStar;
    private final Integer evaluationSelf;
    private final Integer grandTotal;
    private final String name;
    private final String parentsMessage;
    private final List<String> pictureUrlList;
    private final Long studentFinishTaskTime;

    public TaskDetailResponse() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public TaskDetailResponse(Integer num, Integer num2, Integer num3, String str, List<String> list, String str2, Long l) {
        this.actualRewardStar = num;
        this.evaluationSelf = num2;
        this.grandTotal = num3;
        this.name = str;
        this.pictureUrlList = list;
        this.parentsMessage = str2;
        this.studentFinishTaskTime = l;
    }

    public TaskDetailResponse(Integer num, Integer num2, Integer num3, String str, List list, String str2, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : l);
    }

    public static TaskDetailResponse copy$default(TaskDetailResponse taskDetailResponse, Integer num, Integer num2, Integer num3, String str, List list, String str2, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            num = taskDetailResponse.actualRewardStar;
        }
        if ((i & 2) != 0) {
            num2 = taskDetailResponse.evaluationSelf;
        }
        Integer num4 = num2;
        if ((i & 4) != 0) {
            num3 = taskDetailResponse.grandTotal;
        }
        Integer num5 = num3;
        if ((i & 8) != 0) {
            str = taskDetailResponse.name;
        }
        String str3 = str;
        if ((i & 16) != 0) {
            list = taskDetailResponse.pictureUrlList;
        }
        List list2 = list;
        if ((i & 32) != 0) {
            str2 = taskDetailResponse.parentsMessage;
        }
        String str4 = str2;
        if ((i & 64) != 0) {
            l = taskDetailResponse.studentFinishTaskTime;
        }
        return taskDetailResponse.copy(num, num4, num5, str3, list2, str4, l);
    }

    public final Integer getActualRewardStar() {
        return this.actualRewardStar;
    }

    public final Integer getEvaluationSelf() {
        return this.evaluationSelf;
    }

    public final Integer getGrandTotal() {
        return this.grandTotal;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> component5() {
        return this.pictureUrlList;
    }

    public final String getParentsMessage() {
        return this.parentsMessage;
    }

    public final Long getStudentFinishTaskTime() {
        return this.studentFinishTaskTime;
    }

    public final TaskDetailResponse copy(Integer actualRewardStar, Integer evaluationSelf, Integer grandTotal, String name, List<String> pictureUrlList, String parentsMessage, Long studentFinishTaskTime) {
        return new TaskDetailResponse(actualRewardStar, evaluationSelf, grandTotal, name, pictureUrlList, parentsMessage, studentFinishTaskTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskDetailResponse)) {
            return false;
        }
        TaskDetailResponse taskDetailResponse = (TaskDetailResponse) other;
        return Intrinsics.areEqual(this.actualRewardStar, taskDetailResponse.actualRewardStar) && Intrinsics.areEqual(this.evaluationSelf, taskDetailResponse.evaluationSelf) && Intrinsics.areEqual(this.grandTotal, taskDetailResponse.grandTotal) && Intrinsics.areEqual(this.name, taskDetailResponse.name) && Intrinsics.areEqual(this.pictureUrlList, taskDetailResponse.pictureUrlList) && Intrinsics.areEqual(this.parentsMessage, taskDetailResponse.parentsMessage) && Intrinsics.areEqual(this.studentFinishTaskTime, taskDetailResponse.studentFinishTaskTime);
    }

    public final Integer getActualRewardStar() {
        return this.actualRewardStar;
    }

    public final Integer getEvaluationSelf() {
        return this.evaluationSelf;
    }

    public final Integer getGrandTotal() {
        return this.grandTotal;
    }

    public final String getName() {
        return this.name;
    }

    public final String getParentsMessage() {
        return this.parentsMessage;
    }

    public final List<String> getPictureUrlList() {
        return this.pictureUrlList;
    }

    public final Long getStudentFinishTaskTime() {
        return this.studentFinishTaskTime;
    }

    public int hashCode() {
        Integer num = this.actualRewardStar;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.evaluationSelf;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.grandTotal;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.name;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.pictureUrlList;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.parentsMessage;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.studentFinishTaskTime;
        return iHashCode6 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "TaskDetailResponse(actualRewardStar=" + this.actualRewardStar + ", evaluationSelf=" + this.evaluationSelf + ", grandTotal=" + this.grandTotal + ", name=" + ((Object) this.name) + ", pictureUrlList=" + this.pictureUrlList + ", parentsMessage=" + ((Object) this.parentsMessage) + ", studentFinishTaskTime=" + this.studentFinishTaskTime + ')';
    }
}
