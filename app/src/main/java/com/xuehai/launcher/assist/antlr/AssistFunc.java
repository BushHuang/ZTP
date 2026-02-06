package com.xuehai.launcher.assist.antlr;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.text.TextUtils;
import com.xh.xhcore.common.util.XHFileUtil;
import com.xuehai.launcher.assist.AssistInstruction;
import com.xuehai.launcher.assist.AssistService;
import com.xuehai.launcher.assist.antlr.bean.NetworkInfo;
import com.xuehai.launcher.assist.antlr.bean.SystemConfig;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.AssistTaskResult;
import com.xuehai.launcher.common.download.DownloadCallback;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.RequestHelper;
import com.xuehai.launcher.common.http.UploadHelper;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.zaze.utils.DeviceUtil;
import com.zaze.utils.DisplayUtil;
import com.zaze.utils.EncryptionUtil;
import com.zaze.utils.FileUtil;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.NetUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZCommand;
import com.zaze.utils.ZipUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\bJ\u0016\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006J\u0016\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0006J\u000e\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006J\u0006\u0010\u001b\u001a\u00020\u0006J\u0006\u0010\u001c\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0006J\u000e\u0010\u001e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006J\u0016\u0010\u001f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006J\u000e\u0010!\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u0006J\u0016\u0010#\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006J\u0006\u0010%\u001a\u00020\u0006J\u000e\u0010&\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006J\u0018\u0010'\u001a\u00020\u00142\b\u0010(\u001a\u0004\u0018\u00010\u00062\u0006\u0010)\u001a\u00020\"J \u0010*\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010+\u001a\u00020\"2\u0006\u0010)\u001a\u00020\"J\u000e\u0010,\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0006J\u0006\u0010-\u001a\u00020\u0006R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/xuehai/launcher/assist/antlr/AssistFunc;", "", "assistInstruction", "Lcom/xuehai/launcher/assist/AssistInstruction;", "(Lcom/xuehai/launcher/assist/AssistInstruction;)V", "checkNetwork", "", "clearAppData", "", "packageName", "clearFirewall", "downloadFile", "url", "savePath", "dumpAppUsageEvents", "startTimeMills", "endTimeMillis", "executeCmd", "cmd", "exit", "", "getAppInfo", "getFileLength", "", "filePath", "getFileTree", "dir", "getInstallAppList", "getSystemConfig", "installAppOffline", "installAppOnline", "notifyAppLogService", "action", "probe", "", "renameFile", "newFileName", "test", "unInstallApp", "upAssistResult", "content", "result", "upFileAssistResult", "fileType", "uploadFile", "uploadLocationInfo", "module-assist_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AssistFunc {
    private final AssistInstruction assistInstruction;

    public AssistFunc(AssistInstruction assistInstruction) {
        this.assistInstruction = assistInstruction;
    }

    public final String checkNetwork() {
        MyLog.i("[Lc]::Assist", "检测网络");
        XhApplication xhApplication = XhApplication.getInstance();
        Intrinsics.checkNotNullExpressionValue(xhApplication, "getInstance()");
        NetworkInfo networkInfo = new NetworkInfo();
        XhApplication xhApplication2 = xhApplication;
        WifiInfo connectionInfo = NetUtil.getConnectionInfo(xhApplication2);
        networkInfo.setSsid(connectionInfo.getSSID());
        networkInfo.setStatus(connectionInfo.getRssi());
        networkInfo.setIp(NetUtil.getIpAddress(xhApplication2));
        networkInfo.setDns(NetUtil.getDNS(xhApplication2));
        networkInfo.setGateWay(NetUtil.getGateway(xhApplication2));
        networkInfo.setNetworkType(NetUtil.getNetwork(XhApplication.getInstance()));
        networkInfo.setWlanMacAddress(XhApplication.getInstance().getMacAddress());
        String strObjToJson = JsonUtil.objToJson(networkInfo);
        Intrinsics.checkNotNullExpressionValue(strObjToJson, "objToJson(networkInfo)");
        return strObjToJson;
    }

    public final boolean clearAppData(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Intrinsics.areEqual(XhApplication.getInstance().getPackageName(), packageName)) {
            return false;
        }
        ApplicationManager.clearAllData(packageName);
        return true;
    }

    public final boolean clearFirewall() {
        MyLog.i("[Lc]::Assist", "清除防火墙");
        PolicyManager.getFirewallPolicyProxy().cleanAppRules();
        PolicyManager.getFirewallPolicyProxy().cleanDomainRules();
        return true;
    }

    public final boolean downloadFile(String url, String savePath) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        if (XHFileUtil.isFileExists(savePath)) {
            str = savePath + ".xhtmp";
            FileUtil.deleteFile(str);
        } else {
            str = savePath;
        }
        final String str2 = "downloadFile(" + url + ", " + savePath + "):" + str;
        DownloadManager.INSTANCE.download(url, str, null, new DownloadCallback() {
            @Override
            public void onFailed(int id, int code, String s, String savePath2) {
                Intrinsics.checkNotNullParameter(savePath2, "savePath");
                AssistFunc.this.upAssistResult(str2, 2);
            }

            @Override
            public void onProgress(int id, double fileTotalSize, double fileDownSize, String s) {
            }

            @Override
            public void onStart(int id) {
            }

            @Override
            public void onSuccess(int id, String s, String savePath2) {
                Intrinsics.checkNotNullParameter(savePath2, "savePath");
                AssistFunc.this.upAssistResult(str2, 1);
            }
        });
        return true;
    }

    public final String dumpAppUsageEvents(String startTimeMills, String endTimeMillis) {
        Intrinsics.checkNotNullParameter(startTimeMills, "startTimeMills");
        Intrinsics.checkNotNullParameter(endTimeMillis, "endTimeMillis");
        try {
            ModelFactory.getMdmModel().dumpAppUsageEventsSnapshot(Long.parseLong(startTimeMills), Long.parseLong(endTimeMillis));
            return "OK";
        } catch (Throwable th) {
            th.getMessage();
            return "OK";
        }
    }

    public final String executeCmd(String cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        MyLog.i("[Lc]::Assist", "执行shell命令: " + cmd);
        ZCommand.CommandResult commandResultExecCmdForRes = ZCommand.execCmdForRes(cmd);
        if (ZCommand.isSuccess(commandResultExecCmdForRes)) {
            String strObjToJson = JsonUtil.objToJson(commandResultExecCmdForRes.successList);
            Intrinsics.checkNotNullExpressionValue(strObjToJson, "{\n            JsonUtil.o…lt.successList)\n        }");
            return strObjToJson;
        }
        String str = commandResultExecCmdForRes.errorMsg;
        Intrinsics.checkNotNullExpressionValue(str, "{\n            result.errorMsg\n        }");
        return str;
    }

    public final void exit() {
        MyLog.i("[Lc]::Assist", "退出");
        XhApplication xhApplication = XhApplication.getInstance();
        xhApplication.startService(new Intent(xhApplication, (Class<?>) AssistService.class).setAction("QUIT"));
    }

    public final String getAppInfo(String packageName) throws JSONException {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        JSONObject jSONObject = new JSONObject();
        AppShortcut appShortcut = ApplicationManager.getAppShortcut(packageName);
        Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(packageName)");
        if (appShortcut.isInstalled()) {
            String appName = appShortcut.getAppName();
            if (appName == null) {
                appName = packageName;
            }
            jSONObject.put("appName", appName);
            jSONObject.put("packageName", packageName);
            jSONObject.put("sourceDir", appShortcut.getSourceDir());
            jSONObject.put("versionName", appShortcut.getVersionName());
            jSONObject.put("versionCode", appShortcut.getVersionCode());
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObj.toString()");
        return string;
    }

    public final long getFileLength(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return LauncherUtil.INSTANCE.getFileLength(filePath);
    }

    public final String getFileTree(String dir) throws JSONException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        File file = new File(dir);
        if (!file.isDirectory()) {
            return "这是一个文件不是目录";
        }
        JSONArray jSONArray = new JSONArray();
        File[] fileArrListFiles = file.listFiles();
        Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "fileList");
        for (File file2 : fileArrListFiles) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", file2.getName());
                jSONObject.put("isFile", file2.isFile());
                jSONObject.put("length", file2.length());
                jSONArray.put(jSONObject);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonArray.toString()");
        return string;
    }

    public final String getInstallAppList() throws JSONException {
        List<PackageInfo> installedPackages = ApplicationUtil.getInstalledPackages(0);
        JSONArray jSONArray = new JSONArray();
        for (PackageInfo packageInfo : installedPackages) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("packageName", packageInfo.packageName);
            jSONObject.put("appName", ApplicationManager.getAppNameHasDefault(packageInfo.packageName, ""));
            jSONObject.put("versionName", packageInfo.versionName);
            jSONObject.put("versionCode", packageInfo.versionCode);
            jSONArray.put(jSONObject);
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonArray.toString()");
        return string;
    }

    public final String getSystemConfig() {
        MyLog.i("[Lc]::Assist", "系统配置信息");
        SystemConfig systemConfig = new SystemConfig();
        systemConfig.setSystemVersion(Build.VERSION.RELEASE);
        systemConfig.setModel(Build.MODEL);
        systemConfig.setAndroidSDK(Build.VERSION.SDK_INT);
        systemConfig.setBootloader(Build.BOOTLOADER);
        systemConfig.setManufacturer(Build.MANUFACTURER);
        systemConfig.setFingerprint(Build.FINGERPRINT);
        systemConfig.setDisplay(Build.DISPLAY);
        XhApplication xhApplication = XhApplication.getInstance();
        Intrinsics.checkNotNullExpressionValue(xhApplication, "getInstance()");
        systemConfig.setVmMaxMemory(DeviceUtil.getDeviceMemory(xhApplication).totalMem);
        systemConfig.setMachineCode(XhApplication.getInstance().getDeviceId());
        systemConfig.setWlanMacAddress(XhApplication.getInstance().getMacAddress());
        DisplayUtil.DisplayProfile displayProfile = DisplayUtil.INSTANCE.getDisplayProfile();
        StringBuilder sb = new StringBuilder();
        sb.append(displayProfile.getRealWidthPixels());
        sb.append('x');
        sb.append(displayProfile.getRealHeightPixels());
        systemConfig.setScreenPixels(sb.toString());
        systemConfig.setScreenDensity(displayProfile.getDensity());
        systemConfig.setSdcardTotalSpace(DeviceUtil.getSdTotalSpace());
        systemConfig.setSdcardFreeSpace(DeviceUtil.getSdFreeSpace());
        String strObjToJson = JsonUtil.objToJson(systemConfig);
        Intrinsics.checkNotNullExpressionValue(strObjToJson, "objToJson(systemConfig)");
        return strObjToJson;
    }

    public final boolean installAppOffline(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        MyLog.i("[Lc]::Assist", "离线安装应用 : " + filePath);
        return PolicyManager.getApplicationPolicyProxy().installApplication(filePath);
    }

    public final boolean installAppOnline(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        MyLog.i("[Lc]::Assist", "在线安装应用 ： " + url);
        final String str = FilePath.DOWNLOAD_APP_DIR + "/assist/" + EncryptionUtil.getMD5(url) + ".apk";
        FileUtil.deleteFile(str);
        final String str2 = "installAppOnline(" + url + "):" + str;
        DownloadManager.INSTANCE.download(url, str, null, new DownloadCallback() {
            @Override
            public void onFailed(int id, int code, String s, String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                this.upAssistResult(str2, 2);
            }

            @Override
            public void onProgress(int id, double fileTotalSize, double fileDownSize, String s) {
            }

            @Override
            public void onStart(int id) {
            }

            @Override
            public void onSuccess(int id, String s, String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                if (PolicyManager.getApplicationPolicyProxy().installApplication(str)) {
                    this.upAssistResult(str2, 1);
                } else {
                    this.upAssistResult(str2, 2);
                }
            }
        });
        return true;
    }

    public final boolean notifyAppLogService(String packageName, String action) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            Intent intent = new Intent(action);
            intent.setPackage(packageName);
            XhApplication.getInstance().startService(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final int probe(final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return RequestHelper.requestWithRestful(LRequest.Builder.url$default(new LRequest.Builder(), url, null, 2, null).get().toast(false).build(), new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                AssistFunc.this.upAssistResult("probe(" + url + "):" + errorMsg + '(' + errorCode + ')', 2);
            }

            @Override
            public void onNext(String result) {
                AssistFunc.this.upAssistResult("probe(" + url + "):" + result, 1);
            }
        });
    }

    public final boolean renameFile(String filePath, String newFileName) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(newFileName, "newFileName");
        return FileUtil.rename(filePath, newFileName);
    }

    public final String test() {
        return "success";
    }

    public final boolean unInstallApp(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        MyLog.i("[Lc]::Assist", "卸载应用");
        return PolicyManager.getApplicationPolicyProxy().uninstallApplication(packageName);
    }

    public final void upAssistResult(String content, int result) {
        if (this.assistInstruction != null) {
            AssistTaskResult assistTaskResult = new AssistTaskResult();
            assistTaskResult.setAssistanceId(this.assistInstruction.getAssistId());
            assistTaskResult.setTaskId(this.assistInstruction.getTaskId());
            assistTaskResult.setResult(result);
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(content)) {
                Intrinsics.checkNotNull(content);
                arrayList.add(content);
            }
            assistTaskResult.setContent(arrayList);
            ModelFactory.getAssistModel().upAssistResult(assistTaskResult, null);
        }
    }

    public final void upFileAssistResult(String url, int fileType, int result) {
        if (this.assistInstruction != null) {
            AssistTaskResult.ResourcesBean resourcesBean = new AssistTaskResult.ResourcesBean();
            resourcesBean.setFileType(fileType);
            resourcesBean.setUrl(url);
            AssistTaskResult assistTaskResult = new AssistTaskResult();
            ArrayList arrayList = new ArrayList();
            arrayList.add(resourcesBean);
            assistTaskResult.addResources(arrayList);
            assistTaskResult.setAssistanceId(this.assistInstruction.getAssistId());
            assistTaskResult.setTaskId(this.assistInstruction.getTaskId());
            assistTaskResult.setResult(result);
            ModelFactory.getAssistModel().upAssistResult(assistTaskResult, null);
        }
    }

    public final boolean uploadFile(final String filePath) throws Throwable {
        final String str;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        MyLog.i("[Lc]::Assist", "上传文件 : " + filePath);
        File file = new File(filePath);
        if (!file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            str = FilePath.ZIP_DIR + '/' + EncryptionUtil.getMD5(filePath) + ".zip";
            if (new File(str).exists()) {
                file.delete();
            }
            FileUtil.createFileNotExists(str);
            ZipUtil.compressFile(filePath, str);
        } else {
            str = filePath;
        }
        UploadHelper.uploadFileLogService(str, new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                AssistFunc.this.upFileAssistResult(errorMsg + '(' + errorCode + ')', 3, 2);
            }

            @Override
            public void onNext(String result) {
                AssistFunc.this.upFileAssistResult(result, 3, 1);
                if (Intrinsics.areEqual(filePath, str)) {
                    return;
                }
                XHFileUtil.deleteFile(str);
            }
        });
        return true;
    }

    public final String uploadLocationInfo() {
        MyLog.i("[Lc]::Assist", "获取定位信息");
        String locationInfo = LauncherSPUtil.getLocationInfo();
        Intrinsics.checkNotNullExpressionValue(locationInfo, "getLocationInfo()");
        return locationInfo;
    }
}
