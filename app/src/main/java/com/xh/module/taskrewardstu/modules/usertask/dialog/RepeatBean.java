package com.xh.module.taskrewardstu.modules.usertask.dialog;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/RepeatBean;", "", "type", "", "text", "", "tip", "index", "(ILjava/lang/String;Ljava/lang/String;I)V", "getIndex", "()I", "getText", "()Ljava/lang/String;", "getTip", "getType", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RepeatBean {
    private final int index;
    private final String text;
    private final String tip;
    private final int type;

    public RepeatBean(int i, String str, String str2, int i2) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(str2, "tip");
        this.type = i;
        this.text = str;
        this.tip = str2;
        this.index = i2;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTip() {
        return this.tip;
    }

    public final int getType() {
        return this.type;
    }
}
