package com.xuehai.launcher.control.state;

import com.xuehai.launcher.db.room.entities.AppUsages;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007Rb\u0010\u0003\u001aV\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\b0\u0004j*\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\b`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/control/state/ReportUsageDataState;", "", "()V", "preReportMap", "Ljava/util/LinkedHashMap;", "", "", "Lcom/xuehai/launcher/db/room/entities/AppUsages;", "Lkotlin/collections/LinkedHashMap;", "hasChanged", "", "start", "appUsage", "reset", "", "updateUsages", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ReportUsageDataState {
    public static final ReportUsageDataState INSTANCE = new ReportUsageDataState();
    private static final LinkedHashMap<Long, LinkedHashMap<String, AppUsages>> preReportMap = new LinkedHashMap<>();

    private ReportUsageDataState() {
    }

    public final boolean hasChanged(long start, AppUsages appUsage) {
        Intrinsics.checkNotNullParameter(appUsage, "appUsage");
        synchronized (this) {
            if (preReportMap.get(Long.valueOf(start)) == null) {
                return true;
            }
            return !Intrinsics.areEqual(appUsage, r2.get(appUsage.getPackageName()));
        }
    }

    public final void reset() {
        synchronized (this) {
            preReportMap.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void updateUsages(long start, AppUsages appUsage) {
        Intrinsics.checkNotNullParameter(appUsage, "appUsage");
        synchronized (this) {
            LinkedHashMap<String, AppUsages> linkedHashMap = preReportMap.get(Long.valueOf(start));
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
                preReportMap.put(Long.valueOf(start), linkedHashMap);
            }
            linkedHashMap.put(appUsage.getPackageName(), appUsage);
        }
    }
}
