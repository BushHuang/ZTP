package com.xuehai.launcher.data.util;

import android.text.TextUtils;
import android.util.Base64;

public class EncryptUtils {
    private static final String XH_SIGNATURE_KEY = "eptim]q34imt5b]-q04i5q=fdkfjfsadlkjfasdfrt573df4pltoy]-pn965498d";
    private static final int XH_SIGNATURE_KEY_LEN = 64;

    public static String decrypt(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        byte[] bArrDecode = Base64.decode(str.getBytes(), 0);
        byte[] bytes = "eptim]q34imt5b]-q04i5q=fdkfjfsadlkjfasdfrt573df4pltoy]-pn965498d".getBytes();
        byte[] bArr = new byte[bArrDecode.length];
        for (int i = 0; i < bArrDecode.length; i++) {
            bArr[i] = (byte) (bytes[i % XH_SIGNATURE_KEY_LEN] ^ bArrDecode[i]);
        }
        return new String(bArr);
    }

    public static String encrypt(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        byte[] bytes = "eptim]q34imt5b]-q04i5q=fdkfjfsadlkjfasdfrt573df4pltoy]-pn965498d".getBytes();
        byte[] bytes2 = str.getBytes();
        byte[] bArr = new byte[bytes2.length];
        for (int i = 0; i < bytes2.length; i++) {
            bArr[i] = (byte) (bytes[i % XH_SIGNATURE_KEY_LEN] ^ bytes2[i]);
        }
        return Base64.encodeToString(bArr, 2);
    }
}
