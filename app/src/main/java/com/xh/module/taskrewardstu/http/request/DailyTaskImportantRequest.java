package com.xh.module.taskrewardstu.http.request;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJL\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u000bHÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006."}, d2 = {"Lcom/xh/module/taskrewardstu/http/request/DailyTaskImportantRequest;", "", "important", "", "localId", "", "startDateTime", "", "studentId", "studentTaskId", "type", "", "(ZLjava/lang/String;JJLjava/lang/String;Ljava/lang/Integer;)V", "getImportant", "()Z", "setImportant", "(Z)V", "getLocalId", "()Ljava/lang/String;", "setLocalId", "(Ljava/lang/String;)V", "getStartDateTime", "()J", "setStartDateTime", "(J)V", "getStudentId", "setStudentId", "getStudentTaskId", "setStudentTaskId", "getType", "()Ljava/lang/Integer;", "setType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ZLjava/lang/String;JJLjava/lang/String;Ljava/lang/Integer;)Lcom/xh/module/taskrewardstu/http/request/DailyTaskImportantRequest;", "equals", "other", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DailyTaskImportantRequest {
    private boolean important;
    private String localId;
    private long startDateTime;
    private long studentId;
    private String studentTaskId;
    private Integer type;

    public DailyTaskImportantRequest(boolean z, String str, long j, long j2, String str2, Integer num) {
        Intrinsics.checkNotNullParameter(str, "localId");
        Intrinsics.checkNotNullParameter(str2, "studentTaskId");
        this.important = z;
        this.localId = str;
        this.startDateTime = j;
        this.studentId = j2;
        this.studentTaskId = str2;
        this.type = num;
    }

    public final boolean getImportant() {
        return this.important;
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final long getStartDateTime() {
        return this.startDateTime;
    }

    public final long getStudentId() {
        return this.studentId;
    }

    public final String getStudentTaskId() {
        return this.studentTaskId;
    }

    public final Integer getType() {
        return this.type;
    }

    public final DailyTaskImportantRequest copy(boolean important, String localId, long startDateTime, long studentId, String studentTaskId, Integer type) {
        Intrinsics.checkNotNullParameter(localId, "localId");
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        return new DailyTaskImportantRequest(important, localId, startDateTime, studentId, studentTaskId, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskImportantRequest)) {
            return false;
        }
        DailyTaskImportantRequest dailyTaskImportantRequest = (DailyTaskImportantRequest) other;
        return this.important == dailyTaskImportantRequest.important && Intrinsics.areEqual(this.localId, dailyTaskImportantRequest.localId) && this.startDateTime == dailyTaskImportantRequest.startDateTime && this.studentId == dailyTaskImportantRequest.studentId && Intrinsics.areEqual(this.studentTaskId, dailyTaskImportantRequest.studentTaskId) && Intrinsics.areEqual(this.type, dailyTaskImportantRequest.type);
    }

    public final boolean getImportant() {
        return this.important;
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final long getStartDateTime() {
        return this.startDateTime;
    }

    public final long getStudentId() {
        return this.studentId;
    }

    public final String getStudentTaskId() {
        return this.studentTaskId;
    }

    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        boolean z = this.important;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = ((((((((r0 * 31) + this.localId.hashCode()) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.startDateTime)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.studentId)) * 31) + this.studentTaskId.hashCode()) * 31;
        Integer num = this.type;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final void setImportant(boolean z) {
        this.important = z;
    }

    public final void setLocalId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localId = str;
    }

    public final void setStartDateTime(long j) {
        this.startDateTime = j;
    }

    public final void setStudentId(long j) {
        this.studentId = j;
    }

    public final void setStudentTaskId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.studentTaskId = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public String toString() {
        return "DailyTaskImportantRequest(important=" + this.important + ", localId=" + this.localId + ", startDateTime=" + this.startDateTime + ", studentId=" + this.studentId + ", studentTaskId=" + this.studentTaskId + ", type=" + this.type + ')';
    }
}
