package com.xh.module.taskrewardstu.modules.message.model;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006 "}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/model/CreateMessageReq;", "", "localId", "", "studentId", "", "userId", "content", "(Ljava/lang/String;JJLjava/lang/String;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getLocalId", "setLocalId", "getStudentId", "()J", "setStudentId", "(J)V", "getUserId", "setUserId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CreateMessageReq {
    private String content;
    private String localId;
    private long studentId;
    private long userId;

    public CreateMessageReq(String str, long j, long j2, String str2) {
        Intrinsics.checkNotNullParameter(str2, "content");
        this.localId = str;
        this.studentId = j;
        this.userId = j2;
        this.content = str2;
    }

    public CreateMessageReq(String str, long j, long j2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? 0L : j2, str2);
    }

    public static CreateMessageReq copy$default(CreateMessageReq createMessageReq, String str, long j, long j2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createMessageReq.localId;
        }
        if ((i & 2) != 0) {
            j = createMessageReq.studentId;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = createMessageReq.userId;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            str2 = createMessageReq.content;
        }
        return createMessageReq.copy(str, j3, j4, str2);
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final long getStudentId() {
        return this.studentId;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final String getContent() {
        return this.content;
    }

    public final CreateMessageReq copy(String localId, long studentId, long userId, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new CreateMessageReq(localId, studentId, userId, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateMessageReq)) {
            return false;
        }
        CreateMessageReq createMessageReq = (CreateMessageReq) other;
        return Intrinsics.areEqual(this.localId, createMessageReq.localId) && this.studentId == createMessageReq.studentId && this.userId == createMessageReq.userId && Intrinsics.areEqual(this.content, createMessageReq.content);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final long getStudentId() {
        return this.studentId;
    }

    public final long getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.localId;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.studentId)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.userId)) * 31) + this.content.hashCode();
    }

    public final void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setLocalId(String str) {
        this.localId = str;
    }

    public final void setStudentId(long j) {
        this.studentId = j;
    }

    public final void setUserId(long j) {
        this.userId = j;
    }

    public String toString() {
        return "CreateMessageReq(localId=" + ((Object) this.localId) + ", studentId=" + this.studentId + ", userId=" + this.userId + ", content=" + this.content + ')';
    }
}
