package com.xuehai.launcher.data.cache;

import com.xuehai.launcher.data.entity.AppShortcut;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\bJ\u0014\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0007R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/data/cache/AppShortcutCache;", "", "()V", "SHORTCUT_CACHE", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "getAllCache", "", "getShortcutCache", "packageName", "saveShortcutCache", "", "appShortcut", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppShortcutCache {
    public static final AppShortcutCache INSTANCE = new AppShortcutCache();
    private static final ConcurrentHashMap<String, AppShortcut> SHORTCUT_CACHE = new ConcurrentHashMap<>();

    private AppShortcutCache() {
    }

    @JvmStatic
    public static final AppShortcut getShortcutCache(String packageName) {
        String str = packageName;
        if (str == null || str.length() == 0) {
            return null;
        }
        return SHORTCUT_CACHE.get(packageName);
    }

    @JvmStatic
    public static final void saveShortcutCache(AppShortcut appShortcut) {
        if (appShortcut != null) {
            if (appShortcut.getPackageName().length() == 0) {
                return;
            }
            SHORTCUT_CACHE.put(appShortcut.getPackageName(), appShortcut);
        }
    }

    public final Map<String, AppShortcut> getAllCache() {
        return SHORTCUT_CACHE;
    }
}
