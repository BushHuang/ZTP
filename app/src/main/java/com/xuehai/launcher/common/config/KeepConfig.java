package com.xuehai.launcher.common.config;

import com.xuehai.launcher.common.constants.FilePath;
import com.zaze.utils.FileUtil;
import com.zaze.utils.config.ConfigHelper;

public class KeepConfig {
    public static final String FILE_PATH = FilePath.KEEP_DIR + "/keep.ini";
    private static KeepConfig INSTANCE;
    private final ConfigHelper configHelper = ConfigHelper.newInstance(FILE_PATH);

    private KeepConfig() {
    }

    public static void clearAll() {
        FileUtil.deleteFile(FILE_PATH);
    }

    public static KeepConfig getInstance() {
        if (INSTANCE == null) {
            synchronized (KeepConfig.class) {
                if (INSTANCE == null) {
                    INSTANCE = new KeepConfig();
                }
            }
        }
        return INSTANCE;
    }

    public String getDeviceId() {
        return getInstance().getProperty("deviceId");
    }

    public String getProperty(String str) {
        return this.configHelper.getProperty(str);
    }

    public String getPurpose() {
        return getInstance().getProperty("purpose");
    }

    public void saveDeviceId(String str) throws Throwable {
        getInstance().setProperty("deviceId", str);
    }

    public void savePurpose(String str) throws Throwable {
        getInstance().setProperty("purpose", str);
    }

    public void setProperty(String str, String str2) throws Throwable {
        this.configHelper.setProperty(str, str2);
    }
}
