package com.xh.response.libcommon.utils;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.xhcore.common.http.strategy.LogUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J&\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0003J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0007J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J4\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0018H\u0007JL\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001a2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0018H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/xh/response/libcommon/utils/PackageInfoUtil;", "", "()V", "TAG", "", "getCurrentElectricity", "", "context", "Landroid/content/Context;", "getLaunchIntentForPackage", "Landroid/content/Intent;", "packageName", "bundle", "Landroid/os/Bundle;", "getPackageInfo", "Landroid/content/pm/PackageInfo;", "getVersionCode", "", "getVersionName", "isAppInstalled", "", "launchIntentForPackage", "", "errorAction", "Lkotlin/Function0;", "intentBlock", "Lkotlin/Function1;", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PackageInfoUtil {
    public static final PackageInfoUtil INSTANCE = new PackageInfoUtil();
    private static final String TAG = "PackageInfoUtil";

    private PackageInfoUtil() {
    }

    @JvmStatic
    public static final int getCurrentElectricity(Context context) {
        if (context == null) {
            return -1;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            Object systemService = context.getSystemService("batterymanager");
            if (systemService != null) {
                return ((BatteryManager) systemService).getIntProperty(4);
            }
            throw new NullPointerException("null cannot be cast to non-null type android.os.BatteryManager");
        }
        Intent intentRegisterReceiver = new ContextWrapper(context.getApplicationContext()).registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return -1;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
        int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
        if (intExtra2 == 0) {
            return -1;
        }
        return (intExtra * 100) / intExtra2;
    }

    @JvmStatic
    public static final Intent getLaunchIntentForPackage(Context context, String packageName, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(Intrinsics.stringPlus(packageName, ".launcher"));
        intent.setPackage(packageName);
        Intrinsics.checkNotNullExpressionValue(packageManager.queryIntentActivities(intent, 0), "pm.queryIntentActivities(intentToResolve, 0)");
        if (!(!r0.isEmpty())) {
            intent = isAppInstalled(context, packageName) ? context.getPackageManager().getLaunchIntentForPackage(packageName) : null;
        }
        if (intent == null) {
            return null;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        intent.putExtras(bundle);
        return intent;
    }

    public static Intent getLaunchIntentForPackage$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return getLaunchIntentForPackage(context, str, bundle);
    }

    @JvmStatic
    private static final PackageInfo getPackageInfo(String packageName, Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 16384);
            if (Build.VERSION.SDK_INT >= 28) {
                LogUtils.Companion companion = LogUtils.INSTANCE;
                StringBuilder sb = new StringBuilder();
                sb.append("获取包名：");
                sb.append(packageName);
                sb.append("的信息，versionCode：");
                sb.append(packageInfo == null ? null : Long.valueOf(packageInfo.getLongVersionCode()));
                sb.append("，versionName：");
                sb.append((Object) (packageInfo == null ? null : packageInfo.versionName));
                LogUtils.Companion.i$default(companion, "PackageInfoUtil", sb.toString(), null, 4, null);
            } else {
                LogUtils.Companion companion2 = LogUtils.INSTANCE;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("获取包名：");
                sb2.append(packageName);
                sb2.append("的信息，versionCode：");
                sb2.append(packageInfo == null ? null : Integer.valueOf(packageInfo.versionCode));
                sb2.append("，versionName：");
                sb2.append((Object) (packageInfo == null ? null : packageInfo.versionName));
                LogUtils.Companion.i$default(companion2, "PackageInfoUtil", sb2.toString(), null, 4, null);
            }
            return packageInfo;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @JvmStatic
    public static final long getVersionCode(String packageName, Context context) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 28) {
            return getPackageInfo(packageName, context) == null ? -1 : r2.versionCode;
        }
        PackageInfo packageInfo = getPackageInfo(packageName, context);
        if (packageInfo == null) {
            return -1L;
        }
        return packageInfo.getLongVersionCode();
    }

    @JvmStatic
    public static final String getVersionName(String packageName, Context context) throws PackageManager.NameNotFoundException {
        String str;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(context, "context");
        PackageInfo packageInfo = getPackageInfo(packageName, context);
        return (packageInfo == null || (str = packageInfo.versionName) == null) ? "" : str;
    }

    @JvmStatic
    public static final boolean isAppInstalled(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = packageName;
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 24 ? packageManager.getApplicationInfo(packageName, 8192) : packageManager.getApplicationInfo(packageName, 8192);
            if (applicationInfo == null) {
                return false;
            }
            return applicationInfo.enabled;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @JvmStatic
    public static final void launchIntentForPackage(Context context, String packageName, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        launchIntentForPackage(context, packageName, bundle, null);
    }

    @JvmStatic
    public static final void launchIntentForPackage(Context context, String packageName, Bundle bundle, Function0<Unit> errorAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        launchIntentForPackage(context, packageName, bundle, null, errorAction);
    }

    @JvmStatic
    public static final void launchIntentForPackage(Context context, String packageName, Bundle bundle, Function1<? super Intent, Unit> intentBlock, Function0<Unit> errorAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(Intrinsics.stringPlus(packageName, ".launcher"));
        intent.setPackage(packageName);
        Intrinsics.checkNotNullExpressionValue(packageManager.queryIntentActivities(intent, 0), "pm.queryIntentActivities(intentToResolve, 0)");
        if (!r0.isEmpty()) {
            if (bundle == null) {
                try {
                    bundle = new Bundle();
                } catch (Exception e) {
                    LogUtils.INSTANCE.e(e);
                    if (errorAction != null) {
                        errorAction.invoke();
                        return;
                    } else {
                        ToastExtendKt.toast$default("应用未安装或启动失败", false, 1, (Object) null);
                        return;
                    }
                }
            }
            intent.putExtras(bundle);
            intent.addFlags(270532608);
            if (intentBlock != null) {
                intentBlock.invoke(intent);
            }
            context.startActivity(intent);
            return;
        }
        if (!isAppInstalled(context, packageName)) {
            if (errorAction != null) {
                errorAction.invoke();
                return;
            } else {
                ToastExtendKt.toast$default("应用未安装或启动失败", false, 1, (Object) null);
                return;
            }
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(packageName);
        if (launchIntentForPackage == null) {
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        launchIntentForPackage.putExtras(bundle);
        launchIntentForPackage.addFlags(270532608);
        if (intentBlock != null) {
            intentBlock.invoke(launchIntentForPackage);
        }
        context.startActivity(launchIntentForPackage);
    }

    public static void launchIntentForPackage$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        launchIntentForPackage(context, str, bundle);
    }

    public static void launchIntentForPackage$default(Context context, String str, Bundle bundle, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        launchIntentForPackage(context, str, bundle, function0);
    }

    public static void launchIntentForPackage$default(Context context, String str, Bundle bundle, Function1 function1, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        launchIntentForPackage(context, str, bundle, function1, function0);
    }
}
