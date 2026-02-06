package com.xuehai.launcher.data.entity;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001e\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/data/entity/ControlSwitchRequest;", "", "()V", "classId", "", "getClassId", "()Ljava/lang/Long;", "setClassId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "disableDuration", "getDisableDuration", "setDisableDuration", "operator", "getOperator", "setOperator", "packageName", "", "getPackageName", "()Ljava/lang/String;", "setPackageName", "(Ljava/lang/String;)V", "status", "", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlSwitchRequest {
    private Long classId;
    private Long disableDuration;
    private Long operator;
    private String packageName;
    private Integer status;

    public final Long getClassId() {
        return this.classId;
    }

    public final Long getDisableDuration() {
        return this.disableDuration;
    }

    public final Long getOperator() {
        return this.operator;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final void setClassId(Long l) {
        this.classId = l;
    }

    public final void setDisableDuration(Long l) {
        this.disableDuration = l;
    }

    public final void setOperator(Long l) {
        this.operator = l;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }
}
