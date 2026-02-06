package com.xuehai.launcher.application.util;

import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.AppStorage;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.config.ConfigHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/application/util/AppStorageCache;", "", "()V", "configFilePath", "", "configHelper", "Lcom/zaze/utils/config/ConfigHelper;", "kotlin.jvm.PlatformType", "getAllAppStorage", "", "Lcom/xuehai/launcher/common/data/entity/AppStorage;", "getAppStorage", "packageName", "saveAppStorage", "", "appStorage", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppStorageCache {
    public static final AppStorageCache INSTANCE = new AppStorageCache();
    private static final String configFilePath;
    private static final ConfigHelper configHelper;

    static {
        String str = FilePath.APP_STATS_DIR + "/appStorage.stats";
        configFilePath = str;
        configHelper = ConfigHelper.newInstance(str);
    }

    private AppStorageCache() {
    }

    public final List<AppStorage> getAllAppStorage() {
        AppStorage appStorage;
        ArrayList arrayList = new ArrayList();
        Collection collectionValues = configHelper.load().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "configHelper.load().values");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ((Intrinsics.areEqual(next, "version_key") || Intrinsics.areEqual(next, "create_time")) ? false : true) {
                arrayList2.add(next);
            }
        }
        for (Object obj : arrayList2) {
            if (obj instanceof String) {
                if ((((CharSequence) obj).length() > 0) && (appStorage = (AppStorage) JsonUtil.parseJson((String) obj, AppStorage.class)) != null) {
                    Intrinsics.checkNotNullExpressionValue(appStorage, "parseJson(it, AppStorage::class.java)");
                    arrayList.add(appStorage);
                }
            }
        }
        return arrayList;
    }

    public final AppStorage getAppStorage(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        AppStorage appStorage = (AppStorage) JsonUtil.parseJson(configHelper.getProperty(packageName), AppStorage.class);
        return appStorage == null ? new AppStorage(packageName) : appStorage;
    }

    public final void saveAppStorage(AppStorage appStorage) throws Throwable {
        Intrinsics.checkNotNullParameter(appStorage, "appStorage");
        configHelper.setProperty(appStorage.getPackageName(), JsonUtil.objToJson(appStorage));
    }
}
