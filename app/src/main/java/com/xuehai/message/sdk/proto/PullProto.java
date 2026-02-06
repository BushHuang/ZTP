package com.xuehai.message.sdk.proto;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/xuehai/message/sdk/proto/PullProto;", "Lcom/xuehai/message/sdk/proto/Proto;", "()V", "end", "", "getEnd", "()I", "setEnd", "(I)V", "start", "getStart", "setStart", "encodeContent", "", "buf", "Ljava/nio/ByteBuffer;", "getCMD", "", "getLength", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class PullProto extends Proto {
    private int end = 10;
    private int start;

    @Override
    public void encodeContent(ByteBuffer buf) {
        Intrinsics.checkParameterIsNotNull(buf, "buf");
        buf.putInt(this.start);
        buf.putInt(this.end);
    }

    @Override
    public byte getCMD() {
        return (byte) 5;
    }

    public final int getEnd() {
        return this.end;
    }

    @Override
    public int getLength() {
        return 11;
    }

    public final int getStart() {
        return this.start;
    }

    public final void setEnd(int i) {
        this.end = i;
    }

    public final void setStart(int i) {
        this.start = i;
    }
}
