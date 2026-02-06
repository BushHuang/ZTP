package com.xuehai.launcher.common.device;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.component.MdmLog;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\fH\u0007J\b\u0010\r\u001a\u00020\fH\u0007J\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/common/device/DeviceManager;", "", "()V", "TAG", "", "getDevicePolicyManager", "Landroid/app/admin/DevicePolicyManager;", "context", "Landroid/content/Context;", "isAdminActive", "", "removeActiveAdmin", "", "resetPassword", "wipe", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DeviceManager {
    public static final DeviceManager INSTANCE = new DeviceManager();
    private static final String TAG = "DeviceManager";

    private DeviceManager() {
    }

    private final DevicePolicyManager getDevicePolicyManager(Context context) {
        Object systemService = context.getSystemService("device_policy");
        if (systemService != null) {
            return (DevicePolicyManager) systemService;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
    }

    @JvmStatic
    public static final boolean isAdminActive() {
        return PolicyManager.getDeviceManagerPolicyProxy().isAdminActivated();
    }

    @JvmStatic
    public static final void removeActiveAdmin() {
        try {
            MdmLog.i(TAG, "请求解锁设备管理器");
            PolicyManager.getDeviceManagerPolicyProxy().deactivateDevice();
        } catch (Exception e) {
            MdmLog.w(TAG, "解锁设备管理器 发生异常!", e);
        }
    }

    @JvmStatic
    public static final void resetPassword() {
        PolicyManager.getDevicePolicyProxy().removeLockScreen();
    }

    public final void wipe(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            getDevicePolicyManager(context).wipeData(0);
        } catch (SecurityException e) {
            MdmLog.w(TAG, "wipeData 发生异常", e);
        }
    }
}
