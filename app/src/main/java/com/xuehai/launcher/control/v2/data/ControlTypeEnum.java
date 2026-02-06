package com.xuehai.launcher.control.v2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ControlTypeEnum;", "", "type", "", "controlName", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getControlName", "()Ljava/lang/String;", "getType", "()I", "CLASSHOUR", "CURFEWS", "HOLIDAY_AUTO_CANCEL", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum ControlTypeEnum {
    CLASSHOUR(1, "课时管控"),
    CURFEWS(2, "夜禁管控"),
    HOLIDAY_AUTO_CANCEL(3, "节假日管控");


    public static final Companion INSTANCE = new Companion(null);
    private final String controlName;
    private final int type;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ControlTypeEnum$Companion;", "", "()V", "getEnumByAction", "Lcom/xuehai/launcher/control/v2/data/ControlTypeEnum;", "type", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ControlTypeEnum getEnumByAction(int type) {
            for (ControlTypeEnum controlTypeEnum : ControlTypeEnum.values()) {
                if (controlTypeEnum.getType() == type) {
                    return controlTypeEnum;
                }
            }
            return ControlTypeEnum.CLASSHOUR;
        }
    }

    ControlTypeEnum(int i, String str) {
        this.type = i;
        this.controlName = str;
    }

    public final String getControlName() {
        return this.controlName;
    }

    public final int getType() {
        return this.type;
    }
}
