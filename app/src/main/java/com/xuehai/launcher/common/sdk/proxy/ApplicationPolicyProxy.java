package com.xuehai.launcher.common.sdk.proxy;

import android.content.ComponentName;
import android.text.TextUtils;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.util.DeviceModelUtil;
import com.xuehai.launcher.component.MdmLog;
import com.xuehai.system.mdm.AppUsage;
import com.xuehai.system.mdm.AppUsage2;
import com.xuehai.system.mdm.TrafficInfo;
import com.zaze.utils.AppUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 J2\u00020\u0001:\u0001JB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\f\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u000e\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0014\u0010\u0011\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\u0012\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u001c\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0006\u0010\u0015\u001a\u00020\bJ\u0006\u0010\u0016\u001a\u00020\bJ\u0006\u0010\u0017\u001a\u00020\bJ\u000e\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bJ\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dJ\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\"2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dJ\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0006\u0010(\u001a\u00020\u000bJ\u000e\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u000bJ*\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u000b2\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ2\u00102\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u000b2\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001d2\u0006\u00103\u001a\u00020.J\u0014\u00104\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u00105\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0016\u00106\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000bJ\u0014\u00108\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u00109\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010:\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0016\u0010;\u001a\u00020\b2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\bJ\u000e\u0010?\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010@\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0016\u0010A\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000bJ\u0016\u0010B\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000bJ\u000e\u0010C\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010D\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\bJ\u000e\u0010G\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010H\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010I\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006K"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/ApplicationPolicyProxy;", "", "policy", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "(Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;)V", "getPolicy", "()Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "addAppAlwaysRunningList", "", "packageList", "", "", "addAppAutoRunningList", "addIgnoreFrequentRelaunchAppList", "packageNames", "addPackageToBatteryOptimizationWhiteList", "packageName", "addPackagesToNotificationWhiteList", "addRuntimePermissionFixAppList", "applyRuntimePermissions", "runtimePermissions", "clearIgnoreFrequentRelaunchAppList", "clearPackagesFromNotificationList", "clearRuntimePermissionFixAppList", "controlChangeHome", "isEnable", "dumpAppUsageEventsSnapshot", "", "startTimeMills", "", "endTimeMillis", "getAppAlwaysRunningList", "getAppAutoRunningList", "getAppUsage", "", "Lcom/xuehai/system/mdm/AppUsage;", "getAppUsageV2", "Lcom/xuehai/system/mdm/AppUsage2;", "getIgnoreFrequentRelaunchAppList", "getRuntimePermissionFixAppList", "getTopAppPackageName", "installApplication", "apkFilePath", "queryTrafficDetailBySummary", "Lcom/xuehai/system/mdm/TrafficInfo;", "networkType", "", "subscriberId", "beginTime", "endTime", "queryTrafficDetailByUid", "uid", "removeAppAlwaysRunningList", "removeAppAutoRunningList", "removeDefaultLauncher", "className", "removeIgnoreFrequentRelaunchAppList", "removePackagesFromNotificationWhiteList", "removeRuntimePermissionFixAppList", "setApplicationComponentState", "cmpName", "Landroid/content/ComponentName;", "state", "setApplicationUninstallationDisabled", "setApplicationUninstallationEnabled", "setDefaultHome", "setDefaultLauncher", "setDisableApplication", "setEnableApplication", "setMobileDataState", "enable", "stopApp", "uninstallApplication", "wipeApplicationData", "Companion", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApplicationPolicyProxy {
    public static final String TAG = "ApplicationPolicyProxy";
    private final LocalMdmInterface policy;

    public ApplicationPolicyProxy(LocalMdmInterface localMdmInterface) {
        Intrinsics.checkNotNullParameter(localMdmInterface, "policy");
        this.policy = localMdmInterface;
    }

    public final boolean addAppAlwaysRunningList(List<String> packageList) {
        Intrinsics.checkNotNullParameter(packageList, "packageList");
        try {
            boolean zAddAppAlwaysRunningList = this.policy.addAppAlwaysRunningList(packageList);
            MdmLog.log("ApplicationPolicyProxy", "添加应用到允许始终运行列表中 ", Boolean.valueOf(zAddAppAlwaysRunningList));
            return zAddAppAlwaysRunningList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "添加应用到允许始终运行列表中 发生异常！", th);
            return false;
        }
    }

    public final boolean addAppAutoRunningList(List<String> packageList) {
        Intrinsics.checkNotNullParameter(packageList, "packageList");
        try {
            boolean zAddAppAutoRunningList = this.policy.addAppAutoRunningList(packageList);
            MdmLog.log("ApplicationPolicyProxy", "添加自动运行列表", Boolean.valueOf(zAddAppAutoRunningList));
            return zAddAppAutoRunningList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "添加自动运行列表 发生异常！", th);
            return false;
        }
    }

    public final boolean addIgnoreFrequentRelaunchAppList(List<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        try {
            boolean zAddIgnoreFrequentRelaunchAppList = this.policy.addIgnoreFrequentRelaunchAppList(packageNames);
            MdmLog.log$default("ApplicationPolicyProxy", "添加第三方桌面豁免名单: " + zAddIgnoreFrequentRelaunchAppList, null, 4, null);
            return zAddIgnoreFrequentRelaunchAppList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "添加第三方桌面豁免名单 发生异常！", th);
            return false;
        }
    }

    public final boolean addPackageToBatteryOptimizationWhiteList(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            boolean zAddPackageToBatteryOptimizationWhiteList = this.policy.addPackageToBatteryOptimizationWhiteList(packageName);
            MdmLog.log("ApplicationPolicyProxy", "添加电池优化白名单 " + packageName, Boolean.valueOf(zAddPackageToBatteryOptimizationWhiteList));
            return zAddPackageToBatteryOptimizationWhiteList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "添加电池优化白名单 发生异常！", th);
            return false;
        }
    }

    public final boolean addPackagesToNotificationWhiteList(List<String> packageList) {
        Intrinsics.checkNotNullParameter(packageList, "packageList");
        try {
            boolean zAddPackagesToNotificationWhiteList = this.policy.addPackagesToNotificationWhiteList(packageList);
            MdmLog.log("ApplicationPolicyProxy", "添加允许通知栏白名单", Boolean.valueOf(zAddPackagesToNotificationWhiteList));
            return zAddPackagesToNotificationWhiteList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "添加允许通知栏白名单 发生异常", th);
            return false;
        }
    }

    public final boolean addRuntimePermissionFixAppList(List<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        try {
            boolean zAddRuntimePermissionFixAppList = this.policy.addRuntimePermissionFixAppList(packageNames);
            MdmLog.log$default("ApplicationPolicyProxy", "添加到“禁止关闭权限”应用列表中(" + packageNames + "): " + zAddRuntimePermissionFixAppList, null, 4, null);
            return zAddRuntimePermissionFixAppList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "添加到“禁止关闭权限”应用列表中" + packageNames + " 发生异常！", th);
            return false;
        }
    }

    public final boolean applyRuntimePermissions(String packageName, List<String> runtimePermissions) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(runtimePermissions, "runtimePermissions");
        try {
            boolean zApplyRuntimePermissions = this.policy.applyRuntimePermissions(packageName, runtimePermissions);
            MdmLog.log$default("ApplicationPolicyProxy", "Granted runtime permissions " + packageName + " : " + zApplyRuntimePermissions, null, 4, null);
            return zApplyRuntimePermissions;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "Granted runtime permissions " + packageName + " 发生异常！", th);
            return false;
        }
    }

    public final boolean clearIgnoreFrequentRelaunchAppList() {
        try {
            boolean zClearIgnoreFrequentRelaunchAppList = this.policy.clearIgnoreFrequentRelaunchAppList();
            MdmLog.log$default("ApplicationPolicyProxy", "清空第三方桌面豁免名单: " + zClearIgnoreFrequentRelaunchAppList, null, 4, null);
            return zClearIgnoreFrequentRelaunchAppList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "清空第三方桌面豁免名单 发生异常！", th);
            return false;
        }
    }

    public final boolean clearPackagesFromNotificationList() {
        try {
            boolean zClearPackagesFromNotificationList = this.policy.clearPackagesFromNotificationList();
            MdmLog.log("ApplicationPolicyProxy", "清空允许通知栏白名单", Boolean.valueOf(zClearPackagesFromNotificationList));
            return zClearPackagesFromNotificationList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "清空允许通知栏白名单 发生异常", th);
            return false;
        }
    }

    public final boolean clearRuntimePermissionFixAppList() {
        try {
            boolean zClearRuntimePermissionFixAppList = this.policy.clearRuntimePermissionFixAppList();
            MdmLog.log$default("ApplicationPolicyProxy", "清除所有应用“禁止关闭权限”应用列表: " + zClearRuntimePermissionFixAppList, null, 4, null);
            return zClearRuntimePermissionFixAppList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "清除所有应用“禁止关闭权限”应用列表 发生异常！", th);
            return false;
        }
    }

    public final boolean controlChangeHome(boolean isEnable) {
        try {
            this.policy.controlChangeHome(isEnable);
            MdmLog.log$default("ApplicationPolicyProxy", "设置是否允许修改桌面: " + isEnable, null, 4, null);
            return true;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "设置是否允许修改桌面 发生异常！", th);
            return false;
        }
    }

    public final void dumpAppUsageEventsSnapshot(long startTimeMills, long endTimeMillis) {
        try {
            this.policy.dumpAppUsageEventsSnapshot(startTimeMills, endTimeMillis);
            MdmLog.log$default("ApplicationPolicyProxy", "转储应用时使用时长事件: from " + startTimeMills + " to " + endTimeMillis, null, 4, null);
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "转储应用时使用时长事件 发生异常！", th);
        }
    }

    public final List<String> getAppAlwaysRunningList() {
        try {
            List<String> appAlwaysRunningList = this.policy.getAppAlwaysRunningList();
            MdmLog.log$default("ApplicationPolicyProxy", "获取始终运行列表 " + appAlwaysRunningList.size(), null, 4, null);
            Intrinsics.checkNotNullExpressionValue(appAlwaysRunningList, "{\n            val result…         result\n        }");
            return appAlwaysRunningList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "获取始终运行列表 发生异常！", th);
            return new ArrayList();
        }
    }

    public final List<String> getAppAutoRunningList() {
        try {
            List<String> appAutoRunningList = this.policy.getAppAutoRunningList();
            MdmLog.log$default("ApplicationPolicyProxy", "获取自动运行列表 " + appAutoRunningList.size(), null, 4, null);
            Intrinsics.checkNotNullExpressionValue(appAutoRunningList, "{\n            val result…         result\n        }");
            return appAutoRunningList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "获取自动运行列表 发生异常！", th);
            return new ArrayList();
        }
    }

    public final List<AppUsage> getAppUsage(long startTimeMills, long endTimeMillis) {
        try {
            List<AppUsage> appUsage = this.policy.getAppUsage(startTimeMills, endTimeMillis);
            StringBuilder sb = new StringBuilder();
            sb.append("获取应用使用情况: from ");
            sb.append(startTimeMills);
            sb.append(" to ");
            sb.append(endTimeMillis);
            sb.append(": ");
            Intrinsics.checkNotNullExpressionValue(appUsage, "result");
            sb.append(CollectionsKt.joinToString$default(appUsage, null, null, null, 0, null, null, 63, null));
            MdmLog.log$default("ApplicationPolicyProxy", sb.toString(), null, 4, null);
            return appUsage;
        } finally {
        }
    }

    public final List<AppUsage2> getAppUsageV2(long startTimeMills, long endTimeMillis) {
        try {
            List<AppUsage2> appUsageV2 = this.policy.getAppUsageV2(startTimeMills, endTimeMillis);
            StringBuilder sb = new StringBuilder();
            sb.append("获取应用使用情况(v2): from ");
            sb.append(startTimeMills);
            sb.append(" to ");
            sb.append(endTimeMillis);
            sb.append(": ");
            Intrinsics.checkNotNullExpressionValue(appUsageV2, "result");
            sb.append(CollectionsKt.joinToString$default(appUsageV2, null, null, null, 0, null, null, 63, null));
            MdmLog.log$default("ApplicationPolicyProxy", sb.toString(), null, 4, null);
            return appUsageV2;
        } finally {
        }
    }

    public final List<String> getIgnoreFrequentRelaunchAppList() {
        try {
            List<String> ignoreFrequentRelaunchAppList = this.policy.getIgnoreFrequentRelaunchAppList();
            MdmLog.log$default("ApplicationPolicyProxy", "获取第三方桌面豁免名单: " + ignoreFrequentRelaunchAppList, null, 4, null);
            Intrinsics.checkNotNullExpressionValue(ignoreFrequentRelaunchAppList, "{\n            val result…         result\n        }");
            return ignoreFrequentRelaunchAppList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "获取第三方桌面豁免名单 发生异常！", th);
            return new ArrayList();
        }
    }

    public final LocalMdmInterface getPolicy() {
        return this.policy;
    }

    public final List<String> getRuntimePermissionFixAppList() {
        try {
            List<String> runtimePermissionFixAppList = this.policy.getRuntimePermissionFixAppList();
            MdmLog.log$default("ApplicationPolicyProxy", "获取“禁止关闭权限”应用列表: " + runtimePermissionFixAppList, null, 4, null);
            Intrinsics.checkNotNullExpressionValue(runtimePermissionFixAppList, "{\n            val result…         result\n        }");
            return runtimePermissionFixAppList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "获取“禁止关闭权限”应用列表 发生异常！", th);
            return CollectionsKt.emptyList();
        }
    }

    public final String getTopAppPackageName() {
        try {
            String topAppPackageName = this.policy.getTopAppPackageName();
            Intrinsics.checkNotNullExpressionValue(topAppPackageName, "{\n//            val resu…pAppPackageName\n        }");
            return topAppPackageName;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "获取前台应用 发生异常！", th);
            return "";
        }
    }

    public final boolean installApplication(String apkFilePath) {
        Intrinsics.checkNotNullParameter(apkFilePath, "apkFilePath");
        try {
            boolean zInstallApplication = this.policy.installApplication(apkFilePath);
            MdmLog.log("ApplicationPolicyProxy", "静默安装 : " + apkFilePath, Boolean.valueOf(zInstallApplication));
            return zInstallApplication;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "静默安装 发生异常: " + apkFilePath, th);
            return false;
        }
    }

    public final TrafficInfo queryTrafficDetailBySummary(int networkType, String subscriberId, long beginTime, long endTime) {
        try {
            return this.policy.queryTrafficDetailBySummary(networkType, subscriberId, beginTime, endTime);
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "获取手机流量信息异常！", th);
            return (TrafficInfo) null;
        }
    }

    public final TrafficInfo queryTrafficDetailByUid(int networkType, String subscriberId, long beginTime, long endTime, int uid) {
        try {
            return this.policy.queryTrafficDetailByUid(networkType, subscriberId, beginTime, endTime, uid);
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "获取流量信息异常！", th);
            return (TrafficInfo) null;
        }
    }

    public final boolean removeAppAlwaysRunningList(List<String> packageList) {
        Intrinsics.checkNotNullParameter(packageList, "packageList");
        try {
            boolean zRemoveAppAlwaysRunningList = this.policy.removeAppAlwaysRunningList(packageList);
            MdmLog.log("ApplicationPolicyProxy", "将应用从允许始终运行列表移除 ", Boolean.valueOf(zRemoveAppAlwaysRunningList));
            return zRemoveAppAlwaysRunningList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "将应用从允许始终运行列表移除 发生异常！", th);
            return false;
        }
    }

    public final boolean removeAppAutoRunningList(List<String> packageList) {
        Intrinsics.checkNotNullParameter(packageList, "packageList");
        try {
            boolean zAddAppAutoRunningList = this.policy.addAppAutoRunningList(packageList);
            MdmLog.log("ApplicationPolicyProxy", "从自动运行列表中移除", Boolean.valueOf(zAddAppAutoRunningList));
            return zAddAppAutoRunningList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "从自动运行列表中移除 发生异常！", th);
            return false;
        }
    }

    public final boolean removeDefaultLauncher(String packageName, String className) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(className, "className");
        try {
            boolean zRemoveDefaultLauncher = this.policy.removeDefaultLauncher(packageName, className);
            MdmLog.log("ApplicationPolicyProxy", "移除默认桌面 (" + packageName + '/' + className + ')', Boolean.valueOf(zRemoveDefaultLauncher));
            return zRemoveDefaultLauncher;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "移除默认桌面 发生异常！ (" + packageName + '/' + className + ')', th);
            return false;
        }
    }

    public final boolean removeIgnoreFrequentRelaunchAppList(List<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        try {
            boolean zRemoveIgnoreFrequentRelaunchAppList = this.policy.removeIgnoreFrequentRelaunchAppList(packageNames);
            MdmLog.log$default("ApplicationPolicyProxy", "删除第三方桌面豁免名单: " + zRemoveIgnoreFrequentRelaunchAppList, null, 4, null);
            return zRemoveIgnoreFrequentRelaunchAppList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "删除第三方桌面豁免名单 发生异常！", th);
            return false;
        }
    }

    public final boolean removePackagesFromNotificationWhiteList(List<String> packageList) {
        Intrinsics.checkNotNullParameter(packageList, "packageList");
        try {
            boolean zRemovePackagesFromNotificationWhiteList = this.policy.removePackagesFromNotificationWhiteList(packageList);
            MdmLog.log("ApplicationPolicyProxy", "移除允许通知栏白名单", Boolean.valueOf(zRemovePackagesFromNotificationWhiteList));
            return zRemovePackagesFromNotificationWhiteList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "移除允许通知栏白名单 发生异常", th);
            return false;
        }
    }

    public final boolean removeRuntimePermissionFixAppList(List<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        try {
            boolean zRemoveRuntimePermissionFixAppList = this.policy.removeRuntimePermissionFixAppList(packageNames);
            MdmLog.log$default("ApplicationPolicyProxy", "从“禁止关闭权限”应用列表中移除(" + packageNames + "): " + zRemoveRuntimePermissionFixAppList, null, 4, null);
            return zRemoveRuntimePermissionFixAppList;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "从“禁止关闭权限”应用列表中移除" + packageNames + " 发生异常！", th);
            return false;
        }
    }

    public final boolean setApplicationComponentState(ComponentName cmpName, boolean state) {
        Intrinsics.checkNotNullParameter(cmpName, "cmpName");
        try {
            boolean applicationComponentState = this.policy.setApplicationComponentState(cmpName, state);
            MdmLog.log("ApplicationPolicyProxy", "禁用组件 : " + cmpName, Boolean.valueOf(applicationComponentState));
            return applicationComponentState;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "禁用组件 发生异常: " + cmpName, th);
            return false;
        }
    }

    public final void setApplicationUninstallationDisabled(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            this.policy.setApplicationUninstalltionState(packageName, false);
            MdmLog.log$default("ApplicationPolicyProxy", "禁止应用卸载 : " + packageName, null, 4, null);
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "禁止应用卸载 发生异常: " + packageName, th);
        }
    }

    public final void setApplicationUninstallationEnabled(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            this.policy.setApplicationUninstalltionState(packageName, true);
            MdmLog.log$default("ApplicationPolicyProxy", "允许应用卸载 : " + packageName, null, 4, null);
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "允许应用卸载 发生异常: " + packageName, th);
        }
    }

    public final boolean setDefaultHome(String packageName, String className) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(className, "className");
        try {
            this.policy.setDefaultHome(packageName, className);
            MdmLog.log$default("ApplicationPolicyProxy", "设置默认桌面[新]: " + packageName + ',' + className, null, 4, null);
            return true;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "设置默认桌面[新] 发生异常！", th);
            return false;
        }
    }

    public final boolean setDefaultLauncher(String packageName, String className) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(className, "className");
        try {
            boolean defaultLauncher = this.policy.setDefaultLauncher(packageName, className);
            MdmLog.log("ApplicationPolicyProxy", "设置默认桌面 (" + packageName + '/' + className + ')', Boolean.valueOf(defaultLauncher));
            return defaultLauncher;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "设置默认桌面 发生异常！ (" + packageName + '/' + className + ')', th);
            return false;
        }
    }

    public final boolean setDisableApplication(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            this.policy.setApplicationState(packageName, false);
            MdmLog.log$default("ApplicationPolicyProxy", "设置应用不可用: " + packageName, null, 4, null);
            return true;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "设置应用不可用 发生异常: " + packageName, th);
            return false;
        }
    }

    public final boolean setEnableApplication(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            this.policy.setApplicationState(packageName, true);
            MdmLog.log$default("ApplicationPolicyProxy", "设置应用可用: " + packageName, null, 4, null);
            return true;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "设置应用可用 发生异常: " + packageName, th);
            return false;
        }
    }

    public final boolean setMobileDataState(boolean enable) {
        try {
            MdmLog.log$default("ApplicationPolicyProxy", "设置移动数据状态enable=" + enable, null, 4, null);
            return this.policy.setMobileDataState(enable);
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "设置移动数据状态失败", th);
            return false;
        }
    }

    public final boolean stopApp(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            boolean zStopApp = this.policy.stopApp(packageName);
            MdmLog.log("ApplicationPolicyProxy", "停止应用 : " + packageName, Boolean.valueOf(zStopApp));
            return zStopApp;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "停止应用 发生异常: " + packageName, th);
            return false;
        }
    }

    public final boolean uninstallApplication(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            if (!AppUtil.isInstalled(BaseApplication.INSTANCE.getInstance(), packageName)) {
                packageName = 1;
            } else if (DeviceSupportCompat.INSTANCE.isDeviceSupport() && DeviceModelUtil.isSMP620() && TextUtils.equals(packageName, "com.xh.arespunc")) {
                MdmLog.d("ApplicationPolicyProxy", "卸载响应APP，设置为禁用响应APP");
                packageName = setDisableApplication("com.xh.arespunc");
            } else {
                packageName = this.policy.uninstallApplication(packageName);
            }
            return packageName;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "静默卸载 发生异常: " + packageName, th);
            return false;
        }
    }

    public final boolean wipeApplicationData(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            boolean zWipeApplicationData = this.policy.wipeApplicationData(packageName);
            MdmLog.log("ApplicationPolicyProxy", "清除应用数据 : " + packageName, Boolean.valueOf(zWipeApplicationData));
            return zWipeApplicationData;
        } catch (Throwable th) {
            MdmLog.e("ApplicationPolicyProxy", "清除应用数据 发生异常: " + packageName, th);
            return false;
        }
    }
}
