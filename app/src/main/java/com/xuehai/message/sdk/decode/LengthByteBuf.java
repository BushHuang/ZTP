package com.xuehai.message.sdk.decode;

import com.xuehai.message.sdk.proto.PacketEncoder;
import java.io.InputStream;
import java.net.SocketException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\u0003J\u0016\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xuehai/message/sdk/decode/LengthByteBuf;", "Lcom/xuehai/message/sdk/decode/ByteBuf;", "defaultLength", "", "(I)V", "bodyLength", "lbuf", "Ljava/nio/ByteBuffer;", "kotlin.jvm.PlatformType", "verified", "", "getBodyLength", "read", "inputStream", "Ljava/io/InputStream;", "lengthByte", "", "verify", "", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class LengthByteBuf extends ByteBuf {
    private int bodyLength;
    private final ByteBuffer lbuf;
    private boolean verified;

    public LengthByteBuf(int i) {
        super(i);
        this.lbuf = ByteBuffer.allocate(4);
    }

    public final int getBodyLength() {
        return this.bodyLength;
    }

    public final boolean read(InputStream inputStream, byte lengthByte) {
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        int lenOfBytes = PacketEncoder.Length.INSTANCE.getLenOfBytes(lengthByte) & 255;
        if (!super.read(inputStream, lenOfBytes - getDataLength())) {
            return false;
        }
        int i = lengthByte & 63;
        this.bodyLength = 0;
        if (lenOfBytes > 0) {
            this.lbuf.clear();
            this.lbuf.limit(lenOfBytes);
            this.lbuf.put(get());
            this.lbuf.flip();
            i <<= lenOfBytes * 8;
            for (int i2 = lenOfBytes - 1; i2 >= 0; i2--) {
                i |= (this.lbuf.get() & 255) << (i2 * 8);
            }
        }
        int i3 = i - 3;
        this.bodyLength = i3;
        return i3 >= 0;
    }

    public final void verify() throws SocketException {
        int i;
        if (this.verified || ((i = this.bodyLength) >= 0 && i <= 10485760)) {
            this.verified = true;
            return;
        }
        throw new SocketException("获取数据包长度异常: " + this.bodyLength);
    }
}
