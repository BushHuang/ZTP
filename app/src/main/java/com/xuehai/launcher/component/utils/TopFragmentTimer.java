package com.xuehai.launcher.component.utils;

import android.util.Range;
import com.xh.xhcore.common.util.MMKVUtil;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.model.ControlModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.db.room.entities.ControlMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\bH\u0002J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\bH\u0002J\u001a\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\bH\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\"\u0010\u0012\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\bH\u0002J&\u0010\u0013\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\bH\u0002J*\u0010\u0015\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\bJ\"\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\bJ\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\bH\u0002J.\u0010\u001b\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0014\u0010\u001c\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0006H\u0002J\u0016\u0010\u001d\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u0005J\u0012\u0010\u001f\u001a\u00020\u00182\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bR&\u0010\u0003\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/xuehai/launcher/component/utils/TopFragmentTimer;", "", "()V", "mutableMap", "", "", "", "Landroid/util/Range;", "", "getFragmentKey", "mode", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "fragmentName", "currentMillis", "getFragmentTotalKey", "getLocalUsedTimeMillis", "start", "getMMKVLocalCachePath", "getModeLocalUsedTimeMillis", "getModeMemoryUsedTimeMillis", "end", "getModeTotalUsedTimeMillis", "getTotalUsedTimeMillis", "putLocalUsedTimeMillis", "", "key", "value", "record2Local", "fragmentRanges", "recordOnPause", "recordOnResume", "reset", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TopFragmentTimer {
    public static final TopFragmentTimer INSTANCE = new TopFragmentTimer();
    private static final Map<String, List<Range<Long>>> mutableMap = new LinkedHashMap();

    private TopFragmentTimer() {
    }

    private final synchronized String getFragmentKey(ControlMode mode, String fragmentName, long currentMillis) {
        return fragmentName + '_' + mode.getModeId() + '_' + DayUtils.floorToDayStart(currentMillis);
    }

    private final synchronized String getFragmentTotalKey(String fragmentName, long currentMillis) {
        return fragmentName + "_all_" + DayUtils.floorToDayStart(currentMillis);
    }

    private final synchronized long getLocalUsedTimeMillis(String fragmentName, long start) {
        return MMKVUtil.INSTANCE.getLong(getMMKVLocalCachePath(), getFragmentTotalKey(fragmentName, start), 0L);
    }

    static long getLocalUsedTimeMillis$default(TopFragmentTimer topFragmentTimer, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return topFragmentTimer.getLocalUsedTimeMillis(str, j);
    }

    private final String getMMKVLocalCachePath() {
        return FilePath.KEEP_DIR + "/filebases/" + BaseApplication.INSTANCE.getInstance().getPackageName() + "/fragment_usage";
    }

    private final synchronized long getModeLocalUsedTimeMillis(ControlMode mode, String fragmentName, long start) {
        if (mode.isNoneMode()) {
            return 0L;
        }
        return MMKVUtil.INSTANCE.getLong(getMMKVLocalCachePath(), getFragmentKey(mode, fragmentName, start), 0L);
    }

    static long getModeLocalUsedTimeMillis$default(TopFragmentTimer topFragmentTimer, ControlMode controlMode, String str, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        return topFragmentTimer.getModeLocalUsedTimeMillis(controlMode, str, j);
    }

    private final synchronized long getModeMemoryUsedTimeMillis(ControlMode mode, String fragmentName, long end) {
        long jLongValue;
        boolean z = true;
        ControlMode studentSelectedControlMode$default = ControlModel.DefaultImpls.getStudentSelectedControlMode$default(ModelFactory.getControlModel(), false, 1, null);
        long j = 0;
        if (studentSelectedControlMode$default == null) {
            return 0L;
        }
        List<Range<Long>> list = mutableMap.get(fragmentName);
        if (mode == null || (mode.getModeId() == studentSelectedControlMode$default.getModeId() && !mode.isNoneMode())) {
            List<Range<Long>> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                z = false;
            }
            if (!z) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Range<Long> range = list.get(i);
                    Long l = (Long) range.getUpper();
                    if (l != null && l.longValue() == Long.MAX_VALUE) {
                        Object lower = range.getLower();
                        Intrinsics.checkNotNullExpressionValue(lower, "range.lower");
                        jLongValue = end - ((Number) lower).longValue();
                    } else {
                        long jLongValue2 = ((Number) range.getUpper()).longValue();
                        Object lower2 = range.getLower();
                        Intrinsics.checkNotNullExpressionValue(lower2, "range.lower");
                        jLongValue = jLongValue2 - ((Number) lower2).longValue();
                    }
                    j += jLongValue;
                }
                return j;
            }
        }
        return 0L;
    }

    static long getModeMemoryUsedTimeMillis$default(TopFragmentTimer topFragmentTimer, ControlMode controlMode, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            controlMode = null;
        }
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        return topFragmentTimer.getModeMemoryUsedTimeMillis(controlMode, str, j);
    }

    public static long getModeTotalUsedTimeMillis$default(TopFragmentTimer topFragmentTimer, ControlMode controlMode, String str, long j, long j2, int i, Object obj) {
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        long j3 = j;
        if ((i & 8) != 0) {
            j2 = System.currentTimeMillis();
        }
        return topFragmentTimer.getModeTotalUsedTimeMillis(controlMode, str, j3, j2);
    }

    public static long getTotalUsedTimeMillis$default(TopFragmentTimer topFragmentTimer, String str, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = System.currentTimeMillis();
        }
        return topFragmentTimer.getTotalUsedTimeMillis(str, j3, j2);
    }

    private final synchronized void putLocalUsedTimeMillis(String key, long value) {
        MMKVUtil.INSTANCE.put(getMMKVLocalCachePath(), key, Long.valueOf(value));
    }

    private final void record2Local(ControlMode mode, String fragmentName, List<Range<Long>> fragmentRanges) {
        Range range;
        if (fragmentRanges == null || (range = (Range) CollectionsKt.lastOrNull((List) fragmentRanges)) == null) {
            return;
        }
        Object upper = range.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper, "last.upper");
        if (((Number) upper).longValue() < Long.MAX_VALUE) {
            MyLog.e("[Lc]::negative_screen", "出现异常记录！last 中已经存在一个完整的使用时段！");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object lower = range.getLower();
        Intrinsics.checkNotNullExpressionValue(lower, "last.lower");
        if (DayUtils.floorToDayStart(((Number) lower).longValue()) != DayUtils.floorToDayStart(jCurrentTimeMillis)) {
            Object lower2 = range.getLower();
            Intrinsics.checkNotNullExpressionValue(lower2, "last.lower");
            long jRoundToDayEnd = DayUtils.roundToDayEnd(((Number) lower2).longValue());
            Object lower3 = range.getLower();
            Intrinsics.checkNotNullExpressionValue(lower3, "last.lower");
            long modeLocalUsedTimeMillis = getModeLocalUsedTimeMillis(mode, fragmentName, ((Number) lower3).longValue());
            long modeMemoryUsedTimeMillis = getModeMemoryUsedTimeMillis(mode, fragmentName, jRoundToDayEnd);
            Object lower4 = range.getLower();
            Intrinsics.checkNotNullExpressionValue(lower4, "last.lower");
            putLocalUsedTimeMillis(getFragmentKey(mode, fragmentName, ((Number) lower4).longValue()), modeLocalUsedTimeMillis + modeMemoryUsedTimeMillis);
            Object lower5 = range.getLower();
            Intrinsics.checkNotNullExpressionValue(lower5, "last.lower");
            String fragmentTotalKey = getFragmentTotalKey(fragmentName, ((Number) lower5).longValue());
            Object lower6 = range.getLower();
            Intrinsics.checkNotNullExpressionValue(lower6, "last.lower");
            putLocalUsedTimeMillis(fragmentTotalKey, getLocalUsedTimeMillis(fragmentName, ((Number) lower6).longValue()) + modeMemoryUsedTimeMillis);
            fragmentRanges.clear();
            fragmentRanges.add(new Range<>(Long.valueOf(DayUtils.floorToDayStart(jCurrentTimeMillis)), Long.valueOf(jCurrentTimeMillis)));
        } else {
            CollectionsKt.removeLast(fragmentRanges);
            fragmentRanges.add(new Range<>(range.getLower(), Long.valueOf(jCurrentTimeMillis)));
        }
        Range range2 = (Range) CollectionsKt.last((List) fragmentRanges);
        TopFragmentTimer topFragmentTimer = INSTANCE;
        Object lower7 = range2.getLower();
        Intrinsics.checkNotNullExpressionValue(lower7, "this.lower");
        long modeLocalUsedTimeMillis2 = topFragmentTimer.getModeLocalUsedTimeMillis(mode, fragmentName, ((Number) lower7).longValue());
        TopFragmentTimer topFragmentTimer2 = INSTANCE;
        Object upper2 = range2.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper2, "this.upper");
        long modeMemoryUsedTimeMillis2 = topFragmentTimer2.getModeMemoryUsedTimeMillis(mode, fragmentName, ((Number) upper2).longValue());
        TopFragmentTimer topFragmentTimer3 = INSTANCE;
        Object upper3 = range2.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper3, "this.upper");
        topFragmentTimer3.putLocalUsedTimeMillis(topFragmentTimer3.getFragmentKey(mode, fragmentName, ((Number) upper3).longValue()), modeLocalUsedTimeMillis2 + modeMemoryUsedTimeMillis2);
        TopFragmentTimer topFragmentTimer4 = INSTANCE;
        Object upper4 = range2.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper4, "this.upper");
        String fragmentTotalKey2 = topFragmentTimer4.getFragmentTotalKey(fragmentName, ((Number) upper4).longValue());
        TopFragmentTimer topFragmentTimer5 = INSTANCE;
        Object upper5 = range2.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper5, "this.upper");
        INSTANCE.putLocalUsedTimeMillis(fragmentTotalKey2, topFragmentTimer5.getLocalUsedTimeMillis(fragmentName, ((Number) upper5).longValue()) + modeMemoryUsedTimeMillis2);
        fragmentRanges.clear();
    }

    public static void reset$default(TopFragmentTimer topFragmentTimer, ControlMode controlMode, int i, Object obj) {
        if ((i & 1) != 0) {
            controlMode = ControlModel.DefaultImpls.getStudentSelectedControlMode$default(ModelFactory.getControlModel(), false, 1, null);
        }
        topFragmentTimer.reset(controlMode);
    }

    public final synchronized long getModeTotalUsedTimeMillis(ControlMode mode, String fragmentName, long start, long end) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        if (mode.isNoneMode()) {
            return 0L;
        }
        long modeLocalUsedTimeMillis = getModeLocalUsedTimeMillis(mode, fragmentName, start) + getModeMemoryUsedTimeMillis(mode, fragmentName, end);
        if (DayUtils.floorToDayStart(start) == DayUtils.floorToDayStart(end) && modeLocalUsedTimeMillis > 86400000) {
            MyLog.i("[Lc]::negative_screen", "getModeTotalUsedTimeMillis:totalUsedTimeMillis 大于 DAY_TIME==>totalUsedTimeMillis=" + modeLocalUsedTimeMillis + " , DAY_TIME=86400000");
            modeLocalUsedTimeMillis = 86400000;
        }
        return modeLocalUsedTimeMillis;
    }

    public final synchronized long getTotalUsedTimeMillis(String fragmentName, long start, long end) {
        long localUsedTimeMillis;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        localUsedTimeMillis = getLocalUsedTimeMillis(fragmentName, start) + getModeMemoryUsedTimeMillis$default(this, null, fragmentName, end, 1, null);
        if (DayUtils.floorToDayStart(start) == DayUtils.floorToDayStart(end) && localUsedTimeMillis > 86400000) {
            MyLog.i("[Lc]::negative_screen", "getTotalUsedTimeMillis:totalUsedTimeMillis 大于 DAY_TIME==>totalUsedTimeMillis=" + localUsedTimeMillis + " , DAY_TIME=86400000");
            localUsedTimeMillis = 86400000;
        }
        return localUsedTimeMillis;
    }

    public final synchronized void recordOnPause(ControlMode mode, String fragmentName) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        record2Local(mode, fragmentName, mutableMap.get(fragmentName));
    }

    public final synchronized void recordOnResume(String fragmentName) {
        Long l;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = mutableMap.get(fragmentName);
        if (arrayList == null) {
            arrayList = new ArrayList();
            mutableMap.put(fragmentName, arrayList);
        } else if ((!arrayList.isEmpty()) && (l = (Long) ((Range) CollectionsKt.last((List) arrayList)).getUpper()) != null && l.longValue() == Long.MAX_VALUE) {
            MyLog.e("[Lc]::negative_screen", "出现异常记录！last 中存在一个不完整的使用时段！");
            arrayList.clear();
        }
        arrayList.add(new Range<>(Long.valueOf(jCurrentTimeMillis), (Comparable) Long.MAX_VALUE));
    }

    public final synchronized void reset(ControlMode mode) {
        if (mode != null) {
            if (!mode.isNoneMode() && !mutableMap.isEmpty()) {
                for (Map.Entry<String, List<Range<Long>>> entry : mutableMap.entrySet()) {
                    INSTANCE.record2Local(mode, entry.getKey(), entry.getValue());
                }
                mutableMap.clear();
                return;
            }
        }
        MyLog.e("[Lc]::negative_screen", "重置失败！mode == null || mode.isNoneMode() || mutableMap.isEmpty()");
    }
}
