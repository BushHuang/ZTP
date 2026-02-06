package com.xuehai.launcher.data.cache;

import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.provider.core.CPVDManager;
import com.xuehai.provider.core.db.CPVDUserData;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0007J\u0012\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007J\u0012\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\bH\u0007J\u0012\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\bH\u0007J\b\u0010\u001c\u001a\u00020\u0015H\u0007J\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0004H\u0007J\u001c\u0010\u001f\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010 \u001a\u0004\u0018\u00010\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/xuehai/launcher/data/cache/CacheManager;", "", "()V", "TRIM_MEMORY_BACKGROUND", "", "TRIM_MEMORY_MODERATE", "cacheMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "schoolId", "getSchoolId", "()I", "setSchoolId", "(I)V", "userId", "", "getUserId", "()J", "setUserId", "(J)V", "clearCache", "", "clearUserCache", "cleanDbSession", "", "deleteCache", "key", "getCache", "onLowMemory", "onTrimMemory", "level", "saveCache", "valueStr", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CacheManager {
    public static final int TRIM_MEMORY_BACKGROUND = 40;
    public static final int TRIM_MEMORY_MODERATE = 60;
    public static final CacheManager INSTANCE = new CacheManager();
    private static int schoolId = -1;
    private static long userId = -1;
    private static final ConcurrentHashMap<String, String> cacheMap = new ConcurrentHashMap<>();

    private CacheManager() {
    }

    @JvmStatic
    public static final void clearCache() {
        clearUserCache$default(false, 1, null);
        IconCache.evictAll();
        UrlCache.reset();
        MessageCache.INSTANCE.clear();
        CPVDManager.clearAllCache();
        cacheMap.clear();
    }

    @JvmStatic
    public static final void clearUserCache(boolean cleanDbSession) {
        Account account = SessionData.getAccount();
        if (account.getSchoolId() != schoolId || account.getUserId() != userId) {
            MessageCache.INSTANCE.clear();
            CPVDManager.clearAllCache();
        }
        SessionData.INSTANCE.clearCache();
        CPVDUserData.clearCache(CPVDUserData.getKey());
        if (cleanDbSession) {
            BaseLocalDataSource.clearDbSession();
        }
    }

    public static void clearUserCache$default(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        clearUserCache(z);
    }

    @JvmStatic
    public static final void deleteCache(String key) {
        if (key != null) {
            cacheMap.remove(key);
        }
    }

    @JvmStatic
    public static final String getCache(String key) {
        String str;
        if (key != null) {
            str = cacheMap.get(key);
            if (str == null) {
                str = "";
            }
        } else {
            str = null;
        }
        return str == null ? "" : str;
    }

    @JvmStatic
    public static final void onLowMemory() {
        clearCache();
    }

    @JvmStatic
    public static final void onTrimMemory(int level) {
        if (level >= 60) {
            clearCache();
        } else if (level >= 40) {
            IconCache.evictAll();
            MessageCache.INSTANCE.clear();
            CPVDManager.clearAllCache();
            cacheMap.clear();
        }
    }

    @JvmStatic
    public static final void saveCache(String key, String valueStr) {
        String str = key;
        if (str == null || str.length() == 0) {
            return;
        }
        String str2 = valueStr;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        cacheMap.put(key, valueStr);
    }

    public final int getSchoolId() {
        return schoolId;
    }

    public final long getUserId() {
        return userId;
    }

    public final void setSchoolId(int i) {
        schoolId = i;
    }

    public final void setUserId(long j) {
        userId = j;
    }
}
