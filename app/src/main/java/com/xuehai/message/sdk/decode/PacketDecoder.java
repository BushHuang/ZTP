package com.xuehai.message.sdk.decode;

import java.io.InputStream;

public class PacketDecoder {
    public final HeaderByteBuf headerBuf = new HeaderByteBuf();
    public final ContentByteBuf contentBuf = new ContentByteBuf();
    private final LengthByteBuf lengthByteBuf = new LengthByteBuf(4);

    public boolean decode(InputStream inputStream) throws Exception {
        if (inputStream != null) {
            try {
                if (!this.headerBuf.read(inputStream)) {
                    return false;
                }
                this.headerBuf.verify();
                if (!this.lengthByteBuf.read(inputStream, this.headerBuf.getLengthByte())) {
                    return false;
                }
                if (this.contentBuf.read(inputStream, this.lengthByteBuf.getBodyLength() - this.contentBuf.getDataLength())) {
                    return true;
                }
            } catch (Exception e) {
                reset();
                throw e;
            }
        }
        return false;
    }

    public void reset() {
        this.headerBuf.reset();
        this.lengthByteBuf.reset();
        this.contentBuf.reset();
    }
}
