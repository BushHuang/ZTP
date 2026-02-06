package com.xuehai.message.sdk.proto;

import com.xuehai.message.sdk.PushCore;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016¨\u0006\r"}, d2 = {"Lcom/xuehai/message/sdk/proto/Heartbeat;", "Lcom/xuehai/message/sdk/proto/Proto;", "()V", "allocate", "Ljava/nio/ByteBuffer;", "encodeContent", "", "buf", "getCMD", "", "getLength", "", "getVersion", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class Heartbeat extends Proto {
    @Override
    public ByteBuffer allocate() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
        Intrinsics.checkExpressionValueIsNotNull(byteBufferAllocate, "ByteBuffer.allocate(5)");
        return byteBufferAllocate;
    }

    @Override
    public void encodeContent(ByteBuffer buf) {
        Intrinsics.checkParameterIsNotNull(buf, "buf");
        buf.put(PushCore.INSTANCE.isScreenOn() ? (byte) 1 : (byte) 0);
    }

    @Override
    public byte getCMD() {
        return (byte) 1;
    }

    @Override
    public int getLength() {
        return 4;
    }

    @Override
    public byte getVersion() {
        return (byte) 3;
    }
}
