package com.xuehai.launcher.common.sdk;

import android.content.ComponentName;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.DevicePolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.sdk.proxy.RestrictionPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.SettingPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.SettingsTopLevelMenu;
import com.xuehai.launcher.common.util.DeviceModelUtil;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.manager.ApplicationComponentNameListManager;
import com.xuehai.launcher.mdm.status.DeviceControlManager;
import com.xuehai.mdm.config.StatusBarButton;
import com.xuehai.provider.core.db.CPVDRemoteConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class SystemSDK {
    private final String APP_SETTINGS;

    private static final class InstanceHolder {
        static final SystemSDK INSTANCE = new SystemSDK();

        private InstanceHolder() {
        }
    }

    private SystemSDK() {
        this.APP_SETTINGS = "com.android.settings";
    }

    public static SystemSDK getInstance() {
        return InstanceHolder.INSTANCE;
    }

    private boolean isRemoteAppSwitchDisable() {
        boolean z = false;
        try {
            HashMap map = (HashMap) CPVDRemoteConfig.getConfig("navigationBar", HashMap.class);
            if (map != null && (map.get("disableAppSwitch") instanceof Boolean)) {
                if (Boolean.TRUE == map.get("disableAppSwitch")) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        MyLog.i("[Lc]::MDM", "服务端配置导航栏多任务按钮禁用状态: " + z);
        return z;
    }

    private void permissionCloseDeviceControl() {
        RestrictionPolicyProxy restrictionPolicyProxy = PolicyManager.getRestrictionPolicyProxy();
        ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
        SettingPolicyProxy settingPolicyProxy = PolicyManager.getSettingPolicyProxy();
        DevicePolicyProxy devicePolicyProxy = PolicyManager.getDevicePolicyProxy();
        MyLog.i("[Lc]::MDM", "关闭禁用策略！！");
        applicationPolicyProxy.setApplicationUninstallationEnabled(BaseApplication.INSTANCE.getInstance().getPackageName());
        restrictionPolicyProxy.allowFirmwareRecovery(true);
        restrictionPolicyProxy.allowFactoryReset(true);
        restrictionPolicyProxy.allowSafeMode(true);
        restrictionPolicyProxy.allowOTAUpgrade(true);
        restrictionPolicyProxy.setSdCardState(true);
        restrictionPolicyProxy.setUsbDebuggingEnabled(true);
        restrictionPolicyProxy.setMTPEnabled(true);
        devicePolicyProxy.removeLockScreen();
        restrictionPolicyProxy.setScreenCapture(true);
        restrictionPolicyProxy.allowMultiWindowMode(true);
        settingPolicyProxy.setSettingsHiddenState(false);
        settingPolicyProxy.setSettingEnabled();
        settingPolicyProxy.controlSettingsTopLevelMenu(SettingsTopLevelMenu.INSTANCE.getEnableAllKeys());
        settingPolicyProxy.setDropMenuHiddenState(false);
        HashMap<String, Boolean> map = new HashMap<>();
        HashMap<String, Boolean> statusBarButton = StatusBarButton.INSTANCE.getStatusBarButton();
        Iterator<String> it = statusBarButton.keySet().iterator();
        while (it.hasNext()) {
            map.put(it.next(), true);
        }
        if (ApplicationUtil.isSMP200() && statusBarButton.isEmpty()) {
            statusBarButton.put("PowerMode", true);
        }
        settingPolicyProxy.setStatusBarButtonState(map);
        settingPolicyProxy.setDevelopHiddenState(false);
        Iterator<ComponentName> it2 = ApplicationComponentNameListManager.INSTANCE.getMdmForbiddenComponentNames().iterator();
        while (it2.hasNext()) {
            applicationPolicyProxy.setApplicationComponentState(it2.next(), true);
        }
        devicePolicyProxy.setEmergencyCallOnly(false);
        applicationPolicyProxy.controlChangeHome(true);
        if (!DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            applicationPolicyProxy.setEnableApplication("com.samsung.android.MtpApplication");
        }
        PolicyManager.getDateTimePolicyProxy().setDateTimeChangeEnabled(true);
        restrictionPolicyProxy.setLockScreenItems(false);
        restrictionPolicyProxy.setKanbanEnabled(false);
        restrictionPolicyProxy.setCameraShortcutEnabled(false);
        restrictionPolicyProxy.setBixbyShortcutEnabled(false);
        restrictionPolicyProxy.setSwitchInputMethodEnabled(false);
        restrictionPolicyProxy.setTaskBarEnabled(false);
    }

    private void runScreenCaptureRuleAndSmartView(RestrictionPolicyProxy restrictionPolicyProxy, HashMap<String, Boolean> map) {
        if (ClientConfig.is2C() && !ModelFactory.getControlModel().isUnderSchoolControl()) {
            restrictionPolicyProxy.setScreenCapture(true);
            map.put("SmartView", true);
            if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
                return;
            }
            PolicyManager.getApplicationPolicyProxy().setEnableApplication("com.samsung.android.smartmirroring");
            return;
        }
        boolean zIsConfigEnabled = SessionData.isConfigEnabled("IS_MIRACAST_ENABLED");
        restrictionPolicyProxy.setScreenCapture(zIsConfigEnabled);
        if (zIsConfigEnabled) {
            map.put("SmartView", true);
            if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
                return;
            }
            PolicyManager.getApplicationPolicyProxy().setEnableApplication("com.samsung.android.smartmirroring");
            return;
        }
        map.put("SmartView", false);
        if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            return;
        }
        PolicyManager.getApplicationPolicyProxy().setDisableApplication("com.samsung.android.smartmirroring");
    }

    private void setStatusButtonNewValues(HashMap<String, Boolean> map) {
        Iterator<String> it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if ("PowerMode".equals(next)) {
                map.put(next, false);
                break;
            }
        }
        if (ApplicationUtil.isSMP200() && map.isEmpty()) {
            map.put("PowerMode", false);
        }
    }

    public void initPermission() {
        TraceHelper.beginSection("Policy initPermission");
        if (DeviceSupportCompat.INSTANCE.isSDKSupport()) {
            RestrictionPolicyProxy restrictionPolicyProxy = PolicyManager.getRestrictionPolicyProxy();
            if (Permission.checkPermission(32768L) || (SessionData.isStudent() && SessionData.isUnderSchoolControl())) {
                if (restrictionPolicyProxy.isClipboardAllowed()) {
                    restrictionPolicyProxy.setClipboardEnabled(false);
                }
            } else if (!restrictionPolicyProxy.isClipboardAllowed()) {
                restrictionPolicyProxy.setClipboardEnabled(true);
            }
            ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
            SettingPolicyProxy settingPolicyProxy = PolicyManager.getSettingPolicyProxy();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ClientConfig.INSTANCE.getPackageName());
            arrayList.add(ClientConfig.INSTANCE.getMdmPackageName());
            arrayList.add("com.xh.arespunc");
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                applicationPolicyProxy.addPackageToBatteryOptimizationWhiteList(it.next());
            }
            applicationPolicyProxy.addAppAutoRunningList(arrayList);
            if (ClientConfig.INSTANCE.isStudentClient()) {
                if (Permission.checkPermission(65536L)) {
                    permissionCloseDeviceControl();
                    return;
                }
                applicationPolicyProxy.setDefaultHome(ClientConfig.INSTANCE.getMdmPackageName(), "com.xuehai.launcher.MainActivity");
                applicationPolicyProxy.addPackagesToNotificationWhiteList(arrayList);
                boolean zIsDebugMode = Permission.isDebugMode();
                if (zIsDebugMode) {
                    MyLog.i("[Lc]::MDM", "调试版本， 开启双清和刷机！！");
                    applicationPolicyProxy.setApplicationUninstallationEnabled(BaseApplication.INSTANCE.getInstance().getPackageName());
                } else {
                    MyLog.i("[Lc]::MDM", "正式版本，开启禁用策略！！");
                    applicationPolicyProxy.setApplicationUninstallationDisabled(BaseApplication.INSTANCE.getInstance().getPackageName());
                }
                restrictionPolicyProxy.allowFirmwareRecovery(zIsDebugMode);
                restrictionPolicyProxy.allowFactoryReset(zIsDebugMode);
                restrictionPolicyProxy.setUsbDebuggingEnabled(zIsDebugMode);
                restrictionPolicyProxy.setMTPEnabled(zIsDebugMode);
                restrictionPolicyProxy.setSdCardState(zIsDebugMode);
                restrictionPolicyProxy.allowMultiWindowMode(false);
                settingPolicyProxy.setDevelopHiddenState(!zIsDebugMode);
                MyLog.i("[Lc]::MDM", "设置管控，使用定制API禁用设置项或入口");
                restrictionPolicyProxy.setLockScreenItems(false);
                restrictionPolicyProxy.setKanbanEnabled(false);
                restrictionPolicyProxy.setCameraShortcutEnabled(false);
                restrictionPolicyProxy.setBixbyShortcutEnabled(false);
                restrictionPolicyProxy.setSwitchInputMethodEnabled(false);
                restrictionPolicyProxy.setTaskBarEnabled(false);
                settingPolicyProxy.setSettingsHiddenState(true);
                if (DeviceSupportCompat.INSTANCE.isSamSungV3SupportDevice()) {
                    applicationPolicyProxy.setDisableApplication("com.samsung.knox.securefolder");
                }
                if (DeviceModelUtil.isSMP200() || DeviceModelUtil.isSMP615C()) {
                    applicationPolicyProxy.setEnableApplication("com.android.settings");
                } else if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
                    settingPolicyProxy.setSettingEnabled();
                } else {
                    settingPolicyProxy.setSettingDisabled();
                }
                settingPolicyProxy.controlSettingsTopLevelMenu(SettingsTopLevelMenu.INSTANCE.getTopLevelKeyList());
                settingPolicyProxy.allowSoftUpdate(false);
                applicationPolicyProxy.controlChangeHome(false);
                PolicyManager.getDateTimePolicyProxy().setDateTimeChangeEnabled(false);
                if (DeviceSupportCompat.INSTANCE.isHuaWeiSupportDevice()) {
                    applicationPolicyProxy.setDisableApplication("com.huawei.android.launcher");
                    applicationPolicyProxy.setDisableApplication("com.android.documentsui");
                    applicationPolicyProxy.setDisableApplication("com.android.browser");
                }
                applicationPolicyProxy.setDisableApplication("com.google.android.as");
                if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add("com.xuehai.launcher");
                    arrayList2.add("com.xh.zhitongyunstu");
                    applicationPolicyProxy.addIgnoreFrequentRelaunchAppList(arrayList2);
                    DeviceModelUtil.isHuaweiBZF5W00();
                    restrictionPolicyProxy.setFileShareDisabled(true);
                }
                settingPolicyProxy.setDropMenuHiddenState(true);
                HashMap<String, Boolean> map = new HashMap<>(StatusBarButton.INSTANCE.getStatusBarButton());
                setStatusButtonNewValues(map);
                runScreenCaptureRuleAndSmartView(restrictionPolicyProxy, map);
                settingPolicyProxy.setStatusBarButtonState(map);
                PolicyManager.getLocationPolicyProxy().startGPS(true);
                restrictionPolicyProxy.allowMultipleUsers(false);
                restrictionPolicyProxy.allowSafeMode(false);
                Iterator<ComponentName> it2 = ApplicationComponentNameListManager.INSTANCE.getMdmForbiddenComponentNames().iterator();
                while (it2.hasNext()) {
                    applicationPolicyProxy.setApplicationComponentState(it2.next(), false);
                }
                if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
                    ApplicationComponentNameListManager.INSTANCE.setHuaweiHemSystemComponentState(false);
                }
                if (!Permission.isDebugMode()) {
                    PolicyManager.getDateTimePolicyProxy().setAutomaticTime(true);
                }
                PolicyManager.getDevicePolicyProxy().setEmergencyCallOnly(true);
                updateConfigurablePermission();
                DeviceControlManager.INSTANCE.checkDeviceControlStatus(BaseApplication.INSTANCE.getInstance());
            }
        }
        TraceHelper.endSection("Policy initPermission");
    }

    public void updateConfigurablePermission() {
        if (ClientConfig.INSTANCE.isStudentClient()) {
            PolicyManager.getRestrictionPolicyProxy().allowHardwareKey(187, (isRemoteAppSwitchDisable() && DeviceSupportCompat.INSTANCE.isSamSungV3SupportDevice()) ? false : true);
        }
    }

    public void updateUserPermission() {
        TraceHelper.beginSection("Policy updateUserPermission");
        if (DeviceSupportCompat.INSTANCE.isSDKSupport() && ClientConfig.INSTANCE.isStudentClient()) {
            RestrictionPolicyProxy restrictionPolicyProxy = PolicyManager.getRestrictionPolicyProxy();
            if (SessionData.isUnderSchoolControl()) {
                if (restrictionPolicyProxy.isClipboardAllowed()) {
                    restrictionPolicyProxy.setClipboardEnabled(false);
                }
            } else if (!restrictionPolicyProxy.isClipboardAllowed()) {
                restrictionPolicyProxy.setClipboardEnabled(true);
            }
            HashMap<String, Boolean> map = new HashMap<>(StatusBarButton.INSTANCE.getStatusBarButton());
            setStatusButtonNewValues(map);
            runScreenCaptureRuleAndSmartView(restrictionPolicyProxy, map);
            PolicyManager.getSettingPolicyProxy().setStatusBarButtonState(map);
        }
        TraceHelper.endSection("Policy updateUserPermission");
    }
}
