package com.xuehai.launcher.data.util.app;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.InvariantDeviceProfile;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.event.ThirdPartyAppListChangedEvent;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.util.StartSpecialPackageNameUtils;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.component.utils.AppUsagesManager;
import com.xuehai.launcher.data.cache.AppShortcutCache;
import com.xuehai.launcher.data.cache.CacheManager;
import com.xuehai.launcher.data.cache.IconCache;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.ActivityUtil;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.db.room.entities.AppHistory;
import com.xuehai.provider.core.db.CPVDApp;
import com.xuehai.provider.core.db.CPVDAppData;
import com.zaze.utils.AppUtil;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZCommand;
import com.zaze.utils.ZStringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

public class ApplicationManager {
    private static volatile Set<String> thirdPartyApps;
    public static InvariantDeviceProfile invariantDeviceProfile = new InvariantDeviceProfile();
    private static boolean allAppInitialized = false;
    private static final HashMap<String, Integer> fixedAppIconResMap = new HashMap<>();

    private static class Key {
        private Key() {
        }

        private static String defaultIconPkg() {
            return "launcher.default.icon";
        }

        private static String getAppUidKey(int i) {
            return "am_uid_" + i;
        }
    }

    public static void addAppPkg(String str) {
        AppShortcutCache.saveShortcutCache(initAppShortcut(str));
    }

    public static void addFixedAppIconRes(String str, int i) {
        fixedAppIconResMap.put(str, Integer.valueOf(i));
    }

    public static boolean checkAppInstalledByCache(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        AppShortcut shortcutCache = AppShortcutCache.getShortcutCache(str);
        if (shortcutCache == null || !shortcutCache.isInstalled()) {
            return ApplicationUtil.isAppInstalled(str);
        }
        return true;
    }

    public static void clearAllData(String str) {
        clearAppFileData(str);
        clearAppDbData(str);
        clearAppCacheData(str);
    }

    public static void clearAppCacheData(String str) {
        if (!ZCommand.isRoot()) {
            FileUtil.deleteFile(getAppCacheDir(str));
            AppUtil.killAppProcess(BaseApplication.INSTANCE.getInstance(), str);
        } else {
            ZCommand.execRootCmd("pm clear " + str);
        }
    }

