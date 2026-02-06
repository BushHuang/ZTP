package com.xuehai.launcher.common.sdk.proxy;

import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.component.MdmLog;
import com.zaze.utils.ZCommand;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 ,2\u00020\u0001:\u0001,B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\u0012\u001a\u00020\bJ\u0006\u0010\u0013\u001a\u00020\bJ\u0006\u0010\u0014\u001a\u00020\bJ\u0006\u0010\u0015\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\bJ\u0006\u0010\u0018\u001a\u00020\bJ\u0006\u0010\u0019\u001a\u00020\bJ\u000e\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010$\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010%\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010&\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010'\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010(\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010)\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010*\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u0006\u0010+\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006-"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/RestrictionPolicyProxy;", "", "policy", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "(Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;)V", "getPolicy", "()Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "allowFactoryReset", "", "allow", "allowFirmwareRecovery", "allowHardwareKey", "keyCode", "", "allowMultiWindowMode", "allowMultipleUsers", "allowOTAUpgrade", "allowSafeMode", "isClipboardAllowed", "isExternalStorageEnable", "isFactoryResetAllowed", "isFirmwareRecoveryAllowed", "isHardwareKeyAllow", "isMTPAvailable", "isUsbDebuggingEnabled", "multipleUsersAllowed", "setBixbyShortcutEnabled", "enable", "setCameraShortcutEnabled", "setCameraState", "setClipboardEnabled", "setFileShareDisabled", "setInputMethod", "inputMethodClassName", "", "setKanbanEnabled", "setLockScreenItems", "setMTPEnabled", "setScreenCapture", "setSdCardState", "setSwitchInputMethodEnabled", "setTaskBarEnabled", "setUsbDebuggingEnabled", "wipeRecentTasks", "Companion", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RestrictionPolicyProxy {
    public static final String TAG = "RestrictionPolicyProxy";
    private final LocalMdmInterface policy;

    public RestrictionPolicyProxy(LocalMdmInterface localMdmInterface) {
        Intrinsics.checkNotNullParameter(localMdmInterface, "policy");
        this.policy = localMdmInterface;
    }

    public final boolean allowFactoryReset(boolean allow) {
        String str = allow ? "开启恢复出厂设置" : "禁用恢复出厂设置";
        try {
            boolean zAllowFactoryReset = this.policy.allowFactoryReset(allow);
            MdmLog.log("RestrictionPolicyProxy", str, Boolean.valueOf(zAllowFactoryReset));
            return zAllowFactoryReset;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final boolean allowFirmwareRecovery(boolean allow) {
        String str = allow ? "开启固件升级" : "禁用固件升级";
        try {
            boolean zAllowFirmwareRecovery = this.policy.allowFirmwareRecovery(allow);
            MdmLog.log("RestrictionPolicyProxy", str, Boolean.valueOf(zAllowFirmwareRecovery));
            return zAllowFirmwareRecovery;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final boolean allowHardwareKey(int keyCode, boolean allow) {
        String str = allow ? "启用key" : "禁用key";
        try {
            boolean zAllowHardwareKey = this.policy.allowHardwareKey(keyCode, allow);
            MdmLog.log("RestrictionPolicyProxy", str + " : " + keyCode, Boolean.valueOf(zAllowHardwareKey));
            return zAllowHardwareKey;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " : " + keyCode + " 发生异常!", th);
            return false;
        }
    }

    public final boolean allowMultiWindowMode(boolean allow) {
        String str = allow ? "启用多窗口" : "禁用多窗口";
        try {
            boolean zAllowMultiWindowMode = this.policy.allowMultiWindowMode(allow);
            MdmLog.log("RestrictionPolicyProxy", str, Boolean.valueOf(zAllowMultiWindowMode));
            return zAllowMultiWindowMode;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final boolean allowMultipleUsers(boolean allow) {
        String str = allow ? "启用多用户" : "禁用多用户";
        try {
            boolean zAllowMultipleUsers = this.policy.allowMultipleUsers(allow);
            MdmLog.log("RestrictionPolicyProxy", str, Boolean.valueOf(zAllowMultipleUsers));
            return zAllowMultipleUsers;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final boolean allowOTAUpgrade(boolean allow) {
        String str = allow ? "开启OTA升级" : "禁用OTA升级";
        try {
            boolean zAllowOTAUpgrade = this.policy.allowOTAUpgrade(allow);
            MdmLog.log("RestrictionPolicyProxy", str, Boolean.valueOf(zAllowOTAUpgrade));
            return zAllowOTAUpgrade;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final boolean allowSafeMode(boolean allow) {
        String str = allow ? "开启安全模式" : "禁用安全模式";
        try {
            boolean zAllowSafeMode = this.policy.allowSafeMode(allow);
            MdmLog.log("RestrictionPolicyProxy", str, Boolean.valueOf(zAllowSafeMode));
            return zAllowSafeMode;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final LocalMdmInterface getPolicy() {
        return this.policy;
    }

    public final boolean isClipboardAllowed() {
        try {
            boolean zIsClipboardAllowed = this.policy.isClipboardAllowed();
            MdmLog.log$default("RestrictionPolicyProxy", "剪贴板是否可用 : " + zIsClipboardAllowed, null, 4, null);
            return zIsClipboardAllowed;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", "剪贴板是否可用 发生异常!", th);
            return false;
        }
    }

    public final boolean isExternalStorageEnable() {
        try {
            boolean zIsExternalStorageEnable = this.policy.isExternalStorageEnable();
            MdmLog.i("RestrictionPolicyProxy", "获取外置sdcard启用状态: " + zIsExternalStorageEnable);
            return zIsExternalStorageEnable;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", "获取外置sdcard启用状态 发生异常!", th);
            return false;
        }
    }

    public final boolean isFactoryResetAllowed() {
        try {
            boolean zIsFactoryResetAllowed = this.policy.isFactoryResetAllowed();
            MdmLog.i("RestrictionPolicyProxy", "获取恢复出厂设置状态: " + zIsFactoryResetAllowed);
            return zIsFactoryResetAllowed;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", "获取恢复出厂设置状态 发生异常!", th);
            return false;
        }
    }

    public final boolean isFirmwareRecoveryAllowed() {
        try {
            boolean zIsFirmwareRecoveryAllowed = this.policy.isFirmwareRecoveryAllowed();
            MdmLog.i("RestrictionPolicyProxy", "获取固件升级状态: " + zIsFirmwareRecoveryAllowed);
            return zIsFirmwareRecoveryAllowed;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", "获取固件升级状态 发生异常!", th);
            return false;
        }
    }

    public final boolean isHardwareKeyAllow(int keyCode) {
        try {
            boolean zIsHardwareKeyAllow = this.policy.isHardwareKeyAllow(keyCode);
            MdmLog.log$default("RestrictionPolicyProxy", "key 是否可用 : " + zIsHardwareKeyAllow, null, 4, null);
            return zIsHardwareKeyAllow;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", "获取key状态 发生异常!", th);
            return false;
        }
    }

    public final boolean isMTPAvailable() {
        try {
            boolean zIsMTPAvailable = this.policy.isMTPAvailable();
            MdmLog.i("RestrictionPolicyProxy", "获取usb mtp 状态: " + zIsMTPAvailable);
            return zIsMTPAvailable;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", "获取usb mtp 状态 发生异常!", th);
            return false;
        }
    }

    public final boolean isUsbDebuggingEnabled() {
        try {
            boolean zIsUsbDebuggingEnabled = this.policy.isUsbDebuggingEnabled();
            MdmLog.i("RestrictionPolicyProxy", "获取usb debug状态: " + zIsUsbDebuggingEnabled);
            return zIsUsbDebuggingEnabled;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", "获取usb debug状态 发生异常!", th);
            return false;
        }
    }

    public final boolean multipleUsersAllowed() {
        try {
            boolean zMultipleUsersAllowed = this.policy.multipleUsersAllowed();
            MdmLog.i("RestrictionPolicyProxy", "获取设备多用户启用状态: " + zMultipleUsersAllowed);
            return zMultipleUsersAllowed;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", "获取设备多用户启用状态 发生异常!", th);
            return false;
        }
    }

    public final boolean setBixbyShortcutEnabled(boolean enable) {
        String str = enable ? "长按关机键默认为bixby" : "长按关机键默认为关机";
        try {
            boolean bixbyShortcutEnabled = this.policy.setBixbyShortcutEnabled(enable);
            MdmLog.i("RestrictionPolicyProxy", str + ": " + bixbyShortcutEnabled);
            return bixbyShortcutEnabled;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + ": 发生异常！", th);
            return false;
        }
    }

    public final boolean setCameraShortcutEnabled(boolean enable) {
        String str = enable ? "启用连按两次关机键打开相机" : "禁用连按两次关机键打开相机";
        try {
            boolean cameraShortcutEnabled = this.policy.setCameraShortcutEnabled(enable);
            MdmLog.i("RestrictionPolicyProxy", str + ": " + cameraShortcutEnabled);
            return cameraShortcutEnabled;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + ": 发生异常！", th);
            return false;
        }
    }

    public final boolean setCameraState(boolean enable) {
        String str = enable ? "启用相机" : "禁用相机";
        try {
            boolean cameraState = this.policy.setCameraState(enable);
            MdmLog.log("RestrictionPolicyProxy", str, Boolean.valueOf(cameraState));
            return cameraState;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final boolean setClipboardEnabled(boolean enable) {
        String str = enable ? "启用剪贴板" : "禁用剪贴板";
        try {
            boolean clipboardEnabled = this.policy.setClipboardEnabled(enable);
            MdmLog.log("RestrictionPolicyProxy", str, Boolean.valueOf(clipboardEnabled));
            return clipboardEnabled;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final boolean setFileShareDisabled(boolean enable) {
        String str = enable ? "禁用文件分享功能" : "启用文件分享功能";
        try {
            boolean fileShareDisabled = this.policy.setFileShareDisabled(enable);
            MdmLog.i("RestrictionPolicyProxy", str + ": " + fileShareDisabled);
            return fileShareDisabled;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + ": 发生异常！", th);
            return false;
        }
    }

    public final boolean setInputMethod(String inputMethodClassName) {
        boolean zIsSuccess;
        Intrinsics.checkNotNullParameter(inputMethodClassName, "inputMethodClassName");
        if (!ClientConfig.INSTANCE.isStudentClient()) {
            MdmLog.log$default("RestrictionPolicyProxy", "教师端跳过 设置默认输入法", null, 4, null);
            return false;
        }
        try {
            if (ZCommand.isRoot()) {
                zIsSuccess = ZCommand.isSuccess(ZCommand.execRootCmd("settings put secure default_input_method " + inputMethodClassName));
            } else {
                boolean inputMethod = this.policy.setInputMethod(inputMethodClassName);
                MdmLog.log("RestrictionPolicyProxy", "设置默认输入法:" + inputMethodClassName, Boolean.valueOf(inputMethod));
                zIsSuccess = inputMethod;
            }
            return zIsSuccess;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", "设置默认输入法:" + inputMethodClassName + " 发生异常!", th);
            return false;
        }
    }

    public final boolean setKanbanEnabled(boolean enable) {
        String str = enable ? "启用每日看板功能" : "禁用每日看板功能";
        try {
            boolean kanbanEnabled = this.policy.setKanbanEnabled(enable);
            MdmLog.i("RestrictionPolicyProxy", str + ": " + kanbanEnabled);
            return kanbanEnabled;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + ": 发生异常！", th);
            return false;
        }
    }

    public final boolean setLockScreenItems(boolean enable) {
        String str = enable ? "启用显示锁屏界面功能" : "禁用显示锁屏界面功能";
        try {
            boolean lockScreenItems = this.policy.setLockScreenItems(enable);
            MdmLog.i("RestrictionPolicyProxy", str + ": " + lockScreenItems);
            return lockScreenItems;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + ": 发生异常！", th);
            return false;
        }
    }

    public final boolean setMTPEnabled(boolean enable) {
        String str = enable ? "开启usb mtp" : "禁用usb mtp";
        try {
            boolean mTPEnabled = this.policy.setMTPEnabled(enable);
            MdmLog.log("RestrictionPolicyProxy", str, Boolean.valueOf(mTPEnabled));
            return mTPEnabled;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final boolean setScreenCapture(boolean enable) {
        String str = enable ? "启用截屏" : "禁用截屏";
        try {
            boolean screenCapture = this.policy.setScreenCapture(enable);
            MdmLog.log("RestrictionPolicyProxy", str, Boolean.valueOf(screenCapture));
            return screenCapture;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final boolean setSdCardState(boolean enable) {
        String str = enable ? "开启外置SDCard" : "禁用外置SDCard";
        try {
            boolean sdCardState = this.policy.setSdCardState(enable);
            MdmLog.log("RestrictionPolicyProxy", str, Boolean.valueOf(sdCardState));
            return sdCardState;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final boolean setSwitchInputMethodEnabled(boolean enable) {
        String str = enable ? "启用底部导航栏输入法切换按钮" : "禁用底部导航栏输入法切换按钮";
        try {
            boolean switchInputMethodEnabled = this.policy.setSwitchInputMethodEnabled(enable);
            MdmLog.i("RestrictionPolicyProxy", str + ": " + switchInputMethodEnabled);
            return switchInputMethodEnabled;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + ": 发生异常！", th);
            return false;
        }
    }

    public final boolean setTaskBarEnabled(boolean enable) {
        String str = enable ? "启用导航栏上的推荐应用/窗口" : "禁用导航栏上的推荐应用/窗口";
        try {
            boolean taskBarEnabled = this.policy.setTaskBarEnabled(enable);
            MdmLog.i("RestrictionPolicyProxy", str + ": " + taskBarEnabled);
            return taskBarEnabled;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + ": 发生异常！", th);
            return false;
        }
    }

    public final boolean setUsbDebuggingEnabled(boolean enable) {
        String str = enable ? "usb debug enable" : "usb debug disable";
        try {
            boolean usbDebuggingEnabled = this.policy.setUsbDebuggingEnabled(enable);
            MdmLog.log("RestrictionPolicyProxy", str, Boolean.valueOf(usbDebuggingEnabled));
            return usbDebuggingEnabled;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final boolean wipeRecentTasks() {
        try {
            boolean zWipeRecentTasks = this.policy.wipeRecentTasks();
            MdmLog.log("RestrictionPolicyProxy", "清空任务栈", Boolean.valueOf(zWipeRecentTasks));
            return zWipeRecentTasks;
        } catch (Throwable th) {
            MdmLog.e("RestrictionPolicyProxy", "清空任务栈 发生异常!", th);
            return false;
        }
    }
}
