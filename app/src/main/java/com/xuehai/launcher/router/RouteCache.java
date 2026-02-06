package com.xuehai.launcher.router;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import androidx.core.content.pm.PackageInfoCompat;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012J\u001c\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010J\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0012R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/router/RouteCache;", "", "()V", "ALL_CLASS_NAMES", "", "getALL_CLASS_NAMES", "()Ljava/lang/String;", "LAST_VERSION_CODE", "getLAST_VERSION_CODE", "NEW_VERSION_CODE", "", "getNEW_VERSION_CODE", "()J", "setNEW_VERSION_CODE", "(J)V", "getAllClassNames", "", "context", "Landroid/content/Context;", "getPackageInfo", "Landroid/content/pm/PackageInfo;", "getSharedPreferences", "Landroid/content/SharedPreferences;", "isNewVersion", "", "updateAllClassNames", "", "classNames", "updateVersion", "router_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RouteCache {
    public static final RouteCache INSTANCE = new RouteCache();
    private static final String LAST_VERSION_CODE = "LAST_VERSION_CODE";
    private static final String ALL_CLASS_NAMES = "ALL_CLASS_NAMES";
    private static long NEW_VERSION_CODE = -1;

    private RouteCache() {
    }

    private final PackageInfo getPackageInfo(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private final SharedPreferences getSharedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("RouteCache", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…e\", Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    public final String getALL_CLASS_NAMES() {
        return ALL_CLASS_NAMES;
    }

    public final Set<String> getAllClassNames(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getSharedPreferences(context).getStringSet(ALL_CLASS_NAMES, new HashSet());
    }

    public final String getLAST_VERSION_CODE() {
        return LAST_VERSION_CODE;
    }

    public final long getNEW_VERSION_CODE() {
        return NEW_VERSION_CODE;
    }

    public final boolean isNewVersion(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PackageInfo packageInfo = getPackageInfo(context);
        if (packageInfo == null) {
            return true;
        }
        long longVersionCode = PackageInfoCompat.getLongVersionCode(packageInfo);
        if (longVersionCode == INSTANCE.getSharedPreferences(context).getLong(LAST_VERSION_CODE, -1L)) {
            return false;
        }
        NEW_VERSION_CODE = longVersionCode;
        return true;
    }

    public final void setNEW_VERSION_CODE(long j) {
        NEW_VERSION_CODE = j;
    }

    public final void updateAllClassNames(Context context, Set<String> classNames) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(classNames, "classNames");
        getSharedPreferences(context).edit().putStringSet(ALL_CLASS_NAMES, classNames).apply();
    }

    public final void updateVersion(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (NEW_VERSION_CODE > 0) {
            getSharedPreferences(context).edit().putLong(LAST_VERSION_CODE, NEW_VERSION_CODE).apply();
        }
    }
}
