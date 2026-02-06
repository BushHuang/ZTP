package com.xh.module.taskrewardstu.mmkv;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hjq.permissions.XXPermissions;
import com.tencent.mmkv.MMKV;
import com.xh.module.taskrewardstu.manager.UserManager;
import com.xh.module.taskrewardstu.utils.FileUtils;
import com.xh.response.libcommon.helper.GsonHelper;
import com.xh.xhcore.common.base.XhBaseApplication;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0014\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001c\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001c\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0002J$\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000e2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00162\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00182\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J8\u0010\u0019\u001a\u0004\u0018\u0001H\u001a\"\u0006\b\u0000\u0010\u001a\u0018\u00012\u0006\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u0001H\u001a2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0087\b¢\u0006\u0002\u0010\u001bJ$\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\n\u0010\u001d\u001a\u0004\u0018\u00010\tH\u0007J,\u0010\u001e\u001a\u0004\u0018\u0001H\u001a\"\u0006\b\u0000\u0010\u001a\u0018\u00012\u0006\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0087\b¢\u0006\u0002\u0010\u001fJ$\u0010 \u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\b\u0010!\u001a\u00020\u000bH\u0007J \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040#2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J&\u0010$\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J&\u0010&\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001c\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010(\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/xh/module/taskrewardstu/mmkv/MMKVHelper;", "", "()V", "DEF_MMAP_ID", "", "curUserId", "", "Ljava/lang/Long;", "mmkv", "Lcom/tencent/mmkv/MMKV;", "checkAndInit", "", "clear", "contains", "", "key", "createMMKVWithID", "userId", "mmapID", "getBoolean", "defaultValue", "getFloat", "", "getInt", "", "getKv", "T", "(Ljava/lang/String;Ljava/lang/Object;Lcom/tencent/mmkv/MMKV;)Ljava/lang/Object;", "getLong", "getMMKV", "getObj", "(Ljava/lang/String;Lcom/tencent/mmkv/MMKV;)Ljava/lang/Object;", "getString", "init", "load", "", "put", "value", "putKv", "remove", "withID", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MMKVHelper {
    public static final String DEF_MMAP_ID = "com.xh.module.taskrewardstu";
    public static final MMKVHelper INSTANCE = new MMKVHelper();
    private static Long curUserId;
    private static MMKV mmkv;

    private MMKVHelper() {
    }

    private final synchronized void checkAndInit() {
        Long l;
        long longUserId = UserManager.getInstance().getLongUserId();
        if (mmkv == null || (l = curUserId) == null || l.longValue() != longUserId) {
            MMKV mmkv2 = mmkv;
            if (mmkv2 != null) {
                mmkv2.clearMemoryCache();
            }
            mmkv = createMMKVWithID$default(this, longUserId, null, 2, null);
        }
    }

    @JvmStatic
    public static final void clear(MMKV mmkv2) {
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m1512constructorimpl(mmkv2 == null ? null : mmkv2.clear());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void clear$default(MMKV mmkv2, int i, Object obj) {
        if ((i & 1) != 0) {
            mmkv2 = getMMKV();
        }
        clear(mmkv2);
    }

    @JvmStatic
    public static final boolean contains(String key, MMKV mmkv2) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(Boolean.valueOf(mmkv2 == null ? false : mmkv2.contains(key)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = false;
        }
        return ((Boolean) objM1512constructorimpl).booleanValue();
    }

    public static boolean contains$default(String str, MMKV mmkv2, int i, Object obj) {
        if ((i & 2) != 0) {
            mmkv2 = getMMKV();
        }
        return contains(str, mmkv2);
    }

    private final MMKV createMMKVWithID(long userId, String mmapID) {
        Object objM1512constructorimpl;
        if (MMKV.getRootDir() == null) {
            MMKV.initialize(XhBaseApplication.mContext);
        }
        if (!XXPermissions.isGranted(XhBaseApplication.mContext, "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE")) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(MMKV.mmkvWithID(mmapID, FileUtils.getMMKVPath()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
            curUserId = Long.valueOf(userId);
        }
        return (MMKV) (Result.m1518isFailureimpl(objM1512constructorimpl) ? null : objM1512constructorimpl);
    }

    static MMKV createMMKVWithID$default(MMKVHelper mMKVHelper, long j, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "com.xh.module.taskrewardstu";
        }
        return mMKVHelper.createMMKVWithID(j, str);
    }

    @JvmStatic
    public static final boolean getBoolean(String key, boolean defaultValue, MMKV mmkv2) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(Boolean.valueOf(mmkv2 == null ? defaultValue : mmkv2.getBoolean(key, defaultValue)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Boolean boolValueOf = Boolean.valueOf(defaultValue);
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = boolValueOf;
        }
        return ((Boolean) objM1512constructorimpl).booleanValue();
    }

    public static boolean getBoolean$default(String str, boolean z, MMKV mmkv2, int i, Object obj) {
        if ((i & 4) != 0) {
            mmkv2 = getMMKV();
        }
        return getBoolean(str, z, mmkv2);
    }

    @JvmStatic
    public static final float getFloat(String key, float defaultValue, MMKV mmkv2) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(Float.valueOf(mmkv2 == null ? defaultValue : mmkv2.getFloat(key, defaultValue)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Float fValueOf = Float.valueOf(defaultValue);
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = fValueOf;
        }
        return ((Number) objM1512constructorimpl).floatValue();
    }

    public static float getFloat$default(String str, float f, MMKV mmkv2, int i, Object obj) {
        if ((i & 4) != 0) {
            mmkv2 = getMMKV();
        }
        return getFloat(str, f, mmkv2);
    }

    @JvmStatic
    public static final int getInt(String key, int defaultValue, MMKV mmkv2) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(Integer.valueOf(mmkv2 == null ? defaultValue : mmkv2.getInt(key, defaultValue)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Integer numValueOf = Integer.valueOf(defaultValue);
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = numValueOf;
        }
        return ((Number) objM1512constructorimpl).intValue();
    }

    public static int getInt$default(String str, int i, MMKV mmkv2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            mmkv2 = getMMKV();
        }
        return getInt(str, i, mmkv2);
    }

    @JvmStatic
    public static final <T> T getKv(String str) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(str, "key");
        MMKV mmkv2 = getMMKV();
        GsonHelper gsonHelper = GsonHelper.INSTANCE;
        String string = getString(str, "", mmkv2);
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson = GsonHelper.INSTANCE.getGson();
            GsonHelper gsonHelper2 = GsonHelper.INSTANCE;
            Intrinsics.needClassReification();
            Type type = new TypeToken<T>() {
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            objM1512constructorimpl = Result.m1512constructorimpl(gson.fromJson(string, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        if (objM1512constructorimpl == null) {
            return null;
        }
        return (T) objM1512constructorimpl;
    }

    @JvmStatic
    public static final <T> T getKv(String str, T t) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(str, "key");
        MMKV mmkv2 = getMMKV();
        GsonHelper gsonHelper = GsonHelper.INSTANCE;
        String string = getString(str, "", mmkv2);
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson = GsonHelper.INSTANCE.getGson();
            GsonHelper gsonHelper2 = GsonHelper.INSTANCE;
            Intrinsics.needClassReification();
            Type type = new TypeToken<T>() {
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            objM1512constructorimpl = Result.m1512constructorimpl(gson.fromJson(string, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        return objM1512constructorimpl == null ? t : (T) objM1512constructorimpl;
    }

    @JvmStatic
    public static final <T> T getKv(String key, T defaultValue, MMKV mmkv2) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        GsonHelper gsonHelper = GsonHelper.INSTANCE;
        String string = getString(key, "", mmkv2);
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson = GsonHelper.INSTANCE.getGson();
            GsonHelper gsonHelper2 = GsonHelper.INSTANCE;
            Intrinsics.needClassReification();
            Type type = new MMKVHelper$getKv$$inlined$fromJsonExt$1().getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            objM1512constructorimpl = Result.m1512constructorimpl(gson.fromJson(string, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        return objM1512constructorimpl == null ? defaultValue : (T) objM1512constructorimpl;
    }

    public static Object getKv$default(String str, Object obj, MMKV mmkv2, int i, Object obj2) {
        Object objM1512constructorimpl;
        if ((i & 2) != 0) {
            obj = null;
        }
        if ((i & 4) != 0) {
            mmkv2 = getMMKV();
        }
        Intrinsics.checkNotNullParameter(str, "key");
        GsonHelper gsonHelper = GsonHelper.INSTANCE;
        String string = getString(str, "", mmkv2);
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson = GsonHelper.INSTANCE.getGson();
            GsonHelper gsonHelper2 = GsonHelper.INSTANCE;
            Intrinsics.needClassReification();
            Type type = new MMKVHelper$getKv$$inlined$fromJsonExt$1().getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            objM1512constructorimpl = Result.m1512constructorimpl(gson.fromJson(string, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Object obj3 = Result.m1518isFailureimpl(objM1512constructorimpl) ? null : objM1512constructorimpl;
        return obj3 == null ? obj : obj3;
    }

    @JvmStatic
    public static final long getLong(String key, long defaultValue, MMKV mmkv2) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(Long.valueOf(mmkv2 == null ? defaultValue : mmkv2.getLong(key, defaultValue)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Long lValueOf = Long.valueOf(defaultValue);
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = lValueOf;
        }
        return ((Number) objM1512constructorimpl).longValue();
    }

    public static long getLong$default(String str, long j, MMKV mmkv2, int i, Object obj) {
        if ((i & 4) != 0) {
            mmkv2 = getMMKV();
        }
        return getLong(str, j, mmkv2);
    }

    @JvmStatic
    public static final MMKV getMMKV() {
        INSTANCE.checkAndInit();
        return mmkv;
    }

    @JvmStatic
    public static final <T> T getObj(String key, MMKV mmkv2) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        GsonHelper gsonHelper = GsonHelper.INSTANCE;
        String string = mmkv2 == null ? null : mmkv2.getString(key, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson = GsonHelper.INSTANCE.getGson();
            GsonHelper gsonHelper2 = GsonHelper.INSTANCE;
            Intrinsics.needClassReification();
            Type type = new MMKVHelper$getObj$$inlined$fromJsonExt$1().getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            objM1512constructorimpl = Result.m1512constructorimpl(gson.fromJson(string, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            return null;
        }
        return (T) objM1512constructorimpl;
    }

    public static Object getObj$default(String str, MMKV mmkv2, int i, Object obj) {
        Object objM1512constructorimpl;
        if ((i & 2) != 0) {
            mmkv2 = getMMKV();
        }
        Intrinsics.checkNotNullParameter(str, "key");
        GsonHelper gsonHelper = GsonHelper.INSTANCE;
        String string = mmkv2 == null ? null : mmkv2.getString(str, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson = GsonHelper.INSTANCE.getGson();
            GsonHelper gsonHelper2 = GsonHelper.INSTANCE;
            Intrinsics.needClassReification();
            Type type = new MMKVHelper$getObj$$inlined$fromJsonExt$1().getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            objM1512constructorimpl = Result.m1512constructorimpl(gson.fromJson(string, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            return null;
        }
        return objM1512constructorimpl;
    }

    @JvmStatic
    public static final String getString(String key, String defaultValue, MMKV mmkv2) {
        String strM1512constructorimpl;
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (mmkv2 == null || (string = mmkv2.getString(key, defaultValue)) == null) {
                string = defaultValue;
            }
            strM1512constructorimpl = Result.m1512constructorimpl(string);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            strM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m1518isFailureimpl(strM1512constructorimpl)) {
            defaultValue = strM1512constructorimpl;
        }
        return defaultValue;
    }

    public static String getString$default(String str, String str2, MMKV mmkv2, int i, Object obj) {
        if ((i & 4) != 0) {
            mmkv2 = getMMKV();
        }
        return getString(str, str2, mmkv2);
    }

    @JvmStatic
    public static final void init() {
        INSTANCE.checkAndInit();
    }

    @JvmStatic
    public static final Map<String, String> load(MMKV mmkv2) {
        String[] strArrAllKeys;
        HashMap map = new HashMap();
        try {
            Result.Companion companion = Result.INSTANCE;
            Unit unit = null;
            if (mmkv2 != null && (strArrAllKeys = mmkv2.allKeys()) != null) {
                int i = 0;
                int length = strArrAllKeys.length;
                while (i < length) {
                    String str = strArrAllKeys[i];
                    i++;
                    Intrinsics.checkNotNullExpressionValue(str, "it");
                    String string = mmkv2.getString(str, "");
                    if (string == null) {
                        string = "";
                    }
                    map.put(str, string);
                }
                unit = Unit.INSTANCE;
            }
            Result.m1512constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        return map;
    }

    public static Map load$default(MMKV mmkv2, int i, Object obj) {
        if ((i & 1) != 0) {
            mmkv2 = getMMKV();
        }
        return load(mmkv2);
    }

    @JvmStatic
    public static final boolean put(String key, Object value, MMKV mmkv2) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (value == null) {
            objM1512constructorimpl = Result.m1512constructorimpl(Boolean.valueOf(remove(key, mmkv2)));
            if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
                objM1512constructorimpl = false;
            }
            return ((Boolean) objM1512constructorimpl).booleanValue();
        }
        if (mmkv2 == null) {
            mmkv2 = null;
        } else if (value instanceof String) {
            mmkv2.putString(key, (String) value);
        } else if (value instanceof Integer) {
            mmkv2.putInt(key, ((Number) value).intValue());
        } else if (value instanceof Float) {
            mmkv2.putFloat(key, ((Number) value).floatValue());
        } else if (value instanceof Boolean) {
            mmkv2.putBoolean(key, ((Boolean) value).booleanValue());
        } else if (value instanceof Long) {
            mmkv2.putLong(key, ((Number) value).longValue());
        } else {
            mmkv2.putString(key, GsonHelper.INSTANCE.toJsonExt(value));
        }
        return mmkv2 != null;
    }

    public static boolean put$default(String str, Object obj, MMKV mmkv2, int i, Object obj2) {
        if ((i & 4) != 0) {
            mmkv2 = getMMKV();
        }
        return put(str, obj, mmkv2);
    }

    @JvmStatic
    public static final boolean putKv(String key, Object value, MMKV mmkv2) {
        Intrinsics.checkNotNullParameter(key, "key");
        return put(key, GsonHelper.INSTANCE.toJsonExt(value), mmkv2);
    }

    public static boolean putKv$default(String str, Object obj, MMKV mmkv2, int i, Object obj2) {
        if ((i & 4) != 0) {
            mmkv2 = getMMKV();
        }
        return putKv(str, obj, mmkv2);
    }

    @JvmStatic
    public static final boolean remove(String key, MMKV mmkv2) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (mmkv2 == null) {
                mmkv2 = null;
            } else {
                mmkv2.removeValueForKey(key);
            }
            return mmkv2 != null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
            if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
                objM1512constructorimpl = false;
            }
            return ((Boolean) objM1512constructorimpl).booleanValue();
        }
    }

    public static boolean remove$default(String str, MMKV mmkv2, int i, Object obj) {
        if ((i & 2) != 0) {
            mmkv2 = getMMKV();
        }
        return remove(str, mmkv2);
    }

    @JvmStatic
    public static final MMKV withID(String mmapID) {
        Intrinsics.checkNotNullParameter(mmapID, "mmapID");
        return INSTANCE.createMMKVWithID(UserManager.getInstance().getLongUserId(), mmapID);
    }
}
