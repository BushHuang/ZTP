package com.xuehai.service.control;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/xuehai/service/control/SceneControl;", "Lcom/xuehai/service/control/TimeControl;", "beginTime", "", "endTime", "message", "", "(JJLjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getForwardMinute", "", "timeMillis", "expectMin", "business_release"}, k = 1, mv = {1, 1, 15})
public final class SceneControl extends TimeControl {
    private final String message;

    public SceneControl(long j, long j2, String str) {
        super(j, j2);
        this.message = str;
    }

    public SceneControl(long j, long j2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, (i & 4) != 0 ? (String) null : str);
    }

    @Override
    public int getForwardMinute(long timeMillis, int expectMin) {
        return -1;
    }

    public final String getMessage() {
        return this.message;
    }
}
