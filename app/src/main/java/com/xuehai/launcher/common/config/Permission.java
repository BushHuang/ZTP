package com.xuehai.launcher.common.config;

import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.SharePreferencesUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0004H\u0007J\u0018\u0010\"\u001a\u00020#2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\b\u0010%\u001a\u00020&H\u0007J\b\u0010'\u001a\u00020#H\u0007J\u0018\u0010(\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00048F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\b\u001d\u0010\u0002\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001a¨\u0006)"}, d2 = {"Lcom/xuehai/launcher/common/config/Permission;", "", "()V", "APP_SIGNATURE_CHECK", "", "AUTO_UPDATE_APP", "AUTO_UPDATE_LAUNCHER", "AUTO_UPLOAD_LOG", "CLOSE_DEVICE_CONTROL", "CONTROL", "DEBUG_MODE", "DELETE_UN_KEEP_APP", "FAST_DEBUG", "FIRE_WALL", "FORBIDDEN_CLIPBOARD", "HTTP_PROXY_ENABLE", "NOTIFICATION", "PUSH_SDK", "QR_FOREVER", "SYSTEM_ADMIN_SDK", "VERSION", "", "defaultPermission", "getDefaultPermission", "()J", "setDefaultPermission", "(J)V", "value", "permission", "getPermission$annotations", "getPermission", "setPermission", "addPermission", "ownPermission", "checkPermission", "", "cPermission", "initPermission", "", "isDebugMode", "removePermission", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Permission {
    public static final long APP_SIGNATURE_CHECK = 131072;
    public static final long AUTO_UPDATE_APP = 32;
    public static final long AUTO_UPDATE_LAUNCHER = 64;
    public static final long AUTO_UPLOAD_LOG = 512;
    public static final long CLOSE_DEVICE_CONTROL = 65536;
    public static final long CONTROL = 4096;
    public static final long DEBUG_MODE = 4;
    public static final long DELETE_UN_KEEP_APP = 128;
    public static final long FAST_DEBUG = 8192;
    public static final long FIRE_WALL = 8;
    public static final long FORBIDDEN_CLIPBOARD = 32768;
    public static final long HTTP_PROXY_ENABLE = 1024;
    public static final Permission INSTANCE = new Permission();
    public static final long NOTIFICATION = 16384;
    public static final long PUSH_SDK = 16;
    public static final long QR_FOREVER = 1;
    public static final long SYSTEM_ADMIN_SDK = 256;
    public static final int VERSION = 23;
    private static long defaultPermission;

    private Permission() {
    }

    @JvmStatic
    public static final long addPermission(long ownPermission, long permission) {
        return !INSTANCE.checkPermission(ownPermission, permission) ? ownPermission | permission : ownPermission;
    }

    @JvmStatic
    public static final boolean checkPermission(long cPermission) {
        return INSTANCE.checkPermission(getPermission(), cPermission);
    }

    private final boolean checkPermission(long ownPermission, long permission) {
        return (ownPermission & permission) > 0;
    }

    public static final long getPermission() {
        Object obj = SharePreferencesUtil.get("permission_23", Long.valueOf(defaultPermission));
        Intrinsics.checkNotNullExpressionValue(obj, "get(\n            \"permis…faultPermission\n        )");
        return ((Number) obj).longValue();
    }

    @JvmStatic
    public static void getPermission$annotations() {
    }

    @JvmStatic
    public static final void initPermission() {
        defaultPermission = 0L;
        if (ClientConfig.INSTANCE.isStudentClient()) {
            long jAddPermission = addPermission(defaultPermission, 128L);
            defaultPermission = jAddPermission;
            defaultPermission = addPermission(jAddPermission, 8L);
            if (!ClientConfig.is2C()) {
                defaultPermission = addPermission(defaultPermission, 32768L);
            }
        } else {
            long jAddPermission2 = addPermission(defaultPermission, 1024L);
            defaultPermission = jAddPermission2;
            defaultPermission = addPermission(jAddPermission2, 8L);
        }
        long jAddPermission3 = addPermission(defaultPermission, 16384L);
        defaultPermission = jAddPermission3;
        long jAddPermission4 = addPermission(jAddPermission3, 4096L);
        defaultPermission = jAddPermission4;
        long jAddPermission5 = addPermission(jAddPermission4, 16L);
        defaultPermission = jAddPermission5;
        long jAddPermission6 = addPermission(jAddPermission5, 32L);
        defaultPermission = jAddPermission6;
        long jAddPermission7 = addPermission(jAddPermission6, 64L);
        defaultPermission = jAddPermission7;
        long jAddPermission8 = addPermission(jAddPermission7, 512L);
        defaultPermission = jAddPermission8;
        defaultPermission = addPermission(jAddPermission8, 131072L);
        if (ClientConfig.INSTANCE.isDebug()) {
            long jAddPermission9 = addPermission(defaultPermission, 1024L);
            defaultPermission = jAddPermission9;
            long jAddPermission10 = addPermission(jAddPermission9, 4L);
            defaultPermission = jAddPermission10;
            defaultPermission = removePermission(jAddPermission10, 512L);
            if (Configuration.isProduction()) {
                return;
            }
            defaultPermission = removePermission(defaultPermission, 131072L);
        }
    }

    @JvmStatic
    public static final boolean isDebugMode() {
        return INSTANCE.checkPermission(defaultPermission, 4L);
    }

    @JvmStatic
    public static final long removePermission(long ownPermission, long permission) {
        return INSTANCE.checkPermission(ownPermission, permission) ? ownPermission & (~permission) : ownPermission;
    }

    public static final void setPermission(long j) {
        SharePreferencesUtil.put("permission_23", Long.valueOf(j));
        MyLog.d("[Lc]::Debug", "modify permission : " + j);
    }

    public final long getDefaultPermission() {
        return defaultPermission;
    }

    public final void setDefaultPermission(long j) {
        defaultPermission = j;
    }
}
