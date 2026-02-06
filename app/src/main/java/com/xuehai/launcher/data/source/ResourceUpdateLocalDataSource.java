package com.xuehai.launcher.data.source;

import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.source.ResourceUpdateDataSource;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0016¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/data/source/ResourceUpdateLocalDataSource;", "Lcom/xuehai/launcher/data/source/ResourceUpdateDataSource$Local;", "()V", "getLocalInterval", "", "getVersion", "saveLocalInterval", "", "interval", "saveVersion", "version", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ResourceUpdateLocalDataSource implements ResourceUpdateDataSource.Local {
    @Override
    public long getLocalInterval() {
        Object obj = LauncherSPUtil.get("resource_update_interval_" + SessionData.getUserId(), 300L);
        Intrinsics.checkNotNullExpressionValue(obj, "get(\"resource_update_int…a.getUserId()}\", 5 * 60L)");
        return ((Number) obj).longValue();
    }

    @Override
    public long getVersion() {
        Object obj = LauncherSPUtil.get("resource_update_version_" + SessionData.getUserId(), 0L);
        Intrinsics.checkNotNullExpressionValue(obj, "get(\"resource_update_ver…onData.getUserId()}\", 0L)");
        return ((Number) obj).longValue();
    }

    @Override
    public void saveLocalInterval(long interval) {
        LauncherSPUtil.put("resource_update_interval_" + SessionData.getUserId(), Long.valueOf(interval));
    }

    @Override
    public void saveVersion(long version) {
        LauncherSPUtil.put("resource_update_version_" + SessionData.getUserId(), Long.valueOf(version));
    }
}
