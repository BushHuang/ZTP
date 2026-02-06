package com.xuehai.launcher.data.util;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Random;

public class PasswordEncryptor {
    private static long bytesToLong(byte[] bArr) {
        return ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8) | (255 & bArr[7]);
    }

    public static String decrypt(String str) {
        byte[] bArrDecode = Base64.decode(str, 10);
        if (bArrDecode.length <= 8) {
            return null;
        }
        Random random = new Random(bytesToLong(Arrays.copyOfRange(bArrDecode, bArrDecode.length - 8, bArrDecode.length)));
        byte[] bArr = {0};
        for (int i = 0; i < bArrDecode.length - 8; i++) {
            random.nextBytes(bArr);
            bArrDecode[i] = (byte) (bArrDecode[i] ^ bArr[0]);
        }
        return new String(bArrDecode, 0, bArrDecode.length - 8);
    }

    public static String encrypt(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Random random = new Random(jCurrentTimeMillis);
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        byte[] bArr = {0};
        for (int i = 0; i < bytes.length; i++) {
            random.nextBytes(bArr);
            bytes[i] = (byte) (bytes[i] ^ bArr[0]);
        }
        byte[] bArrLongToBytes = longToBytes(jCurrentTimeMillis);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + bArrLongToBytes.length);
        byteBufferAllocate.put(bytes);
        byteBufferAllocate.put(bArrLongToBytes);
        return Base64.encodeToString(byteBufferAllocate.array(), 10);
    }

    private static byte[] longToBytes(long j) {
        return new byte[]{(byte) ((j >> 56) & 255), (byte) ((j >> 48) & 255), (byte) ((j >> 40) & 255), (byte) ((j >> 32) & 255), (byte) ((j >> 24) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 8) & 255), (byte) (j & 255)};
    }
}
