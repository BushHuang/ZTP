package com.xuehai.launcher.log;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class LogCompress {
    private static final String DEFAULT_CIPHER_ALGORITHM = "AES";
    private static final String KEY_ALGORITHM = "AES";
    private static final String PAD_CHAR = "A";

    public static String byte2hex(byte[] bArr) {
        String str = "";
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            str = hexString.length() == 1 ? str + "0" + hexString : str + hexString;
        }
        return str.toUpperCase();
    }

    public static byte[] decrypt(String str, String str2) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(2, getSecretKey(str2));
        return cipher.doFinal(hex2byte(str));
    }

    public static String encrypt(byte[] bArr, String str) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(1, getSecretKey(str));
        return byte2hex(cipher.doFinal(bArr));
    }

    private static SecretKeySpec getSecretKey(String str) throws Exception {
        return new SecretKeySpec(keyPad(str).getBytes(), "AES");
    }

    public static byte[] hex2byte(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length % 2 == 1) {
            return null;
        }
        int i = length / 2;
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 != i; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) Integer.parseInt(str.substring(i3, i3 + 2), 16);
        }
        return bArr;
    }

    private static String keyPad(String str) {
        StringBuilder sb = new StringBuilder();
        for (int length = str.length(); length < 16; length++) {
            sb.append("A");
        }
        sb.append(str);
        return sb.toString();
    }
}
