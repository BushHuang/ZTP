package com.xuehai.launcher.common.data.entity;

import android.text.TextUtils;
import java.util.List;

public class ControlSummaryBean {
    private ControlSummaryDTO controlSummary;
    private Integer guardianDays;

    public static class ControlSummaryDTO {
        private Boolean active;
        private CurfewDTO curfew;
        private List<DisplayAppDetailsDTO> displayAppDetails;
        private List<String> displayApps;
        private String role;
        private Integer userId;
        private String userName;

        public static class CurfewDTO {
            private Integer end;
            private Integer start;
            private Integer status;

            public Integer getEnd() {
                Integer num = this.end;
                return Integer.valueOf(num == null ? 0 : num.intValue());
            }

            public int getStart() {
                Integer num = this.start;
                if (num == null) {
                    return 0;
                }
                return num.intValue();
            }

            public int getStatus() {
                Integer num = this.status;
                if (num == null) {
                    return 0;
                }
                return num.intValue();
            }

            public void setEnd(Integer num) {
                this.end = num;
            }

            public void setStart(Integer num) {
                this.start = num;
            }

            public void setStatus(Integer num) {
                this.status = num;
            }
        }

        public static class DisplayAppDetailsDTO implements IData {
            private String appCode;
            private String appId;
            private String beautifyIcon;
            private String description;
            private Integer displaySize;
            private String icon;
            private Boolean independent;
            private String name;
            private Integer order;
            private Boolean outside;
            private String packageName;
            private String platform;
            private Integer programType;
            private Boolean show;
            private int userTime;
            private Integer userType;

            public String getAppCode() {
                return this.appCode;
            }

            public String getAppId() {
                return this.appId;
            }

            public String getBeautifyIcon() {
                return this.beautifyIcon;
            }

            @Override
            public String getContent() {
                String str = this.name;
                return str == null ? "" : str;
            }

            @Override
            public int getContentType() {
                return 1;
            }

            @Override
            public String getDataAppIcon() {
                return getRealIcon();
            }

            @Override
            public String getDataAppName() {
                String str = this.name;
                return str == null ? "" : str;
            }

            @Override
            public String getDataPackName() {
                String str = this.packageName;
                return str == null ? "" : str;
            }

            @Override
            public int getDataType() {
                return 1;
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

            public String getName() {
                return this.name;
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

            public String getRealIcon() {
                return !TextUtils.isEmpty(this.beautifyIcon) ? this.beautifyIcon : this.icon;
            }

            public Boolean getShow() {
                return this.show;
            }

            @Override
            public int getUserTime() {
                return this.userTime;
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

            public void setName(String str) {
                this.name = str;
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

            public void setUserTime(int i) {
                this.userTime = i;
            }

            public void setUserType(Integer num) {
                this.userType = num;
            }
        }

        public boolean getActive() {
            Boolean bool = this.active;
            return bool != null && bool.booleanValue();
        }

        public CurfewDTO getCurfew() {
            return this.curfew;
        }

        public List<DisplayAppDetailsDTO> getDisplayAppDetails() {
            return this.displayAppDetails;
        }

        public List<String> getDisplayApps() {
            return this.displayApps;
        }

        public String getRole() {
            return this.role;
        }

        public long getUserId() {
            if (this.userId == null) {
                return 0L;
            }
            return r0.intValue();
        }

        public String getUserName() {
            return this.userName;
        }

        public void setActive(Boolean bool) {
            this.active = bool;
        }

        public void setCurfew(CurfewDTO curfewDTO) {
            this.curfew = curfewDTO;
        }

        public void setDisplayAppDetails(List<DisplayAppDetailsDTO> list) {
            this.displayAppDetails = list;
        }

        public void setDisplayApps(List<String> list) {
            this.displayApps = list;
        }

        public void setRole(String str) {
            this.role = str;
        }

        public void setUserId(Integer num) {
            this.userId = num;
        }

        public void setUserName(String str) {
            this.userName = str;
        }
    }

    public ControlSummaryDTO getControlSummary() {
        return this.controlSummary;
    }

    public int getGuardianDays() {
        Integer num = this.guardianDays;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public void setControlSummary(ControlSummaryDTO controlSummaryDTO) {
        this.controlSummary = controlSummaryDTO;
    }

    public void setGuardianDays(Integer num) {
        this.guardianDays = num;
    }
}
