package com.xuehai.launcher.common.sdk.proxy;

import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.component.MdmLog;
import com.xuehai.launcher.component.MyLog;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ0\u0010\f\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\u000f\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\u0010\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0006\u0010\u0011\u001a\u00020\bJ\u0006\u0010\u0012\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/FirewallPolicyProxy;", "", "policy", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "(Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;)V", "getPolicy", "()Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "addAllowApps", "", "packageNames", "", "", "addAppDomainsRules", "allowDomains", "denyDomains", "addDenyApps", "addDomainsRules", "cleanAppRules", "cleanDomainRules", "setIptablesOption", "status", "Companion", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FirewallPolicyProxy {
    public static final String TAG = "FirewallPolicyProxy";
    private final LocalMdmInterface policy;

    public FirewallPolicyProxy(LocalMdmInterface localMdmInterface) {
        Intrinsics.checkNotNullParameter(localMdmInterface, "policy");
        this.policy = localMdmInterface;
    }

    public final boolean addAllowApps(List<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        try {
            boolean zAddFirewallAllowApps = this.policy.addFirewallAllowApps(packageNames);
            MdmLog.log("FirewallPolicyProxy", "添加应用防火墙白名单", Boolean.valueOf(zAddFirewallAllowApps));
            return zAddFirewallAllowApps;
        } catch (Throwable th) {
            MdmLog.e("FirewallPolicyProxy", "添加应用防火墙白名单 发生异常！", th);
            return false;
        }
    }

    public final boolean addAppDomainsRules(List<String> packageNames, List<String> allowDomains, List<String> denyDomains) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        Intrinsics.checkNotNullParameter(allowDomains, "allowDomains");
        Intrinsics.checkNotNullParameter(denyDomains, "denyDomains");
        try {
            if (allowDomains.isEmpty()) {
                return true;
            }
            boolean zAddAppDomainsRules = this.policy.addAppDomainsRules(packageNames, allowDomains, denyDomains);
            MdmLog.log("FirewallPolicyProxy", "添加应用域名防火墙规则", Boolean.valueOf(zAddAppDomainsRules));
            return zAddAppDomainsRules;
        } catch (Throwable th) {
            MdmLog.e("FirewallPolicyProxy", "添加应用域名防火墙规则 发生异常！", th);
            return false;
        }
    }

    public final boolean addDenyApps(List<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        try {
            boolean zAddFirewallDenyApps = this.policy.addFirewallDenyApps(packageNames);
            MdmLog.log("FirewallPolicyProxy", "添加应用防火墙黑名单", Boolean.valueOf(zAddFirewallDenyApps));
            return zAddFirewallDenyApps;
        } catch (Throwable th) {
            MdmLog.e("FirewallPolicyProxy", "添加应用防火墙黑名单 发生异常！", th);
            return false;
        }
    }

    public final boolean addDomainsRules(List<String> allowDomains) {
        Intrinsics.checkNotNullParameter(allowDomains, "allowDomains");
        try {
            if (allowDomains.isEmpty()) {
                return true;
            }
            boolean zAddDomainsRules = this.policy.addDomainsRules(allowDomains);
            MdmLog.log("FirewallPolicyProxy", "添加域名防火墙规则", Boolean.valueOf(zAddDomainsRules));
            return zAddDomainsRules;
        } catch (Throwable th) {
            MdmLog.e("FirewallPolicyProxy", "添加域名防火墙规则 发生异常！", th);
            return false;
        }
    }

    public final boolean cleanAppRules() {
        try {
            boolean zCleanFirewallApps = this.policy.cleanFirewallApps();
            MdmLog.log("FirewallPolicyProxy", "清除所有防火墙规则", Boolean.valueOf(zCleanFirewallApps));
            return zCleanFirewallApps;
        } catch (Throwable th) {
            MdmLog.e("FirewallPolicyProxy", "清除所有防火墙规则 发生异常！", th);
            return false;
        }
    }

    public final boolean cleanDomainRules() {
        try {
            boolean zCleanAppDomainRules = this.policy.cleanAppDomainRules();
            MdmLog.log("FirewallPolicyProxy", "清除域名防火墙规则", Boolean.valueOf(zCleanAppDomainRules));
            if (!DeviceSupportCompat.INSTANCE.isLenovoSupportDevice()) {
                return zCleanAppDomainRules;
            }
            MyLog.i("[Lc]::Firewall", "清除域名防火墙规则 allowDomains: *");
            this.policy.addDomainsRules(CollectionsKt.listOf("*"));
            return zCleanAppDomainRules;
        } catch (Throwable th) {
            MdmLog.e("FirewallPolicyProxy", "清除域名防火墙规则 发生异常！", th);
            return false;
        }
    }

    public final LocalMdmInterface getPolicy() {
        return this.policy;
    }

    public final boolean setIptablesOption(boolean status) {
        String str = status ? "开启防火墙" : "关闭防火墙";
        try {
            boolean iptablesOption = this.policy.setIptablesOption(status);
            MdmLog.log("FirewallPolicyProxy", str, Boolean.valueOf(iptablesOption));
            return iptablesOption;
        } catch (Throwable th) {
            MdmLog.e("FirewallPolicyProxy", str + " 发生异常！", th);
            return false;
        }
    }
}
