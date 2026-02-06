package com.xuehai.message.sdk.client;

import com.xuehai.message.sdk.proto.Proto;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH&J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011"}, d2 = {"Lcom/xuehai/message/sdk/client/IClient;", "", "checkConnect", "", "close", "connect", "heartbeat", "isConnected", "", "onNetworkChange", "reconnect", "delayTimeMillis", "", "forceClose", "send", "proto", "Lcom/xuehai/message/sdk/proto/Proto;", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public interface IClient {
    void checkConnect();

    void close();

    void connect();

    void heartbeat();

    boolean isConnected();

    void onNetworkChange(boolean isConnected);

    void reconnect(long delayTimeMillis, boolean forceClose);

    boolean send(Proto proto);
}
