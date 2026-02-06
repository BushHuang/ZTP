package com.xuehai.launcher.common.process;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.xh.xhcore.common.util.XHFileUtil;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.AppUtil;
import com.zaze.utils.ZCommand;
import com.zaze.utils.ZStringUtil;
import java.util.HashMap;
import java.util.Map;

public class RootSysProcess {
    public static final String DIR_SYSTEM_APP = "/system/app/";
    public static final String DIR_SYSTEM_PRIV_APP = "/system/priv-app/";
    public static final String DIR_SYSTEM_SO = "/system/lib/";
    public static final String DIR_VENDOR_SO = "/vendor/lib/";
    private static final Map<String, String> ODEX_APP_MAP;
    public static final String REMOOUNT = "mount -o remount,rw /system";

    static {
        HashMap map = new HashMap();
        ODEX_APP_MAP = map;
        map.put("com.google.android.webview", "/system/app/WebViewGoogle/WebViewGoogle.apk");
    }

    public static boolean copyDir(String str, String str2) {
        MyLog.i("[Lc]::Download", " ----------  拷贝文件夹开始 ---------- ");
        MyLog.i("[Lc]::Download", ZStringUtil.format(" 拷贝文件夹(%s) 到 (%s)目录下", str, str2));
        if (!XHFileUtil.isDir(str)) {
            MyLog.w("[Lc]::Download", "请确认拷贝是一个文件夹\n----------  拷贝文件夹失败 ---------- ");
            return false;
        }
        ZCommand.CommandResult commandResultExecRootCmdForRes = ZCommand.execRootCmdForRes(new String[]{"mount -o remount,rw /system", "chmod -R 755 " + str, "rm -r " + str2, ZStringUtil.format("cp -r %s %s", str, str2), "chmod -R 755 " + str2});
        if (ZCommand.isSuccess(commandResultExecRootCmdForRes)) {
            MyLog.i("[Lc]::Download", " ----------  拷贝文件夹成功 ---------- ");
            return true;
        }
        MyLog.w("[Lc]::Download", commandResultExecRootCmdForRes.errorMsg + "\n----------  拷贝文件夹失败 ---------- ");
        return false;
    }

    public static boolean copyFile(String str, String str2) {
        MyLog.i("[Lc]::Download", " ----------  拷贝文件开始 ---------- ");
        MyLog.i("[Lc]::Download", ZStringUtil.format(" 拷贝文件(%s) 到 (%s)", str, str2));
        if (!XHFileUtil.isFile(str)) {
            MyLog.w("[Lc]::Download", "请确认拷贝是一个文件\n----------  拷贝文件夹失败 ---------- ");
            return false;
        }
        ZCommand.CommandResult commandResultExecRootCmdForRes = ZCommand.execRootCmdForRes(new String[]{"mount -o remount,rw /system", "chmod 755 " + str, ZStringUtil.format("cp -rfp %s %s", str, str2), "chmod 755 " + str2});
        if (ZCommand.isSuccess(commandResultExecRootCmdForRes)) {
            MyLog.i("[Lc]::Download", " ----------  拷贝文件成功 ---------- ");
            return true;
        }
        MyLog.w("[Lc]::Download", commandResultExecRootCmdForRes.errorMsg + "\n----------  拷贝文件失败 ---------- ");
        return false;
    }

    public static boolean deleteSysFile(String str) {
        if (TextUtils.isEmpty(str) || !XHFileUtil.isFileExists(str)) {
            return false;
        }
        if (!ZCommand.isRoot()) {
            MyLog.e("[Lc]::Debug", "设备未root, 无法删除系统文件 : " + str);
            return false;
        }
        MyLog.i("[Lc]::App", "准备删除文件 : " + str);
        ZCommand.CommandResult commandResultExecRootCmdForRes = ZCommand.execRootCmdForRes(new String[]{"mount -o remount,rw /system", "chmod 755 " + str, "rm -r " + str});
        if (!ZCommand.isSuccess(commandResultExecRootCmdForRes)) {
            MyLog.w("[Lc]::App", ZStringUtil.format("删除文件失败(%s) : %s", commandResultExecRootCmdForRes.errorMsg, str));
            return false;
        }
        MyLog.i("[Lc]::App", "删除文件成功 : " + str);
        return true;
    }

    public static boolean installSystemApp(Context context, String str, String str2) {
        PackageInfo packageArchiveInfo;
        boolean zCopyFile = false;
        if (XHFileUtil.isFileExists(str)) {
            MyLog.i("[Lc]::Download", "----------  清除目录下相同包名文件 ---------- ");
            for (String str3 : ZCommand.execRootCmdForRes("ls /system/app/*.apk").successList) {
                if (XHFileUtil.isFileExists(str3)) {
                    try {
                        packageArchiveInfo = AppUtil.getPackageArchiveInfo(context, str3);
                    } catch (Throwable unused) {
                        packageArchiveInfo = null;
                    }
                    if (packageArchiveInfo != null && XHStringUtil.equalsIgnoreCase(str2, packageArchiveInfo.packageName)) {
                        MyLog.i("[Lc]::App", ZStringUtil.format("正在应用卸载%s(%s)", str3, str2));
                        deleteSysFile(str3);
                    }
                }
            }
            String str4 = "/system/app/" + str2 + ".apk";
            if (ODEX_APP_MAP.containsKey(str2)) {
                MyLog.i("[Lc]::Download", "----------  是特殊应用，特殊处理拷贝路径 ---------- ");
                str4 = ODEX_APP_MAP.get(str2);
            }
            MyLog.i("[Lc]::Download", "----------  拷贝apk ---------- ");
            zCopyFile = copyFile(str, str4);
            if (zCopyFile) {
                MyLog.i("[Lc]::Download", "更新成功！");
            } else {
                MyLog.w("[Lc]::Download", "更新失败！");
            }
        }
        return zCopyFile;
    }

    public static boolean unInstallSystemApp(Context context, String str) {
        if (ZCommand.isRoot()) {
            MyLog.i("[Lc]::App", ZStringUtil.format("开始删除系统应用 ：%s", str));
            ApplicationInfo applicationInfo = AppUtil.getApplicationInfo(context, str);
            if (applicationInfo != null) {
                return deleteSysFile(applicationInfo.sourceDir);
            }
        }
        return false;
    }
}
