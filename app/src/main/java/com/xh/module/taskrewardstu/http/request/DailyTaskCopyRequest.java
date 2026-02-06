package com.xh.module.taskrewardstu.http.request;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/xh/module/taskrewardstu/http/request/DailyTaskCopyRequest;", "", "repeatSwitch", "", "requestList", "", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskCreateRequest;", "(ILjava/util/List;)V", "getRepeatSwitch", "()I", "setRepeatSwitch", "(I)V", "getRequestList", "()Ljava/util/List;", "setRequestList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DailyTaskCopyRequest {
    private int repeatSwitch;
    private List<DailyTaskCreateRequest> requestList;

    public DailyTaskCopyRequest(int i, List<DailyTaskCreateRequest> list) {
        this.repeatSwitch = i;
        this.requestList = list;
    }

    public DailyTaskCopyRequest(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : list);
    }

    public static DailyTaskCopyRequest copy$default(DailyTaskCopyRequest dailyTaskCopyRequest, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dailyTaskCopyRequest.repeatSwitch;
        }
        if ((i2 & 2) != 0) {
            list = dailyTaskCopyRequest.requestList;
        }
        return dailyTaskCopyRequest.copy(i, list);
    }

    public final int getRepeatSwitch() {
        return this.repeatSwitch;
    }

    public final List<DailyTaskCreateRequest> component2() {
        return this.requestList;
    }

    public final DailyTaskCopyRequest copy(int repeatSwitch, List<DailyTaskCreateRequest> requestList) {
        return new DailyTaskCopyRequest(repeatSwitch, requestList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskCopyRequest)) {
            return false;
        }
        DailyTaskCopyRequest dailyTaskCopyRequest = (DailyTaskCopyRequest) other;
        return this.repeatSwitch == dailyTaskCopyRequest.repeatSwitch && Intrinsics.areEqual(this.requestList, dailyTaskCopyRequest.requestList);
    }

    public final int getRepeatSwitch() {
        return this.repeatSwitch;
    }

    public final List<DailyTaskCreateRequest> getRequestList() {
        return this.requestList;
    }

    public int hashCode() {
        int i = this.repeatSwitch * 31;
        List<DailyTaskCreateRequest> list = this.requestList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final void setRepeatSwitch(int i) {
        this.repeatSwitch = i;
    }

    public final void setRequestList(List<DailyTaskCreateRequest> list) {
        this.requestList = list;
    }

    public String toString() {
        return "DailyTaskCopyRequest(repeatSwitch=" + this.repeatSwitch + ", requestList=" + this.requestList + ')';
    }
}
