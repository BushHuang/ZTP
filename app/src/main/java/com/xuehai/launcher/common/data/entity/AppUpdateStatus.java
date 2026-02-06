package com.xuehai.launcher.common.data.entity;

public class AppUpdateStatus {
    private String appId;
    private Long id;
    private String packageName;
    private int result;
    private String taskId;
    private int uploadStatus;
    private long versionCode;

    public AppUpdateStatus() {
    }

    public AppUpdateStatus(Long l, String str, String str2, String str3, long j, int i, int i2) {
        this.id = l;
        this.taskId = str;
        this.appId = str2;
        this.packageName = str3;
        this.versionCode = j;
        this.result = i;
        this.uploadStatus = i2;
    }

    public static int getUpdateResult(int i) {
        if (i != 101) {
            return i != 201 ? 2 : 3;
        }
        return 1;
    }

    public static String getUpdateStatusDesc(int i) {
        if (i == 1) {
            return "等待下载";
        }
        if (i == 21) {
            return "安装中";
        }
        switch (i) {
            case 11:
                return "点击下载";
            case 12:
                return "开始下载";
            case 13:
                return "下载中";
            case 14:
                return "下载完成";
            case 15:
                return "下载失败";
            default:
                switch (i) {
                    case 23:
                        return "等待安装";
                    case 24:
                        return "安装失败";
                    case 25:
                        return "点击安装";
                    default:
                        return "";
                }
        }
    }

    public void fromTask(AppUpdateTask appUpdateTask) {
        setPackageName(appUpdateTask.getPackageName());
        setVersionCode(appUpdateTask.getVersionCode());
        setAppId(appUpdateTask.getAppId());
        setTaskId(appUpdateTask.getTaskId());
        setResult(getUpdateResult(appUpdateTask.getStatus()));
        int status = appUpdateTask.getStatus();
        if (status == 15 || status == 24 || status == 101 || status == 201) {
            setUploadStatus(1);
        }
    }

    public String getAppId() {
        return this.appId;
    }

    public Long getId() {
        return this.id;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getResult() {
        return this.result;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public int getUploadStatus() {
        return this.uploadStatus;
    }

    public long getVersionCode() {
        return this.versionCode;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setResult(int i) {
        this.result = i;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setUploadStatus(int i) {
        this.uploadStatus = i;
    }

    public void setVersionCode(long j) {
        this.versionCode = j;
    }
}
