package com.xuehai.launcher.data.entity;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import com.google.gson.annotations.Expose;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.zaze.utils.SignaturesUtil;
import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 U2\u00020\u0001:\u0001UBa\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005¢\u0006\u0002\u0010\u000fJ\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\tHÆ\u0003J\t\u0010C\u001a\u00020\tHÆ\u0003J\t\u0010D\u001a\u00020\fHÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003Jg\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0013\u0010H\u001a\u00020\f2\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010J\u001a\u00020\u0005J\b\u0010K\u001a\u0004\u0018\u00010LJ\u0006\u0010M\u001a\u00020NJ\t\u0010O\u001a\u00020\tHÖ\u0001J\u0006\u0010P\u001a\u00020\fJ\t\u0010Q\u001a\u00020\u0003HÖ\u0001J\u000e\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00118F@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\u0004\u0018\u00010\u001c8F@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\u001aR\u001a\u0010(\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010,\u001a\u00020\f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010)\"\u0004\b.\u0010+R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R \u00100\u001a\u0004\u0018\u0001018F@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b8\u0010$R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\"\"\u0004\b:\u0010;R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0018\"\u0004\b=\u0010\u001a¨\u0006V"}, d2 = {"Lcom/xuehai/launcher/data/entity/AppShortcut;", "", "packageName", "", "versionCode", "", "versionName", "sourceDir", "uid", "", "flags", "isInstalled", "", "firstInstallTime", "lastUpdateTime", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;IIZJJ)V", "appIcon", "Landroid/graphics/Bitmap;", "getAppIcon", "()Landroid/graphics/Bitmap;", "setAppIcon", "(Landroid/graphics/Bitmap;)V", "appName", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "applicationInfo", "Landroid/content/pm/ApplicationInfo;", "getApplicationInfo", "()Landroid/content/pm/ApplicationInfo;", "setApplicationInfo", "(Landroid/content/pm/ApplicationInfo;)V", "getFirstInstallTime", "()J", "getFlags", "()I", "iconUrl", "getIconUrl", "setIconUrl", "isAddToPersonalAppList", "()Z", "setAddToPersonalAppList", "(Z)V", "isAppEnabled", "setAppEnabled", "setInstalled", "getLastUpdateTime", "packageInfo", "Landroid/content/pm/PackageInfo;", "getPackageInfo", "()Landroid/content/pm/PackageInfo;", "setPackageInfo", "(Landroid/content/pm/PackageInfo;)V", "getPackageName", "getSourceDir", "getUid", "getVersionCode", "setVersionCode", "(J)V", "getVersionName", "setVersionName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "getPackageSize", "getResource", "Landroid/content/res/Resources;", "getSignatures", "", "hashCode", "isSystemApp", "toString", "transformToAppInfo", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "programType", "Companion", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppShortcut {

    public static final Companion INSTANCE = new Companion(null);

    @Expose(deserialize = false, serialize = false)
    private transient Bitmap appIcon;
    private String appName;

    @Expose(deserialize = false, serialize = false)
    private transient ApplicationInfo applicationInfo;
    private final long firstInstallTime;
    private final int flags;
    private String iconUrl;
    private boolean isAddToPersonalAppList;
    private boolean isAppEnabled;
    private boolean isInstalled;
    private final long lastUpdateTime;

    @Expose(deserialize = false, serialize = false)
    private transient PackageInfo packageInfo;
    private final String packageName;
    private final String sourceDir;
    private final int uid;
    private long versionCode;
    private String versionName;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/data/entity/AppShortcut$Companion;", "", "()V", "empty", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "packageName", "", "transform", "context", "Landroid/content/Context;", "packageInfo", "Landroid/content/pm/PackageInfo;", "pm", "Landroid/content/pm/PackageManager;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AppShortcut empty(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new AppShortcut(packageName, 0L, null, null, 0, 0, false, 0L, 0L, 510, null);
        }

        @JvmStatic
        public final AppShortcut transform(Context context, PackageInfo packageInfo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "context.packageManager");
            return transform(packageManager, packageInfo);
        }

        @JvmStatic
        public final AppShortcut transform(PackageManager pm, PackageInfo packageInfo) {
            Intrinsics.checkNotNullParameter(pm, "pm");
            Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            String str = packageInfo.packageName;
            long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
            String str2 = packageInfo.versionName;
            boolean z = applicationInfo != null;
            String str3 = applicationInfo != null ? applicationInfo.sourceDir : null;
            int i = applicationInfo != null ? applicationInfo.flags : 0;
            int i2 = applicationInfo != null ? applicationInfo.uid : 0;
            long j = packageInfo.firstInstallTime;
            long j2 = packageInfo.lastUpdateTime;
            Intrinsics.checkNotNullExpressionValue(str, "packageName");
            AppShortcut appShortcut = new AppShortcut(str, longVersionCode, str2, str3, i2, i, z, j, j2);
            appShortcut.setPackageInfo(packageInfo);
            appShortcut.setApplicationInfo(applicationInfo);
            return appShortcut;
        }
    }

    public AppShortcut(String str, long j, String str2, String str3, int i, int i2, boolean z, long j2, long j3) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        this.packageName = str;
        this.versionCode = j;
        this.versionName = str2;
        this.sourceDir = str3;
        this.uid = i;
        this.flags = i2;
        this.isInstalled = z;
        this.firstInstallTime = j2;
        this.lastUpdateTime = j3;
    }

    public AppShortcut(String str, long j, String str2, String str3, int i, int i2, boolean z, long j2, long j3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0L : j, (i3 & 4) != 0 ? null : str2, (i3 & 8) == 0 ? str3 : null, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) == 0 ? z : false, (i3 & 128) != 0 ? 0L : j2, (i3 & 256) == 0 ? j3 : 0L);
    }

    @JvmStatic
    public static final AppShortcut transform(Context context, PackageInfo packageInfo) {
        return INSTANCE.transform(context, packageInfo);
    }

    @JvmStatic
    public static final AppShortcut transform(PackageManager packageManager, PackageInfo packageInfo) {
        return INSTANCE.transform(packageManager, packageInfo);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final String getSourceDir() {
        return this.sourceDir;
    }

    public final int getUid() {
        return this.uid;
    }

    public final int getFlags() {
        return this.flags;
    }

    public final boolean getIsInstalled() {
        return this.isInstalled;
    }

    public final long getFirstInstallTime() {
        return this.firstInstallTime;
    }

    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public final AppShortcut copy(String packageName, long versionCode, String versionName, String sourceDir, int uid, int flags, boolean isInstalled, long firstInstallTime, long lastUpdateTime) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new AppShortcut(packageName, versionCode, versionName, sourceDir, uid, flags, isInstalled, firstInstallTime, lastUpdateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppShortcut)) {
            return false;
        }
        AppShortcut appShortcut = (AppShortcut) other;
        return Intrinsics.areEqual(this.packageName, appShortcut.packageName) && this.versionCode == appShortcut.versionCode && Intrinsics.areEqual(this.versionName, appShortcut.versionName) && Intrinsics.areEqual(this.sourceDir, appShortcut.sourceDir) && this.uid == appShortcut.uid && this.flags == appShortcut.flags && this.isInstalled == appShortcut.isInstalled && this.firstInstallTime == appShortcut.firstInstallTime && this.lastUpdateTime == appShortcut.lastUpdateTime;
    }

    public final Bitmap getAppIcon() {
        Bitmap bitmap = this.appIcon;
        return bitmap == null ? ApplicationManager.getAppIconHasDefault(this.packageName) : bitmap;
    }

    public final String getAppName() {
        String string = this.appName;
        if (string == null) {
            ApplicationInfo applicationInfo = getApplicationInfo();
            if (applicationInfo == null || (string = BaseApplication.INSTANCE.getInstance().getPackageManager().getApplicationLabel(applicationInfo).toString()) == null) {
                string = this.packageName;
            }
            this.appName = string;
        }
        return string;
    }

    public final ApplicationInfo getApplicationInfo() {
        ApplicationInfo applicationInfo = this.applicationInfo;
        if (applicationInfo != null) {
            return applicationInfo;
        }
        if (!this.isInstalled) {
            return (ApplicationInfo) null;
        }
        ApplicationInfo applicationInfo2 = ApplicationUtil.getApplicationInfo(this.packageName);
        this.applicationInfo = applicationInfo2;
        return applicationInfo2;
    }

    public final long getFirstInstallTime() {
        return this.firstInstallTime;
    }

    public final int getFlags() {
        return this.flags;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public final PackageInfo getPackageInfo() {
        PackageInfo packageInfo = this.packageInfo;
        if (packageInfo != null) {
            return packageInfo;
        }
        if (!this.isInstalled) {
            return (PackageInfo) null;
        }
        PackageInfo packageInfo2 = ApplicationUtil.getPackageInfo(this.packageName);
        this.packageInfo = packageInfo2;
        return packageInfo2;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getPackageSize() {
        try {
            File file = new File(this.sourceDir);
            if (file.exists()) {
                return file.length();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final Resources getResource() {
        ApplicationInfo applicationInfo = getApplicationInfo();
        if (applicationInfo == null) {
            return null;
        }
        try {
            return BaseApplication.INSTANCE.getInstance().getPackageManager().getResourcesForApplication(applicationInfo);
        } catch (Exception unused) {
            return (Resources) null;
        }
    }

    public final void getSignatures() {
        SignaturesUtil.getSignatures(new ContextWrapper(BaseApplication.INSTANCE.getInstance()) {
            {
                super(baseApplication);
            }

            @Override
            public String getPackageName() {
                return AppShortcut.this.getPackageName();
            }
        }, "MD5");
    }

    public final String getSourceDir() {
        return this.sourceDir;
    }

    public final int getUid() {
        return this.uid;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        int iHashCode = ((this.packageName.hashCode() * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.versionCode)) * 31;
        String str = this.versionName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sourceDir;
        int iHashCode3 = (((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.uid) * 31) + this.flags) * 31;
        boolean z = this.isInstalled;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((((iHashCode3 + i) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.firstInstallTime)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.lastUpdateTime);
    }

    public final boolean getIsAddToPersonalAppList() {
        return this.isAddToPersonalAppList;
    }

    public final boolean isAppEnabled() {
        ApplicationInfo applicationInfo = ApplicationUtil.getApplicationInfo(this.packageName);
        boolean z = applicationInfo != null ? applicationInfo.enabled : false;
        this.isAppEnabled = z;
        return z;
    }

    public final boolean isInstalled() {
        return this.isInstalled;
    }

    public final boolean isSystemApp() {
        return (this.flags & 1) != 0;
    }

    public final void setAddToPersonalAppList(boolean z) {
        this.isAddToPersonalAppList = z;
    }

    public final void setAppEnabled(boolean z) {
        this.isAppEnabled = z;
    }

    public final void setAppIcon(Bitmap bitmap) {
        this.appIcon = bitmap;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setApplicationInfo(ApplicationInfo applicationInfo) {
        this.applicationInfo = applicationInfo;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setInstalled(boolean z) {
        this.isInstalled = z;
    }

    public final void setPackageInfo(PackageInfo packageInfo) {
        this.packageInfo = packageInfo;
    }

    public final void setVersionCode(long j) {
        this.versionCode = j;
    }

    public final void setVersionName(String str) {
        this.versionName = str;
    }

    public String toString() {
        return "AppShortcut(packageName=" + this.packageName + ", versionCode=" + this.versionCode + ", versionName=" + this.versionName + ", sourceDir=" + this.sourceDir + ", uid=" + this.uid + ", flags=" + this.flags + ", isInstalled=" + this.isInstalled + ", firstInstallTime=" + this.firstInstallTime + ", lastUpdateTime=" + this.lastUpdateTime + ')';
    }

    public final AppInfo transformToAppInfo(int programType) {
        AppInfo appInfo = new AppInfo();
        appInfo.setAppName(getAppName());
        appInfo.setPackageName(this.packageName);
        appInfo.setRealPackageName(this.packageName);
        appInfo.setVersionName(this.versionName);
        try {
            Result.Companion companion = Result.INSTANCE;
            appInfo.setVersionCode((int) this.versionCode);
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        appInfo.setProgramType(programType);
        return appInfo;
    }
}
