package com.xuehai.launcher.data.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import com.xh.xhcore.common.util.XHAppUtil;
import com.xh.xhcore.common.util.XhSecretKeyUtils;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.crash.CrashLevelManager;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.common.ext.XXPermissionsExtKt;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.sdk.proxy.RestrictionPolicyProxy;
import com.xuehai.launcher.common.util.DeviceModelUtil;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZCommand;
import com.zaze.utils.task.Task;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u000bH\u0007J\u0006\u0010\u0011\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0004J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0004H\u0007J\u0006\u0010\u0018\u001a\u00020\u000bJ\u0006\u0010\u0019\u001a\u00020\u000bJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0007J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0004H\u0007J\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"H\u0007J\b\u0010#\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/data/util/LauncherUtil;", "", "()V", "TAG", "", "defaultInputMethod", "getDefaultInputMethod", "()Ljava/lang/String;", "defaultInputMethod$delegate", "Lkotlin/Lazy;", "clearCacheData", "", "clearDataAndExit", "closeOtherProcess", "context", "Landroid/content/Context;", "ensureInputMethodWorks", "exitNormally", "getFileLength", "", "file", "Ljava/io/File;", "filePath", "getWildcardFileLength", "initDefInputMethod", "initInputMethod", "isOptionalMethod", "", "curImePkgName", "isUserTypeMatched", "setDefInputMethod", "imePackageName", "setScreenCloseTime", "timeMillis", "", "setSystemDefaultInputMethod", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LauncherUtil {
    private static final String TAG = "LauncherUtil";
    public static final LauncherUtil INSTANCE = new LauncherUtil();

    private static final Lazy defaultInputMethod = LazyKt.lazy(new Function0<String>() {
        @Override
        public final String invoke() {
            return DeviceSupportCompat.INSTANCE.isSamSungV3SupportDevice() ? DeviceModelUtil.isSMP200() ? "com.sec.android.inputmethod" : "com.samsung.android.honeyboard" : DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice() ? "com.huawei.ohos.inputmethod" : "";
        }
    });

    private LauncherUtil() {
    }

    @JvmStatic
    public static final void ensureInputMethodWorks() {
        InputMethodInfo inputMethodInfo;
        String defaultInputMethodPkgName = InputMethodUtil.getDefaultInputMethodPkgName(BaseApplication.INSTANCE.getInstance());
        if (defaultInputMethodPkgName == null) {
            if (INSTANCE.getDefaultInputMethod().length() > 0) {
                MyLog.w("[Lc]::", "当前系统未获取到输入法，尝试恢复系统输入法");
                setSystemDefaultInputMethod();
                return;
            }
            return;
        }
        Object systemService = BaseApplication.INSTANCE.getInstance().getSystemService("input_method");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        }
        List<InputMethodInfo> inputMethodList = ((InputMethodManager) systemService).getInputMethodList();
        Intrinsics.checkNotNullExpressionValue(inputMethodList, "BaseApplication.getInsta…         .inputMethodList");
        ListIterator<InputMethodInfo> listIterator = inputMethodList.listIterator(inputMethodList.size());
        while (true) {
            inputMethodInfo = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            InputMethodInfo inputMethodInfoPrevious = listIterator.previous();
            String id = inputMethodInfoPrevious.getId();
            Intrinsics.checkNotNullExpressionValue(id, "it.id");
            if (StringsKt.contains$default((CharSequence) id, (CharSequence) defaultInputMethodPkgName, false, 2, (Object) null)) {
                inputMethodInfo = inputMethodInfoPrevious;
                break;
            }
        }
        InputMethodInfo inputMethodInfo2 = inputMethodInfo;
        if (inputMethodInfo2 == null || !INSTANCE.isOptionalMethod(defaultInputMethodPkgName)) {
            if (INSTANCE.getDefaultInputMethod().length() > 0) {
                MyLog.w("[Lc]::", "当前系统输入法不在安装列表，尝试恢复系统输入法");
                setSystemDefaultInputMethod();
                return;
            }
        }
        MyLog.w("[Lc]::", "当前系统输入法: " + inputMethodInfo2 + " default: " + INSTANCE.getDefaultInputMethod());
    }

    @JvmStatic
    public static final long getWildcardFileLength(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        long fileLength = 0;
        if (StringsKt.contains$default((CharSequence) filePath, (CharSequence) "*", false, 2, (Object) null)) {
            List<String> list = ZCommand.execCmdForRes("ls -d " + filePath).successList;
            if (list != null) {
                for (String str : list) {
                    LauncherUtil launcherUtil = INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(str, "subFilePath");
                    fileLength += launcherUtil.getFileLength(str);
                }
            }
        }
        return fileLength;
    }

    private final boolean isOptionalMethod(String curImePkgName) {
        return ((getDefaultInputMethod().length() > 0) && Intrinsics.areEqual(getDefaultInputMethod(), curImePkgName)) || Intrinsics.areEqual("com.xh.ime", curImePkgName);
    }

    @JvmStatic
    public static final boolean isUserTypeMatched() {
        MyLog.i("[Lc]::App", "检查 客户端类型和账号类型是否匹配");
        String packageName = BaseApplication.INSTANCE.getInstance().getPackageName();
        boolean zEquals = Intrinsics.areEqual(packageName, "com.xh.zhitongyuntv") ? true : SessionData.getUserType() == 1 ? TextUtils.equals(packageName, "com.xh.zhitongyunstu") : TextUtils.equals(packageName, "com.xh.zhitongyuntch");
        MyLog.i("[Lc]::App", "客户端类型 : " + ClientConfig.INSTANCE.getClientName() + '/' + packageName);
        StringBuilder sb = new StringBuilder();
        sb.append("账号类型 : ");
        sb.append(SessionData.getUserTypeName());
        MyLog.i("[Lc]::App", sb.toString());
        if (zEquals) {
            MyLog.i("[Lc]::App", "客户端类型和账号类型匹配");
            return true;
        }
        MyLog.w("[Lc]::App", " 客户端类型和账号类型不匹配, 不更新");
        return false;
    }

    @JvmStatic
    public static final boolean setDefInputMethod(String imePackageName) {
        Intrinsics.checkNotNullParameter(imePackageName, "imePackageName");
        if (ClientConfig.INSTANCE.isTeacherClient()) {
            return false;
        }
        Object systemService = BaseApplication.INSTANCE.getInstance().getSystemService("input_method");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        }
        List<InputMethodInfo> inputMethodList = ((InputMethodManager) systemService).getInputMethodList();
        List<InputMethodInfo> list = inputMethodList;
        if (list == null || list.isEmpty()) {
            if (INSTANCE.getDefaultInputMethod().length() > 0) {
                MyLog.w("[Lc]::", "当前系统未获取到输入法，可能被禁用，尝试启动默认输入法");
                PolicyManager.getApplicationPolicyProxy().setEnableApplication(INSTANCE.getDefaultInputMethod());
                return false;
            }
        }
        String str = imePackageName;
        InputMethodInfo inputMethodInfo = null;
        if (TextUtils.equals(str, "com.xh.ime")) {
            try {
                Result.Companion companion = Result.INSTANCE;
                PackageInfo packageInfo = BaseApplication.INSTANCE.getInstance().getPackageManager().getPackageInfo(imePackageName, 4096);
                if (packageInfo != null) {
                    Intrinsics.checkNotNullExpressionValue(packageInfo, "packageInfo");
                    ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
                    String[] strArr = packageInfo.requestedPermissions;
                    Intrinsics.checkNotNullExpressionValue(strArr, "packageInfo.requestedPermissions");
                    applicationPolicyProxy.applyRuntimePermissions(imePackageName, CollectionsKt.listOf(Arrays.copyOf(strArr, strArr.length)));
                } else {
                    packageInfo = null;
                }
                Result.m1512constructorimpl(packageInfo);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m1512constructorimpl(ResultKt.createFailure(th));
            }
        }
        Intrinsics.checkNotNullExpressionValue(inputMethodList, "methodList");
        ListIterator<InputMethodInfo> listIterator = inputMethodList.listIterator(inputMethodList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            InputMethodInfo inputMethodInfoPrevious = listIterator.previous();
            String id = inputMethodInfoPrevious.getId();
            Intrinsics.checkNotNullExpressionValue(id, "it.id");
            if (StringsKt.contains$default((CharSequence) id, (CharSequence) str, false, 2, (Object) null)) {
                inputMethodInfo = inputMethodInfoPrevious;
                break;
            }
        }
        InputMethodInfo inputMethodInfo2 = inputMethodInfo;
        if (inputMethodInfo2 == null) {
            MyLog.w("[Lc]::", "强制切换的输入法不在可用输入法列表中: " + imePackageName);
            return false;
        }
        MyLog.i("[Lc]::", "强制切换到输入法: " + inputMethodInfo2);
        RestrictionPolicyProxy restrictionPolicyProxy = PolicyManager.getRestrictionPolicyProxy();
        String id2 = inputMethodInfo2.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "forceIme.id");
        boolean inputMethod = restrictionPolicyProxy.setInputMethod(id2);
        if (inputMethod && ClientConfig.is2B()) {
            if ((INSTANCE.getDefaultInputMethod().length() > 0) && !Intrinsics.areEqual(INSTANCE.getDefaultInputMethod(), imePackageName)) {
                PolicyManager.getApplicationPolicyProxy().setDisableApplication(INSTANCE.getDefaultInputMethod());
            }
        }
        return inputMethod;
    }

    @JvmStatic
    public static final void setScreenCloseTime(int timeMillis) {
    }

    @JvmStatic
    public static final void setSystemDefaultInputMethod() {
        if (setDefInputMethod(INSTANCE.getDefaultInputMethod())) {
            return;
        }
        PolicyManager.getApplicationPolicyProxy().setEnableApplication(INSTANCE.getDefaultInputMethod());
        setDefInputMethod(INSTANCE.getDefaultInputMethod());
    }

    public final void clearCacheData() {
        ProviderUtil.exit();
        ModelFactory.getMessageModel().backupLocalMessageReadStatus();
        String packageName = ClientConfig.INSTANCE.getPackageName();
        ApplicationManager.clearAppFileData(packageName);
        ApplicationManager.clearAppDbData(packageName);
        FileUtil.deleteFile(FileUtil.getSDCardRoot() + "/Download");
        String str = FilePath.ZIP_DIR;
        Intrinsics.checkNotNullExpressionValue(str, "ZIP_DIR");
        FileUtil.deleteFile(str);
        String str2 = FilePath.LOG_DIR_CACHE;
        Intrinsics.checkNotNullExpressionValue(str2, "LOG_DIR_CACHE");
        FileUtil.deleteFile(str2);
        String str3 = FilePath.THIRD_PARTY_DIR;
        Intrinsics.checkNotNullExpressionValue(str3, "THIRD_PARTY_DIR");
        FileUtil.deleteFile(str3);
        String str4 = FilePath.CONFIG_DIR + File.separator + Configuration.getEnvironmentMode() + File.separator + SessionData.getSchoolId();
        FileUtil.deleteFileByCmd(str4 + File.separator + "XMConfig*");
        FileUtil.deleteFileByCmd(str4 + File.separator + "mmkv/XMConfig*");
    }

    public final void clearDataAndExit() {
        MyLog.i("LauncherUtil", "清除数据并退出");
        Task.clear();
        DownloadManager.stopAllAndClose();
        String str = FilePath.DOWNLOAD_DIR;
        Intrinsics.checkNotNullExpressionValue(str, "DOWNLOAD_DIR");
        FileUtil.deleteFile(str);
        MyLog.i("LauncherUtil", "准备清除缓存数据，clearCacheData()");
        clearCacheData();
        FileUtil.deleteFile("/data/data/" + ClientConfig.INSTANCE.getPackageName());
        XhSecretKeyUtils.deleteSecretFile();
        MyLog.i("LauncherUtil", "清除完数据后，准备退出应用进程");
        XHAppUtil.killAllProcess();
        try {
            Result.Companion companion = Result.INSTANCE;
            MyLog.i("LauncherUtil", "清除完数据后，clearApplicationUserData");
            XXPermissionsExtKt.clearApplicationUserData(BaseApplication.INSTANCE.getInstance());
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void closeOtherProcess(Context context) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            Object systemService = context.getSystemService("activity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Intrinsics.checkNotNullExpressionValue(runningAppProcesses, "runningAppProcesses");
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (Process.myPid() != runningAppProcessInfo.pid) {
                        Process.killProcess(runningAppProcessInfo.pid);
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1512constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void exitNormally() {
        CrashLevelManager.INSTANCE.markStartupNormally();
        XHAppUtil.killAllProcess();
    }

    public final String getDefaultInputMethod() {
        return (String) defaultInputMethod.getValue();
    }

    public final long getFileLength(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        long fileLength = 0;
        if (file.exists()) {
            if (!file.isDirectory()) {
                return file.length();
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    LauncherUtil launcherUtil = INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(file2, "it");
                    fileLength += launcherUtil.getFileLength(file2);
                }
            }
        }
        return fileLength;
    }

    public final long getFileLength(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return getFileLength(new File(filePath));
    }

    public final void initDefInputMethod() {
        ensureInputMethodWorks();
    }

    public final void initInputMethod() {
        setDefInputMethod("com.xh.ime");
    }
}
