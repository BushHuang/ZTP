package com.xuehai.launcher.application.bury;

import com.xuehai.launcher.application.util.AppStorageCache;
import com.xuehai.launcher.application.util.StorageLoader;
import com.xuehai.launcher.application.util.StorageStats;
import com.xuehai.launcher.common.data.entity.AppStorage;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.BuryUtil;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/application/bury/ApplicationBury;", "", "()V", "saveStorageUsage", "", "force", "", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApplicationBury {
    public static final ApplicationBury INSTANCE = new ApplicationBury();

    private ApplicationBury() {
    }

    @JvmStatic
    public static final void saveStorageUsage(boolean force) throws JSONException {
        Long l = (Long) LauncherSPUtil.get("ApplicationBury_lastTime", 0L);
        if (!force) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNullExpressionValue(l, "lastTime");
            if (jCurrentTimeMillis - l.longValue() <= 86400000) {
                return;
            }
        }
        StorageStats storageStatsLoadStorageStats = StorageLoader.loadStorageStats();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("device_total_space", storageStatsLoadStorageStats.getTotalSpace());
        jSONObject.put("device_useable_space", storageStatsLoadStorageStats.getFreeSpace());
        JSONArray jSONArray = new JSONArray();
        for (AppStorage appStorage : AppStorageCache.INSTANCE.getAllAppStorage()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("package_name", appStorage.getPackageName());
            jSONObject2.put("app_used_space", appStorage.getUsedSpace());
            jSONObject2.put("app_can_clear_space", appStorage.getEnableCleanSpace());
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("device_app_space", jSONArray);
        BuryUtil.saveBury("10165", jSONObject.toString());
        MyLog.i("[Lc]::Debug", "saveStorageUsage");
        LauncherSPUtil.put("ApplicationBury_lastTime", Long.valueOf(System.currentTimeMillis()));
    }

    public static void saveStorageUsage$default(boolean z, int i, Object obj) throws JSONException {
        if ((i & 1) != 0) {
            z = false;
        }
        saveStorageUsage(z);
    }
}
