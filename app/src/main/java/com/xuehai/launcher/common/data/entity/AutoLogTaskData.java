package com.xuehai.launcher.common.data.entity;

import java.io.Serializable;
import java.util.List;

public class AutoLogTaskData implements Serializable {
    private static final long serialVersionUID = 7419550255928208161L;
    private int actionStepState;
    private List<AutoLogAppData> apps;
    private String dirFilePath;
    private Long id;
    private String logUrl;
    private String logZipPath;
    private long taskId;

    public int getActionStepState() {
        return this.actionStepState;
    }

    public List<AutoLogAppData> getApps() {
        return this.apps;
    }

    public String getDirFilePath() {
        return this.dirFilePath;
    }

    public Long getId() {
        return this.id;
    }

    public String getLogUrl() {
        return this.logUrl;
    }

    public String getLogZipPath() {
        return this.logZipPath;
    }

    public long getTaskId() {
        return this.taskId;
    }

    public void setActionStepState(int i) {
        this.actionStepState = i;
    }

    public void setApps(List<AutoLogAppData> list) {
        this.apps = list;
    }

    public void setDirFilePath(String str) {
        this.dirFilePath = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setLogUrl(String str) {
        this.logUrl = str;
    }

    public void setLogZipPath(String str) {
        this.logZipPath = str;
    }

    public void setTaskId(long j) {
        this.taskId = j;
    }

    public String toString() {
        return "AutoLogTaskData{id=" + this.id + ", taskId=" + this.taskId + ", apps=" + this.apps + ", actionStepState=" + this.actionStepState + ", logZipPath='" + this.logZipPath + "', logUrl='" + this.logUrl + "', dirFilePath='" + this.dirFilePath + "'}";
    }
}
