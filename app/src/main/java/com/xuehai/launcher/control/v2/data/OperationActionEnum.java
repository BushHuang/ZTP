package com.xuehai.launcher.control.v2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/OperationActionEnum;", "", "action", "", "actionName", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getAction", "()I", "getActionName", "()Ljava/lang/String;", "OPEN", "STOP", "PAUSE", "SETTING", "DELETE", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum OperationActionEnum {
    OPEN(1, "开启"),
    STOP(2, "停用"),
    PAUSE(3, "临时解禁"),
    SETTING(4, "设置"),
    DELETE(5, "删除");


    public static final Companion INSTANCE = new Companion(null);
    private final int action;
    private final String actionName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/OperationActionEnum$Companion;", "", "()V", "getEnumByAction", "Lcom/xuehai/launcher/control/v2/data/OperationActionEnum;", "action", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OperationActionEnum getEnumByAction(int action) {
            for (OperationActionEnum operationActionEnum : OperationActionEnum.values()) {
                if (operationActionEnum.getAction() == action) {
                    return operationActionEnum;
                }
            }
            return OperationActionEnum.OPEN;
        }
    }

    OperationActionEnum(int i, String str) {
        this.action = i;
        this.actionName = str;
    }

    public final int getAction() {
        return this.action;
    }

    public final String getActionName() {
        return this.actionName;
    }
}
