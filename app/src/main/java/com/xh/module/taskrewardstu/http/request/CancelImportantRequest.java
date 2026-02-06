package com.xh.module.taskrewardstu.http.request;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/xh/module/taskrewardstu/http/request/CancelImportantRequest;", "", "startDateTime", "", "studentTaskId", "", "(JLjava/lang/String;)V", "getStartDateTime", "()J", "setStartDateTime", "(J)V", "getStudentTaskId", "()Ljava/lang/String;", "setStudentTaskId", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CancelImportantRequest {
    private long startDateTime;
    private String studentTaskId;

    public CancelImportantRequest(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "studentTaskId");
        this.startDateTime = j;
        this.studentTaskId = str;
    }

    public static CancelImportantRequest copy$default(CancelImportantRequest cancelImportantRequest, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = cancelImportantRequest.startDateTime;
        }
        if ((i & 2) != 0) {
            str = cancelImportantRequest.studentTaskId;
        }
        return cancelImportantRequest.copy(j, str);
    }

    public final long getStartDateTime() {
        return this.startDateTime;
    }

    public final String getStudentTaskId() {
        return this.studentTaskId;
    }

    public final CancelImportantRequest copy(long startDateTime, String studentTaskId) {
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        return new CancelImportantRequest(startDateTime, studentTaskId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancelImportantRequest)) {
            return false;
        }
        CancelImportantRequest cancelImportantRequest = (CancelImportantRequest) other;
        return this.startDateTime == cancelImportantRequest.startDateTime && Intrinsics.areEqual(this.studentTaskId, cancelImportantRequest.studentTaskId);
    }

    public final long getStartDateTime() {
        return this.startDateTime;
    }

    public final String getStudentTaskId() {
        return this.studentTaskId;
    }

    public int hashCode() {
        return (C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.startDateTime) * 31) + this.studentTaskId.hashCode();
    }

    public final void setStartDateTime(long j) {
        this.startDateTime = j;
    }

    public final void setStudentTaskId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.studentTaskId = str;
    }

    public String toString() {
        return "CancelImportantRequest(startDateTime=" + this.startDateTime + ", studentTaskId=" + this.studentTaskId + ')';
    }
}
