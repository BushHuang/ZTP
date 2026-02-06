package com.xuehai.message.sdk.security;

import android.util.Base64;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class Signer {
    private static final String ALGORITHM = "HmacSHA256";
    private static final String DEFAULT_ENCODING = "UTF-8";
    private static final Object LOCK = new Object();
    private static final String VERSION = "1";
    private static Mac macInstance;

    public static String computeSignature(String str, String str2) {
        try {
            return Base64.encodeToString(sign(str.getBytes("UTF-8"), str2.getBytes("UTF-8"), "HmacSHA256"), 2);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    protected static byte[] sign(byte[] bArr, byte[] bArr2, String str) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac;
        try {
            if (macInstance == null) {
                synchronized (LOCK) {
                    if (macInstance == null) {
                        macInstance = Mac.getInstance(str);
                    }
                }
            }
            Mac mac2 = Mac.getInstance(str);
            macInstance = mac2;
            try {
                mac = (Mac) mac2.clone();
            } catch (CloneNotSupportedException unused) {
                mac = Mac.getInstance(str);
            }
            mac.init(new SecretKeySpec(bArr, str));
            return mac.doFinal(bArr2);
        } catch (InvalidKeyException e) {
            throw new RuntimeException("Invalid key: " + bArr, e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("Unsupported algorithm: " + str, e2);
        }
    }

    public String getAlgorithm() {
        return "HmacSHA256";
    }

    public String getVersion() {
        return "1";
    }
}
