package com.xuehai.launcher.common.util;

import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R&\u0010\u0003\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/common/util/StartSpecialPackageNameUtils;", "", "()V", "xhSpecialPackageMap", "", "", "Lkotlin/Pair;", "getSpecialPackages", "", "isXhSpecialPackageName", "", "pkgName", "searchOriginDataUri", "searchOriginPackage", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StartSpecialPackageNameUtils {
    public static final StartSpecialPackageNameUtils INSTANCE = new StartSpecialPackageNameUtils();
    private static final Map<String, Pair<String, String>> xhSpecialPackageMap = MapsKt.mapOf(new Pair("com.xuehai.qualitycourse", new Pair("com.xh.smartclassstu", "course://com.xh.smartclassstu/open?enterStuSelfCourseFolder=true")));

    private StartSpecialPackageNameUtils() {
    }

    @JvmStatic
    public static final boolean isXhSpecialPackageName(String pkgName) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        return xhSpecialPackageMap.containsKey(pkgName) && xhSpecialPackageMap.get(pkgName) != null;
    }

    public final Set<String> getSpecialPackages() {
        return xhSpecialPackageMap.keySet();
    }

    public final String searchOriginDataUri(String pkgName) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Pair<String, String> pair = xhSpecialPackageMap.get(pkgName);
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    public final String searchOriginPackage(String pkgName) {
        String first;
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Pair<String, String> pair = xhSpecialPackageMap.get(pkgName);
        return (pair == null || (first = pair.getFirst()) == null) ? "" : first;
    }
}
