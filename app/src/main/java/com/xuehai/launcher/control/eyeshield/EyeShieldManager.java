package com.xuehai.launcher.control.eyeshield;

import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.widget.EyeShieldConfig;
import com.xuehai.launcher.control.widget.EyeShieldDialog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.LooperTask;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.ZStringUtil;
import java.util.concurrent.ConcurrentHashMap;

public class EyeShieldManager {
    private static final long DEBUG_TIME = 60000;
    private static long elapsedTime = 0;
    private static EyeShieldDialog eyeShield = null;
    private static long firstTime = 0;
    private static long keepTime = 0;
    private static long nextExecuteTime = 0;
    private static boolean paused = false;
    private static long secondTime;
    private static final ConcurrentHashMap<String, Boolean> configMap = new ConcurrentHashMap<>(5);
    private static volatile boolean needStopTiming = false;
    private static final LooperTask mEyeCareRunnable = new AnonymousClass1();

    static class AnonymousClass1 extends LooperTask {
        AnonymousClass1() {
        }

        @Override
        protected long calculateNextDelay() {
            return EyeShieldManager.nextExecuteTime - System.currentTimeMillis();
        }

        @Override
        public void run() {
            ThreadPlugins.runInUIThread(new Runnable() {
                @Override
                public final void run() {
                    EyeShieldManager.executeCheckEyeShield();
                }
            }, 0L);
        }
    }

    public static void checkEyeShield() {
        if (SessionData.getSysAuthority().isEyeShieldEnable()) {
            TaskPlugins.addLooperTask(mEyeCareRunnable);
        }
    }

    public static void clearElapsedTime() {
        elapsedTime = 0L;
    }

    private static void executeCheckEyeShield() {
        if (!SessionData.getSysAuthority().isEyeShieldEnable()) {
            MyLog.d("[Lc]::Control", "护眼模式不可用");
            nextExecuteTime = System.currentTimeMillis() + 300000;
            return;
        }
        if (eyeShield == null) {
            eyeShield = EyeShieldDialog.getInstance(BaseApplication.INSTANCE.getInstance());
        }
        if (getElapsedTime() > getEyeShieldInterval(eyeShield.getStep()) && eyeShieldFilter()) {
            showEyeCare();
        } else if (getElapsedTime() < getEyeShieldInterval(eyeShield.getStep())) {
            nextExecuteTime = ((System.currentTimeMillis() + getEyeShieldInterval(eyeShield.getStep())) - getElapsedTime()) + 1000;
        }
    }

    public static boolean eyeShieldFilter() {
        return !new ControlRepository().getEyeShieldWhite().contains(ZStringUtil.parseString(ApplicationManager.getTopAppPkg()));
    }

    public static long getElapsedTime() {
        return elapsedTime;
    }

    public static long getEyeShieldInterval(int i) {
        if (Permission.checkPermission(8192L)) {
            return 60000L;
        }
        if (i == 1) {
            if (firstTime == 0) {
                firstTime = new ControlRepository().getEyeShieldFirstTime();
            }
            return firstTime;
        }
        if (secondTime == 0) {
            secondTime = new ControlRepository().getEyeShieldSecondTime();
        }
        return secondTime;
    }

    public static long getEyeShieldKeepTime() {
        if (Permission.checkPermission(8192L)) {
            return 60000L;
        }
        if (keepTime == 0) {
            keepTime = new ControlRepository().getEyeShieldKeepTime();
        }
        return keepTime;
    }

    public static void increaseElapsedTime() {
        if (isPaused() || needStopTiming) {
            return;
        }
        elapsedTime += 1000;
    }

    private static boolean isPaused() {
        return paused;
    }

    static void lambda$stopTiming$0() {
        EyeShieldDialog eyeShieldDialog = eyeShield;
        if (eyeShieldDialog != null) {
            eyeShieldDialog.hide();
        }
    }

    public static void screenOff() {
        setPaused(true);
        stopTiming();
    }

    public static void setEyeShieldStop(String str, boolean z) {
        configMap.put(str, Boolean.valueOf(z));
        boolean zContainsValue = z ? true : configMap.containsValue(true);
        if (zContainsValue) {
            stopTiming();
        }
        MyLog.d("[Lc]::Control", "Mode: " + str + " needStopTiming: " + zContainsValue);
        needStopTiming = zContainsValue;
    }

    private static void setPaused(boolean z) {
        paused = z;
    }

    private static void showEyeCare() {
        EyeShieldDialog eyeShieldDialog = eyeShield;
        if (eyeShieldDialog == null) {
            return;
        }
        eyeShieldDialog.setCallback(new EyeShieldDialog.Callback() {
            @Override
            public void agree() {
                EyeShieldManager.setPaused(false);
            }

            @Override
            public void disagree() {
                EyeShieldManager.setPaused(false);
            }
        }).setKeepTime(getEyeShieldKeepTime()).show();
        clearElapsedTime();
        setPaused(true);
    }

    private static void stopTiming() {
        clearElapsedTime();
        ThreadPlugins.runInUIThread(new Runnable() {
            @Override
            public final void run() {
                EyeShieldManager.lambda$stopTiming$0();
            }
        }, 0L);
    }

    public static void updateEyeShieldTime(long j, long j2, long j3) {
        if (j == 0) {
            j = 31536000000L;
        }
        if (j2 == 0) {
            j2 = 31536000000L;
        }
        if (j3 > 3600000) {
            j3 = 60000;
        }
        if (firstTime != j || secondTime != j2) {
            MyLog.i("[Lc]::Control", "护眼时间发生变化，重新开始护眼计时！>>> [firstTime = " + j + ", secondTime = " + j2 + ", keepTime = " + j3 + "]");
            stopTiming();
            nextExecuteTime = 0L;
        }
        firstTime = j;
        secondTime = j2;
        keepTime = j3;
        EyeShieldConfig eyeShieldConfig = EyeShieldConfig.getInstance();
        eyeShieldConfig.setEyeShieldFirstTime(firstTime);
        eyeShieldConfig.setEyeShieldSecondTime(secondTime);
        eyeShieldConfig.setEyeShieldKeepTime(keepTime);
        checkEyeShield();
    }

    public static void userPresent() {
        setPaused(false);
    }
}
