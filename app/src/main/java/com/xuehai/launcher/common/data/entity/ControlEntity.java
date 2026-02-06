package com.xuehai.launcher.common.data.entity;

import java.util.List;

public class ControlEntity {
    private List<ControlAppBean> applications;
    private AuthBean auth;
    private CurfewBean curfew;
    private ForbiddenSwitch forbiddenSwitch;
    private LastModifyBean lastModify;
    private List<PeriodsBean> periods;

    public static class AuthBean {
        private static final int FORBIDDEN = 3;
        private static final int NONE = 0;
        private static final int ONLY_SWITCH = 2;
        private static final int SWITCH_AND_MODIFY = 1;
        private int status;

        public int getStatus() {
            return this.status;
        }

        public boolean isEditable() {
            return this.status == 1;
        }

        public boolean isForbidden() {
            int i = this.status;
            return i == 0 || i == 3;
        }

        public boolean isSwitchable() {
            int i = this.status;
            return i == 1 || i == 2;
        }

        public void setStatus(int i) {
            this.status = i;
        }
    }

    public static class ControlAppBean {
        private String appId;
        private String appName;
        private String iconUrl;
        private long id;
        private String packageName;
        private int type = 1;

        public String getAppId() {
            return this.appId;
        }

        public String getAppName() {
            return this.appName;
        }

        public String getIconUrl() {
            return this.iconUrl;
        }

        public long getId() {
            return this.id;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public int getType() {
            return this.type;
        }

        public boolean isPeriod() {
            return this.type == 1;
        }

        public void setAppId(String str) {
            this.appId = str;
        }

        public void setAppName(String str) {
            this.appName = str;
        }

        public void setIconUrl(String str) {
            this.iconUrl = str;
        }

        public void setId(long j) {
            this.id = j;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public void setType(int i) {
            this.type = i;
        }
    }

    public static class CurfewBean {
        private long beginTime;
        private long endTime;
        private long version;

        public static CurfewBean obtain(CurfewBean curfewBean) {
            CurfewBean curfewBean2 = new CurfewBean();
            curfewBean2.setBeginTime(curfewBean.getBeginTime());
            curfewBean2.setEndTime(curfewBean.getEndTime());
            curfewBean2.setVersion(curfewBean.getVersion());
            return curfewBean2;
        }

        public void copy(CurfewBean curfewBean) {
            if (curfewBean != null) {
                this.version = curfewBean.version;
                this.beginTime = curfewBean.beginTime;
                this.endTime = curfewBean.endTime;
            }
        }

        public long getBeginTime() {
            return this.beginTime;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public long getVersion() {
            return this.version;
        }

        public void setBeginTime(long j) {
            this.beginTime = j;
        }

        public void setEndTime(long j) {
            this.endTime = j;
        }

        public void setVersion(long j) {
            this.version = j;
        }
    }

    public static class ForbiddenSwitch {
        private int version;
        private int switchType = 1;
        private int status = 2;

        public static ForbiddenSwitch obtain(ForbiddenSwitch forbiddenSwitch) {
            ForbiddenSwitch forbiddenSwitch2 = new ForbiddenSwitch();
            forbiddenSwitch2.setStatus(forbiddenSwitch.getStatus());
            forbiddenSwitch2.setSwitchType(forbiddenSwitch.getSwitchType());
            forbiddenSwitch2.setVersion(forbiddenSwitch.getVersion());
            return forbiddenSwitch2;
        }

        public void copy(ForbiddenSwitch forbiddenSwitch) {
            if (forbiddenSwitch != null) {
                setStatus(forbiddenSwitch.getStatus());
                setSwitchType(forbiddenSwitch.getSwitchType());
                setVersion(forbiddenSwitch.getVersion());
            }
        }

        public int getStatus() {
            return this.status;
        }

        public int getSwitchType() {
            return this.switchType;
        }

        public int getVersion() {
            return this.version;
        }

        public boolean isOpen() {
            return this.status == 1;
        }

        public boolean isPeriod() {
            return this.switchType == 1;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setSwitchType(int i) {
            this.switchType = i;
        }

        public void setVersion(int i) {
            this.version = i;
        }
    }

    public static class LastModifyBean {
        private String modifyFrom;
        private long modifyTime;

        public String getModifyFrom() {
            return this.modifyFrom;
        }

        public long getModifyTime() {
            return this.modifyTime;
        }

        public void setModifyFrom(String str) {
            this.modifyFrom = str;
        }

        public void setModifyTime(long j) {
            this.modifyTime = j;
        }
    }

    public static class PeriodsBean {
        private long beginTime;
        private long classId;
        private long endTime;
        private long id;
        private String packageName;
        private long schoolId;
        private int status = 2;
        private long version;

        public static PeriodsBean obtain(PeriodsBean periodsBean) {
            PeriodsBean periodsBean2 = new PeriodsBean();
            periodsBean2.setId(periodsBean.getId());
            periodsBean2.setBeginTime(periodsBean.getBeginTime());
            periodsBean2.setEndTime(periodsBean.getEndTime());
            periodsBean2.setClassId(periodsBean.getClassId());
            periodsBean2.setPackageName(periodsBean.getPackageName());
            periodsBean2.setSchoolId(periodsBean.getSchoolId());
            periodsBean2.setStatus(periodsBean.getStatus());
            periodsBean2.setVersion(periodsBean.getVersion());
            return periodsBean2;
        }

        public long getBeginTime() {
            return this.beginTime;
        }

        public long getClassId() {
            return this.classId;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public long getId() {
            return this.id;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public long getSchoolId() {
            return this.schoolId;
        }

        public int getStatus() {
            return this.status;
        }

        public long getVersion() {
            return this.version;
        }

        public boolean isOpen() {
            return this.status == 1;
        }

        public void setBeginTime(long j) {
            this.beginTime = j;
        }

        public void setClassId(long j) {
            this.classId = j;
        }

        public void setEndTime(long j) {
            this.endTime = j;
        }

        public void setId(long j) {
            this.id = j;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public void setSchoolId(long j) {
            this.schoolId = j;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setVersion(long j) {
            this.version = j;
        }
    }

    public List<ControlAppBean> getApplications() {
        return this.applications;
    }

    public AuthBean getAuth() {
        return this.auth;
    }

    public CurfewBean getCurfew() {
        return this.curfew;
    }

    public ForbiddenSwitch getForbiddenSwitch() {
        return this.forbiddenSwitch;
    }

    public LastModifyBean getLastModify() {
        return this.lastModify;
    }

    public List<PeriodsBean> getPeriods() {
        return this.periods;
    }

    public void setApplications(List<ControlAppBean> list) {
        this.applications = list;
    }

    public void setAuth(AuthBean authBean) {
        this.auth = authBean;
    }

    public void setCurfew(CurfewBean curfewBean) {
        this.curfew = curfewBean;
    }

    public void setForbiddenSwitch(ForbiddenSwitch forbiddenSwitch) {
        this.forbiddenSwitch = forbiddenSwitch;
    }

    public void setLastModify(LastModifyBean lastModifyBean) {
        this.lastModify = lastModifyBean;
    }

    public void setPeriods(List<PeriodsBean> list) {
        this.periods = list;
    }
}
