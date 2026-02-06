package com.xuehai.launcher.common.data.entity;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/ControlSwitchResponse;", "", "()V", "classId", "", "getClassId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "disableUntil", "getDisableUntil", "setDisableUntil", "(Ljava/lang/Long;)V", "packageName", "", "getPackageName", "()Ljava/lang/String;", "setPackageName", "(Ljava/lang/String;)V", "status", "", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlSwitchResponse {
    private final Long classId;
    private Long disableUntil;
    private String packageName;
    private Integer status;

    public final Long getClassId() {
        return this.classId;
    }

    public final Long getDisableUntil() {
        return this.disableUntil;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final void setDisableUntil(Long l) {
        this.disableUntil = l;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }
}
