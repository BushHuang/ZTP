package com.xuehai.launcher.application.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.xuehai.launcher.application.data.AppRepository;
import com.xuehai.launcher.application.util.AppInstallManager;
import com.xuehai.launcher.application.util.AppUpdateManager;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.event.PersonalAppsEvent;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.zaze.utils.ZStringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.greenrobot.eventbus.EventBus;

public class PackageReceiver extends BroadcastReceiver {
    private final Runnable refreshControl = new Runnable() {
        @Override
        public final void run() {
            ModelFactory.getControlModel().startControlMode();
        }
    };

    private void afterAppAdded(String str) throws PackageManager.NameNotFoundException {
        afterAppInstalled(str, 1);
        ModelFactory.getFirewallModel().updateFirewall(str);
    }

    private void afterAppInstalled(String str, int i) throws PackageManager.NameNotFoundException {
        LauncherSPUtil.updateNewAppStatus(str, true);
        int versionCode = (int) ApplicationManager.getAppShortcut(str).getVersionCode();
        MyLog.i("[Lc]::App_Install", ZStringUtil.format("安装成功 : %s(%s)", str, Integer.valueOf(versionCode)));
        if (SessionData.getUserId() > 0) {
            AppUpdateManager.postUpdateStatus(str, versionCode, 101, 100.0d);
            AppUpdateManager.postInstallStatus(str, versionCode, i);
        }
        ApplicationManager.addAppPkg(str);
        AppInstallManager.INSTANCE.onAppInstalledUpdate(str);
        checkApp(str);
        try {
            PackageInfo packageInfo = BaseApplication.INSTANCE.getInstance().getPackageManager().getPackageInfo(str, 4096);
            if (packageInfo != null) {
                PolicyManager.getApplicationPolicyProxy().applyRuntimePermissions(str, Arrays.asList(packageInfo.requestedPermissions));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (SessionData.isStudentLauncher() && DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            PolicyManager.getApplicationPolicyProxy().setEnableApplication(str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            PolicyManager.getApplicationPolicyProxy().addIgnoreFrequentRelaunchAppList(arrayList);
            ApplicationInfo applicationInfo = ApplicationManager.getAppShortcut(str).getApplicationInfo();
            if (applicationInfo == null || applicationInfo.targetSdkVersion > 22) {
                return;
            }
            PolicyManager.getApplicationPolicyProxy().addRuntimePermissionFixAppList(arrayList);
        }
    }

    private void afterAppRemoved(String str) {
        MyLog.i("[Lc]::App_Install", "卸载成功: " + str);
        if (SessionData.isStudentLauncher() && DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            PolicyManager.getApplicationPolicyProxy().removeIgnoreFrequentRelaunchAppList(arrayList);
            ApplicationInfo applicationInfo = ApplicationManager.getAppShortcut(str).getApplicationInfo();
            if (applicationInfo != null && applicationInfo.targetSdkVersion <= 22) {
                PolicyManager.getApplicationPolicyProxy().removeRuntimePermissionFixAppList(arrayList);
            }
        }
        if (isRemovedPersonalApp(str)) {
            return;
        }
        LauncherSPUtil.updateNewAppStatus(str, false);
        if (SessionData.getUserId() > 0) {
            int appLatelyVersionCode = (int) new AppRepository().getAppLatelyVersionCode(str);
            AppUpdateTask updateTask = AppUpdateManager.getUpdateTask(str);
            if (updateTask == null || 25 != updateTask.getStatus()) {
                AppUpdateManager.postUpdateStatus(str, appLatelyVersionCode, 11, 0.0d);
            } else {
                AppUpdateManager.pushDownloadTask(updateTask, true);
                AppUpdateManager.notifyDAI();
            }
            AppUpdateManager.postInstallStatus(str, appLatelyVersionCode, 3);
        }
        if (SessionData.isStu2B() && "com.xh.ime".equals(str)) {
            MyLog.i("[Lc]::App_Install", "2B 学生端，学海输入法卸载成功, 延迟[2000毫秒]设置回系统默认输入法！");
            TaskPlugins.postTask(new Runnable() {
                @Override
                public final void run() {
                    LauncherUtil.setSystemDefaultInputMethod();
                }
            }, 2000L);
        }
    }

    private void afterAppReplaced(String str) throws PackageManager.NameNotFoundException {
        afterAppInstalled(str, 2);
    }

    private void checkApp(final String str) {
        if (SessionData.isStudentLauncher()) {
            MyLog.i("[Lc]::App_Install", "检查安装应用合法性 " + str);
            if (!SessionData.isStu2B() || !"com.xh.ime".equals(str)) {
                ModelFactory.getMdmModel().getAppBlackList().observeOn(ThreadPlugins.installScheduler()).subscribe(new MyObserver<HashSet<String>>() {
                    @Override
                    public void onNext(HashSet<String> hashSet) {
                        super.onNext((AnonymousClass1) hashSet);
                        if (hashSet.contains(str)) {
                            MyLog.i("[Lc]::App_Install", "检查到安装了'走私'应用 " + str);
                            PolicyManager.getApplicationPolicyProxy().uninstallApplication(str);
                        }
                    }
                });
                ThreadPlugins.runInWorkThread(this.refreshControl, 5000L);
                return;
            }
            MyLog.i("[Lc]::App_Install", "2B 学生端，学海输入法安装成功, 延迟[2000毫秒]设置其为默认输入法！");
            TaskPlugins.postTask(new Runnable() {
                @Override
                public final void run() {
                    LauncherUtil.setDefInputMethod("com.xh.ime");
                }
            }, 2000L);
        }
    }

    public static IntentFilter createIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        return intentFilter;
    }

    private boolean isRemovedPersonalApp(final String str) {
        if (!SessionData.isTeacher() || ModelFactory.getPersonalAppModel().loadPersonalAppData(str) == null) {
            return false;
        }
        TaskPlugins.postTask(new Runnable() {
            @Override
            public final void run() {
                PackageReceiver.lambda$isRemovedPersonalApp$2(str);
            }
        }, 0L);
        return true;
    }

    static void lambda$isRemovedPersonalApp$2(String str) {
        ModelFactory.getPersonalAppModel().deletePersonalAppData(str);
        EventBus.getDefault().post(new PersonalAppsEvent(str, false));
    }

    public void lambda$onReceive$1$PackageReceiver(String str, String str2) throws PackageManager.NameNotFoundException {
        char c;
        int iHashCode = str.hashCode();
        if (iHashCode != -810471698) {
            if (iHashCode != 525384130) {
                c = (iHashCode == 1544582882 && str.equals("android.intent.action.PACKAGE_ADDED")) ? (char) 0 : (char) 65535;
            } else if (str.equals("android.intent.action.PACKAGE_REMOVED")) {
                c = 2;
            }
        } else if (str.equals("android.intent.action.PACKAGE_REPLACED")) {
            c = 1;
        }
        if (c == 0) {
            afterAppAdded(str2);
        } else if (c == 1) {
            afterAppReplaced(str2);
        } else {
            if (c != 2) {
                return;
            }
            afterAppRemoved(str2);
        }
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        final String action = intent.getAction();
        if (data == null || action == null) {
            return;
        }
        final String schemeSpecificPart = data.getSchemeSpecificPart();
        if (TextUtils.equals(context.getPackageName(), schemeSpecificPart)) {
            return;
        }
        ApplicationManager.whenAppChange(schemeSpecificPart, action);
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() throws PackageManager.NameNotFoundException {
                this.f$0.lambda$onReceive$1$PackageReceiver(action, schemeSpecificPart);
            }
        });
    }
}
