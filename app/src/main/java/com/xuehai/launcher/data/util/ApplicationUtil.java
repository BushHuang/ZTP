package com.xuehai.launcher.data.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.AppUtil;
import com.zaze.utils.FileUtil;
import java.io.File;
import java.io.InputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0007J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0007J\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\bJ\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0007J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0007J\u0012\u0010\u001b\u001a\u00020\u001a2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0007J\b\u0010\u001c\u001a\u00020\u001aH\u0007J\u0010\u0010\u001d\u001a\u00020\u001a2\b\u0010\r\u001a\u0004\u0018\u00010\b¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/data/util/ApplicationUtil;", "", "()V", "copyAssetsApkFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "fileName", "", "copyAssetsToFile", "assetsPath", "getApplicationInfo", "Landroid/content/pm/ApplicationInfo;", "packageName", "getInstalledApplications", "", "flag", "", "getInstalledLauncherPackages", "", "getInstalledPackages", "Landroid/content/pm/PackageInfo;", "getPackageArchiveInfo", "apkFile", "getPackageInfo", "isAppInstalled", "", "isAppRunning", "isSMP200", "isSystemApp", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApplicationUtil {
    public static final ApplicationUtil INSTANCE = new ApplicationUtil();

    private ApplicationUtil() {
    }

    @JvmStatic
    public static final File copyAssetsApkFile(Context context, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        MyLog.i("[Lc]::Debug", "拷贝资源文件到本地：" + fileName);
        return copyAssetsToFile(context, "apk/" + fileName);
    }

    @JvmStatic
    public static final File copyAssetsToFile(Context context, String assetsPath) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsPath, "assetsPath");
        File file = new File(FilePath.BAK_APP_DIR + '/' + assetsPath);
        FileUtil.reCreateFile(file);
        InputStream inputStreamOpen = context.getAssets().open(assetsPath);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "context.assets.open(assetsPath)");
        FileUtil.writeToFile(file, inputStreamOpen, false);
        MyLog.i("[Lc]::Debug", "readAssetsApkToFile " + file.getAbsolutePath());
        return file;
    }

    @JvmStatic
    public static final ApplicationInfo getApplicationInfo(String packageName) {
        String str = packageName;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            return BaseApplication.INSTANCE.getInstance().getPackageManager().getApplicationInfo(packageName, 0);
        } catch (Exception unused) {
            return (ApplicationInfo) null;
        }
    }

    @JvmStatic
    public static final List<ApplicationInfo> getInstalledApplications(int flag) {
        return AppUtil.getInstalledApplications(BaseApplication.INSTANCE.getInstance(), flag);
    }

    public static List getInstalledApplications$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return getInstalledApplications(i);
    }

    @JvmStatic
    public static final Set<String> getInstalledLauncherPackages() {
        Intent intent = new Intent();
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setAction("android.intent.action.MAIN");
        PackageManager packageManager = BaseApplication.INSTANCE.getInstance().getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, Build.VERSION.SDK_INT >= 23 ? 131072 : 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "manager.queryIntentActivities(intent, flag)");
        Collections.sort(listQueryIntentActivities, new ResolveInfo.DisplayNameComparator(packageManager));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            String str = ((ResolveInfo) it.next()).activityInfo.applicationInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(str, "it.activityInfo.applicationInfo.packageName");
            linkedHashSet.add(str);
        }
        return linkedHashSet;
    }

    @JvmStatic
    public static final List<PackageInfo> getInstalledPackages(int flag) {
        return AppUtil.getInstalledPackages(BaseApplication.INSTANCE.getInstance(), flag);
    }

    public static List getInstalledPackages$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return getInstalledPackages(i);
    }

    @JvmStatic
    public static final PackageInfo getPackageInfo(String packageName) {
        return AppUtil.getPackageInfo$default(BaseApplication.INSTANCE.getInstance(), packageName, 0, 4, (Object) null);
    }

    @JvmStatic
    public static final boolean isAppInstalled(String packageName) {
        String str = packageName;
        if (str == null || str.length() == 0) {
            return false;
        }
        return AppUtil.isInstalled(BaseApplication.INSTANCE.getInstance(), packageName);
    }

    @JvmStatic
    public static final boolean isAppRunning(String packageName) {
        String str = packageName;
        if (str == null || str.length() == 0) {
            return false;
        }
        return AppUtil.isAppRunning(BaseApplication.INSTANCE.getInstance(), packageName);
    }

    @JvmStatic
    public static final boolean isSMP200() {
        return Intrinsics.areEqual(Build.MODEL, "SM-P200");
    }

    public final PackageInfo getPackageArchiveInfo(String apkFile) {
        try {
            return AppUtil.getPackageArchiveInfo(BaseApplication.INSTANCE.getInstance(), apkFile);
        } catch (Throwable th) {
            MyLog.w("[Lc]::Error", "解析apk文件出错: " + apkFile, th);
            return (PackageInfo) null;
        }
    }

    public final boolean isSystemApp(String packageName) {
        String str = packageName;
        if (str == null || str.length() == 0) {
            return false;
        }
        return AppUtil.isSystemApp(BaseApplication.INSTANCE.getInstance(), packageName);
    }
}
