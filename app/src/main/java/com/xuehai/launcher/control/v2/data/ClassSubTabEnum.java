package com.xuehai.launcher.control.v2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ClassSubTabEnum;", "", "id", "", "title", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "PACKAGE_TAB", "STUDENT_TAB", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum ClassSubTabEnum {
    PACKAGE_TAB(0, "应用"),
    STUDENT_TAB(1, "学生");


    public static final Companion INSTANCE = new Companion(null);
    private final int id;
    private final String title;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ClassSubTabEnum$Companion;", "", "()V", "valueOf", "Lcom/xuehai/launcher/control/v2/data/ClassSubTabEnum;", "value", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClassSubTabEnum valueOf(int value) {
            if (value != ClassSubTabEnum.PACKAGE_TAB.getId() && value == ClassSubTabEnum.STUDENT_TAB.getId()) {
                return ClassSubTabEnum.STUDENT_TAB;
            }
            return ClassSubTabEnum.PACKAGE_TAB;
        }
    }

    ClassSubTabEnum(int i, String str) {
        this.id = i;
        this.title = str;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }
}
