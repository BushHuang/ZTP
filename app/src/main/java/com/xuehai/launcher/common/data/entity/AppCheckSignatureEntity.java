package com.xuehai.launcher.common.data.entity;

import java.io.Serializable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0010\u001a\u00020\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/AppCheckSignatureEntity;", "Ljava/io/Serializable;", "()V", "packageName", "", "getPackageName", "()Ljava/lang/String;", "setPackageName", "(Ljava/lang/String;)V", "passed", "", "getPassed", "()Ljava/lang/Boolean;", "setPassed", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "isSignError", "Companion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppCheckSignatureEntity implements Serializable {
    private static final long serialVersionUID = -110;
    private String packageName;
    private Boolean passed;

    public final String getPackageName() {
        return this.packageName;
    }

    public final Boolean getPassed() {
        return this.passed;
    }

    public final boolean isSignError() {
        if (this.passed != null) {
            return !r0.booleanValue();
        }
        return false;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPassed(Boolean bool) {
        this.passed = bool;
    }
}
