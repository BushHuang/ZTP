package com.xh.module.taskrewardstu.http.request;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/xh/module/taskrewardstu/http/request/DailyTaskDeleteRequest;", "", "localId", "", "startDateTime", "", "studentTaskId", "(Ljava/lang/String;JLjava/lang/String;)V", "getLocalId", "()Ljava/lang/String;", "setLocalId", "(Ljava/lang/String;)V", "getStartDateTime", "()J", "setStartDateTime", "(J)V", "getStudentTaskId", "setStudentTaskId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DailyTaskDeleteRequest {
    private String localId;
    private long startDateTime;
    private String studentTaskId;

    public DailyTaskDeleteRequest(String str, long j, String str2) {
        Intrinsics.checkNotNullParameter(str, "localId");
        Intrinsics.checkNotNullParameter(str2, "studentTaskId");
        this.localId = str;
        this.startDateTime = j;
        this.studentTaskId = str2;
    }

    public static DailyTaskDeleteRequest copy$default(DailyTaskDeleteRequest dailyTaskDeleteRequest, String str, long j, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dailyTaskDeleteRequest.localId;
        }
        if ((i & 2) != 0) {
            j = dailyTaskDeleteRequest.startDateTime;
        }
        if ((i & 4) != 0) {
            str2 = dailyTaskDeleteRequest.studentTaskId;
        }
        return dailyTaskDeleteRequest.copy(str, j, str2);
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final long getStartDateTime() {
        return this.startDateTime;
    }

    public final String getStudentTaskId() {
        return this.studentTaskId;
    }

    public final DailyTaskDeleteRequest copy(String localId, long startDateTime, String studentTaskId) {
        Intrinsics.checkNotNullParameter(localId, "localId");
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        return new DailyTaskDeleteRequest(localId, startDateTime, studentTaskId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskDeleteRequest)) {
            return false;
        }
        DailyTaskDeleteRequest dailyTaskDeleteRequest = (DailyTaskDeleteRequest) other;
        return Intrinsics.areEqual(this.localId, dailyTaskDeleteRequest.localId) && this.startDateTime == dailyTaskDeleteRequest.startDateTime && Intrinsics.areEqual(this.studentTaskId, dailyTaskDeleteRequest.studentTaskId);
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final long getStartDateTime() {
        return this.startDateTime;
    }

    public final String getStudentTaskId() {
        return this.studentTaskId;
    }

    public int hashCode() {
        return (((this.localId.hashCode() * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.startDateTime)) * 31) + this.studentTaskId.hashCode();
    }

    public final void setLocalId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localId = str;
    }

    public final void setStartDateTime(long j) {
        this.startDateTime = j;
    }

    public final void setStudentTaskId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.studentTaskId = str;
    }

    public String toString() {
        return "DailyTaskDeleteRequest(localId=" + this.localId + ", startDateTime=" + this.startDateTime + ", studentTaskId=" + this.studentTaskId + ')';
    }
}
