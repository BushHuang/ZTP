package com.xuehai.launcher.common.data.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class HotfixLocalInfos {
    private List<ApplicationsBean> applications;
    private List<Integer> classIds;
    private int schoolId;
    private long userId;
    private int userType;

    @SerializedName("changeVersion")
    private long version;

    public static class ApplicationsBean {
        private String packageName;
        private int version;

        public String getPackageName() {
            return this.packageName;
        }

        public int getVersion() {
            return this.version;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public void setVersion(int i) {
            this.version = i;
        }
    }

    public List<ApplicationsBean> getApplications() {
        return this.applications;
    }

    public List<Integer> getClassIds() {
        return this.classIds;
    }

    public int getSchoolId() {
        return this.schoolId;
    }

    public long getUserId() {
        return this.userId;
    }

    public int getUserType() {
        return this.userType;
    }

    public long getVersion() {
        return this.version;
    }

    public void setApplications(List<ApplicationsBean> list) {
        this.applications = list;
    }

    public void setClassIds(List<Integer> list) {
        this.classIds = list;
    }

    public void setSchoolId(int i) {
        this.schoolId = i;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public void setUserType(int i) {
        this.userType = i;
    }

    public void setVersion(long j) {
        this.version = j;
    }
}
