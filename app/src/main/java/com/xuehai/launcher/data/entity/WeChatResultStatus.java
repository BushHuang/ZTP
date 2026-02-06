package com.xuehai.launcher.data.entity;

import android.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/data/entity/WeChatResultStatus;", "", "code", "", "message", "", "color", "(Ljava/lang/String;IILjava/lang/String;I)V", "getCode", "()I", "getColor", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "DEFAULT", "WAITING", "OK", "SCANNED", "TIME_OUT", "CANCEL", "CODE_ERROR", "BIND_ERROR", "LOGIN_ERROR", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum WeChatResultStatus {
    DEFAULT(-1, "", Color.parseColor("#AAAAAA")),
    WAITING(-1, "", Color.parseColor("#AAAAAA")),
    OK(0, "成功", Color.parseColor("#30BE4B")),
    SCANNED(1, "扫码成功", Color.parseColor("#30BE4B")),
    TIME_OUT(2, "二维码已失效", Color.parseColor("#EB6657")),
    CANCEL(3, "你已取消本次登录", Color.parseColor("#EB6657")),
    CODE_ERROR(4, "获取二维码失败", Color.parseColor("#EB6657")),
    BIND_ERROR(5, "绑定失败", Color.parseColor("#EB6657")),
    LOGIN_ERROR(6, "二维码登录失败", Color.parseColor("#EB6657"));

    private final int code;
    private final int color;
    private String message;

    WeChatResultStatus(int i, String str, int i2) {
        this.code = i;
        this.message = str;
        this.color = i2;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getColor() {
        return this.color;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }
}
