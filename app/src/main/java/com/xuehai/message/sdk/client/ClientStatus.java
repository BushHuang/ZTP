package com.xuehai.message.sdk.client;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/xuehai/message/sdk/client/ClientStatus;", "", "status", "", "(Ljava/lang/String;II)V", "getStatus", "()I", "UN_KNOW", "CONNECTING", "CONNECTED", "DISCONNECTED", "PRE_TO_CONNECT", "SHUTDOWN", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public enum ClientStatus {
    UN_KNOW(0),
    CONNECTING(1),
    CONNECTED(2),
    DISCONNECTED(3),
    PRE_TO_CONNECT(4),
    SHUTDOWN(5);

    private final int status;

    ClientStatus(int i) {
        this.status = i;
    }

    public final int getStatus() {
        return this.status;
    }
}
