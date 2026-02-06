package com.xuehai.message.sdk;

import com.xuehai.message.sdk.decode.PacketDecoder;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\f"}, d2 = {"Lcom/xuehai/message/sdk/SocketEvent;", "", "onEvent", "", "code", "", "description", "", "onReceiver", "packageDecoder", "Lcom/xuehai/message/sdk/decode/PacketDecoder;", "Companion", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public interface SocketEvent {
    public static final int CONNECT_CLOSED = 200;
    public static final int CONNECT_FAIL = 100;
    public static final int CONNECT_OK = 0;

    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int SEND_MSG_FAILED = 300;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/xuehai/message/sdk/SocketEvent$Companion;", "", "()V", "CONNECT_CLOSED", "", "CONNECT_FAIL", "CONNECT_OK", "SEND_MSG_FAILED", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        static final Companion $$INSTANCE = new Companion();
        public static final int CONNECT_CLOSED = 200;
        public static final int CONNECT_FAIL = 100;
        public static final int CONNECT_OK = 0;
        public static final int SEND_MSG_FAILED = 300;

        private Companion() {
        }
    }

    void onEvent(int code, String description);

    void onReceiver(PacketDecoder packageDecoder);
}
