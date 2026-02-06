package com.xuehai.launcher.common.http.request;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/common/http/request/SessionState;", "", "()V", "Enable", "Failed", "Lcom/xuehai/launcher/common/http/request/SessionState$Enable;", "Lcom/xuehai/launcher/common/http/request/SessionState$Failed;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class SessionState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/http/request/SessionState$Enable;", "Lcom/xuehai/launcher/common/http/request/SessionState;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Enable extends SessionState {
        public static final Enable INSTANCE = new Enable();

        private Enable() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/http/request/SessionState$Failed;", "Lcom/xuehai/launcher/common/http/request/SessionState;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Failed extends SessionState {
        public static final Failed INSTANCE = new Failed();

        private Failed() {
            super(null);
        }
    }

    private SessionState() {
    }

    public SessionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
