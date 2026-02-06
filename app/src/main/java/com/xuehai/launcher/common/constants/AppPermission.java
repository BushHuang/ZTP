package com.xuehai.launcher.common.constants;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/common/constants/AppPermission;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "NULL", "CLEAR_ONLY", "DELETE_ONLY", "CLEAR_AND_DELETE", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum AppPermission {
    NULL(0),
    CLEAR_ONLY(1),
    DELETE_ONLY(2),
    CLEAR_AND_DELETE(3);

    private final int code;

    AppPermission(int i) {
        this.code = i;
    }

    public final int getCode() {
        return this.code;
    }
}
