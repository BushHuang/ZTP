package com.xuehai.service.utils;

import android.os.Environment;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.provider.core.db.CPVDUserData;
import com.xuehai.provider.core.dto.CPVDUser;
import java.io.File;
import java.util.Map;
import java.util.Properties;

public class ConfigLoader {
    private static final long MAX_SIZE = 10485760;
    private String filePath;

    private ConfigLoader(String str) {
        this.filePath = str;
    }

    private static File getIniFile(String str, int i, String str2) {
        return new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/xuehai/config/services/" + str + "/" + i + "_" + str2 + ".ini");
    }

    public static ConfigLoader loadConfig(int i, String str) {
        CPVDUser user = CPVDUserData.getUser(XhBaseApplication.mContext);
        return new ConfigLoader(getIniFile(ServiceUtil.formatEnvironment(user != null ? user.getEnvironment() : 1), i, str).getAbsolutePath());
    }

    public String getProperty(String str) {
        return load().getProperty(str);
    }

    public Properties load() throws Throwable {
        boolean z;
        File file = new File(this.filePath);
        if (!file.exists() || file.length() > 10485760) {
            ServiceUtil.reCreateFile(file);
            z = true;
        } else {
            z = false;
        }
        Properties propertiesLoad = PropertiesUtil.load(file);
        if (z) {
            propertiesLoad.setProperty("create_time", String.valueOf(System.currentTimeMillis()));
            PropertiesUtil.store(this.filePath, propertiesLoad);
        }
        return propertiesLoad;
    }

    public void remove(String str) throws Throwable {
        if (str == null) {
            return;
        }
        Properties propertiesLoad = load();
        propertiesLoad.remove(str);
        PropertiesUtil.store(this.filePath, propertiesLoad);
    }

    public void setProperty(String str, String str2) throws Throwable {
        if (str == null || str2 == null) {
            return;
        }
        Properties propertiesLoad = load();
        propertiesLoad.setProperty(str, str2);
        PropertiesUtil.store(this.filePath, propertiesLoad);
    }

    public void setProperty(Map<String, String> map) throws Throwable {
        if (map == null || map.isEmpty()) {
            return;
        }
        Properties propertiesLoad = load();
        propertiesLoad.putAll(map);
        PropertiesUtil.store(this.filePath, propertiesLoad);
    }
}
