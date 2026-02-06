package com.xuehai.launcher.control.widget;

import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.config.ConfigHelper;

public class EyeShieldConfig {
    private static final String EYE_SHIELD_FIRST_TIME = "eye_shield_first_time";
    private static final String EYE_SHIELD_KEEP_TIME = "eye_shield_keep_time";
    private static final String EYE_SHIELD_SECOND_TIME = "eye_shield_second_time";
    private static final String EYE_SHIELD_WHITE = "eye_shield_white";
    private static volatile EyeShieldConfig INSTANCE;
    private final ConfigHelper configHelper = ConfigHelper.newInstance(FilePath.CONFIG_DIR + "/EyeShieldConfig.ini");

    private EyeShieldConfig() {
    }

    public static EyeShieldConfig getInstance() {
        if (INSTANCE == null) {
            synchronized (EyeShieldConfig.class) {
                if (INSTANCE == null) {
                    INSTANCE = new EyeShieldConfig();
                }
            }
        }
        return INSTANCE;
    }

    public long getEyeShieldFirstTime() throws NumberFormatException {
        try {
            String property = this.configHelper.getProperty("eye_shield_first_time");
            if (property == null || property.isEmpty()) {
                return 2400000L;
            }
            long j = Long.parseLong(this.configHelper.getProperty("eye_shield_first_time"));
            if (j >= 60000) {
                return j;
            }
            return 2400000L;
        } catch (Exception e) {
            MyLog.w("Debug[ZZ]", "getEyeShieldFirstTime error>>", e);
            return 2400000L;
        }
    }

    public long getEyeShieldKeepTime() {
        try {
            long jLongValue = Long.valueOf(this.configHelper.getProperty("eye_shield_keep_time")).longValue();
            if (jLongValue < 0 || jLongValue > 1800000) {
                return 180000L;
            }
            return jLongValue;
        } catch (Exception e) {
            MyLog.w("Debug[ZZ]", e.getMessage());
            return 180000L;
        }
    }

    public long getEyeShieldSecondTime() {
        try {
            long jLongValue = Long.valueOf(this.configHelper.getProperty("eye_shield_second_time")).longValue();
            if (jLongValue >= 60000) {
                return jLongValue;
            }
            return 1800000L;
        } catch (Exception e) {
            MyLog.w("Debug[ZZ]", e.getMessage());
            return 1800000L;
        }
    }

    public String getEyeShieldWhites() {
        return this.configHelper.getProperty("eye_shield_white");
    }

    public void saveEyeShieldWhites(String str) throws Throwable {
        this.configHelper.setProperty("eye_shield_white", str);
    }

    public void setEyeShieldFirstTime(long j) throws Throwable {
        this.configHelper.setProperty("eye_shield_first_time", String.valueOf(j));
    }

    public void setEyeShieldKeepTime(long j) throws Throwable {
        this.configHelper.setProperty("eye_shield_keep_time", String.valueOf(j));
    }

    public void setEyeShieldSecondTime(long j) throws Throwable {
        this.configHelper.setProperty("eye_shield_second_time", String.valueOf(j));
    }
}
