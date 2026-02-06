package com.iflytek.oauth.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class CXAESUtil {
    private static final String HEX = "0123456789ABCDEF";
    private static final String defaultV = "0";
    private static final int keyLenght = 16;

    private static void appendHex(StringBuffer stringBuffer, byte b) {
        stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b & 15));
    }

    public static String decrypt(String str, String str2) throws Exception {
        return new String(decrypt(toMakekey(str, 16, "0").getBytes(), toByte(str2)), "utf-8");
    }

    private static byte[] decrypt(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(2, secretKeySpec, new IvParameterSpec(new byte[cipher.getBlockSize()]));
        return cipher.doFinal(bArr2);
    }

    public static File decryptFile(File file, String str, String str2, String str3) throws Throwable {
        FileOutputStream fileOutputStream;
        File file2;
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    file2 = new File(str2 + str);
                    try {
                        Cipher cipherInitAESCipher = initAESCipher(str3, 2);
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        try {
                            fileOutputStream = new FileOutputStream(file2);
                            try {
                                CipherOutputStream cipherOutputStream = new CipherOutputStream(fileOutputStream, cipherInitAESCipher);
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = fileInputStream2.read(bArr);
                                    if (i < 0) {
                                        break;
                                    }
                                    cipherOutputStream.write(bArr, 0, i);
                                }
                                cipherOutputStream.close();
                                try {
                                    fileInputStream2.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                                fileOutputStream.close();
                            } catch (IOException e2) {
                                e = e2;
                                fileInputStream = fileInputStream2;
                                try {
                                    e.printStackTrace();
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                    fileOutputStream.close();
                                    return file2;
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e4) {
                                        e4.printStackTrace();
                                    }
                                    try {
                                        fileOutputStream.close();
                                        throw th;
                                    } catch (IOException e5) {
                                        e5.printStackTrace();
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileInputStream = fileInputStream2;
                                fileInputStream.close();
                                fileOutputStream.close();
                                throw th;
                            }
                        } catch (IOException e6) {
                            e = e6;
                            fileOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = null;
                        }
                    } catch (IOException e7) {
                        e = e7;
                        fileOutputStream = null;
                    }
                } catch (IOException e8) {
                    e = e8;
                    fileOutputStream = null;
                    file2 = null;
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        } catch (IOException e9) {
            e9.printStackTrace();
        }
        return file2;
    }

    public static String encrypt(String str, String str2) throws Exception {
        return toHex(encrypt(toMakekey(str, 16, "0").getBytes(), str2.getBytes("utf-8")));
    }

    private static byte[] encrypt(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(1, secretKeySpec, new IvParameterSpec(new byte[cipher.getBlockSize()]));
        return cipher.doFinal(bArr2);
    }

    public static String encrypt2Java(String str, String str2) throws Exception {
        return toHex(encrypt2Java(toMakekey(str, 16, "0").getBytes(), str2.getBytes("utf-8")));
    }

    private static byte[] encrypt2Java(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(new byte[cipher.getBlockSize()]));
        return cipher.doFinal(bArr2);
    }

    public static File encryptFile(File file, String str, String str2, String str3) throws Throwable {
        OutputStream outputStream;
        OutputStream outputStream2;
        FileInputStream fileInputStream;
        ?? r0;
        FileInputStream fileInputStream2 = null;
        FileInputStream fileInputStream3 = null;
        FileInputStream fileInputStream4 = null;
        fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (FileNotFoundException e) {
                    e = e;
                    file = null;
                    outputStream2 = null;
                } catch (IOException e2) {
                    e = e2;
                    file = null;
                    outputStream = null;
                } catch (Throwable th) {
                    th = th;
                    str = 0;
                }
                try {
                    try {
                        file = new File(str2 + ((String) str));
                        try {
                            str = new FileOutputStream(file);
                            try {
                                CipherInputStream cipherInputStream = new CipherInputStream(fileInputStream, initAESCipher(str3, 1));
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    r0 = cipherInputStream.read(bArr);
                                    if (r0 == -1) {
                                        break;
                                    }
                                    str.write(bArr, 0, r0);
                                    str.flush();
                                }
                                cipherInputStream.close();
                                try {
                                    fileInputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                                str.close();
                                fileInputStream2 = r0;
                                str = str;
                            } catch (FileNotFoundException e4) {
                                e = e4;
                                fileInputStream3 = fileInputStream;
                                outputStream2 = str;
                                e.printStackTrace();
                                try {
                                    fileInputStream3.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                                outputStream2.close();
                                fileInputStream2 = fileInputStream3;
                                str = outputStream2;
                                return file;
                            } catch (IOException e6) {
                                e = e6;
                                fileInputStream4 = fileInputStream;
                                outputStream = str;
                                e.printStackTrace();
                                try {
                                    fileInputStream4.close();
                                } catch (IOException e7) {
                                    e7.printStackTrace();
                                }
                                outputStream.close();
                                fileInputStream2 = fileInputStream4;
                                str = outputStream;
                                return file;
                            } catch (Throwable th2) {
                                th = th2;
                                fileInputStream2 = fileInputStream;
                                try {
                                    fileInputStream2.close();
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                                try {
                                    str.close();
                                    throw th;
                                } catch (IOException e9) {
                                    e9.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (FileNotFoundException e10) {
                            e = e10;
                            str = 0;
                        } catch (IOException e11) {
                            e = e11;
                            str = 0;
                        }
                    } catch (FileNotFoundException e12) {
                        e = e12;
                        file = null;
                        str = 0;
                    } catch (IOException e13) {
                        e = e13;
                        file = null;
                        str = 0;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = 0;
                }
            } catch (IOException e14) {
                e14.printStackTrace();
            }
            return file;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static String fromHex(String str) {
        return new String(toByte(str));
    }

    public static Cipher initAESCipher(String str, int i) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = null;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(toMakekey(str, 16, "0").getBytes(), "AES");
            cipher = Cipher.getInstance("AES");
            cipher.init(i, secretKeySpec, new IvParameterSpec(new byte[cipher.getBlockSize()]));
            return cipher;
        } catch (InvalidAlgorithmParameterException e) {
            e.printStackTrace();
            return cipher;
        } catch (InvalidKeyException e2) {
            e2.printStackTrace();
            return cipher;
        } catch (NoSuchAlgorithmException e3) {
            e3.printStackTrace();
            return cipher;
        } catch (NoSuchPaddingException e4) {
            e4.printStackTrace();
            return cipher;
        }
    }

    public static byte[] toByte(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    public static String toHex(String str) {
        return toHex(str.getBytes());
    }

    public static String toHex(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            appendHex(stringBuffer, b);
        }
        return stringBuffer.toString();
    }

    private static String toMakekey(String str, int i, String str2) {
        int length = str.length();
        if (length < i) {
            while (length < i) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append(str2);
                str = stringBuffer.toString();
                length = str.length();
            }
        }
        return str;
    }
}
