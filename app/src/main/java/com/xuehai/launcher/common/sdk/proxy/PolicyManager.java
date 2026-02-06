package com.xuehai.launcher.common.sdk.proxy;

import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.sdk.DefaultApi;
import com.xuehai.launcher.common.sdk.MdmHolder;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.ApplicationUtil;
import java.lang.reflect.Proxy;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010:\u001a\u00020;J\u0006\u0010<\u001a\u00020=J\u0006\u0010>\u001a\u00020=J\u0006\u0010?\u001a\u00020;J\b\u0010@\u001a\u00020;H\u0002J\u0006\u0010A\u001a\u00020=J\u0006\u0010B\u001a\u00020;R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0002\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0002\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0002\u001a\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u00020\"8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0002\u001a\u0004\b$\u0010%R\u001c\u0010&\u001a\u00020'8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0002\u001a\u0004\b)\u0010*R\u001c\u0010+\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010\u0002\u001a\u0004\b.\u0010/R\u001c\u00100\u001a\u0002018\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b2\u0010\u0002\u001a\u0004\b3\u00104R\u001c\u00105\u001a\u0002068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b7\u0010\u0002\u001a\u0004\b8\u00109¨\u0006C"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/PolicyManager;", "", "()V", "applicationPolicyProxy", "Lcom/xuehai/launcher/common/sdk/proxy/ApplicationPolicyProxy;", "getApplicationPolicyProxy$annotations", "getApplicationPolicyProxy", "()Lcom/xuehai/launcher/common/sdk/proxy/ApplicationPolicyProxy;", "dataPolicyProxy", "Lcom/xuehai/launcher/common/sdk/proxy/DataPolicyProxy;", "getDataPolicyProxy$annotations", "getDataPolicyProxy", "()Lcom/xuehai/launcher/common/sdk/proxy/DataPolicyProxy;", "dateTimePolicyProxy", "Lcom/xuehai/launcher/common/sdk/proxy/DateTimePolicyProxy;", "getDateTimePolicyProxy$annotations", "getDateTimePolicyProxy", "()Lcom/xuehai/launcher/common/sdk/proxy/DateTimePolicyProxy;", "deviceManagerPolicyProxy", "Lcom/xuehai/launcher/common/sdk/proxy/DeviceManagerPolicyProxy;", "getDeviceManagerPolicyProxy$annotations", "getDeviceManagerPolicyProxy", "()Lcom/xuehai/launcher/common/sdk/proxy/DeviceManagerPolicyProxy;", "devicePolicyProxy", "Lcom/xuehai/launcher/common/sdk/proxy/DevicePolicyProxy;", "getDevicePolicyProxy$annotations", "getDevicePolicyProxy", "()Lcom/xuehai/launcher/common/sdk/proxy/DevicePolicyProxy;", "firewallPolicyProxy", "Lcom/xuehai/launcher/common/sdk/proxy/FirewallPolicyProxy;", "getFirewallPolicyProxy$annotations", "getFirewallPolicyProxy", "()Lcom/xuehai/launcher/common/sdk/proxy/FirewallPolicyProxy;", "licensePolicyProxy", "Lcom/xuehai/launcher/common/sdk/proxy/LicensePolicyProxy;", "getLicensePolicyProxy$annotations", "getLicensePolicyProxy", "()Lcom/xuehai/launcher/common/sdk/proxy/LicensePolicyProxy;", "locationPolicyProxy", "Lcom/xuehai/launcher/common/sdk/proxy/LocationPolicyProxy;", "getLocationPolicyProxy$annotations", "getLocationPolicyProxy", "()Lcom/xuehai/launcher/common/sdk/proxy/LocationPolicyProxy;", "restrictionPolicyProxy", "Lcom/xuehai/launcher/common/sdk/proxy/RestrictionPolicyProxy;", "getRestrictionPolicyProxy$annotations", "getRestrictionPolicyProxy", "()Lcom/xuehai/launcher/common/sdk/proxy/RestrictionPolicyProxy;", "settingPolicyProxy", "Lcom/xuehai/launcher/common/sdk/proxy/SettingPolicyProxy;", "getSettingPolicyProxy$annotations", "getSettingPolicyProxy", "()Lcom/xuehai/launcher/common/sdk/proxy/SettingPolicyProxy;", "wifiPolicyProxy", "Lcom/xuehai/launcher/common/sdk/proxy/WifiPolicyProxy;", "getWifiPolicyProxy$annotations", "getWifiPolicyProxy", "()Lcom/xuehai/launcher/common/sdk/proxy/WifiPolicyProxy;", "checkEnvironment", "", "disableSetting", "", "enableSettingForUsagePermission", "isMdmServiceAlive", "mdmEnable", "registerMdm", "testBinderLink", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PolicyManager {
    public static final PolicyManager INSTANCE;
    private static final ApplicationPolicyProxy applicationPolicyProxy;
    private static final DataPolicyProxy dataPolicyProxy;
    private static final DateTimePolicyProxy dateTimePolicyProxy;
    private static final DeviceManagerPolicyProxy deviceManagerPolicyProxy;
    private static final DevicePolicyProxy devicePolicyProxy;
    private static final FirewallPolicyProxy firewallPolicyProxy;
    private static final LicensePolicyProxy licensePolicyProxy;
    private static final LocationPolicyProxy locationPolicyProxy;
    private static final RestrictionPolicyProxy restrictionPolicyProxy;
    private static final SettingPolicyProxy settingPolicyProxy;
    private static final WifiPolicyProxy wifiPolicyProxy;

    static {
        PolicyManager policyManager = new PolicyManager();
        INSTANCE = policyManager;
        DefaultApi defaultApi = policyManager.mdmEnable() ? (LocalMdmInterface) Proxy.newProxyInstance(LocalMdmInterface.class.getClassLoader(), new Class[]{LocalMdmInterface.class}, new MdmPolicy()) : new DefaultApi();
        applicationPolicyProxy = new ApplicationPolicyProxy(defaultApi);
        dateTimePolicyProxy = new DateTimePolicyProxy(defaultApi);
        devicePolicyProxy = new DevicePolicyProxy(defaultApi);
        firewallPolicyProxy = new FirewallPolicyProxy(defaultApi);
        licensePolicyProxy = new LicensePolicyProxy(defaultApi);
        locationPolicyProxy = new LocationPolicyProxy(defaultApi);
        restrictionPolicyProxy = new RestrictionPolicyProxy(defaultApi);
        settingPolicyProxy = new SettingPolicyProxy(defaultApi);
        wifiPolicyProxy = new WifiPolicyProxy(defaultApi);
        deviceManagerPolicyProxy = new DeviceManagerPolicyProxy(defaultApi);
        dataPolicyProxy = new DataPolicyProxy(defaultApi);
    }

    private PolicyManager() {
    }

    public static final ApplicationPolicyProxy getApplicationPolicyProxy() {
        return applicationPolicyProxy;
    }

    @JvmStatic
    public static void getApplicationPolicyProxy$annotations() {
    }

    public static final DataPolicyProxy getDataPolicyProxy() {
        return dataPolicyProxy;
    }

    @JvmStatic
    public static void getDataPolicyProxy$annotations() {
    }

    public static final DateTimePolicyProxy getDateTimePolicyProxy() {
        return dateTimePolicyProxy;
    }

    @JvmStatic
    public static void getDateTimePolicyProxy$annotations() {
    }

    public static final DeviceManagerPolicyProxy getDeviceManagerPolicyProxy() {
        return deviceManagerPolicyProxy;
    }

    @JvmStatic
    public static void getDeviceManagerPolicyProxy$annotations() {
    }

    public static final DevicePolicyProxy getDevicePolicyProxy() {
        return devicePolicyProxy;
    }

    @JvmStatic
    public static void getDevicePolicyProxy$annotations() {
    }

    public static final FirewallPolicyProxy getFirewallPolicyProxy() {
        return firewallPolicyProxy;
    }

    @JvmStatic
    public static void getFirewallPolicyProxy$annotations() {
    }

    public static final LicensePolicyProxy getLicensePolicyProxy() {
        return licensePolicyProxy;
    }

    @JvmStatic
    public static void getLicensePolicyProxy$annotations() {
    }

    public static final LocationPolicyProxy getLocationPolicyProxy() {
        return locationPolicyProxy;
    }

    @JvmStatic
    public static void getLocationPolicyProxy$annotations() {
    }

    public static final RestrictionPolicyProxy getRestrictionPolicyProxy() {
        return restrictionPolicyProxy;
    }

    @JvmStatic
    public static void getRestrictionPolicyProxy$annotations() {
    }

    public static final SettingPolicyProxy getSettingPolicyProxy() {
        return settingPolicyProxy;
    }

    @JvmStatic
    public static void getSettingPolicyProxy$annotations() {
    }

    public static final WifiPolicyProxy getWifiPolicyProxy() {
        return wifiPolicyProxy;
    }

    @JvmStatic
    public static void getWifiPolicyProxy$annotations() {
    }

    private final boolean mdmEnable() {
        return BaseApplication.INSTANCE.getInstance().getAppClientArgs().getMdmEnable();
    }

    public final boolean checkEnvironment() {
        if (mdmEnable()) {
            return ApplicationUtil.isAppInstalled(ClientConfig.INSTANCE.getMdmPackageName());
        }
        return true;
    }

    public final void disableSetting() {
        MyLog.i("[Lc]::MDM", "设置管控，禁用设置");
        settingPolicyProxy.setSettingsHiddenState(true);
        if (!DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            settingPolicyProxy.setSettingDisabled();
        }
        settingPolicyProxy.controlSettingsTopLevelMenu(com.xuehai.mdm.config.SettingsTopLevelMenu.INSTANCE.getTopLevelKeyList());
        restrictionPolicyProxy.setLockScreenItems(false);
        restrictionPolicyProxy.setKanbanEnabled(false);
        restrictionPolicyProxy.setCameraShortcutEnabled(false);
        restrictionPolicyProxy.setBixbyShortcutEnabled(false);
        restrictionPolicyProxy.setSwitchInputMethodEnabled(false);
        restrictionPolicyProxy.setTaskBarEnabled(false);
    }

    public final void enableSettingForUsagePermission() {
        MyLog.i("[Lc]::MDM", "设置管控，启用设置");
        settingPolicyProxy.setSettingsHiddenState(true);
        settingPolicyProxy.controlSettingsTopLevelMenu(com.xuehai.mdm.config.SettingsTopLevelMenu.INSTANCE.getTopLevelKeyList());
        settingPolicyProxy.setSettingEnabled();
    }

    public final boolean isMdmServiceAlive() {
        if (mdmEnable()) {
            return MdmHolder.INSTANCE.isMdmServiceAlive();
        }
        return true;
    }

    public final void registerMdm() {
        if (mdmEnable()) {
            TraceHelper.beginSection("registerMdm");
            MdmHolder.registerMdm();
            TraceHelper.endSection("registerMdm");
        }
    }

    public final boolean testBinderLink() {
        if (mdmEnable()) {
            return MdmHolder.INSTANCE.testBinderLink();
        }
        return true;
    }
}
