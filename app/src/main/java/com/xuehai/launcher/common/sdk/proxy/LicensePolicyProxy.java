package com.xuehai.launcher.common.sdk.proxy;

import com.xuehai.launcher.component.MdmLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/LicensePolicyProxy;", "", "policy", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "(Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;)V", "getPolicy", "()Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "activatePayLicense", "", "payLicenseKey", "", "isFreeLicenseActived", "", "isPayLicenseActived", "resetLocalActivateState", "Companion", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LicensePolicyProxy {
    public static final String TAG = "LicensePolicyProxy";
    private final LocalMdmInterface policy;

    public LicensePolicyProxy(LocalMdmInterface localMdmInterface) {
        Intrinsics.checkNotNullParameter(localMdmInterface, "policy");
        this.policy = localMdmInterface;
    }

    public final void activatePayLicense(String payLicenseKey) {
        Intrinsics.checkNotNullParameter(payLicenseKey, "payLicenseKey");
        try {
            this.policy.activatePayLicense(payLicenseKey);
            MdmLog.log$default("LicensePolicyProxy", "请求激活PayLicense", null, 4, null);
        } catch (Throwable th) {
            MdmLog.e("LicensePolicyProxy", "请求激活PayLicense 发生异常！", th);
        }
    }

    public final LocalMdmInterface getPolicy() {
        return this.policy;
    }

    public final boolean isFreeLicenseActived() {
        try {
            boolean zIsFreeLicenseActivated = this.policy.isFreeLicenseActivated();
            MdmLog.log("LicensePolicyProxy", "获取FreeLicense激活状态", Boolean.valueOf(zIsFreeLicenseActivated));
            return zIsFreeLicenseActivated;
        } catch (Throwable th) {
            MdmLog.e("LicensePolicyProxy", "获取FreeLicense激活状态 发生异常！", th);
            return false;
        }
    }

    public final boolean isPayLicenseActived() {
        try {
            boolean zIsPayLicenseActivated = this.policy.isPayLicenseActivated();
            MdmLog.log("LicensePolicyProxy", "获取PayLicense激活状态", Boolean.valueOf(zIsPayLicenseActivated));
            return zIsPayLicenseActivated;
        } catch (Throwable th) {
            MdmLog.e("LicensePolicyProxy", "获取PayLicense激活状态 发生异常！", th);
            return false;
        }
    }

    public final boolean resetLocalActivateState() {
        try {
            boolean zResetLocalActivateState = this.policy.resetLocalActivateState();
            MdmLog.log("LicensePolicyProxy", "重置本地保存的激活状态", Boolean.valueOf(zResetLocalActivateState));
            return zResetLocalActivateState;
        } catch (Throwable th) {
            MdmLog.e("LicensePolicyProxy", "重置本地保存的激活状态 发生异常！", th);
            return false;
        }
    }
}
