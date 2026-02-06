package com.xuehai.message.utils;

import android.content.Context;
import android.os.PowerManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0018\u00010\u0006R\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u0014\u0010\n\u001a\b\u0018\u00010\u0006R\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u001c\u0010\r\u001a\b\u0018\u00010\u0006R\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010\u0010\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0018\u00010\u0006R\u00020\u0007¨\u0006\u0011"}, d2 = {"Lcom/xuehai/message/utils/WakeLockUtil;", "", "()V", "acquire", "", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "timeout", "", "newPartialWakeLock", "context", "Landroid/content/Context;", "newWakeLock", "levelAndFlags", "", "release", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class WakeLockUtil {
    public static final WakeLockUtil INSTANCE = new WakeLockUtil();

    private WakeLockUtil() {
    }

    public static void acquire$default(WakeLockUtil wakeLockUtil, PowerManager.WakeLock wakeLock, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 3000;
        }
        wakeLockUtil.acquire(wakeLock, j);
    }

    public final void acquire(PowerManager.WakeLock wakeLock, long timeout) {
        if (wakeLock != null) {
            try {
                wakeLock.acquire(timeout);
            } catch (Exception unused) {
            }
        }
    }

    public final PowerManager.WakeLock newPartialWakeLock(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return newWakeLock(context, 1);
    }

    public final PowerManager.WakeLock newWakeLock(Context context, int levelAndFlags) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager != null) {
            return powerManager.newWakeLock(levelAndFlags, getClass().getName());
        }
        return null;
    }

    public final void release(PowerManager.WakeLock wakeLock) {
        if (wakeLock != null) {
            try {
                if (wakeLock.isHeld()) {
                    wakeLock.release();
                }
            } catch (Exception unused) {
            }
        }
    }
}
