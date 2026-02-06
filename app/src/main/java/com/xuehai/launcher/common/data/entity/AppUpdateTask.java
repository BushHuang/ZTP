package com.xuehai.launcher.common.data.entity;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.zaze.utils.AppUtil;
import com.zaze.utils.ZStringUtil;
import java.util.Locale;

public class AppUpdateTask {
    private String appId;
    private String appName;
    private String downloadUrl;
    private long finishTime;
    private Long id;
    private boolean markFirstDownLoad;
    private String md5;
    private boolean needUpdate;
    private int oldVersionCode;
    private String packageName;
    private int programType;
    private String savePath;
    private int status;
    private String taskId;
    private int times;
    private int type;
    private int updateLevel;
    private int updateType;
    private int versionCode;
    private String versionName;

    public AppUpdateTask() {
    }

    public AppUpdateTask(AppInfo appInfo) {
        initAppInfo(appInfo);
    }

    public AppUpdateTask(Long l, String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, boolean z, String str8, long j, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z2) {
        this.id = l;
        this.appId = str;
        this.taskId = str2;
        this.packageName = str3;
        this.appName = str4;
        this.versionName = str5;
        this.versionCode = i;
        this.downloadUrl = str6;
        this.md5 = str7;
        this.needUpdate = z;
        this.savePath = str8;
        this.finishTime = j;
        this.times = i2;
        this.oldVersionCode = i3;
        this.programType = i4;
        this.type = i5;
        this.updateType = i6;
        this.updateLevel = i7;
        this.status = i8;
        this.markFirstDownLoad = z2;
    }

    private String createAppSavePath(String str, int i) {
        return ZStringUtil.format("%s/%d/%s.apk", createAppSaveDir(str), Integer.valueOf(i), str);
    }

    public static String getAppSaveDir(String str) {
        return ZStringUtil.format("%s/%s", FilePath.DOWNLOAD_APP_DIR, str);
    }

    public boolean checkNeedUpdate() {
        PackageInfo packageInfo = ApplicationUtil.getPackageInfo(this.packageName);
        String str = String.format(Locale.getDefault(), "%s(%s|%d)", this.appName, this.packageName, Integer.valueOf(this.versionCode));
        if (packageInfo == null || packageInfo.applicationInfo == null) {
            MyLog.i("[Lc]::App", str + "应用不存在, 需要更新!");
            setUpdateType(1);
            setOldVersionCode(-1);
        } else {
            int i = packageInfo.versionCode;
            int i2 = this.versionCode;
            if (i2 == i) {
                MyLog.i("[Lc]::App", str + " 更新版本和本地版本相同, 不需要更新!");
                setStatus(101);
                return false;
            }
            if (i2 > i) {
                MyLog.i("[Lc]::App", str + " 更新版本大于本地版本, 需要更新!");
                setUpdateType(2);
            } else {
                if (!(!(this.programType == 2) && ModelFactory.getSystemModel().getSysAuthority().getSupportAppRollback())) {
                    MyLog.i("[Lc]::App", str + " 更新版本小于本地版本, 版本不支持回退, 不更新!");
                    setStatus(101);
                    return false;
                }
                MyLog.i("[Lc]::App", str + " 更新版本小于本地版本, 需要版本回退!");
                setUpdateType(2);
            }
            setOldVersionCode(this.versionCode);
        }
        return true;
    }

    public String createAppSaveDir(String str) {
        return getAppSaveDir(str);
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getDownloadUrl() {
        return ZStringUtil.parseString(this.downloadUrl);
    }

    public long getFinishTime() {
        return this.finishTime;
    }

    public Long getId() {
        return this.id;
    }

    public boolean getMarkFirstDownLoad() {
        return this.markFirstDownLoad;
    }

    public String getMd5() {
        return this.md5;
    }

    public boolean getNeedUpdate() {
        return this.needUpdate;
    }

    public int getOldVersionCode() {
        return this.oldVersionCode;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getProgramType() {
        return this.programType;
    }

    public String getSavePath() {
        return createAppSavePath(this.packageName, this.versionCode);
    }

    public int getStatus() {
        return this.status;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public int getTimes() {
        return this.times;
    }

    public int getType() {
        return this.type;
    }

    public int getUpdateLevel() {
        return this.updateLevel;
    }

    public int getUpdateType() {
        return this.updateType;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public void initAppInfo(AppInfo appInfo) {
        if (appInfo != null) {
            setAppId(appInfo.getAppId());
            setTaskId(appInfo.getTaskId());
            setAppName(appInfo.getShowAppName());
            setPackageName(appInfo.getPackageName());
            setOldVersionCode(getVersionCode());
            setVersionCode(appInfo.getVersionCode());
            setVersionName(appInfo.getVersionName());
            setDownloadUrl(appInfo.getDownloadUrl());
            setMd5(appInfo.getMd5());
            setNeedUpdate(appInfo.getNeedUpdate());
            setType(appInfo.getType());
            setProgramType(appInfo.getProgramType());
            setUpdateLevel(appInfo.getUpdateLevel());
            setMarkFirstDownLoad(appInfo.isMarkFirstDownLoad());
        }
    }

    public boolean isDeleteTask() {
        return 1 == this.type;
    }

    public boolean isFinish() {
        return this.status == 101;
    }

    public boolean isMarkFirstDownLoad() {
        return this.markFirstDownLoad;
    }

    public boolean isNeedUpdate() {
        return this.needUpdate;
    }

    public boolean isRemoteTask() {
        return !TextUtils.isEmpty(this.taskId);
    }

    public boolean isUpdateTask() {
        return this.type == 0;
    }

    public AppUpdateTask preTaskStatus() {
        int appVersionCode = AppUtil.getAppVersionCode(BaseApplication.INSTANCE.getInstance(), this.packageName);
        int i = this.type;
        if (i == 0) {
            int i2 = this.versionCode;
            if (appVersionCode > i2) {
                if (ModelFactory.getSystemModel().getSysAuthority().getSupportAppRollback()) {
                    setStatus(1);
                } else {
                    setStatus(101);
                }
            } else if (appVersionCode < i2) {
                setStatus(1);
            } else if (this.status != 101) {
                setStatus(0);
            }
        } else if (i == 1) {
            int i3 = this.versionCode;
            if (appVersionCode == i3) {
                setStatus(1);
            } else if (this.oldVersionCode != i3) {
                setStatus(0);
            }
        }
        return this;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setFinishTime(long j) {
        this.finishTime = j;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setMarkFirstDownLoad(boolean z) {
        this.markFirstDownLoad = z;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setNeedUpdate(boolean z) {
        this.needUpdate = z;
    }

    public void setOldVersionCode(int i) {
        this.oldVersionCode = i;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setProgramType(int i) {
        this.programType = i;
    }

    public void setSavePath(String str) {
        this.savePath = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setTimes(int i) {
        this.times = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUpdateLevel(int i) {
        this.updateLevel = i;
    }

    public void setUpdateType(int i) {
        this.updateType = i;
    }

    public void setVersionCode(int i) {
        this.versionCode = i;
    }

    public void setVersionName(String str) {
        this.versionName = str;
    }
}
