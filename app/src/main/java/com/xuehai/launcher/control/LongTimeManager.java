package com.xuehai.launcher.control;

import com.google.gson.Gson;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.LongTimeAndNightForbid;
import com.xuehai.launcher.common.event.EventObject;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.data.util.plugins.LooperTask;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.service.control.time.TimeControlManager;
import com.xuehai.service.date.DateUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\r0\fH\u0002J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\bJ\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0006J$\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\r0\u00182\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/control/LongTimeManager;", "", "()V", "longTimeRunnable", "Lcom/xuehai/launcher/data/util/plugins/LooperTask;", "flatLongTime", "", "key", "", "longTime", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid$LongTime;", "maps", "Ljava/util/TreeMap;", "Ljava/util/ArrayList;", "getLongTime", "packageName", "", "curTimeMillis", "getPeriods", "", "ignoreCache", "", "notifyControlChanged", "processPeriods", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LongTimeManager {
    public static final LongTimeManager INSTANCE = new LongTimeManager();
    private static final LooperTask longTimeRunnable = new LooperTask() {
        private long key;
        private Map<Long, ? extends ArrayList<LongTimeAndNightForbid.LongTime>> longTimeTreeMap;

        @Override
        protected long calculateNextDelay() {
            long jTransTodayMillis;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map<Long, ? extends ArrayList<LongTimeAndNightForbid.LongTime>> map = this.longTimeTreeMap;
            Set<Long> setKeySet = map != null ? map.keySet() : null;
            if (!getExecuted()) {
                return 0L;
            }
            Set<Long> set = setKeySet;
            if (set == null || set.isEmpty()) {
                MyLog.i("[Lc]::Control", "长期管控数据为空！下次检测长期管控状态为今天结束！");
                return DayUtils.roundToDayEnd(jCurrentTimeMillis) - System.currentTimeMillis();
            }
            Iterator<Long> it = setKeySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    jTransTodayMillis = 0;
                    break;
                }
                long jLongValue = it.next().longValue();
                jTransTodayMillis = DateUtil.transTodayMillis(DateUtil.transTimeZoneFrom8(jLongValue));
                if (jCurrentTimeMillis <= jTransTodayMillis) {
                    this.key = jLongValue;
                    break;
                }
            }
            if (jTransTodayMillis == 0) {
                long jLongValue2 = ((Number) CollectionsKt.first(setKeySet)).longValue();
                jTransTodayMillis = DateUtil.transTodayMillis(DateUtil.transTimeZoneFrom8(jLongValue2)) + 86400000;
                this.key = jLongValue2;
            }
            MyLog.i("[Lc]::Control", "下次检测长期管控状态 : " + DateUtil.timeMillisToString(jTransTodayMillis, "yyyy年MM月dd日 HH:mm"));
            return RangesKt.coerceAtLeast(jTransTodayMillis - System.currentTimeMillis(), 10000L);
        }

        @Override
        protected long initialDelay() {
            return 0L;
        }

        @Override
        public void run() {
            MyLog.i("[Lc]::Control", "通知长期管控状态发生变化!");
            Map<Long, ? extends ArrayList<LongTimeAndNightForbid.LongTime>> mapProcessPeriods$default = LongTimeManager.processPeriods$default(LongTimeManager.INSTANCE, false, 1, null);
            ArrayList<LongTimeAndNightForbid.LongTime> arrayList = mapProcessPeriods$default.get(Long.valueOf(this.key));
            ArrayList<LongTimeAndNightForbid.LongTime> arrayList2 = arrayList;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                MyLog.w("[Lc]::Control", "长期管控应用列表数据为空!");
            } else {
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    TimeControlManager.notifyTimeControlChanged(BaseApplication.INSTANCE.getInstance(), "LongTimeControl", ((LongTimeAndNightForbid.LongTime) it.next()).getPackageName());
                }
            }
            this.longTimeTreeMap = mapProcessPeriods$default;
            EventBus.getDefault().post(EventObject.RefreshTimeControl.INSTANCE);
        }
    };

    private LongTimeManager() {
    }

    private final void flatLongTime(long key, LongTimeAndNightForbid.LongTime longTime, TreeMap<Long, ArrayList<LongTimeAndNightForbid.LongTime>> maps) {
        ArrayList<LongTimeAndNightForbid.LongTime> arrayList = maps.get(Long.valueOf(key));
        if (arrayList != null) {
            arrayList.add(longTime);
            return;
        }
        ArrayList<LongTimeAndNightForbid.LongTime> arrayList2 = new ArrayList<>();
        arrayList2.add(longTime);
        maps.put(Long.valueOf(key), arrayList2);
    }

    public static LongTimeAndNightForbid.LongTime getLongTime$default(LongTimeManager longTimeManager, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return longTimeManager.getLongTime(str, j);
    }

    public static List getPeriods$default(LongTimeManager longTimeManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return longTimeManager.getPeriods(z);
    }

    private final Map<Long, ArrayList<LongTimeAndNightForbid.LongTime>> processPeriods(boolean ignoreCache) {
        List<LongTimeAndNightForbid.LongTime> periods = getPeriods(ignoreCache);
        StringBuilder sb = new StringBuilder();
        sb.append("获取长期管控数据列表:");
        sb.append(periods != null ? Integer.valueOf(periods.size()) : null);
        MyLog.w("[Lc]::Control", sb.toString());
        List<LongTimeAndNightForbid.LongTime> list = periods;
        if (list == null || list.isEmpty()) {
            return MapsKt.emptyMap();
        }
        TreeMap<Long, ArrayList<LongTimeAndNightForbid.LongTime>> treeMap = new TreeMap<>(new Comparator() {
            @Override
            public final int compare(Object obj, Object obj2) {
                return LongTimeManager.m647processPeriods$lambda0((Long) obj, (Long) obj2);
            }
        });
        for (LongTimeAndNightForbid.LongTime longTime : periods) {
            long rawBeginTime = longTime.getRawBeginTime();
            long rawEndTime = longTime.getRawEndTime();
            flatLongTime(rawBeginTime, longTime, treeMap);
            flatLongTime(rawEndTime, longTime, treeMap);
        }
        return treeMap;
    }

    static Map processPeriods$default(LongTimeManager longTimeManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return longTimeManager.processPeriods(z);
    }

    private static final int m647processPeriods$lambda0(Long l, Long l2) {
        return Intrinsics.compare(l == null ? 0L : l.longValue(), l2 != null ? l2.longValue() : 0L);
    }

    public final LongTimeAndNightForbid.LongTime getLongTime(String packageName, long curTimeMillis) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        List<LongTimeAndNightForbid.LongTime> periods$default = getPeriods$default(this, false, 1, null);
        List list = periods$default;
        if (list == null || list.isEmpty()) {
            MyLog.w("[Lc]::Control", "获取长期管控数据periods为空！！！");
            return null;
        }
        MyLog.w("[Lc]::Control", "periods=" + new Gson().toJson(periods$default));
        LongTimeAndNightForbid.LongTime longTime = null;
        for (LongTimeAndNightForbid.LongTime longTime2 : periods$default) {
            if (StringsKt.equals(longTime2.getPackageName(), packageName, true)) {
                long beginTime = longTime2.getBeginTime();
                if (curTimeMillis > beginTime && curTimeMillis < longTime2.getEndTime()) {
                    MyLog.i("[Lc]::Control", "存在长期管控数据: " + longTime2);
                    return longTime2;
                }
                if (beginTime > curTimeMillis && (longTime == null || beginTime < longTime.getBeginTime())) {
                    longTime = longTime2;
                }
            }
        }
        if (longTime == null || longTime.getForwardMinute(curTimeMillis) <= 0) {
            MyLog.w("[Lc]::Control", "获取长期管控数据没有找到！包名：" + packageName);
            return null;
        }
        MyLog.i("[Lc]::Control", "存在需要提前提醒长期管控时段: " + longTime);
        return longTime;
    }

    public final List<LongTimeAndNightForbid.LongTime> getPeriods(boolean ignoreCache) {
        return new ControlRepository().getLongTimeAndNightForbid(ignoreCache).getPeriods();
    }

    public final void notifyControlChanged() {
        TaskPlugins.removeLooperTask(longTimeRunnable);
        TaskPlugins.addLooperTask(longTimeRunnable);
    }
}
