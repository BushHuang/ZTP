package com.xuehai.launcher.common.sdk.proxy;

import com.xuehai.launcher.component.MdmLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u0018\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\"\u0010\u0011\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/DeviceManagerPolicyProxy;", "", "policy", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "(Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;)V", "getPolicy", "()Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "deactivateDevice", "", "isAdminActivated", "", "isMdmSupport", "verifyDevelopToken", "key", "", "type", "", "verifyDynamicCode", "code", "Companion", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DeviceManagerPolicyProxy {
    public static final String TAG = "DeviceManagerPolicyProxy";
    private final LocalMdmInterface policy;

    public DeviceManagerPolicyProxy(LocalMdmInterface localMdmInterface) {
        Intrinsics.checkNotNullParameter(localMdmInterface, "policy");
        this.policy = localMdmInterface;
    }

    public final void deactivateDevice() {
        try {
            MdmLog.log$default("DeviceManagerPolicyProxy", "解锁设备", null, 4, null);
            this.policy.deactivateDevice();
        } catch (Throwable th) {
            MdmLog.e("DeviceManagerPolicyProxy", "解锁设备 发生异常:", th);
        }
    }

    public final LocalMdmInterface getPolicy() {
        return this.policy;
    }

    public final boolean isAdminActivated() {
        try {
            MdmLog.log$default("DeviceManagerPolicyProxy", "检查设备管理器激活状态", null, 4, null);
            return this.policy.isDeviceAdminActivated();
        } catch (Throwable th) {
            MdmLog.e("DeviceManagerPolicyProxy", "检查设备管理器激活状态 发生异常:", th);
            return true;
        }
    }

    public final boolean isMdmSupport() {
        try {
            MdmLog.log$default("DataPolicyProxy", "检查是否支持MDM", null, 4, null);
            return this.policy.isMdmSupport();
        } catch (Throwable th) {
            MdmLog.e("DataPolicyProxy", "检查是否支持MDM 发生异常:", th);
            return true;
        }
    }

    public final boolean verifyDevelopToken(String key, int type) {
        try {
            MdmLog.log$default("DeviceManagerPolicyProxy", "验证开发者token: key= " + key + " ,type= " + type, null, 4, null);
            return this.policy.verifyDynamicToken(key, type);
        } catch (Throwable th) {
            MdmLog.e("DeviceManagerPolicyProxy", "验证开发者token 发生异常:", th);
            return false;
        }
    }

    public final boolean verifyDynamicCode(String key, String code, int type) {
        try {
            MdmLog.log$default("DeviceManagerPolicyProxy", "verifyDynamicCode key  = " + key + " ,type = " + type, null, 4, null);
            return this.policy.verifyDynamicCode(key, code, type);
        } catch (Throwable th) {
            MdmLog.e("DeviceManagerPolicyProxy", "verifyDynamicCode:", th);
            return false;
        }
    }
}
