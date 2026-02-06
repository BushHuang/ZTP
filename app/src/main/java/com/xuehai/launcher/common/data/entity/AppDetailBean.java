package com.xuehai.launcher.common.data.entity;

import com.xuehai.launcher.common.data.entity.PackageListInfoEntity;
import java.util.List;

public class AppDetailBean {
    private AppDTO appDetailDTO;
    private DetailDTO controlConfigResponse;
    private PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse;

    public static class AppDTO {
        private String appCode;
        private String appId;
        private String appName;
        private String beautifyIcon;
        private String description;
        private Integer displaySize;
        private String icon;
        private Boolean independent;
        private Boolean isThirdParty;
        private Integer order;
        private Boolean outside;
        private String packageName;
        private String platform;
        private Integer programType;
        private Boolean show;
        private Integer userType;

        public String getAppCode() {
            return this.appCode;
        }

        public String getAppId() {
            return this.appId;
        }

        public String getAppName() {
            return this.appName;
        }

        public String getBeautifyIcon() {
            return this.beautifyIcon;
        }

        public String getDescription() {
            return this.description;
        }

        public Integer getDisplaySize() {
            return this.displaySize;
        }

        public String getIcon() {
            return this.icon;
        }

        public Boolean getIndependent() {
            return this.independent;
        }

        public Integer getOrder() {
            return this.order;
        }

        public Boolean getOutside() {
            return this.outside;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public String getPlatform() {
            return this.platform;
        }

        public Integer getProgramType() {
            return this.programType;
        }

        public Boolean getShow() {
            return this.show;
        }

        public Boolean getThirdParty() {
            return this.isThirdParty;
        }

        public Integer getUserType() {
            return this.userType;
        }

        public void setAppCode(String str) {
            this.appCode = str;
        }

        public void setAppId(String str) {
            this.appId = str;
        }

        public void setAppName(String str) {
            this.appName = str;
        }

        public void setBeautifyIcon(String str) {
            this.beautifyIcon = str;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setDisplaySize(Integer num) {
            this.displaySize = num;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setIndependent(Boolean bool) {
            this.independent = bool;
        }

        public void setOrder(Integer num) {
            this.order = num;
        }

        public void setOutside(Boolean bool) {
            this.outside = bool;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public void setPlatform(String str) {
            this.platform = str;
        }

        public void setProgramType(Integer num) {
            this.programType = num;
        }

        public void setShow(Boolean bool) {
            this.show = bool;
        }

        public void setThirdParty(Boolean bool) {
            this.isThirdParty = bool;
        }

        public void setUserType(Integer num) {
            this.userType = num;
        }
    }

    public static class Configs {
        private String configId;
        List<Integer> days;
        String forbidText;
        List<Periods> mergedPeriods;
        List<Periods> periods;
        String weekText;

        public String getConfigId() {
            return this.configId;
        }

        public List<Integer> getDays() {
            return this.days;
        }

        public String getForbidText() {
            return this.forbidText;
        }

        public List<Periods> getMergedPeriods() {
            return this.mergedPeriods;
        }

        public List<Periods> getPeriods() {
            return this.periods;
        }

        public String getWeekText() {
            return this.weekText;
        }

        public void setConfigId(String str) {
            this.configId = str;
        }

        public void setDays(List<Integer> list) {
            this.days = list;
        }

        public void setForbidText(String str) {
            this.forbidText = str;
        }

        public void setMergedPeriods(List<Periods> list) {
            this.mergedPeriods = list;
        }

        public void setPeriods(List<Periods> list) {
            this.periods = list;
        }

        public void setWeekText(String str) {
            this.weekText = str;
        }
    }

    public static class DetailDTO {
        private String classId;
        private String className;
        private List<Configs> configs;
        private Long disableUntil;
        private boolean holidayAutoCancel;
        private boolean isUnderControl;
        private long personDisableUntil;
        private Integer status;

        public String getClassId() {
            return this.classId;
        }

        public String getClassName() {
            return this.className;
        }

        public List<Configs> getConfigs() {
            return this.configs;
        }

        public Long getDisableUntil() {
            return this.disableUntil;
        }

        public long getPersonDisableUntil() {
            return this.personDisableUntil;
        }

        public int getStatus() {
            Integer num = this.status;
            if (num == null) {
                return 0;
            }
            return num.intValue();
        }

        public boolean getUnderControl() {
            return this.isUnderControl;
        }

        public boolean isHolidayAutoCancel() {
            return this.holidayAutoCancel;
        }

        public void setClassId(String str) {
            this.classId = str;
        }

        public void setClassName(String str) {
            this.className = str;
        }

        public void setConfigs(List<Configs> list) {
            this.configs = list;
        }

        public void setDisableUntil(Long l) {
            this.disableUntil = l;
        }

        public void setHolidayAutoCancel(boolean z) {
            this.holidayAutoCancel = z;
        }

        public void setPersonDisableUntil(long j) {
            this.personDisableUntil = j;
        }

        public void setStatus(Integer num) {
            this.status = num;
        }

        public void setUnderControl(boolean z) {
            this.isUnderControl = z;
        }
    }

    public static class Periods {
        long end;
        long start;

        public long getEnd() {
            return this.end;
        }

        public long getStart() {
            return this.start;
        }

        public void setEnd(long j) {
            this.end = j;
        }

        public void setStart(long j) {
            this.start = j;
        }
    }

    public AppDTO getAppDetailDTO() {
        return this.appDetailDTO;
    }

    public DetailDTO getControlConfigResponse() {
        return this.controlConfigResponse;
    }

    public PackageListInfoEntity.TeacherAuthResponse getTeacherAuthResponse() {
        return this.teacherAuthResponse;
    }

    public void setAppDetailDTO(AppDTO appDTO) {
        this.appDetailDTO = appDTO;
    }

    public void setControlConfigResponse(DetailDTO detailDTO) {
        this.controlConfigResponse = detailDTO;
    }

    public void setTeacherAuthResponse(PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse) {
        this.teacherAuthResponse = teacherAuthResponse;
    }
}
