package com.xuehai.service;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.xuehai.service.log.ServiceLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0017\u001a\u00020\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/xuehai/service/Utilities;", "", "()V", "PLATFORM_STU", "", "PLATFORM_TCH", "platformPackageName", "getPlatformPackageName", "()Ljava/lang/String;", "setPlatformPackageName", "(Ljava/lang/String;)V", "platformVersionCode", "", "getPlatformVersionCode", "()I", "setPlatformVersionCode", "(I)V", "initPlatformVersion", "", "context", "Landroid/content/Context;", "isPlatform", "", "isPlatformSupportV2", "business_release"}, k = 1, mv = {1, 1, 15})
public final class Utilities {
    public static final String PLATFORM_STU = "com.xh.zhitongyunstu";
    public static final String PLATFORM_TCH = "com.xh.zhitongyuntch";
    public static final Utilities INSTANCE = new Utilities();
    private static int platformVersionCode = -1;
    private static String platformPackageName = "";

    private Utilities() {
    }

    public final String getPlatformPackageName() {
        return platformPackageName;
    }

    public final int getPlatformVersionCode() {
        return platformVersionCode;
    }

    public final void initPlatformVersion(Context context) throws PackageManager.NameNotFoundException {
        String str;
        String str2 = "com.xh.zhitongyunstu";
        Intrinsics.checkParameterIsNotNull(context, "context");
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = (PackageInfo) null;
            try {
                packageInfo = packageManager.getPackageInfo("com.xh.zhitongyunstu", 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (packageInfo == null) {
                packageInfo = packageManager.getPackageInfo("com.xh.zhitongyuntch", 0);
            }
            if (packageInfo != null && (str = packageInfo.versionName) != null) {
                str2 = str;
            }
            platformPackageName = str2;
            platformVersionCode = packageInfo != null ? packageInfo.versionCode : -1;
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        ServiceLog.i("Utilities", "platform: " + platformPackageName + '(' + platformVersionCode + ')');
    }

    public final boolean isPlatform(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return Intrinsics.areEqual("com.xh.zhitongyunstu", context.getPackageName()) || Intrinsics.areEqual("com.xh.zhitongyuntch", context.getPackageName());
    }

    public final boolean isPlatformSupportV2() {
        return platformVersionCode >= 34700;
    }

    public final void setPlatformPackageName(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        platformPackageName = str;
    }

    public final void setPlatformVersionCode(int i) {
        platformVersionCode = i;
    }
}
