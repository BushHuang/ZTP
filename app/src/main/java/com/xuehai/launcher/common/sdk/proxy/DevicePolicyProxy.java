package com.xuehai.launcher.common.sdk.proxy;

import com.xh.xhcore.common.base.XhBaseApplication;
import com.xh.xhcore.common.util.XHDeviceUtil;
import com.xuehai.launcher.common.config.KeepConfig;
import com.xuehai.launcher.component.MdmLog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\bJ\u0006\u0010\u000b\u001a\u00020\bJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\rJ\u0006\u0010\u0012\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rJ\u0006\u0010\u0019\u001a\u00020\u000fJ\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\bJ\u0006\u0010\u001c\u001a\u00020\rJ\u0006\u0010\u001d\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/DevicePolicyProxy;", "", "policy", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "(Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;)V", "getPolicy", "()Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "getDeviceMacAddress", "", "getImei", "getSerialNumber", "getSimSerialNumber", "isOsVersionRemoteValid", "", "lockScreenNow", "", "reboot", "removeDevicePassword", "removeLockScreen", "resetFactory", "token", "setEmergencyCallOnly", "enable", "setSpenPointImageState", "state", "shutdown", "startTcpDump", "outPath", "stopTcpDump", "unlockScreen", "Companion", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DevicePolicyProxy {
    public static final String TAG = "DevicePolicyProxy";
    private static int serialNumberHitCount;
    private final LocalMdmInterface policy;

    public static final Companion INSTANCE = new Companion(null);
    private static String serialNumberCache = "";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/DevicePolicyProxy$Companion;", "", "()V", "TAG", "", "serialNumberCache", "getSerialNumberCache", "()Ljava/lang/String;", "setSerialNumberCache", "(Ljava/lang/String;)V", "serialNumberHitCount", "", "getSerialNumberHitCount", "()I", "setSerialNumberHitCount", "(I)V", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getSerialNumberCache() {
            return DevicePolicyProxy.serialNumberCache;
        }

        public final int getSerialNumberHitCount() {
            return DevicePolicyProxy.serialNumberHitCount;
        }

        public final void setSerialNumberCache(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            DevicePolicyProxy.serialNumberCache = str;
        }

        public final void setSerialNumberHitCount(int i) {
            DevicePolicyProxy.serialNumberHitCount = i;
        }
    }

    public DevicePolicyProxy(LocalMdmInterface localMdmInterface) {
        Intrinsics.checkNotNullParameter(localMdmInterface, "policy");
        this.policy = localMdmInterface;
    }

    public final String getDeviceMacAddress() {
        try {
            String deviceMacAddress = this.policy.getDeviceMacAddress();
            MdmLog.log$default("DevicePolicyProxy", "获取设备Mac Address: " + deviceMacAddress, null, 4, null);
            return deviceMacAddress == null ? "" : deviceMacAddress;
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "获取设备Mac Address发生异常！" + th.getMessage());
            return "";
        }
    }

    public final String getImei() {
        try {
            String imei = this.policy.getImei();
            MdmLog.log$default("DevicePolicyProxy", "获取设备imei: " + imei, null, 4, null);
            Intrinsics.checkNotNullExpressionValue(imei, "{\n            val imei =…           imei\n        }");
            return imei;
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "获取设备imei发生异常！" + th.getMessage());
            return "";
        }
    }

    public final LocalMdmInterface getPolicy() {
        return this.policy;
    }

    public final String getSerialNumber() {
        String uuid;
        try {
            if ((serialNumberCache.length() == 0) || serialNumberHitCount < 10) {
                String serialNumber = this.policy.getSerialNumber();
                if (Intrinsics.areEqual(serialNumberCache, serialNumber)) {
                    serialNumberHitCount++;
                }
                if (serialNumberHitCount >= 10) {
                    if (serialNumberCache.length() > 0) {
                        KeepConfig.getInstance().saveDeviceId(serialNumberCache);
                    }
                }
                Intrinsics.checkNotNullExpressionValue(serialNumber, "newSN");
                serialNumberCache = serialNumber;
            }
            MdmLog.log$default("DevicePolicyProxy", "平台 获取设备唯一编码: " + serialNumberCache + "; hit:" + serialNumberHitCount, null, 4, null);
            return serialNumberCache;
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "平台 获取设备唯一编码 发生异常！" + th.getMessage());
            try {
                String deviceId = KeepConfig.getInstance().getDeviceId();
                if (deviceId == null) {
                    deviceId = "";
                }
                uuid = deviceId;
            } catch (Throwable th2) {
                MdmLog.e("DevicePolicyProxy", "平台 KeepConfig.deviceId 获取设备唯一编码 发生异常！" + th2.getMessage());
                uuid = XHDeviceUtil.getUUID(XhBaseApplication.mContext);
            }
            Intrinsics.checkNotNullExpressionValue(uuid, "{\n            MdmLog.e(T…)\n            }\n        }");
            return uuid;
        }
    }

    public final String getSimSerialNumber() {
        try {
            String simSerialNumber = this.policy.getSimSerialNumber();
            MdmLog.log$default("DevicePolicyProxy", "获取设备SimSerialNumber: " + simSerialNumber, null, 4, null);
            Intrinsics.checkNotNullExpressionValue(simSerialNumber, "{\n            val simSer…simSerialNumber\n        }");
            return simSerialNumber;
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "获取设备SimSerialNumber发生异常！" + th.getMessage());
            return "";
        }
    }

    public final boolean isOsVersionRemoteValid() {
        try {
            boolean zIsOsVersionRemoteValid = this.policy.isOsVersionRemoteValid();
            MdmLog.log$default("DevicePolicyProxy", "服务端校验系统版本合法性结果: " + zIsOsVersionRemoteValid, null, 4, null);
            return zIsOsVersionRemoteValid;
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "获取服务端校验系统版本合法性结果时，发生异常！" + th.getMessage());
            return false;
        }
    }

    public final void lockScreenNow() {
        try {
            this.policy.lockScreen();
            MdmLog.log$default("DevicePolicyProxy", "锁定屏幕", null, 4, null);
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "移除锁屏 发生异常！", th);
        }
    }

    public final void reboot() {
        try {
            MdmLog.i("DevicePolicyProxy", "重启设备");
            this.policy.reboot();
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "重启设备 发生异常！", th);
        }
    }

    public final boolean removeDevicePassword() {
        try {
            this.policy.removeDevicePassword();
            MdmLog.log$default("DevicePolicyProxy", "重置锁屏密码", null, 4, null);
            return true;
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "重置锁屏密码 发生异常！", th);
            return false;
        }
    }

    public final boolean removeLockScreen() {
        try {
            boolean zRemoveLockScreen = this.policy.removeLockScreen();
            MdmLog.log("DevicePolicyProxy", "移除锁屏", Boolean.valueOf(zRemoveLockScreen));
            return zRemoveLockScreen;
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "移除锁屏 发生异常！", th);
            return false;
        }
    }

    public final boolean resetFactory(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        try {
            MdmLog.i("DevicePolicyProxy", "双清");
            return this.policy.resetFactory(token);
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "双清 发生异常！", th);
            return false;
        }
    }

    public final boolean setEmergencyCallOnly(boolean enable) {
        String str = enable ? "开启仅允许拨打紧急电话" : "关闭仅允许拨打紧急电话";
        try {
            boolean emergencyCallOnly = this.policy.setEmergencyCallOnly(enable);
            MdmLog.log("DevicePolicyProxy", str + ": " + enable, Boolean.valueOf(emergencyCallOnly));
            return emergencyCallOnly;
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", str + " 发生异常！", th);
            return false;
        }
    }

    public final boolean setSpenPointImageState(boolean state) {
        try {
            boolean spenPointImageState = this.policy.setSpenPointImageState(state);
            MdmLog.log("DevicePolicyProxy", "设置手写笔圆点提示状态: " + state, Boolean.valueOf(spenPointImageState));
            return spenPointImageState;
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "设置手写笔圆点提示状态 发生异常！", th);
            return false;
        }
    }

    public final void shutdown() {
        try {
            MdmLog.i("DevicePolicyProxy", "关机");
            this.policy.shoutdown();
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "关机 发生异常！", th);
        }
    }

    public final boolean startTcpDump(String outPath) {
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        try {
            boolean zStartTcpdump = this.policy.startTcpdump(outPath);
            MdmLog.log("DevicePolicyProxy", "启动网络数据抓包: " + outPath, Boolean.valueOf(zStartTcpdump));
            return zStartTcpdump;
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "启动网络数据抓包 发生异常！", th);
            return false;
        }
    }

    public final boolean stopTcpDump() {
        try {
            boolean zStopTcpdump = this.policy.stopTcpdump();
            MdmLog.log("DevicePolicyProxy", "关闭网络数据抓包", Boolean.valueOf(zStopTcpdump));
            return zStopTcpdump;
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "关闭网络数据抓包 发生异常！", th);
            return false;
        }
    }

    public final void unlockScreen() {
        try {
            this.policy.unlockScreen();
            MdmLog.log$default("DevicePolicyProxy", "解锁锁屏屏幕", null, 4, null);
        } catch (Throwable th) {
            MdmLog.e("DevicePolicyProxy", "锁屏屏幕 发生异常！", th);
        }
    }
}
