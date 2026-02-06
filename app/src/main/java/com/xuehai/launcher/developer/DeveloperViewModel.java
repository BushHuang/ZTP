package com.xuehai.launcher.developer;

import android.app.Application;
import android.content.ComponentName;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.xh.xhcore.common.http.archi.MD5Util;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.device.DeviceManager;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.DevicePolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.sdk.proxy.RestrictionPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.SettingPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.SettingsTopLevelMenu;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.debug.DebugBean;
import com.xuehai.launcher.developer.DeveloperViewModel;
import com.xuehai.launcher.manager.ApplicationComponentNameListManager;
import com.xuehai.mdm.config.StatusBarButton;
import com.zaze.utils.AppUtil;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZCommand;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0006\u0010\u001d\u001a\u00020\bJ\u0006\u0010\u001e\u001a\u00020\u0017J\u0006\u0010\u001f\u001a\u00020\bJ\b\u0010\u0016\u001a\u00020\bH\u0002J\u0006\u0010 \u001a\u00020\bR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000ej\b\u0012\u0004\u0012\u00020\b`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\n¨\u0006!"}, d2 = {"Lcom/xuehai/launcher/developer/DeveloperViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "activite", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/debug/DebugBean;", "getActivite", "()Landroidx/lifecycle/MutableLiveData;", "dataList", "getDataList", "list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "mToken", "", "getMToken", "()Ljava/lang/String;", "setMToken", "(Ljava/lang/String;)V", "skipToMdm", "", "getSkipToMdm", "add", "debugBean", "type", "", "deleteLauncher", "load", "resetAll", "wipe", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DeveloperViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<List<DebugBean>> activite;
    private final MutableLiveData<List<DebugBean>> dataList;
    private final ArrayList<DebugBean> list;
    private String mToken;
    private final MutableLiveData<Unit> skipToMdm;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<View, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1);
        }

        private static final Unit m976invoke$lambda2(ApplicationPolicyProxy applicationPolicyProxy, HashSet hashSet) {
            Intrinsics.checkNotNullParameter(applicationPolicyProxy, "$applicationPolicy");
            Intrinsics.checkNotNullParameter(hashSet, "it");
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                MyLog.i("[Lc]::MDM", "恢复应用 ： " + str);
                applicationPolicyProxy.setEnableApplication(str);
            }
            return Unit.INSTANCE;
        }

        @Override
        public Unit invoke(View view) {
            invoke2(view);
            return Unit.INSTANCE;
        }

        public final void invoke2(View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            MyLog.e("[Lc]::MDM", "执行一键还原");
            String str = FilePath.DOWNLOAD_DIR;
            Intrinsics.checkNotNullExpressionValue(str, "DOWNLOAD_DIR");
            FileUtil.deleteFile(str);
            String str2 = FilePath.BAK_LAUNCHER_PATH;
            Intrinsics.checkNotNullExpressionValue(str2, "BAK_LAUNCHER_PATH");
            FileUtil.deleteFile(str2);
            RestrictionPolicyProxy restrictionPolicyProxy = PolicyManager.getRestrictionPolicyProxy();
            final ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
            SettingPolicyProxy settingPolicyProxy = PolicyManager.getSettingPolicyProxy();
            MyLog.i("[Lc]::MDM", "清除应用防火墙规则 : " + PolicyManager.getFirewallPolicyProxy().cleanAppRules());
            MyLog.i("[Lc]::MDM", "清除域名防火墙规则 : " + PolicyManager.getFirewallPolicyProxy().cleanDomainRules());
            MyLog.i("[Lc]::MDM", "关闭防火墙 : " + PolicyManager.getFirewallPolicyProxy().setIptablesOption(false));
            MyLog.i("[Lc]::MDM", "开启刷机 ： " + restrictionPolicyProxy.allowFirmwareRecovery(true));
            MyLog.i("[Lc]::MDM", "开启双清 ： " + restrictionPolicyProxy.allowFactoryReset(true));
            MyLog.i("[Lc]::MDM", "开启安全模式 ： " + restrictionPolicyProxy.allowSafeMode(true));
            MyLog.i("[Lc]::MDM", "开启OTA推送升级 ： " + restrictionPolicyProxy.allowOTAUpgrade(true));
            MyLog.i("[Lc]::MDM", "允许使用sd卡 ： " + restrictionPolicyProxy.setSdCardState(true));
            MyLog.i("[Lc]::MDM", "usb MTP可用 ： " + restrictionPolicyProxy.setMTPEnabled(true));
            MyLog.i("[Lc]::MDM", "usb 调试可用 ： " + restrictionPolicyProxy.setUsbDebuggingEnabled(true));
            MyLog.i("[Lc]::MDM", "清除锁屏 ： " + PolicyManager.getDevicePolicyProxy().removeLockScreen());
            MyLog.i("[Lc]::MDM", "开启截屏 ： " + restrictionPolicyProxy.setScreenCapture(true));
            MyLog.i("[Lc]::MDM", "启用设置 ： " + settingPolicyProxy.setSettingEnabled());
            MyLog.i("[Lc]::MDM", "启用切换应用按钮 ： " + restrictionPolicyProxy.allowHardwareKey(187, true));
            MyLog.i("[Lc]::MDM", "显示设置隐藏项 ： " + settingPolicyProxy.setSettingsHiddenState(false));
            HashMap<String, Boolean> map = new HashMap<>();
            Iterator<Map.Entry<String, Boolean>> it = StatusBarButton.INSTANCE.getStatusBarButton().entrySet().iterator();
            while (it.hasNext()) {
                map.put(it.next().getKey(), true);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("显示状态栏按钮: ");
            settingPolicyProxy.setStatusBarButtonState(map);
            sb.append(Unit.INSTANCE);
            MyLog.i("[Lc]::MDM", sb.toString());
            MyLog.i("[Lc]::MDM", "显示下拉菜单隐藏项: " + settingPolicyProxy.setDropMenuHiddenState(false));
            MyLog.i("[Lc]::MDM", "允许显示开发者模式: " + settingPolicyProxy.setDevelopHiddenState(false));
            MyLog.i("[Lc]::MDM", "清空通知栏名单: " + applicationPolicyProxy.clearPackagesFromNotificationList());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("恢复平台为可卸载 ： ");
            String packageName = BaseApplication.INSTANCE.getInstance().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "BaseApplication.getInstance().packageName");
            applicationPolicyProxy.setApplicationUninstallationEnabled(packageName);
            sb2.append(Unit.INSTANCE);
            MyLog.i("[Lc]::MDM", sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append("恢复大厅为可卸载 ： ");
            applicationPolicyProxy.setApplicationUninstallationEnabled(ClientConfig.INSTANCE.getLauncherShell());
            sb3.append(Unit.INSTANCE);
            MyLog.i("[Lc]::MDM", sb3.toString());
            MyLog.i("[Lc]::MDM", "移除默认桌面 ： " + applicationPolicyProxy.removeDefaultLauncher(ClientConfig.INSTANCE.getMdmPackageName(), "com.xuehai.launcher.MainActivity"));
            if (!DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
                MyLog.i("[Lc]::MDM", "移除默认桌面[New] ： " + applicationPolicyProxy.setDefaultHome("com.sec.android.app.launcher", ""));
            }
            MyLog.i("[Lc]::MDM", "设置界面顶级菜单： " + settingPolicyProxy.controlSettingsTopLevelMenu(SettingsTopLevelMenu.INSTANCE.getEnableAllKeys()));
            MyLog.i("[Lc]::MDM", "允许修改桌面： " + applicationPolicyProxy.controlChangeHome(true));
            if (DeviceSupportCompat.INSTANCE.isHuaWeiSupportDevice()) {
                MyLog.i("[Lc]::MDM", "启用华为桌面：" + applicationPolicyProxy.setEnableApplication("com.huawei.android.launcher"));
                MyLog.i("[Lc]::MDM", "启用华为文档管理器：" + applicationPolicyProxy.setEnableApplication("com.android.documentsui"));
                MyLog.i("[Lc]::MDM", "启用华为浏览器：" + applicationPolicyProxy.setEnableApplication("com.android.browser"));
            }
            if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
                ApplicationComponentNameListManager.INSTANCE.setHuaweiHemSystemComponentState(true);
                List<String> appAlwaysRunningList = applicationPolicyProxy.getAppAlwaysRunningList();
                if (!appAlwaysRunningList.isEmpty()) {
                    applicationPolicyProxy.removeAppAlwaysRunningList(appAlwaysRunningList);
                }
                MyLog.i("[Lc]::MDM", "启用文件分享功能：" + PolicyManager.getRestrictionPolicyProxy().setFileShareDisabled(false));
            } else {
                MyLog.i("[Lc]::MDM", "启用三星MTP： " + PolicyManager.getApplicationPolicyProxy().setEnableApplication("com.samsung.android.MtpApplication"));
            }
            MyLog.i("[Lc]::MDM", "启用谷歌实时字幕： " + PolicyManager.getApplicationPolicyProxy().setEnableApplication("com.google.android.as"));
            MyLog.i("[Lc]::MDM", "允许修改时间： " + PolicyManager.getDateTimePolicyProxy().setDateTimeChangeEnabled(true));
            MyLog.i("[Lc]::MDM", "启用显示锁屏界面功能: " + restrictionPolicyProxy.setLockScreenItems(true));
            MyLog.i("[Lc]::MDM", "启用每日看板功能: " + restrictionPolicyProxy.setKanbanEnabled(true));
            MyLog.i("[Lc]::MDM", "启用连按两次关机键打开相机: " + restrictionPolicyProxy.setCameraShortcutEnabled(true));
            MyLog.i("[Lc]::MDM", "长按关机键默认为bixby: " + restrictionPolicyProxy.setBixbyShortcutEnabled(true));
            MyLog.i("[Lc]::MDM", "启用底部导航栏输入法切换按钮: " + restrictionPolicyProxy.setSwitchInputMethodEnabled(true));
            MyLog.i("[Lc]::MDM", "启用导航栏上的推荐应用/窗口: " + restrictionPolicyProxy.setTaskBarEnabled(true));
            MyLog.i("[Lc]::MDM", "重置本地保存的激活状态: " + PolicyManager.getLicensePolicyProxy().resetLocalActivateState());
            Iterator<ComponentName> it2 = ApplicationComponentNameListManager.INSTANCE.getAllConfigComponentNameList().iterator();
            while (it2.hasNext()) {
                ComponentName next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "componentName");
                applicationPolicyProxy.setApplicationComponentState(next, true);
            }
            ModelFactory.getMdmModel().getAppBlackList().map(new Function() {
                @Override
                public final Object apply(Object obj) {
                    return DeveloperViewModel.AnonymousClass1.m976invoke$lambda2(applicationPolicyProxy, (HashSet) obj);
                }
            }).subscribe();
        }
    }

    public DeveloperViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.list = new ArrayList<>();
        this.dataList = new MutableLiveData<>();
        this.activite = new MutableLiveData<>();
        this.skipToMdm = new MutableLiveData<>();
    }

    private final void add(DebugBean debugBean, int type) {
        debugBean.setType(type);
        this.list.add(debugBean);
    }

    private final DebugBean skipToMdm() {
        return new DebugBean("跳转MDM解锁页", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                LiveDataExtKt.action(DeveloperViewModel.this.getSkipToMdm());
            }
        });
    }

    public final DebugBean deleteLauncher() {
        final String launcherShowName$default = ClientConfig.getLauncherShowName$default(ClientConfig.INSTANCE, null, 1, null);
        return new DebugBean("删除" + launcherShowName$default + "(请先还原, 再删除!!)", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                MyLog.e("[Lc]::MDM", "执行删除" + launcherShowName$default);
                String packageName = BaseApplication.INSTANCE.getInstance().getPackageName();
                if (ZCommand.isRoot()) {
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    AppUtil.unInstallApkSilent(packageName);
                } else {
                    XhApplication xhApplication = XhApplication.getInstance();
                    Intrinsics.checkNotNullExpressionValue(xhApplication, "getInstance()");
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    AppUtil.unInstall(xhApplication, packageName);
                }
            }
        });
    }

    public final MutableLiveData<List<DebugBean>> getActivite() {
        return this.activite;
    }

    public final MutableLiveData<List<DebugBean>> getDataList() {
        return this.dataList;
    }

    public final String getMToken() {
        return this.mToken;
    }

    public final MutableLiveData<Unit> getSkipToMdm() {
        return this.skipToMdm;
    }

    public final void load() {
        this.list.clear();
        add(resetAll(), 0);
        add(deleteLauncher(), 1);
        add(skipToMdm(), 1);
        LiveDataExtKt.set(this.dataList, this.list);
    }

    public final DebugBean resetAll() {
        return new DebugBean("一键还原", AnonymousClass1.INSTANCE);
    }

    public final void setMToken(String str) {
        this.mToken = str;
    }

    public final DebugBean wipe() {
        return new DebugBean("双清", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                if (!DeviceManager.isAdminActive()) {
                    LiveDataExtKt.action(DeveloperViewModel.this.getActivite());
                    return;
                }
                SingleLiveEvent tipDialog = DeveloperViewModel.this.getTipDialog();
                DialogProvider.Builder builderNegative$default = DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), "是否双清", 0, 2, null), null, null, 3, null);
                final DeveloperViewModel developerViewModel = DeveloperViewModel.this;
                LiveDataExtKt.set(tipDialog, DialogProvider.Builder.positive$default(builderNegative$default, null, new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view2) {
                        invoke2(view2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view2) {
                        Intrinsics.checkNotNullParameter(view2, "it");
                        MyLog.i("[Lc]::MDM", "开启双清 ： " + PolicyManager.getRestrictionPolicyProxy().allowFactoryReset(true));
                        DevicePolicyProxy devicePolicyProxy = PolicyManager.getDevicePolicyProxy();
                        String mToken = developerViewModel.getMToken();
                        if (mToken == null) {
                            mToken = "";
                        }
                        String strEncode = MD5Util.encode(mToken);
                        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(\n                …                        )");
                        devicePolicyProxy.resetFactory(strEncode);
                    }
                }, 1, null));
            }
        });
    }
}
