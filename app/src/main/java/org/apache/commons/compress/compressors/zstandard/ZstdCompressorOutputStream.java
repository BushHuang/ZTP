package org.apache.commons.compress.compressors.zstandard;

import com.github.luben.zstd.ZstdOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.compress.compressors.CompressorOutputStream;

public class ZstdCompressorOutputStream extends CompressorOutputStream {
    private final ZstdOutputStream encOS;

    public ZstdCompressorOutputStream(OutputStream outputStream) throws IOException {
        this.encOS = new ZstdOutputStream(outputStream);
    }

    public ZstdCompressorOutputStream(OutputStream outputStream, int i) throws IOException {
        this.encOS = new ZstdOutputStream(outputStream, i);
    }

    public ZstdCompressorOutputStream(OutputStream outputStream, int i, boolean z) throws IOException {
        this.encOS = new ZstdOutputStream(outputStream, i, z);
    }

    public ZstdCompressorOutputStream(OutputStream outputStream, int i, boolean z, boolean z2) throws IOException {
        this.encOS = new ZstdOutputStream(outputStream, i, z, z2);
    }

    @Override
    public void close() throws IOException {
        this.encOS.close();
    }

    @Override
    public void flush() throws IOException {
        this.encOS.flush();
    }

    public String toString() {
        return this.encOS.toString();
    }

    @Override
    public void write(int i) throws IOException {
        this.encOS.write(i);
    }

    @Override
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.encOS.write(bArr, i, i2);
    }
}
