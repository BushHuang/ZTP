package org.apache.commons.compress.utils;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SeekableByteChannel;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

public class SeekableInMemoryByteChannel implements SeekableByteChannel {
    private static final int NAIVE_RESIZE_LIMIT = 1073741823;
    private final AtomicBoolean closed;
    private byte[] data;
    private int position;
    private int size;

    public SeekableInMemoryByteChannel() {
        this(new byte[0]);
    }

    public SeekableInMemoryByteChannel(int i) {
        this(new byte[i]);
    }

    public SeekableInMemoryByteChannel(byte[] bArr) {
        this.closed = new AtomicBoolean();
        this.data = bArr;
        this.size = bArr.length;
    }

    private void ensureOpen() throws ClosedChannelException {
        if (!isOpen()) {
            throw new ClosedChannelException();
        }
    }

    private void resize(int i) {
        int length = this.data.length;
        if (length <= 0) {
            length = 1;
        }
        if (i < 1073741823) {
            while (length < i) {
                length <<= 1;
            }
            i = length;
        }
        this.data = Arrays.copyOf(this.data, i);
    }

    public byte[] array() {
        return this.data;
    }

    @Override
    public void close() {
        this.closed.set(true);
    }

    @Override
    public boolean isOpen() {
        return !this.closed.get();
    }

    @Override
    public long position() {
        return this.position;
    }

    @Override
    public SeekableByteChannel position(long j) throws IOException {
        ensureOpen();
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException("Position has to be in range 0.. 2147483647");
        }
        this.position = (int) j;
        return this;
    }

    @Override
    public int read(ByteBuffer byteBuffer) throws IOException {
        ensureOpen();
        int iRemaining = byteBuffer.remaining();
        int i = this.size - this.position;
        if (i <= 0) {
            return -1;
        }
        if (iRemaining > i) {
            iRemaining = i;
        }
        byteBuffer.put(this.data, this.position, iRemaining);
        this.position += iRemaining;
        return iRemaining;
    }

    @Override
    public long size() {
        return this.size;
    }

    @Override
    public SeekableByteChannel truncate(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException("Size has to be in range 0.. 2147483647");
        }
        if (this.size > j) {
            this.size = (int) j;
        }
        if (this.position > j) {
            this.position = (int) j;
        }
        return this;
    }

    @Override
    public int write(ByteBuffer byteBuffer) throws IOException {
        ensureOpen();
        int iRemaining = byteBuffer.remaining();
        int i = this.size;
        int i2 = this.position;
        if (iRemaining > i - i2) {
            int i3 = i2 + iRemaining;
            if (i3 < 0) {
                resize(Integer.MAX_VALUE);
                iRemaining = Integer.MAX_VALUE - this.position;
            } else {
                resize(i3);
            }
        }
        byteBuffer.get(this.data, this.position, iRemaining);
        int i4 = this.position + iRemaining;
        this.position = i4;
        if (this.size < i4) {
            this.size = i4;
        }
        return iRemaining;
    }
}
