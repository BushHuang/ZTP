package com.xuehai.service.utils;

import android.text.TextUtils;
import com.xuehai.service.log.ServiceLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtil {
    public static final String CREATE_TIME_KEY = "create_time";
    private static final String TAG = "PropertiesUtil";
    private static final String VERSION_KEY = "version_key";
    private static final String VERSION_VALUE = "1";

    public static String getProperty(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return load(file).getProperty(str);
    }

    public static Properties load(File file) throws Throwable {
        Properties properties = new Properties();
        FileInputStream fileInputStream = null;
        try {
        } catch (Exception e) {
            ServiceLog.e("PropertiesUtil", e.toString());
        }
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    properties.load(fileInputStream2);
                    fileInputStream2.close();
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = fileInputStream2;
                    ServiceLog.e("PropertiesUtil", e.toString());
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return properties;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e3) {
                            ServiceLog.e("PropertiesUtil", e3.toString());
                        }
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
            }
            return properties;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void store(String str, Properties properties) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(str, false);
                    try {
                        properties.put("version_key", "1");
                        properties.store(fileOutputStream2, "");
                        fileOutputStream2.close();
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        ServiceLog.e("PropertiesUtil", e.toString());
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e2) {
                                ServiceLog.e("PropertiesUtil", e2.toString());
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (IOException e4) {
            ServiceLog.e("PropertiesUtil", e4.toString());
        }
    }
}
