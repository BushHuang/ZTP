package com.xuehai.launcher.common.data.entity;

import java.util.List;

public class ControlDetailEntity {
    private AffectCurfewBean affectCurfew;
    private List<AffectPeriodsBean> affectPeriods;
    private List<AppsBean> apps;
    private List<FullCurfewsBean> fullCurfews;
    private List<FullPeriodsBean> fullPeriods;

    public static class AffectCurfewBean {
        private long beginTime;
        private long endTime;
        private int version;

        public long getBeginTime() {
            return this.beginTime;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public int getVersion() {
            return this.version;
        }

        public void setBeginTime(long j) {
            this.beginTime = j;
        }

        public void setEndTime(long j) {
            this.endTime = j;
        }

        public void setVersion(int i) {
            this.version = i;
        }
    }

    public static class AffectPeriodsBean {
        private long beginTime;
        private int classId;
        private long endTime;
        private int id;
        private String packageName;
        private int schoolId;
        private int status;
        private int version;

        public long getBeginTime() {
            return this.beginTime;
        }

        public int getClassId() {
            return this.classId;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public int getId() {
            return this.id;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public int getSchoolId() {
            return this.schoolId;
        }

        public int getStatus() {
            return this.status;
        }

        public int getVersion() {
            return this.version;
        }

        public void setBeginTime(long j) {
            this.beginTime = j;
        }

        public void setClassId(int i) {
            this.classId = i;
        }

        public void setEndTime(long j) {
            this.endTime = j;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public void setSchoolId(int i) {
            this.schoolId = i;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setVersion(int i) {
            this.version = i;
        }
    }

    public static class AppsBean {
        private String appId;
        private String appName;
        private boolean forceAll;
        private String iconUrl;
        private int id;
        private String packageName;
        private int type;

        public String getAppId() {
            return this.appId;
        }

        public String getAppName() {
            return this.appName;
        }

        public String getIconUrl() {
            return this.iconUrl;
        }

        public int getId() {
            return this.id;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public int getType() {
            return this.type;
        }

        public boolean isForceAll() {
            return this.forceAll;
        }

        public void setAppId(String str) {
            this.appId = str;
        }

        public void setAppName(String str) {
            this.appName = str;
        }

        public void setForceAll(boolean z) {
            this.forceAll = z;
        }

        public void setIconUrl(String str) {
            this.iconUrl = str;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public void setType(int i) {
            this.type = i;
        }
    }

    public static class FullCurfewsBean {
        private long beginTime;
        private String className;
        private long endTime;
        private long modifyTime;
        private int status;

        public long getBeginTime() {
            return this.beginTime;
        }

        public String getClassName() {
            return this.className;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public long getModifyTime() {
            return this.modifyTime;
        }

        public int getStatus() {
            return this.status;
        }

        public void setBeginTime(long j) {
            this.beginTime = j;
        }

        public void setClassName(String str) {
            this.className = str;
        }

        public void setEndTime(long j) {
            this.endTime = j;
        }

        public void setModifyTime(long j) {
            this.modifyTime = j;
        }

        public void setStatus(int i) {
            this.status = i;
        }
    }

    public static class FullPeriodsBean {
        private long beginTime;
        private int classId;
        private String className;
        private long endTime;
        private int id;
        private String packageName;
        private int schoolId;
        private int status;
        private int version;

        public long getBeginTime() {
            return this.beginTime;
        }

        public int getClassId() {
            return this.classId;
        }

        public String getClassName() {
            return this.className;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public int getId() {
            return this.id;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public int getSchoolId() {
            return this.schoolId;
        }

        public int getStatus() {
            return this.status;
        }

        public int getVersion() {
            return this.version;
        }

        public void setBeginTime(long j) {
            this.beginTime = j;
        }

        public void setClassId(int i) {
            this.classId = i;
        }

        public void setClassName(String str) {
            this.className = str;
        }

        public void setEndTime(long j) {
            this.endTime = j;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public void setSchoolId(int i) {
            this.schoolId = i;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setVersion(int i) {
            this.version = i;
        }
    }

    public AffectCurfewBean getAffectCurfew() {
        return this.affectCurfew;
    }

    public List<AffectPeriodsBean> getAffectPeriods() {
        return this.affectPeriods;
    }

    public List<AppsBean> getApps() {
        return this.apps;
    }

    public List<FullCurfewsBean> getFullCurfews() {
        return this.fullCurfews;
    }

    public List<FullPeriodsBean> getFullPeriods() {
        return this.fullPeriods;
    }

    public void setAffectCurfew(AffectCurfewBean affectCurfewBean) {
        this.affectCurfew = affectCurfewBean;
    }

    public void setAffectPeriods(List<AffectPeriodsBean> list) {
        this.affectPeriods = list;
    }

    public void setApps(List<AppsBean> list) {
        this.apps = list;
    }

    public void setFullCurfews(List<FullCurfewsBean> list) {
        this.fullCurfews = list;
    }

    public void setFullPeriods(List<FullPeriodsBean> list) {
        this.fullPeriods = list;
    }
}
