package com.xh.module.taskrewardstu.modules.usertask.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0006J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J%\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/model/JudgeTaskNameRequest;", "", "taskName", "", "", "editTaskId", "(Ljava/util/List;Ljava/lang/String;)V", "getEditTaskId", "()Ljava/lang/String;", "getTaskName", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class JudgeTaskNameRequest {
    private final String editTaskId;
    private final List<String> taskName;

    public JudgeTaskNameRequest(List<String> list, String str) {
        Intrinsics.checkNotNullParameter(list, "taskName");
        this.taskName = list;
        this.editTaskId = str;
    }

    public JudgeTaskNameRequest(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : str);
    }

    public static JudgeTaskNameRequest copy$default(JudgeTaskNameRequest judgeTaskNameRequest, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = judgeTaskNameRequest.taskName;
        }
        if ((i & 2) != 0) {
            str = judgeTaskNameRequest.editTaskId;
        }
        return judgeTaskNameRequest.copy(list, str);
    }

    public final List<String> component1() {
        return this.taskName;
    }

    public final String getEditTaskId() {
        return this.editTaskId;
    }

    public final JudgeTaskNameRequest copy(List<String> taskName, String editTaskId) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        return new JudgeTaskNameRequest(taskName, editTaskId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JudgeTaskNameRequest)) {
            return false;
        }
        JudgeTaskNameRequest judgeTaskNameRequest = (JudgeTaskNameRequest) other;
        return Intrinsics.areEqual(this.taskName, judgeTaskNameRequest.taskName) && Intrinsics.areEqual(this.editTaskId, judgeTaskNameRequest.editTaskId);
    }

    public final String getEditTaskId() {
        return this.editTaskId;
    }

    public final List<String> getTaskName() {
        return this.taskName;
    }

    public int hashCode() {
        int iHashCode = this.taskName.hashCode() * 31;
        String str = this.editTaskId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "JudgeTaskNameRequest(taskName=" + this.taskName + ", editTaskId=" + ((Object) this.editTaskId) + ')';
    }
}