    public static void clearAppData(String str, HashSet<String> hashSet) {
        if (hashSet != null) {
            Iterator<String> it = hashSet.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (FileUtil.exists(next)) {
                    FileUtil.deleteFileByCmd(next);
                }
            }
            ProviderUtil.notifyAppDataCleared(str);
        }
    }

    public static void clearAppDbData(String str) {
        for (String str2 : getAppDbDataDir(str)) {
            FileUtil.deleteFile(str2);
        }
    }

    public static void clearAppFileData(String str) {
        for (String str2 : getAppFileDataDir(str)) {
            FileUtil.deleteFile(str2);
        }
    }

    private static Set<String> filterThirdPartyApps(List<AppInfo> list) {
        HashSet hashSet = new HashSet();
        for (AppInfo appInfo : list) {
            if (appInfo.getProgramType() == 2 || appInfo.getProgramType() == 4) {
                hashSet.add(appInfo.getPackageName());
            }
        }
        return hashSet;
    }

    public static String getAppCacheDir(String str) {
        return "/data/data/" + str;
    }

    public static String[] getAppDbDataDir(String str) {
        return new String[]{getXHAppDataDir(SessionData.getSchoolId(), "databases", str), getXHAppDataDir(SessionData.getSchoolId(), "databases_sqlcrypt", str), getXHAppDataDir(0L, "databases", str), getXHAppDataDir(0L, "databases_sqlcrypt", str)};
    }

    public static Bitmap getAppDefaultLogo() {
        String strDefaultIconPkg = Key.defaultIconPkg();
        Bitmap appIconCache = IconCache.getAppIconCache(strDefaultIconPkg);
        if (appIconCache != null) {
            return appIconCache;
        }
        Bitmap bitmapMakeIcon = makeIcon(getFullResIcon(BaseApplication.INSTANCE.getInstance().getResources(), R.drawable.ic_app_logo_default));
        IconCache.saveAppIconCache(strDefaultIconPkg, bitmapMakeIcon);
        return bitmapMakeIcon;
    }

    public static String[] getAppFileDataDir(String str) {
        return new String[]{getXHAppDataDir(SessionData.getSchoolId(), "filebases", str), getXHAppDataDir(0L, "filebases", str), FileUtil.getSDCardRoot() + "/Android/data/" + str, FileUtil.getSDCardRoot() + "/" + str};
    }

    public static Bitmap getAppIcon(String str) {
        return getAppIcon(str, null);
    }

    public static Bitmap getAppIcon(String str, String str2) throws PackageManager.NameNotFoundException {
        Bitmap bitmapMakeIcon = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str2 != null && !str2.isEmpty()) {
            bitmapMakeIcon = IconCache.INSTANCE.loadIconByGlide(str2, 128.0f, 128.0f);
        }
        if (bitmapMakeIcon == null) {
            bitmapMakeIcon = IconCache.getAppIconCache(str);
        }
        if (bitmapMakeIcon != null) {
            return bitmapMakeIcon;
        }
        Drawable appIconDrawable = getAppIconDrawable(str);
        if (appIconDrawable != null) {
            bitmapMakeIcon = makeIcon(appIconDrawable);
        }
        IconCache.saveAppIconCache(str, bitmapMakeIcon);
        return bitmapMakeIcon;
    }

    public static Drawable getAppIconDrawable(String str) throws PackageManager.NameNotFoundException {
        Resources resourcesForApplication;
        Integer num = fixedAppIconResMap.get(str);
        if (num != null && num.intValue() > 0) {
            return getFullResIcon(BaseApplication.INSTANCE.getInstance().getResources(), num.intValue());
        }
        ApplicationInfo applicationInfo = ApplicationUtil.getApplicationInfo(str);
        if (applicationInfo == null) {
            return null;
        }
        try {
            resourcesForApplication = BaseApplication.INSTANCE.getInstance().getPackageManager().getResourcesForApplication(applicationInfo);
        } catch (PackageManager.NameNotFoundException unused) {
            resourcesForApplication = null;
        }
        if (resourcesForApplication != null) {
            return getFullResIcon(resourcesForApplication, applicationInfo.icon);
        }
        return null;
    }

    public static Bitmap getAppIconHasDefault(String str) {
        Bitmap appIcon = getAppIcon(str);
        if (appIcon == null) {
            return getAppDefaultLogo();
        }
        IconCache.saveAppIconCache(str, appIcon);
        return appIcon;
    }

    public static Bitmap getAppIconNoCache(String str, String str2, int i) {
        Drawable appIconDrawable;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        float f = i;
        Bitmap bitmapLoadIconByGlide = IconCache.INSTANCE.loadIconByGlide(str2, f, f);
        return (bitmapLoadIconByGlide == null && (appIconDrawable = getAppIconDrawable(str)) != null) ? IconCache.INSTANCE.makeIconBitmap(appIconDrawable, i) : bitmapLoadIconByGlide;
    }

    public static String getAppNameHasDefault(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        String appName = getAppShortcut(str).getAppName();
        return TextUtils.isEmpty(appName) ? str2 : appName;
    }

    public static AppShortcut getAppShortcut(String str) {
        AppShortcut shortcutCache = AppShortcutCache.getShortcutCache(str);
        return shortcutCache == null ? initAppShortcut(str) : shortcutCache;
    }

    public static AppShortcut getAppShortcutByUid(int i) {
        String appUidKey = Key.getAppUidKey(i);
        String cache = CacheManager.getCache(appUidKey);
        if (TextUtils.isEmpty(cache) && (cache = AppUtil.getNameForUid(BaseApplication.INSTANCE.getInstance(), i)) != null) {
            cache = cache.split(":")[0];
        }
        if (TextUtils.isEmpty(cache)) {
            return null;
        }
        AppShortcut appShortcut = getAppShortcut(cache);
        CacheManager.saveCache(appUidKey, cache);
        return appShortcut;
    }

    public static HashSet<String> getAppStorageFileSet(Set<String> set, String str) throws NumberFormatException {
        HashSet<String> hashSet = new HashSet<>();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            long j = Long.parseLong(it.next());
            hashSet.add(getXHAppDataDir(j, "databases", str));
            hashSet.add(getXHAppDataDir(j, "databases_sqlcrypt", str));
            hashSet.add(getXHAppDataDir(j, "filebases", str));
        }
        hashSet.add(FileUtil.getSDCardRoot() + "/Android/data/" + str);
        hashSet.add(FileUtil.getSDCardRoot() + "/" + str);
        hashSet.add(getXHAppDataDir(str));
        hashSet.add(getAppCacheDir(str));
        return hashSet;
    }

    public static Drawable getFullResIcon(Resources resources, int i) {
        return IconCache.INSTANCE.getFullResIcon(resources, i, invariantDeviceProfile.getFillResIconDpi());
    }

    public static Map<String, AppShortcut> getInstalledApps() {
        init();
        Map<String, AppShortcut> allCache = AppShortcutCache.INSTANCE.getAllCache();
        HashMap map = new HashMap();
        for (AppShortcut appShortcut : allCache.values()) {
            if (appShortcut != null && appShortcut.isInstalled()) {
                map.put(appShortcut.getPackageName(), appShortcut);
            }
        }
        return map;
    }

    public static List<AppShortcut> getOrdinaryAppPkg() {
        Map<String, AppShortcut> installedApps = getInstalledApps();
        ArrayList arrayList = new ArrayList();
        for (AppShortcut appShortcut : installedApps.values()) {
            if (!appShortcut.isSystemApp()) {
                arrayList.add(appShortcut);
            }
        }
        return arrayList;
    }

    public static Set<String> getSystemAppPackageNames() {
        Map<String, AppShortcut> installedApps = getInstalledApps();
        HashSet hashSet = new HashSet();
        for (AppShortcut appShortcut : installedApps.values()) {
            if (appShortcut.isSystemApp()) {
                hashSet.add(appShortcut.getPackageName());
            }
        }
        return hashSet;
    }

    public static Set<String> getThirdPartyApps() {
        if (thirdPartyApps == null) {
            List<AppInfo> thirdPartyAppList = ModelFactory.getAppModel().getThirdPartyAppList();
            HashSet hashSet = new HashSet();
            Iterator<AppInfo> it = thirdPartyAppList.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getPackageName());
            }
            thirdPartyApps = hashSet;
        }
        return thirdPartyApps;
    }

    public static String getTopAppPkg() {
        try {
            String string = FileUtil.readFromFile(FilePath.KEEP_DIR + "/StatisticsKeep.log").toString();
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return new JSONObject(string).getString("packageName");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getXHAppDataDir(long j, String str, String str2) {
        return ZStringUtil.format("%s/%s/%s/%s", FilePath.BASE_PATH, Long.valueOf(j), str, str2);
    }

    public static String getXHAppDataDir(String str) {
        return ZStringUtil.format("%s/%s", FilePath.BASE_PATH, str);
    }

    public static Bundle getXueHaiBundle(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("usid", String.valueOf(SessionData.getUserId()));
        bundle.putString("usuid", SessionData.getAccountName());
        bundle.putString("usname", SessionData.getUsername());
        bundle.putString("password", SessionData.getPassword());
        bundle.putString("ussessionid", SessionData.getAccessToken());
        bundle.putInt("school_id", (int) SessionData.getSchoolId());
        bundle.putString("school_name", SessionData.getSchoolName());
        bundle.putInt("usertype", SessionData.getUserType());
        bundle.putInt("checkurltimeout", 5);
        bundle.putInt("processxmldatatimeout", 30);
        bundle.putBoolean("isonline", SessionData.isOnline());
        Account account = SessionData.getAccount();
        bundle.putString("url", account.getHost() + "/");
        bundle.putString("urldx", account.getIp1() + "/");
        bundle.putString("urllt", account.getIp2() + "/");
        bundle.putString("urlyd", account.getIp3() + "/");
        return bundle;
    }

    public static void init() {
        if (allAppInitialized) {
            return;
        }
        TraceHelper.beginSection("应用缓存信息初始化");
        try {
            for (PackageInfo packageInfo : ApplicationUtil.getInstalledPackages(0)) {
                if (packageInfo != null) {
                    initAppShortcut(packageInfo);
                }
            }
            allAppInitialized = true;
        } catch (Exception unused) {
            allAppInitialized = false;
        }
        TraceHelper.endSection("应用缓存信息初始化");
    }

    private static AppShortcut initAppShortcut(PackageInfo packageInfo) {
        AppShortcut appShortcutTransform = AppShortcut.transform(BaseApplication.INSTANCE.getInstance(), packageInfo);
        AppShortcutCache.saveShortcutCache(appShortcutTransform);
        return appShortcutTransform;
    }

    private static AppShortcut initAppShortcut(String str) {
        PackageInfo packageInfo = ApplicationUtil.getPackageInfo(str);
        if (packageInfo != null) {
            return initAppShortcut(packageInfo);
        }
        AppShortcut appShortcutEmpty = AppShortcut.INSTANCE.empty(ZStringUtil.parseString(str));
        AppShortcutCache.saveShortcutCache(appShortcutEmpty);
        return appShortcutEmpty;
    }

    public static Bitmap makeIcon(Drawable drawable) {
        return IconCache.INSTANCE.makeIconBitmap(drawable, invariantDeviceProfile.getIconBitmapSize());
    }

    public static Bitmap makeLogoBitmap(int i) {
        return makeIcon(getFullResIcon(BaseApplication.INSTANCE.getInstance().getResources(), i));
    }

    public static void onAppListChanged(List<AppInfo> list, List<AppInfo> list2) {
        Set<String> setFilterThirdPartyApps = filterThirdPartyApps(list);
        Set<String> setFilterThirdPartyApps2 = filterThirdPartyApps(list2);
        if (setFilterThirdPartyApps.equals(setFilterThirdPartyApps2)) {
            return;
        }
        thirdPartyApps = setFilterThirdPartyApps2;
        EventBus.getDefault().post(new ThirdPartyAppListChangedEvent(setFilterThirdPartyApps, setFilterThirdPartyApps2));
    }

    public static void onConfigurationChanged(Configuration configuration) {
        invariantDeviceProfile = new InvariantDeviceProfile();
    }

    public static boolean startAppLikeDataUri(Context context, AppStart appStart, boolean z) throws PackageManager.NameNotFoundException {
        String packageName = appStart.getPackageName();
        String appName = appStart.getAppName();
        if (packageName == null || packageName.isEmpty()) {
            MyLog.i("[Lc]::App", "应用信息:" + appName + "(" + packageName + ")");
            CustomToast.showErrorToast("无法获取到应用启动信息!");
            return false;
        }
        try {
            PackageInfo packageInfo = BaseApplication.INSTANCE.getInstance().getPackageManager().getPackageInfo(packageName, 4096);
            if (packageInfo != null) {
                PolicyManager.getApplicationPolicyProxy().applyRuntimePermissions(packageName, Arrays.asList(packageInfo.requestedPermissions));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            PolicyManager.getApplicationPolicyProxy().setEnableApplication(packageName);
            ApplicationInfo applicationInfo = getAppShortcut(packageName).getApplicationInfo();
            if (applicationInfo != null && applicationInfo.targetSdkVersion <= 22 && !PolicyManager.getApplicationPolicyProxy().getRuntimePermissionFixAppList().contains(packageName)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(packageName);
                PolicyManager.getApplicationPolicyProxy().addRuntimePermissionFixAppList(arrayList);
            }
        }
        getXueHaiBundle(appStart.getBundle());
        if (ApplicationUtil.getApplicationInfo(packageName) == null && z) {
            MyLog.i("[Lc]::App", "应用未安装:" + appName + "(" + packageName + ")");
            CustomToast.showErrorToast("应用未安装!");
            return false;
        }
        try {
            MyLog.i("[Lc]::App", "启动应用: " + appName + "(" + packageName + ")");
            Uri dataUri = appStart.getDataUri();
            if (dataUri != null) {
                if (SessionData.isStudentLauncher() && DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice() && !PolicyManager.getApplicationPolicyProxy().getIgnoreFrequentRelaunchAppList().contains(packageName)) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(packageName);
                    PolicyManager.getApplicationPolicyProxy().addIgnoreFrequentRelaunchAppList(arrayList2);
                }
                Intent intent = new Intent("android.intent.action.VIEW", dataUri);
                intent.putExtras(appStart.getBundle());
                ActivityUtil.startActivity(context, intent);
                AppUsagesManager.INSTANCE.updateAppHistory(new AppHistory(packageName, System.currentTimeMillis()));
                return true;
            }
            MyLog.e("[Lc]::App", "无法启动" + appName + "(" + packageName + ") uri = is null");
            CustomToast.showErrorToast("无法启动" + appName + "(" + packageName + ")");
            return false;
        } catch (Exception e2) {
            MyLog.saveAppErrorLog("打开应用报错: " + e2);
            return false;
        }
    }

    public static boolean startAppLikeLauncher(Context context, AppStart appStart, boolean z) throws PackageManager.NameNotFoundException {
        String packageName = appStart.getPackageName();
        String appName = appStart.getAppName();
        if (packageName == null || packageName.isEmpty()) {
            MyLog.i("[Lc]::App", "应用信息:" + appName + "(" + packageName + ")");
            CustomToast.showErrorToast("无法获取到应用启动信息!");
            return false;
        }
        if (StartSpecialPackageNameUtils.isXhSpecialPackageName(packageName)) {
            return startXhSpecialPackageApp(context, appStart, z);
        }
        int programType = appStart.getProgramType();
        if (programType == 0 || programType == 1) {
            try {
                PackageInfo packageInfo = BaseApplication.INSTANCE.getInstance().getPackageManager().getPackageInfo(packageName, 4096);
                if (packageInfo != null) {
                    PolicyManager.getApplicationPolicyProxy().applyRuntimePermissions(packageName, Arrays.asList(packageInfo.requestedPermissions));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
                PolicyManager.getApplicationPolicyProxy().setEnableApplication(packageName);
                ApplicationInfo applicationInfo = getAppShortcut(packageName).getApplicationInfo();
                if (applicationInfo != null && applicationInfo.targetSdkVersion <= 22 && !PolicyManager.getApplicationPolicyProxy().getRuntimePermissionFixAppList().contains(packageName)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(packageName);
                    PolicyManager.getApplicationPolicyProxy().addRuntimePermissionFixAppList(arrayList);
                }
            }
            getXueHaiBundle(appStart.getBundle());
        } else if (programType == 3) {
            String url = appStart.getUrl();
            if (TextUtils.isEmpty(url)) {
                CustomToast.showToast("地址不能为空");
                return false;
            }
            Uri uri = Uri.parse("rb://com.xh.responsebrowser/open?url=" + url);
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(uri);
            intent.putExtras(appStart.getBundle());
            intent.addFlags(appStart.getFlag());
            if (AppUtil.isInstalled(context, "com.xh.responsebrowser")) {
                ActivityUtil.startActivity(context, intent);
            } else {
                CustomToast.showToast("请安装响应浏览器");
            }
            return true;
        }
        if (ApplicationUtil.getApplicationInfo(packageName) == null && z) {
            MyLog.i("[Lc]::App", "应用未安装:" + appName + "(" + packageName + ")");
            CustomToast.showErrorToast("应用未安装!");
            return false;
        }
        try {
            MyLog.i("[Lc]::App", "启动应用: " + appName + "(" + packageName + ")");
            PackageManager packageManager = context.getPackageManager();
            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
            if (launchIntentForPackage == null) {
                Intent intent2 = new Intent(packageName + ".launcher");
                intent2.setPackage(packageName);
                if (!packageManager.queryIntentActivities(intent2, 0).isEmpty()) {
                    launchIntentForPackage = intent2;
                }
            }
            if (launchIntentForPackage != null || !z) {
                if (launchIntentForPackage == null) {
                    return false;
                }
                if (SessionData.isStudentLauncher() && DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice() && !PolicyManager.getApplicationPolicyProxy().getIgnoreFrequentRelaunchAppList().contains(packageName)) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(packageName);
                    PolicyManager.getApplicationPolicyProxy().addIgnoreFrequentRelaunchAppList(arrayList2);
                }
                launchIntentForPackage.putExtras(appStart.getBundle());
                launchIntentForPackage.addFlags(appStart.getFlag());
                ActivityUtil.startActivity(context, launchIntentForPackage);
                AppUsagesManager.INSTANCE.updateAppHistory(new AppHistory(packageName, System.currentTimeMillis()));
                return true;
            }
            MyLog.e("[Lc]::App", "无法启动" + appName + "(" + packageName + ")");
            CustomToast.showErrorToast("无法启动" + appName + "(" + packageName + ")");
            return false;
        } catch (Exception e2) {
            MyLog.saveAppErrorLog("打开应用报错: " + e2);
            return false;
        }
    }

    private static boolean startXhSpecialPackageApp(Context context, AppStart appStart, boolean z) throws PackageManager.NameNotFoundException {
        String packageName = appStart.getPackageName();
        String appName = appStart.getAppName();
        if (packageName == null || packageName.isEmpty()) {
            MyLog.i("[Lc]::App", "应用信息:" + appName + "(" + packageName + ")");
            CustomToast.showErrorToast("无法获取到应用启动信息!");
            return false;
        }
        String strSearchOriginPackage = StartSpecialPackageNameUtils.INSTANCE.searchOriginPackage(packageName);
        try {
            PackageInfo packageInfo = BaseApplication.INSTANCE.getInstance().getPackageManager().getPackageInfo(strSearchOriginPackage, 4096);
            if (packageInfo != null) {
                PolicyManager.getApplicationPolicyProxy().applyRuntimePermissions(strSearchOriginPackage, Arrays.asList(packageInfo.requestedPermissions));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            PolicyManager.getApplicationPolicyProxy().setEnableApplication(strSearchOriginPackage);
            ApplicationInfo applicationInfo = getAppShortcut(strSearchOriginPackage).getApplicationInfo();
            if (applicationInfo != null && applicationInfo.targetSdkVersion <= 22 && !PolicyManager.getApplicationPolicyProxy().getRuntimePermissionFixAppList().contains(strSearchOriginPackage)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(strSearchOriginPackage);
                PolicyManager.getApplicationPolicyProxy().addRuntimePermissionFixAppList(arrayList);
            }
        }
        getXueHaiBundle(appStart.getBundle());
        if (ApplicationUtil.getApplicationInfo(strSearchOriginPackage) == null && z) {
            MyLog.i("[Lc]::App", "应用未安装:" + appName + "(" + packageName + ")");
            CustomToast.showErrorToast("应用未安装!");
            return false;
        }
        try {
            String strSearchOriginDataUri = StartSpecialPackageNameUtils.INSTANCE.searchOriginDataUri(packageName);
            if (TextUtils.isEmpty(strSearchOriginDataUri)) {
                MyLog.e("[Lc]::App", "无法启动" + appName + "(" + packageName + ")");
                if (z) {
                    CustomToast.showErrorToast("无法启动" + appName + "(" + packageName + ")");
                }
                return false;
            }
            if (SessionData.isStudentLauncher() && DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice() && !PolicyManager.getApplicationPolicyProxy().getIgnoreFrequentRelaunchAppList().contains(strSearchOriginPackage)) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(strSearchOriginPackage);
                PolicyManager.getApplicationPolicyProxy().addIgnoreFrequentRelaunchAppList(arrayList2);
            }
            MyLog.i("[Lc]::App", "启动应用: " + appName + "(" + packageName + ")");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strSearchOriginDataUri));
            intent.putExtras(appStart.getBundle());
            ActivityUtil.startActivity(context, intent);
            AppUsagesManager.INSTANCE.updateAppHistory(new AppHistory(packageName, System.currentTimeMillis()));
            return true;
        } catch (Exception e2) {
            MyLog.saveAppErrorLog("打开应用报错: " + e2);
            if (z) {
                CustomToast.showErrorToast("无法启动" + appName + "(" + packageName + ")");
            }
            return false;
        }
    }

    public static boolean startXueHaiApp(Context context, AppInfo appInfo) {
        return startXueHaiApp(context, appInfo, 0);
    }

    public static boolean startXueHaiApp(Context context, AppInfo appInfo, int i) {
        AppStart appStart = new AppStart(appInfo.getShowAppName(), appInfo.getPackageName(), appInfo.getProgramType(), new Bundle());
        appStart.setUrl(appInfo.getDownloadUrl());
        return startXueHaiApp(context, appStart, i, true);
    }

    public static boolean startXueHaiApp(Context context, AppStart appStart, int i) {
        return startXueHaiApp(context, appStart, i, false);
    }

    public static boolean startXueHaiApp(Context context, AppStart appStart, int i, boolean z) {
        long userId = SessionData.getUserId();
        String packageName = appStart.getPackageName();
        CPVDApp appInfo = ProviderUtil.getAppInfo(packageName);
        if (appInfo == null) {
            appInfo = new CPVDApp();
            appInfo.setPkgName(packageName);
        }
        if (appInfo.getStartFrom() != i) {
            appInfo.setStartFrom(i);
            CPVDAppData.updateAppInfo(context, userId, appInfo);
            appStart.setFlag(268468224);
        } else {
            appStart.setFlag(270532608);
        }
        appStart.getBundle().putInt("startFrom", i);
        return startAppLikeLauncher(context, appStart, z);
    }

    public static boolean startXueHaiApp(Context context, String str, String str2) {
        return startAppLikeLauncher(context, new AppStart(str, str2), true);
    }

    public static boolean startXueHaiAppByLink(Context context, String str, String str2, Uri uri) {
        AppStart appStart = new AppStart(str, str2);
        appStart.setDataUri(uri);
        return startAppLikeDataUri(context, appStart, true);
    }

    public static void whenAppChange(String str, String str2) {
        AppShortcut appShortcutInitAppShortcut;
        if (str == null) {
            return;
        }
        if ("android.intent.action.PACKAGE_REMOVED".equals(str2)) {
            appShortcutInitAppShortcut = getAppShortcut(str);
            appShortcutInitAppShortcut.setInstalled(false);
            AppShortcutCache.saveShortcutCache(appShortcutInitAppShortcut);
        } else {
            appShortcutInitAppShortcut = initAppShortcut(str);
        }
        CacheManager.deleteCache(Key.getAppUidKey(appShortcutInitAppShortcut.getUid()));
        IconCache.removeAppIconCache(str);
    }
}
