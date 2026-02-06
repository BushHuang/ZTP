package com.xuehai.message.sdk.proto;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/xuehai/message/sdk/proto/Echo;", "Lcom/xuehai/message/sdk/proto/Proto;", "()V", "ack", "", "getAck", "()B", "setAck", "(B)V", "message", "", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "decode", "", "buf", "Ljava/nio/ByteBuffer;", "encodeContent", "getCMD", "getLength", "", "isAsk", "", "toString", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class Echo extends Proto {
    private byte ack;
    private String message = "";

    public final void decode(ByteBuffer buf) {
        Intrinsics.checkParameterIsNotNull(buf, "buf");
        this.ack = buf.get();
        this.message = Proto.INSTANCE.readString(buf);
    }

    @Override
    public void encodeContent(ByteBuffer buf) {
        Intrinsics.checkParameterIsNotNull(buf, "buf");
        byte b = (byte) (this.ack + 1);
        this.ack = b;
        buf.put(b);
        Proto.INSTANCE.writeStringAndLength(buf, this.message);
    }

    public final byte getAck() {
        return this.ack;
    }

    @Override
    public byte getCMD() {
        return (byte) 50;
    }

    @Override
    public int getLength() {
        return this.message.length() + 5;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean isAsk() {
        return this.ack % 2 == 0;
    }

    public final void setAck(byte b) {
        this.ack = b;
    }

    public final void setMessage(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.message = str;
    }

    public String toString() {
        return "Echo(ack=" + ((int) this.ack) + ", message='" + this.message + "')";
    }
}
