package com.xuehai.launcher.control.v2.data;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ProgramType;", "", "value", "", "des", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getDes", "()Ljava/lang/String;", "getValue", "()I", "APP", "PLUGIN", "EXTERNAL", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum ProgramType {
    APP(0, "应用"),
    PLUGIN(1, "插件应用"),
    EXTERNAL(2, "三方应用");

    private final String des;
    private final int value;

    ProgramType(int i, String str) {
        this.value = i;
        this.des = str;
    }

    public final String getDes() {
        return this.des;
    }

    public final String getDes(int value) {
        ProgramType programType = APP;
        if (value == programType.value) {
            return programType.des;
        }
        ProgramType programType2 = PLUGIN;
        if (value == programType2.value) {
            return programType2.des;
        }
        ProgramType programType3 = EXTERNAL;
        return value == programType3.value ? programType3.des : programType.des;
    }

    public final int getValue() {
        return this.value;
    }
}
