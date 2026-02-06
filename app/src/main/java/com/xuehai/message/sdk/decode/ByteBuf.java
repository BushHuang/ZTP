package com.xuehai.message.sdk.decode;

import android.os.SystemClock;
import com.xuehai.message.utils.PnLog;
import java.io.InputStream;
import java.net.SocketException;

public class ByteBuf {
    protected byte[] byteBuffer;
    private int dataLength = 0;
    private int defaultLength;
    private int resetLength;

    public ByteBuf(int i) {
        i = i <= 0 ? 1024 : i;
        this.byteBuffer = new byte[i];
        this.defaultLength = i;
        this.resetLength = i * 10;
    }

    private long actualRead(InputStream inputStream, byte[] bArr, int i, int i2) throws Exception {
        return inputStream.read(bArr, i, i2);
    }

    private void expand(int i) {
        int i2 = this.dataLength;
        int i3 = i2 + i;
        byte[] bArr = this.byteBuffer;
        if (i3 > bArr.length) {
            byte[] bArr2 = new byte[i2 + i + 1];
            this.byteBuffer = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
    }

    private boolean isConnectionTimeOut(SocketException socketException) {
        PnLog.w("PnMessage[]", "isConnectionTimeOut: " + socketException.getMessage());
        return socketException.getMessage().contains("Connection timed out");
    }

    private long readAndRetry(InputStream inputStream, byte[] bArr, int i, int i2) throws Exception {
        int i3 = 0;
        while (i3 < 3) {
            try {
                return actualRead(inputStream, bArr, i, i2);
            } catch (SocketException e) {
                PnLog.e("PnMessage[]", "readAndRetry actualRead 出现异常" + e.getMessage());
                if (!isConnectionTimeOut(e)) {
                    throw e;
                }
                i3++;
                PnLog.w("PnMessage[]", "readAndRetry 超时异常 准备重试：" + i3 + "次");
                SystemClock.sleep(1000L);
            }
        }
        throw new SocketException("readAndRetry error");
    }

    private long readAndRetryTest(InputStream inputStream, byte[] bArr, int i, int i2) throws Exception {
        int i3 = 0;
        while (i3 < Integer.MAX_VALUE) {
            try {
                return actualRead(inputStream, bArr, i, i2);
            } catch (SocketException e) {
                PnLog.e("PnMessage[]", "readAndRetryTest actualRead 出现异常" + e.getMessage());
                if (!isConnectionTimeOut(e)) {
                    throw e;
                }
                i3++;
                PnLog.w("PnMessage[]", "readAndRetryTest 超时异常 准备重试 ：延迟1s，次数：" + i3);
                SystemClock.sleep(1000L);
            }
        }
        throw new SocketException("readAndRetryTest error");
    }

    public byte[] get() {
        int i = this.dataLength;
        if (i == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.byteBuffer, 0, bArr, 0, i);
        return bArr;
    }

    public int getDataLength() {
        return this.dataLength;
    }

    public boolean read(InputStream inputStream, int i) throws Exception {
        if (i <= 0) {
            return true;
        }
        expand(i);
        int i2 = inputStream.read(this.byteBuffer, this.dataLength, i);
        if (i2 > 0) {
            this.dataLength += i2;
        }
        return i2 == i;
    }

    public void reset() {
        if (this.byteBuffer.length > this.resetLength) {
            this.byteBuffer = new byte[this.defaultLength];
        }
        this.dataLength = 0;
    }

    public byte[] take() {
        byte[] bArr = get();
        reset();
        return bArr;
    }
}
