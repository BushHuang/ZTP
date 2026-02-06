package com.xuehai.launcher.user.login;

import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.component.MyLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u000eR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/user/login/InputMode;", "", "()V", "input", "Ljava/lang/StringBuilder;", "getInput", "()Ljava/lang/StringBuilder;", "setInput", "(Ljava/lang/StringBuilder;)V", "a", "", "b", "clear", "isDefault", "", "isDev", "isScan", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class InputMode {
    private static final String TAG = "[Lc]::InputMode";
    private StringBuilder input = new StringBuilder();

    public final void a() {
        this.input.append("A");
        if (this.input.length() > 15) {
            clear();
        }
        if (ClientConfig.INSTANCE.isDebug()) {
            MyLog.v("[Lc]::InputMode", "a: " + ((Object) this.input));
        }
    }

    public final void b() {
        this.input.append("B");
        if (this.input.length() > 15) {
            clear();
        }
        if (ClientConfig.INSTANCE.isDebug()) {
            MyLog.v("[Lc]::InputMode", "b: " + ((Object) this.input));
        }
    }

    public final void clear() {
        StringsKt.clear(this.input);
    }

    public final StringBuilder getInput() {
        return this.input;
    }

    public final boolean isDefault() {
        return Intrinsics.areEqual("ABBAAB", this.input.toString());
    }

    public final boolean isDev() {
        return Intrinsics.areEqual("ABBBBBAAABBB", this.input.toString());
    }

    public final boolean isScan() {
        return Intrinsics.areEqual("ABAABA", this.input.toString());
    }

    public final void setInput(StringBuilder sb) {
        Intrinsics.checkNotNullParameter(sb, "<set-?>");
        this.input = sb;
    }
}
