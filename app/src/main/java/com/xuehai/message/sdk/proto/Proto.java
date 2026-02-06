package com.xuehai.message.sdk.proto;

import com.xuehai.message.sdk.proto.PacketEncoder;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"Lcom/xuehai/message/sdk/proto/Proto;", "", "()V", "allocate", "Ljava/nio/ByteBuffer;", "encodeContent", "", "buf", "getCMD", "", "getLength", "", "getVersion", "Companion", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public abstract class Proto {

    public static final Companion INSTANCE = new Companion(null);
    public static final byte FORMAT = 0;
    public static final int HEADER_CMD_POS = 2;
    public static final int HEADER_FF_LENGTH = 3;
    public static final int HEADER_LENGTH_POS = 3;
    public static final int HEADER_MINIMUM_LENGTH = 4;
    public static final byte MAGIC = 9;
    public static final int MAX_PACKET_LENGTH = 10485760;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xuehai/message/sdk/proto/Proto$Companion;", "", "()V", "FORMAT", "", "HEADER_CMD_POS", "", "HEADER_FF_LENGTH", "HEADER_LENGTH_POS", "HEADER_MINIMUM_LENGTH", "MAGIC", "MAX_PACKET_LENGTH", "readString", "", "buf", "Ljava/nio/ByteBuffer;", "writeStringAndLength", "", "s", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String readString(ByteBuffer buf) {
            Intrinsics.checkParameterIsNotNull(buf, "buf");
            byte[] bArr = new byte[buf.get() & 255];
            buf.get(bArr);
            return new String(bArr, Charsets.UTF_8);
        }

        public final void writeStringAndLength(ByteBuffer buf, String s) {
            Intrinsics.checkParameterIsNotNull(buf, "buf");
            Intrinsics.checkParameterIsNotNull(s, "s");
            byte[] bytes = s.getBytes(Charsets.UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            buf.put((byte) bytes.length);
            buf.put(bytes);
        }
    }

    public ByteBuffer allocate() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(getLength() + new PacketEncoder.Length(getLength()).getLenOfBytes() + 1);
        Intrinsics.checkExpressionValueIsNotNull(byteBufferAllocate, "ByteBuffer.allocate(getL…Length()).lenOfBytes + 1)");
        return byteBufferAllocate;
    }

    public abstract void encodeContent(ByteBuffer buf);

    public abstract byte getCMD();

    public abstract int getLength();

    public byte getVersion() {
        return (byte) 1;
    }
}
