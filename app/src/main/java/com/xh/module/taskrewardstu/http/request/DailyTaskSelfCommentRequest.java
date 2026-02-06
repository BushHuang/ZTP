package com.xh.module.taskrewardstu.http.request;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\u0010\fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bHÆ\u0003JK\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010\u0010¨\u0006-"}, d2 = {"Lcom/xh/module/taskrewardstu/http/request/DailyTaskSelfCommentRequest;", "", "comment", "", "localId", "", "startDateTime", "", "studentTaskId", "type", "pictureUrlList", "", "(ILjava/lang/String;JLjava/lang/String;ILjava/util/List;)V", "getComment", "()I", "setComment", "(I)V", "getLocalId", "()Ljava/lang/String;", "setLocalId", "(Ljava/lang/String;)V", "getPictureUrlList", "()Ljava/util/List;", "setPictureUrlList", "(Ljava/util/List;)V", "getStartDateTime", "()J", "setStartDateTime", "(J)V", "getStudentTaskId", "setStudentTaskId", "getType", "setType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DailyTaskSelfCommentRequest {
    private int comment;
    private String localId;
    private List<String> pictureUrlList;
    private long startDateTime;
    private String studentTaskId;
    private int type;

    public DailyTaskSelfCommentRequest(int i, String str, long j, String str2, int i2, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "localId");
        Intrinsics.checkNotNullParameter(str2, "studentTaskId");
        Intrinsics.checkNotNullParameter(list, "pictureUrlList");
        this.comment = i;
        this.localId = str;
        this.startDateTime = j;
        this.studentTaskId = str2;
        this.type = i2;
        this.pictureUrlList = list;
    }

    public static DailyTaskSelfCommentRequest copy$default(DailyTaskSelfCommentRequest dailyTaskSelfCommentRequest, int i, String str, long j, String str2, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = dailyTaskSelfCommentRequest.comment;
        }
        if ((i3 & 2) != 0) {
            str = dailyTaskSelfCommentRequest.localId;
        }
        String str3 = str;
        if ((i3 & 4) != 0) {
            j = dailyTaskSelfCommentRequest.startDateTime;
        }
        long j2 = j;
        if ((i3 & 8) != 0) {
            str2 = dailyTaskSelfCommentRequest.studentTaskId;
        }
        String str4 = str2;
        if ((i3 & 16) != 0) {
            i2 = dailyTaskSelfCommentRequest.type;
        }
        int i4 = i2;
        if ((i3 & 32) != 0) {
            list = dailyTaskSelfCommentRequest.pictureUrlList;
        }
        return dailyTaskSelfCommentRequest.copy(i, str3, j2, str4, i4, list);
    }

    public final int getComment() {
        return this.comment;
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

    public final int getType() {
        return this.type;
    }

    public final List<String> component6() {
        return this.pictureUrlList;
    }

    public final DailyTaskSelfCommentRequest copy(int comment, String localId, long startDateTime, String studentTaskId, int type, List<String> pictureUrlList) {
        Intrinsics.checkNotNullParameter(localId, "localId");
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        Intrinsics.checkNotNullParameter(pictureUrlList, "pictureUrlList");
        return new DailyTaskSelfCommentRequest(comment, localId, startDateTime, studentTaskId, type, pictureUrlList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskSelfCommentRequest)) {
            return false;
        }
        DailyTaskSelfCommentRequest dailyTaskSelfCommentRequest = (DailyTaskSelfCommentRequest) other;
        return this.comment == dailyTaskSelfCommentRequest.comment && Intrinsics.areEqual(this.localId, dailyTaskSelfCommentRequest.localId) && this.startDateTime == dailyTaskSelfCommentRequest.startDateTime && Intrinsics.areEqual(this.studentTaskId, dailyTaskSelfCommentRequest.studentTaskId) && this.type == dailyTaskSelfCommentRequest.type && Intrinsics.areEqual(this.pictureUrlList, dailyTaskSelfCommentRequest.pictureUrlList);
    }

    public final int getComment() {
        return this.comment;
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final List<String> getPictureUrlList() {
        return this.pictureUrlList;
    }

    public final long getStartDateTime() {
        return this.startDateTime;
    }

    public final String getStudentTaskId() {
        return this.studentTaskId;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((this.comment * 31) + this.localId.hashCode()) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.startDateTime)) * 31) + this.studentTaskId.hashCode()) * 31) + this.type) * 31) + this.pictureUrlList.hashCode();
    }

    public final void setComment(int i) {
        this.comment = i;
    }

    public final void setLocalId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localId = str;
    }

    public final void setPictureUrlList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.pictureUrlList = list;
    }

    public final void setStartDateTime(long j) {
        this.startDateTime = j;
    }

    public final void setStudentTaskId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.studentTaskId = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "DailyTaskSelfCommentRequest(comment=" + this.comment + ", localId=" + this.localId + ", startDateTime=" + this.startDateTime + ", studentTaskId=" + this.studentTaskId + ", type=" + this.type + ", pictureUrlList=" + this.pictureUrlList + ')';
    }
}
