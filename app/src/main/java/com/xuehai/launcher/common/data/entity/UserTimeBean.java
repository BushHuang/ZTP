package com.xuehai.launcher.common.data.entity;

import android.text.TextUtils;
import java.util.List;

public class UserTimeBean {
    private String onlineDate;
    private String updateTime;
    private List<UseTimeDtoListDTO> useTimeDtoList;
    private Long userId;

    public static class UseTimeDtoListDTO {
        private String date;
        private List<UseTimeAppDtoListDTO> useTimeAppDtoList;
        private Integer useTimeInMin;

        public static class UseTimeAppDtoListDTO implements IData {
            private String appCode;
            private String appId;
            private String appName;
            private String beautifyIcon;
            private String description;
            private Integer displaySize;
            private String icon;
            private Boolean independent;
            private Integer order;
            private Boolean outside;
            private String packageName;
            private String platform;
            private Integer programType;
            private Boolean show;
            private Integer useTimeInMin;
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

            @Override
            public String getContent() {
                return this.appName;
            }

            @Override
            public int getContentType() {
                return 1;
            }

            @Override
            public String getDataAppIcon() {
                return !TextUtils.isEmpty(this.beautifyIcon) ? this.beautifyIcon : this.icon;
            }

            @Override
            public String getDataAppName() {
                return this.appName;
            }

            @Override
            public String getDataPackName() {
                return this.packageName;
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

            public Integer getUseTimeInMin() {
                return this.useTimeInMin;
            }

            @Override
            public int getUserTime() {
                return this.useTimeInMin.intValue();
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

            public void setUseTimeInMin(Integer num) {
                this.useTimeInMin = num;
            }

            public void setUserType(Integer num) {
                this.userType = num;
            }
        }

        public String getDate() {
            return this.date;
        }

        public List<UseTimeAppDtoListDTO> getUseTimeAppDtoList() {
            return this.useTimeAppDtoList;
        }

        public Integer getUseTimeInMin() {
            return this.useTimeInMin;
        }

        public void setDate(String str) {
            this.date = str;
        }

        public void setUseTimeAppDtoList(List<UseTimeAppDtoListDTO> list) {
            this.useTimeAppDtoList = list;
        }

        public void setUseTimeInMin(Integer num) {
            this.useTimeInMin = num;
        }
    }

    public String getOnlineDate() {
        return this.onlineDate;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public List<UseTimeDtoListDTO> getUseTimeDtoList() {
        return this.useTimeDtoList;
    }

    public Long getUserId() {
        return this.userId;
    }

    public void setOnlineDate(String str) {
        this.onlineDate = str;
    }

    public void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public void setUseTimeDtoList(List<UseTimeDtoListDTO> list) {
        this.useTimeDtoList = list;
    }

    public void setUserId(Long l) {
        this.userId = l;
    }
}
