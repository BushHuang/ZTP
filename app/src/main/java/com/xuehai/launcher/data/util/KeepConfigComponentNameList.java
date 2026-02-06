package com.xuehai.launcher.data.util;

import android.content.ComponentName;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.util.FileUtil;
import com.xuehai.launcher.common.util.GsonHelper;
import com.zaze.utils.config.ConfigHelper;
import java.lang.reflect.Type;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`\u0014J\u0006\u0010\u0015\u001a\u00020\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004J\"\u0010\u0019\u001a\u00020\u00102\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`\u0014J\u000e\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0016J\u001a\u0010\u001d\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/data/util/KeepConfigComponentNameList;", "", "()V", "KEY_COMPONENT_NAME_JSON", "", "configHelper", "Lcom/zaze/utils/config/ConfigHelper;", "getConfigHelper", "()Lcom/zaze/utils/config/ConfigHelper;", "configHelper$delegate", "Lkotlin/Lazy;", "filePath", "getFilePath", "()Ljava/lang/String;", "filePath$delegate", "clearAll", "", "getComponentNameList", "Ljava/util/HashSet;", "Landroid/content/ComponentName;", "Lkotlin/collections/HashSet;", "getCurrentUserId", "", "getProperty", "key", "saveComponentNameList", "list", "saveCurrentUserId", "userId", "setProperty", "value", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class KeepConfigComponentNameList {
    private static final String KEY_COMPONENT_NAME_JSON = "component_name_json";
    public static final KeepConfigComponentNameList INSTANCE = new KeepConfigComponentNameList();

    private static final Lazy filePath = LazyKt.lazy(new Function0<String>() {
        @Override
        public final String invoke() {
            return FilePath.KEEP_DIR + "/keepComponentList.ini";
        }
    });

    private static final Lazy configHelper = LazyKt.lazy(new Function0<ConfigHelper>() {
        @Override
        public final ConfigHelper invoke() {
            return ConfigHelper.newInstance(KeepConfigComponentNameList.INSTANCE.getFilePath());
        }
    });

    private KeepConfigComponentNameList() {
    }

    private final ConfigHelper getConfigHelper() {
        Object value = configHelper.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-configHelper>(...)");
        return (ConfigHelper) value;
    }

    private final String getFilePath() {
        return (String) filePath.getValue();
    }

    public final void clearAll() {
        FileUtil.deleteFile(getFilePath());
    }

    public final HashSet<ComponentName> getComponentNameList() {
        Object objM1512constructorimpl;
        String property = getProperty("component_name_json");
        GsonHelper gsonHelper = GsonHelper.INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson = GsonHelper.INSTANCE.getGson();
            GsonHelper gsonHelper2 = GsonHelper.INSTANCE;
            Type type = new TypeToken<HashSet<ComponentName>>() {
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            objM1512constructorimpl = Result.m1512constructorimpl(gson.fromJson(property, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        return (HashSet) objM1512constructorimpl;
    }

    public final long getCurrentUserId() {
        String property = getProperty("userId");
        if (property != null) {
            return Long.parseLong(property);
        }
        return 0L;
    }

    public final String getProperty(String key) {
        return getConfigHelper().getProperty(key);
    }

    public final void saveComponentNameList(HashSet<ComponentName> list) throws Throwable {
        HashSet<ComponentName> hashSet = list;
        setProperty("component_name_json", hashSet == null || hashSet.isEmpty() ? "" : GsonHelper.INSTANCE.toJsonExt(list));
    }

    public final void saveCurrentUserId(long userId) throws Throwable {
        setProperty("userId", String.valueOf(userId));
    }

    public final void setProperty(String key, String value) throws Throwable {
        getConfigHelper().setProperty(key, value);
    }
}
