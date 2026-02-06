package com.xuehai.launcher.data.util.app;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.ext.XXPermissionsExtKt;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.util.CameraUtils;
import com.xuehai.launcher.common.util.GalleryUtils;
import com.xuehai.launcher.common.util.SystemUtil;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.ActivityUtil;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.SettingsHelper;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\b\u0010\u001d\u001a\u00020\u0015H\u0007J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0007J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0004H\u0002J0\u0010#\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020!0%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020!0'J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0003J\u0010\u0010*\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0003J2\u0010+\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020!0%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020!0'H\u0007J2\u0010,\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020!0%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020!0'H\u0007J\u0010\u0010-\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0003J2\u0010.\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020!0%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020!0'H\u0007J$\u0010/\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u00042\b\u00100\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u00101\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/xuehai/launcher/data/util/app/SpecialApp;", "", "()V", "AI_CLASS", "", "BASIC_LITERACY", "CWP_MAKER", "GOOGLE_ANDROID_AS", "HUAWEI_BROWSER", "HUAWEI_DOCUMENTS_UI", "HUAWEI_LAUNCHER", "IME", "MTP_APP", "RESPONSE", "SETTINGS", "SETTINGS_WLAN_ACTION", "SETTINGS_WLAN_AUTH_ACTION", "SMART_VIEW", "WIFI", "WIFI_ASSIST", "authenticationNetwork", "", "context", "Landroid/content/Context;", "getSettingsAssetsFile", "Ljava/io/File;", "getWifiAssetsFile", "installSettingsFormAssets", "installWifiManagerFormAssets", "isUseXhSettings", "mapSystemPackageName", "pkgName", "setRuntimePermissionFix", "", "packageName", "startConnectWifi", "loadingBlock", "Lkotlin/Function1;", "completeBlock", "Lkotlin/Function0;", "startNetCheck", "startSettings", "startWifiManager", "startWifiManagerOrInstall", "startXhSettingsOrInstall", "startXhSettingsWifi", "startXhSettingsWifiOrInstall", "wakeUp", "action", "wakeUpResponse", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SpecialApp {
    public static final String AI_CLASS = "com.fen.afmstu";
    public static final String BASIC_LITERACY = "com.xh.basicliteracy";
    public static final String CWP_MAKER = "com.xuehai.cwpmaker";
    public static final String GOOGLE_ANDROID_AS = "com.google.android.as";
    public static final String HUAWEI_BROWSER = "com.android.browser";
    public static final String HUAWEI_DOCUMENTS_UI = "com.android.documentsui";
    public static final String HUAWEI_LAUNCHER = "com.huawei.android.launcher";
    public static final String IME = "com.xh.ime";
    public static final SpecialApp INSTANCE = new SpecialApp();
    public static final String MTP_APP = "com.samsung.android.MtpApplication";
    public static final String RESPONSE = "com.xh.arespunc";
    public static final String SETTINGS = "com.xuehai.settings";
    public static final String SETTINGS_WLAN_ACTION = "com.xuehai.settings.wlan";
    public static final String SETTINGS_WLAN_AUTH_ACTION = "com.xuehai.settings.wlan.auth";
    public static final String SMART_VIEW = "com.samsung.android.smartmirroring";
    public static final String WIFI = "com.zhitongyun.wifimanager";
    public static final String WIFI_ASSIST = "com.xh.assist";

    private SpecialApp() {
    }

    @JvmStatic
    public static final boolean authenticationNetwork(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            MyLog.i("[Lc]::Debug", "开始认证网络");
            Postcard.navigate$default(ZRouter.build("/app/network/auth"), context, 0, null, 6, null);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MyLog.e("[Lc]::Debug", "打开认证网络界面失败!");
            return false;
        }
    }

    @JvmStatic
    public static final boolean installSettingsFormAssets(final Context context) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(context, "context");
        final String absolutePath = INSTANCE.getSettingsAssetsFile(context).getAbsolutePath();
        ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "filePath");
        if (applicationPolicyProxy.installApplication(absolutePath)) {
            return true;
        }
        XXPermissionsExtKt.requestInstallPackagesPermission$default(context, null, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                Context context2 = context;
                String str = absolutePath;
                Intrinsics.checkNotNullExpressionValue(str, "filePath");
                SystemUtil.installApp(context2, str);
            }
        }, 1, null);
        return true;
    }

    @JvmStatic
    public static final boolean installWifiManagerFormAssets(final Context context) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(context, "context");
        final String absolutePath = INSTANCE.getWifiAssetsFile(context).getAbsolutePath();
        ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "filePath");
        if (applicationPolicyProxy.installApplication(absolutePath)) {
            return true;
        }
        XXPermissionsExtKt.requestInstallPackagesPermission$default(context, null, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                Context context2 = context;
                String str = absolutePath;
                Intrinsics.checkNotNullExpressionValue(str, "filePath");
                SystemUtil.installApp(context2, str);
            }
        }, 1, null);
        return true;
    }

    @JvmStatic
    public static final boolean isUseXhSettings() {
        if (!SessionData.isStudentLauncher()) {
            return false;
        }
        if (DeviceSupportCompat.INSTANCE.isLenovoSupportDevice() || DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            return true;
        }
        return DeviceSupportCompat.INSTANCE.isUseXhSettingsDevice();
    }

    @JvmStatic
    public static final String mapSystemPackageName(String pkgName) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        return Intrinsics.areEqual(pkgName, CameraUtils.INSTANCE.getXhCamera()) ? CameraUtils.INSTANCE.searchCamera() : Intrinsics.areEqual(pkgName, GalleryUtils.INSTANCE.getXhGallery()) ? GalleryUtils.INSTANCE.searchGallery() : (String) null;
    }

    private final void setRuntimePermissionFix(String packageName) {
        if (SessionData.isStudentLauncher() && DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(packageName);
            PolicyManager.getApplicationPolicyProxy().addRuntimePermissionFixAppList(arrayList);
        }
    }

    @JvmStatic
    public static final boolean startNetCheck(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ApplicationManager.startXueHaiApp(context, "网络检测", "com.xh.assist");
    }

    @JvmStatic
    private static final boolean startSettings(Context context) {
        return SessionData.isStudentLauncher() ? ApplicationManager.startXueHaiApp(context, "设置", "com.xuehai.settings") : SettingsHelper.INSTANCE.openSystemSettings(context);
    }

    @JvmStatic
    private static final boolean startWifiManager(Context context) {
        if (SessionData.isStudentLauncher() && !DeviceSupportCompat.INSTANCE.isSettingCustom()) {
            return ApplicationManager.startXueHaiApp(context, "网络连接", "com.zhitongyun.wifimanager");
        }
        SettingsHelper.openWifiSettings(context);
        return true;
    }

    @JvmStatic
    public static final void startWifiManagerOrInstall(final Context context, Function1<? super String, Unit> loadingBlock, final Function0<Unit> completeBlock) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadingBlock, "loadingBlock");
        Intrinsics.checkNotNullParameter(completeBlock, "completeBlock");
        if (startWifiManager(context)) {
            return;
        }
        loadingBlock.invoke("正在更新网络连接...");
        Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return SpecialApp.m921startWifiManagerOrInstall$lambda4(context);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() {
            @Override
            public final void run() {
                SpecialApp.m922startWifiManagerOrInstall$lambda6(context, completeBlock);
            }
        }).subscribe(new MyObserver(null, 1, null));
    }

    private static final Boolean m921startWifiManagerOrInstall$lambda4(Context context) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(context, "$context");
        installWifiManagerFormAssets(context);
        INSTANCE.setRuntimePermissionFix("com.zhitongyun.wifimanager");
        return true;
    }

    private static final void m922startWifiManagerOrInstall$lambda6(final Context context, final Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(function0, "$completeBlock");
        ThreadPlugins.runInUIThread(new Runnable() {
            @Override
            public final void run() {
                SpecialApp.m923startWifiManagerOrInstall$lambda6$lambda5(context, function0);
            }
        }, DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice() ? 5000L : 1000L);
    }

    private static final void m923startWifiManagerOrInstall$lambda6$lambda5(Context context, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(function0, "$completeBlock");
        startWifiManager(context);
        function0.invoke();
    }

    @JvmStatic
    public static final void startXhSettingsOrInstall(final Context context, Function1<? super String, Unit> loadingBlock, final Function0<Unit> completeBlock) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadingBlock, "loadingBlock");
        Intrinsics.checkNotNullParameter(completeBlock, "completeBlock");
        if (startSettings(context)) {
            return;
        }
        loadingBlock.invoke("正在更新设置...");
        Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return SpecialApp.m924startXhSettingsOrInstall$lambda7(context);
            }
        }).subscribeOn(ThreadPlugins.fileScheduler()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() {
            @Override
            public final void run() {
                SpecialApp.m925startXhSettingsOrInstall$lambda9(context, completeBlock);
            }
        }).subscribe(new MyObserver(null, 1, null));
    }

    private static final Boolean m924startXhSettingsOrInstall$lambda7(Context context) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(context, "$context");
        installSettingsFormAssets(context);
        INSTANCE.setRuntimePermissionFix("com.xuehai.settings");
        return true;
    }

    private static final void m925startXhSettingsOrInstall$lambda9(final Context context, final Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(function0, "$completeBlock");
        ThreadPlugins.runInUIThread(new Runnable() {
            @Override
            public final void run() {
                SpecialApp.m926startXhSettingsOrInstall$lambda9$lambda8(context, function0);
            }
        }, DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice() ? 5000L : 1000L);
    }

    private static final void m926startXhSettingsOrInstall$lambda9$lambda8(Context context, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(function0, "$completeBlock");
        startSettings(context);
        function0.invoke();
    }

    @JvmStatic
    private static final boolean startXhSettingsWifi(Context context) {
        Object objM1512constructorimpl;
        if (!SessionData.isStudentLauncher()) {
            SettingsHelper.openWifiSettings(context);
            return true;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PackageInfo packageInfo = BaseApplication.INSTANCE.getInstance().getPackageManager().getPackageInfo("com.xuehai.settings", 4096);
            if (packageInfo != null) {
                Intrinsics.checkNotNullExpressionValue(packageInfo, "packageInfo");
                ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
                String[] strArr = packageInfo.requestedPermissions;
                Intrinsics.checkNotNullExpressionValue(strArr, "packageInfo.requestedPermissions");
                applicationPolicyProxy.applyRuntimePermissions("com.xuehai.settings", CollectionsKt.listOf(Arrays.copyOf(strArr, strArr.length)));
            } else {
                packageInfo = null;
            }
            Result.m1512constructorimpl(packageInfo);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            ActivityUtil.startActivity(context, new Intent("com.xuehai.settings.wlan"));
            objM1512constructorimpl = Result.m1512constructorimpl(true);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl) != null) {
            objM1512constructorimpl = false;
        }
        return ((Boolean) objM1512constructorimpl).booleanValue();
    }

    @JvmStatic
    public static final void startXhSettingsWifiOrInstall(final Context context, Function1<? super String, Unit> loadingBlock, final Function0<Unit> completeBlock) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadingBlock, "loadingBlock");
        Intrinsics.checkNotNullParameter(completeBlock, "completeBlock");
        if (startXhSettingsWifi(context)) {
            return;
        }
        loadingBlock.invoke("正在更新设置...");
        Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return SpecialApp.m927startXhSettingsWifiOrInstall$lambda10(context);
            }
        }).subscribeOn(ThreadPlugins.fileScheduler()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() {
            @Override
            public final void run() {
                SpecialApp.m928startXhSettingsWifiOrInstall$lambda12(context, completeBlock);
            }
        }).subscribe(new MyObserver(null, 1, null));
    }

    private static final Boolean m927startXhSettingsWifiOrInstall$lambda10(Context context) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(context, "$context");
        installSettingsFormAssets(context);
        INSTANCE.setRuntimePermissionFix("com.xuehai.settings");
        return true;
    }

    private static final void m928startXhSettingsWifiOrInstall$lambda12(final Context context, final Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(function0, "$completeBlock");
        ThreadPlugins.runInUIThread(new Runnable() {
            @Override
            public final void run() {
                SpecialApp.m929startXhSettingsWifiOrInstall$lambda12$lambda11(context, function0);
            }
        }, DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice() ? 5000L : 1000L);
    }

    private static final void m929startXhSettingsWifiOrInstall$lambda12$lambda11(Context context, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(function0, "$completeBlock");
        startXhSettingsWifi(context);
        function0.invoke();
    }

    @JvmStatic
    public static final void wakeUp(Context context, String packageName, String action) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = packageName;
        if (str == null || str.length() == 0) {
            return;
        }
        String str2 = action;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        if (!ApplicationUtil.isAppInstalled(packageName)) {
            MyLog.i("[Lc]::Debug", packageName + "未安装, 不必唤醒");
            return;
        }
        MyLog.i("[Lc]::Debug", "唤醒" + packageName + ": " + action);
        try {
            Intent intent = new Intent(action);
            intent.setFlags(278921216);
            context.startActivity(intent);
        } catch (Exception unused) {
            MyLog.e("[Lc]::Debug", "唤醒" + packageName + "}操作失败");
        }
    }

    @JvmStatic
    public static final void wakeUpResponse(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        wakeUp(context, "com.xh.arespunc", "com.xh.arespunc.wakeup");
    }

    public final File getSettingsAssetsFile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ApplicationUtil.copyAssetsApkFile(context, "xhsettings.apk");
    }

    public final File getWifiAssetsFile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ApplicationUtil.copyAssetsApkFile(context, "wifimanager.apk");
    }

    public final void startConnectWifi(Context context, Function1<? super String, Unit> loadingBlock, Function0<Unit> completeBlock) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadingBlock, "loadingBlock");
        Intrinsics.checkNotNullParameter(completeBlock, "completeBlock");
        if (isUseXhSettings()) {
            startXhSettingsWifiOrInstall(context, loadingBlock, completeBlock);
        } else {
            startWifiManagerOrInstall(context, loadingBlock, completeBlock);
        }
    }
}
