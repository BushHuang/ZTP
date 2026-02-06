package com.xuehai.launcher.manager;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0002J\u0014\u0010\u000b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nR*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/manager/PermissionManager;", "", "()V", "permissionMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getPermissionNameSet", "", "permissions", "", "getPermissionNames", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PermissionManager {
    public static final PermissionManager INSTANCE = new PermissionManager();
    private static final HashMap<String, String> permissionMap;

    static {
        HashMap<String, String> map = new HashMap<>();
        HashMap<String, String> map2 = map;
        map2.put("android.permission.WRITE_EXTERNAL_STORAGE", "访问存储空间");
        map2.put("android.permission.READ_PHONE_STATE", "读取手机状态");
        map2.put("android.permission.ACCESS_FINE_LOCATION", "获取位置");
        map2.put("android.permission.CAMERA", "打开相机");
        map2.put("android.permission.SYSTEM_ALERT_WINDOW", "悬浮窗");
        map2.put("android.permission.WRITE_SETTINGS", "更改系统设置");
        map2.put("android.permission.REQUEST_INSTALL_PACKAGES", "安装应用权限");
        permissionMap = map;
    }

    private PermissionManager() {
    }

    private final Collection<String> getPermissionNameSet(List<String> permissions) {
        HashSet hashSet = new HashSet();
        Iterator<T> it = permissions.iterator();
        while (it.hasNext()) {
            String str = permissionMap.get((String) it.next());
            String str2 = str;
            if (!(str2 == null || str2.length() == 0)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public final String getPermissionNames(List<String> permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : getPermissionNameSet(permissions)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (i > 0) {
                sb.append(',' + str);
            } else {
                sb.append(str);
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "rationaleBuilder.toString()");
        return string;
    }
}
