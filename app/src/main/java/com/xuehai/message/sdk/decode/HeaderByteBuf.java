package com.xuehai.message.sdk.decode;

import java.io.InputStream;
import java.net.SocketException;

public class HeaderByteBuf extends ByteBuf {
    private static final int HEADER_LENGTH = 4;
    private boolean verified;

    public HeaderByteBuf() {
        super(4);
        this.verified = false;
    }

    private boolean checkMagic() {
        return 9 == getMagic();
    }

    public byte getCmd() {
        return this.byteBuffer[2];
    }

    public byte getLenOfBytes() {
        return (byte) (((getLengthByte() >> 6) & 3) + 1);
    }

    public byte getLengthByte() {
        return this.byteBuffer[3];
    }

    public byte getMagic() {
        return this.byteBuffer[0];
    }

    public byte getVersion() {
        return this.byteBuffer[1];
    }

    public boolean read(InputStream inputStream) throws Exception {
        return read(inputStream, 4 - getDataLength());
    }

    @Override
    public void reset() {
        super.reset();
        this.verified = false;
    }

    public void verify() throws SocketException {
        if (this.verified || checkMagic()) {
            this.verified = true;
            return;
        }
        throw new SocketException("获取数据包MAGIC异常: " + ((int) getMagic()));
    }
}
