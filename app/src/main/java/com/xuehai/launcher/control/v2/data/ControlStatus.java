package com.xuehai.launcher.control.v2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ControlStatus;", "", "value", "", "des", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getDes", "()Ljava/lang/String;", "getValue", "()I", "OPEN_CONTROL", "CLOSE_CONTROL", "PAUSE_CONTROL", "NONE", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum ControlStatus {
    OPEN_CONTROL(0, "开启管控"),
    CLOSE_CONTROL(1, "未启用"),
    PAUSE_CONTROL(2, "临时解禁"),
    NONE(3, "取消操作");


    public static final Companion INSTANCE = new Companion(null);
    private final String des;
    private final int value;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ControlStatus$Companion;", "", "()V", "obtain", "Lcom/xuehai/launcher/control/v2/data/ControlStatus;", "status", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ControlStatus obtain(int status) {
            return status == ControlStatus.OPEN_CONTROL.getValue() ? ControlStatus.OPEN_CONTROL : status == ControlStatus.CLOSE_CONTROL.getValue() ? ControlStatus.CLOSE_CONTROL : status == ControlStatus.NONE.getValue() ? ControlStatus.NONE : ControlStatus.OPEN_CONTROL;
        }
    }

    ControlStatus(int i, String str) {
        this.value = i;
        this.des = str;
    }

    public final String getDes() {
        return this.des;
    }

    public final String getDes(int value) {
        ControlStatus controlStatus = OPEN_CONTROL;
        if (value == controlStatus.value) {
            return controlStatus.des;
        }
        ControlStatus controlStatus2 = CLOSE_CONTROL;
        if (value == controlStatus2.value) {
            return controlStatus2.des;
        }
        ControlStatus controlStatus3 = PAUSE_CONTROL;
        if (value == controlStatus3.value) {
            return controlStatus3.des;
        }
        ControlStatus controlStatus4 = NONE;
        return value == controlStatus4.value ? controlStatus4.des : controlStatus.des;
    }

    public final int getValue() {
        return this.value;
    }
}
