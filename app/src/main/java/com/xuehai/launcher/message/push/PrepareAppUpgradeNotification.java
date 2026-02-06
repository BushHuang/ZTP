package com.xuehai.launcher.message.push;

import com.xuehai.launcher.common.data.entity.AppUpdateTask;

public class PrepareAppUpgradeNotification {
    private String appId;
    private String md5;
    private String packageName;
    private String taskId;
    private String url;
    private long userId;
    private int versionCode;

    public String getAppId() {
        return this.appId;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getUrl() {
        return this.url;
    }

    public long getUserId() {
        return this.userId;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public void setVersionCode(int i) {
        this.versionCode = i;
    }

    public AppUpdateTask transformAppUpdateTask() {
        AppUpdateTask appUpdateTask = new AppUpdateTask();
        appUpdateTask.setAppId(this.appId);
        appUpdateTask.setDownloadUrl(this.url);
        appUpdateTask.setPackageName(this.packageName);
        appUpdateTask.setVersionCode(this.versionCode);
        appUpdateTask.setTaskId(this.taskId);
        appUpdateTask.setMd5(this.md5);
        return appUpdateTask;
    }
}
