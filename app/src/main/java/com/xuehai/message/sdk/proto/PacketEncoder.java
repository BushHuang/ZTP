package com.xuehai.message.sdk.proto;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\r"}, d2 = {"Lcom/xuehai/message/sdk/proto/PacketEncoder;", "", "()V", "encode", "Ljava/nio/ByteBuffer;", "proto", "Lcom/xuehai/message/sdk/proto/Proto;", "writeLength", "", "buf", "l", "", "Length", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class PacketEncoder {
    public static final PacketEncoder INSTANCE = new PacketEncoder();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0005¨\u0006\u0015"}, d2 = {"Lcom/xuehai/message/sdk/proto/PacketEncoder$Length;", "", "()V", "value", "", "(I)V", "lenOfBytes", "", "getLenOfBytes", "()B", "setLenOfBytes", "(B)V", "getValue", "()I", "setValue", "read", "", "buf", "Ljava/nio/ByteBuffer;", "write", "Companion", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
    public static final class Length {

        public static final Companion INSTANCE = new Companion(null);
        public static final int FLAG_MASK = 3;
        public static final int VALUE_MASK = 1073741823;
        private byte lenOfBytes;
        private int value;

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004J\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/message/sdk/proto/PacketEncoder$Length$Companion;", "", "()V", "FLAG_MASK", "", "VALUE_MASK", "getLenOfBytes", "", "i", "getLengthOfValue", "bytes", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
        public static final class Companion {
            private Companion() {
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final byte getLenOfBytes(int i) {
                return (byte) ((i >> 6) & 3);
            }

            public final int getLengthOfValue(int bytes, int i) {
                return ((1 << ((bytes * 8) - 2)) - 1) & i;
            }
        }

        public Length() {
        }

        public Length(int i) {
            for (int i2 = i >> 6; i2 > 0; i2 >>= 8) {
                this.lenOfBytes = (byte) (this.lenOfBytes + 1);
            }
            this.value = i;
        }

        public final byte getLenOfBytes() {
            return this.lenOfBytes;
        }

        public final int getValue() {
            return this.value;
        }

        public final void read(ByteBuffer buf) {
            Intrinsics.checkParameterIsNotNull(buf, "buf");
            byte lenOfBytes = INSTANCE.getLenOfBytes(buf.get(3));
            this.lenOfBytes = lenOfBytes;
            for (int i = lenOfBytes; i >= 0; i--) {
                this.value |= ((byte) (buf.get() & ((byte) 255))) << (i * 8);
            }
        }

        public final void setLenOfBytes(byte b) {
            this.lenOfBytes = b;
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public final void write(ByteBuffer buf) {
            Intrinsics.checkParameterIsNotNull(buf, "buf");
            int i = this.lenOfBytes;
            int i2 = (((byte) (((byte) 3) & i)) << ((i * 8) + 6)) | (this.value & 1073741823);
            while (i >= 0) {
                buf.put((byte) ((i2 >> (i * 8)) & 255));
                i--;
            }
        }
    }

    private PacketEncoder() {
    }

    private final void writeLength(ByteBuffer buf, int l) {
        new Length(l).write(buf);
    }

    public final ByteBuffer encode(Proto proto) {
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        ByteBuffer byteBufferAllocate = proto.allocate();
        byteBufferAllocate.clear();
        byteBufferAllocate.put((byte) 9);
        byteBufferAllocate.put(proto.getVersion());
        byteBufferAllocate.put(proto.getCMD());
        writeLength(byteBufferAllocate, proto.getLength());
        proto.encodeContent(byteBufferAllocate);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }
}
