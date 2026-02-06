package com.xuehai.launcher.log;

import com.xuehai.launcher.common.config.Permission;
import com.xuehai.provider.core.db.CPVDRemoteConfig;
import java.util.ArrayList;
import java.util.Random;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/log/LogServiceConfig;", "", "()V", "looperCheckInterval", "", "getLooperCheckInterval", "()J", "realTimeFiles", "Ljava/util/ArrayList;", "", "getRealTimeFiles", "()Ljava/util/ArrayList;", "timingLogCheckInterval", "getTimingLogCheckInterval", "module-log_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LogServiceConfig {
    private final ArrayList<String> realTimeFiles;

    public LogServiceConfig() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(LogFile.LOG_DIR_CRASH_AND_UPLOAD);
        arrayList.add(LogFile.LOG_DIR_APP_ERROR);
        arrayList.add(LogFile.CRASH_LOG_PATH);
        arrayList.add(LogFile.NETWORK_ERROR_LOG_PATH);
        this.realTimeFiles = arrayList;
    }

    public final long getLooperCheckInterval() {
        if (Permission.checkPermission(8192L)) {
            return 30000L;
        }
        return (new Random().nextInt(5) + 1) * 60000;
    }

    public final ArrayList<String> getRealTimeFiles() {
        return this.realTimeFiles;
    }

    public final long getTimingLogCheckInterval() {
        if (Permission.checkPermission(8192L)) {
            return 60000L;
        }
        try {
            String config = CPVDRemoteConfig.getConfig("buryLogInterval");
            return RangesKt.coerceAtLeast(config != null ? Long.parseLong(config) : 3600000L, 60000L);
        } catch (Exception unused) {
            return 3600000L;
        }
    }
}
