package com.xuehai.launcher.application.util;

import android.app.usage.StorageStatsManager;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.FileUtil;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.UUID;

public class StorageLoader {
    private static StorageStats getInnerStorage() {
        StorageStats storageStats = new StorageStats();
        storageStats.addTotalSpace(FileUtil.getTotalSpace(Environment.getDataDirectory()));
        storageStats.addFreeSpace(FileUtil.getFreeSpace(Environment.getDataDirectory()));
        return storageStats;
    }

    public static long getTotalSize(String str) {
        try {
            return ((StorageStatsManager) BaseApplication.INSTANCE.getInstance().getSystemService(StorageStatsManager.class)).getTotalBytes(str == null ? StorageManager.UUID_DEFAULT : UUID.fromString(str));
        } catch (IOException | NoClassDefFoundError | NoSuchFieldError | NullPointerException e) {
            e.printStackTrace();
            return -1L;
        }
    }

    private static StorageStats invokeStorageStats() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        long totalSpace;
        StorageManager storageManager = (StorageManager) BaseApplication.INSTANCE.getInstance().getSystemService("storage");
        StorageStats storageStats = new StorageStats();
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 23) {
                StorageVolume[] storageVolumeArr = (StorageVolume[]) StorageManager.class.getDeclaredMethod("getVolumeList", new Class[0]).invoke(storageManager, new Object[0]);
                if (storageVolumeArr != null) {
                    Method declaredMethod = null;
                    for (StorageVolume storageVolume : storageVolumeArr) {
                        if (declaredMethod == null) {
                            declaredMethod = storageVolume.getClass().getDeclaredMethod("getPathFile", new Class[0]);
                        }
                        File file = (File) declaredMethod.invoke(storageVolume, new Object[0]);
                        storageStats.addTotalSpace(file.getTotalSpace());
                        storageStats.addFreeSpace(file.getUsableSpace());
                    }
                }
            } else {
                for (Object obj : (List) StorageManager.class.getDeclaredMethod("getVolumes", new Class[0]).invoke(storageManager, new Object[0])) {
                    int i2 = obj.getClass().getField("type").getInt(obj);
                    MyLog.d("[Lc]::Debug", "Volume type: " + i2);
                    if (i2 <= 1 && i2 >= 0) {
                        long freeSpace = 0;
                        if (i2 != 1) {
                            totalSpace = 0;
                            if (((Boolean) obj.getClass().getDeclaredMethod("isMountedReadable", new Class[0]).invoke(obj, new Object[0])).booleanValue()) {
                                File file2 = (File) obj.getClass().getDeclaredMethod("getPath", new Class[0]).invoke(obj, new Object[0]);
                                if (totalSpace == 0) {
                                    totalSpace = file2.getTotalSpace();
                                }
                                freeSpace = file2.getFreeSpace();
                            }
                            storageStats.addTotalSpace(totalSpace);
                            storageStats.addFreeSpace(freeSpace);
                        } else {
                            if (i >= 26) {
                                totalSpace = getTotalSize((String) obj.getClass().getDeclaredMethod("getFsUuid", new Class[0]).invoke(obj, new Object[0]));
                            } else if (i >= 25) {
                                totalSpace = ((Long) StorageManager.class.getMethod("getPrimaryStorageSize", new Class[0]).invoke(storageManager, new Object[0])).longValue();
                            }
                            if (((Boolean) obj.getClass().getDeclaredMethod("isMountedReadable", new Class[0]).invoke(obj, new Object[0])).booleanValue()) {
                            }
                            storageStats.addTotalSpace(totalSpace);
                            storageStats.addFreeSpace(freeSpace);
                        }
                    }
                }
            }
            storageStats.log();
            return storageStats;
        } catch (Exception e) {
            MyLog.w("[Lc]::Error", "loadStorageStats", e);
            return null;
        }
    }

    public static StorageStats loadStorageStats() {
        char c;
        StorageStats innerStorage = getInnerStorage();
        String str = Build.MODEL;
        switch (str.hashCode()) {
            case -1398168751:
                if (!str.equals("SM-P350")) {
                    c = 65535;
                    break;
                } else {
                    c = 1;
                    break;
                }
            case -1157732590:
                if (str.equals("Lenovo TB-8604F")) {
                    c = 2;
                    break;
                }
                break;
            case -393558099:
                if (str.equals("SM-P355C")) {
                    c = 0;
                    break;
                }
                break;
            case 1101325903:
                if (str.equals("BZT-W09")) {
                    c = 3;
                    break;
                }
                break;
        }
        if (c == 0 || c == 1 || c == 2) {
            innerStorage.addTotalSpace(Math.max(17179869184L - innerStorage.getTotalSpace(), 0L));
        } else if (c != 3) {
            StorageStats storageStatsInvokeStorageStats = invokeStorageStats();
            if (storageStatsInvokeStorageStats != null) {
                innerStorage = storageStatsInvokeStorageStats;
            }
        } else {
            innerStorage.addTotalSpace(Math.max(34359738368L - innerStorage.getTotalSpace(), 0L));
        }
        innerStorage.log();
        return innerStorage;
    }
}
