package com.xuehai.launcher.control;

import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.LongTimeAndNightForbid;
import com.xuehai.launcher.common.event.EventObject;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.LooperTask;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.service.control.time.TimeControlManager;
import com.xuehai.service.date.DateUtil;
import org.greenrobot.eventbus.EventBus;

public class NightForbidManager {
    private static final LooperTask nightForbidRunnable = new LooperTask() {
        private LongTimeAndNightForbid.NightForbid nightForbid = null;
        private long delay = 5000;

        @Override
        protected long calculateNextDelay() {
            return Math.max(this.delay, 5000L);
        }

        @Override
        protected long initialDelay() {
            return 0L;
        }

        @Override
        public void run() {
            MyLog.i("[Lc]::Control", "NightForbidManager 通知夜禁状态发生变更!");
            this.nightForbid = NightForbidManager.getNightForbid();
            EventBus.getDefault().post(EventObject.RefreshTheme.INSTANCE);
            EventBus.getDefault().post(EventObject.RefreshTimeControl.INSTANCE);
            TimeControlManager.notifyTimeControlChanged(BaseApplication.INSTANCE.getInstance(), "NightControl", null);
            LongTimeAndNightForbid.NightForbid nightForbid = this.nightForbid;
            if (nightForbid != null) {
                long jTransTodayMillis = DateUtil.transTodayMillis(DateUtil.transTimeZoneFrom8(nightForbid.getBeginTime()));
                long jTransTodayMillis2 = DateUtil.transTodayMillis(DateUtil.transTimeZoneFrom8(this.nightForbid.getEndTime()));
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis > jTransTodayMillis) {
                    this.delay = (jTransTodayMillis2 + 86400000) - jCurrentTimeMillis;
                } else if (jCurrentTimeMillis < jTransTodayMillis2) {
                    this.delay = jTransTodayMillis2 - jCurrentTimeMillis;
                } else {
                    this.delay = jTransTodayMillis - jCurrentTimeMillis;
                }
                MyLog.i("[Lc]::Control", "NightForbidManager 下次检测夜禁管控状态 : " + DateUtil.timeMillisToString(this.delay + jCurrentTimeMillis, "yyyy年MM月dd日 HH:mm"));
            }
        }
    };

    public static long getDefaultNightForbidEnd() {
        return LongTimeAndNightForbid.NightForbid.getDefaultNightForbid().getFormatEndTime();
    }

    public static long getDefaultNightForbidStart() {
        return LongTimeAndNightForbid.NightForbid.getDefaultNightForbid().getFormatBeginTime();
    }

    public static LongTimeAndNightForbid.NightForbid getNightForbid() {
        return getNightForbid(false);
    }

    public static LongTimeAndNightForbid.NightForbid getNightForbid(LongTimeAndNightForbid longTimeAndNightForbid) {
        long beginTime;
        long endTime;
        if (CommonControlsManager.isToCControlType() || longTimeAndNightForbid == null) {
            return null;
        }
        LongTimeAndNightForbid.NightForbid curfew = longTimeAndNightForbid.getCurfew();
        if (curfew != null) {
            beginTime = curfew.getBeginTime();
            endTime = curfew.getEndTime();
        } else {
            beginTime = 0;
            endTime = 0;
        }
        if (curfew != null && beginTime != 0 && endTime != 0) {
            return curfew;
        }
        MyLog.i("[Lc]::Control", "没有获取到服务端夜禁时间, 使用本地默认 22:30 - 6:00");
        return LongTimeAndNightForbid.NightForbid.getDefaultNightForbid();
    }

    public static LongTimeAndNightForbid.NightForbid getNightForbid(boolean z) {
        return getNightForbid(ModelFactory.getControlModel().getLongTimeAndNightForbid(z));
    }

    public static void notifyControlChanged() {
        TaskPlugins.removeLooperTask(nightForbidRunnable);
        TaskPlugins.addLooperTask(nightForbidRunnable);
    }
}
