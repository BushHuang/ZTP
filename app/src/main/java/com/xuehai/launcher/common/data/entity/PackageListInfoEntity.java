package com.xuehai.launcher.common.data.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0004)*+,B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity;", "", "()V", "apps", "", "Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$AppsBean;", "getApps", "()Ljava/util/List;", "setApps", "(Ljava/util/List;)V", "autoDisableHolidayControl", "", "getAutoDisableHolidayControl", "()Ljava/lang/Boolean;", "setAutoDisableHolidayControl", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "classCurfewResponse", "Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$ClassCurfewResponseBean;", "getClassCurfewResponse", "()Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$ClassCurfewResponseBean;", "setClassCurfewResponse", "(Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$ClassCurfewResponseBean;)V", "classModeConfigResponse", "Lcom/xuehai/launcher/common/data/entity/ClassModeConfigResponse;", "getClassModeConfigResponse", "()Lcom/xuehai/launcher/common/data/entity/ClassModeConfigResponse;", "setClassModeConfigResponse", "(Lcom/xuehai/launcher/common/data/entity/ClassModeConfigResponse;)V", "lastTraceResponse", "Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$LastTraceResponseBean;", "getLastTraceResponse", "()Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$LastTraceResponseBean;", "setLastTraceResponse", "(Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$LastTraceResponseBean;)V", "teacherAuthResponse", "Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$TeacherAuthResponse;", "getTeacherAuthResponse", "()Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$TeacherAuthResponse;", "setTeacherAuthResponse", "(Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$TeacherAuthResponse;)V", "AppsBean", "ClassCurfewResponseBean", "LastTraceResponseBean", "TeacherAuthResponse", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PackageListInfoEntity {
    private List<AppsBean> apps;
    private Boolean autoDisableHolidayControl;
    private ClassCurfewResponseBean classCurfewResponse;

    @SerializedName("modeConfig")
    private ClassModeConfigResponse classModeConfigResponse;
    private LastTraceResponseBean lastTraceResponse;
    private TeacherAuthResponse teacherAuthResponse;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$AppsBean;", "", "()V", "appDetailDTO", "Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$AppsBean$AppDetailDTOBean;", "getAppDetailDTO", "()Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$AppsBean$AppDetailDTOBean;", "setAppDetailDTO", "(Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$AppsBean$AppDetailDTOBean;)V", "disableUntil", "", "getDisableUntil", "()Ljava/lang/Long;", "setDisableUntil", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "status", "", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "AppDetailDTOBean", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AppsBean {
        private AppDetailDTOBean appDetailDTO;
        private Long disableUntil;
        private Integer status;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$AppsBean$AppDetailDTOBean;", "", "()V", "appName", "", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "beautifyIcon", "getBeautifyIcon", "setBeautifyIcon", "description", "getDescription", "setDescription", "icon", "getIcon", "setIcon", "isThirdParty", "", "()Ljava/lang/Boolean;", "setThirdParty", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "packageName", "getPackageName", "setPackageName", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class AppDetailDTOBean {
            private String appName;
            private String beautifyIcon;
            private String description;
            private String icon;
            private Boolean isThirdParty;
            private String packageName;

            public final String getAppName() {
                return this.appName;
            }

            public final String getBeautifyIcon() {
                return this.beautifyIcon;
            }

            public final String getDescription() {
                return this.description;
            }

            public final String getIcon() {
                return this.icon;
            }

            public final String getPackageName() {
                return this.packageName;
            }

            public final Boolean getIsThirdParty() {
                return this.isThirdParty;
            }

            public final void setAppName(String str) {
                this.appName = str;
            }

            public final void setBeautifyIcon(String str) {
                this.beautifyIcon = str;
            }

            public final void setDescription(String str) {
                this.description = str;
            }

            public final void setIcon(String str) {
                this.icon = str;
            }

            public final void setPackageName(String str) {
                this.packageName = str;
            }

            public final void setThirdParty(Boolean bool) {
                this.isThirdParty = bool;
            }
        }

        public final AppDetailDTOBean getAppDetailDTO() {
            return this.appDetailDTO;
        }

        public final Long getDisableUntil() {
            return this.disableUntil;
        }

        public final Integer getStatus() {
            return this.status;
        }

        public final void setAppDetailDTO(AppDetailDTOBean appDetailDTOBean) {
            this.appDetailDTO = appDetailDTOBean;
        }

        public final void setDisableUntil(Long l) {
            this.disableUntil = l;
        }

        public final void setStatus(Integer num) {
            this.status = num;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001e\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$ClassCurfewResponseBean;", "", "()V", "disableUntil", "", "getDisableUntil", "()Ljava/lang/Long;", "setDisableUntil", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "end", "getEnd", "setEnd", "start", "getStart", "setStart", "status", "", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ClassCurfewResponseBean {
        private Long disableUntil;
        private Long end;
        private Long start;
        private Integer status;

        public final Long getDisableUntil() {
            return this.disableUntil;
        }

        public final Long getEnd() {
            return this.end;
        }

        public final Long getStart() {
            return this.start;
        }

        public final Integer getStatus() {
            return this.status;
        }

        public final void setDisableUntil(Long l) {
            this.disableUntil = l;
        }

        public final void setEnd(Long l) {
            this.end = l;
        }

        public final void setStart(Long l) {
            this.start = l;
        }

        public final void setStatus(Integer num) {
            this.status = num;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$LastTraceResponseBean;", "", "()V", "lastTime", "", "getLastTime", "()Ljava/lang/String;", "setLastTime", "(Ljava/lang/String;)V", "userName", "getUserName", "setUserName", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class LastTraceResponseBean {
        private String lastTime;
        private String userName;

        public final String getLastTime() {
            return this.lastTime;
        }

        public final String getUserName() {
            return this.userName;
        }

        public final void setLastTime(String str) {
            this.lastTime = str;
        }

        public final void setUserName(String str) {
            this.userName = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001e\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$TeacherAuthResponse;", "", "()V", "configEditEnabled", "", "getConfigEditEnabled", "()Ljava/lang/Boolean;", "setConfigEditEnabled", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "configSwitchEnabled", "getConfigSwitchEnabled", "setConfigSwitchEnabled", "curfewEditEnabled", "getCurfewEditEnabled", "setCurfewEditEnabled", "curfewSwitchEnabled", "getCurfewSwitchEnabled", "setCurfewSwitchEnabled", "schoolModeEditEnabled", "getSchoolModeEditEnabled", "setSchoolModeEditEnabled", "schoolModeSwitchEnabled", "getSchoolModeSwitchEnabled", "setSchoolModeSwitchEnabled", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class TeacherAuthResponse {
        private Boolean configEditEnabled;
        private Boolean configSwitchEnabled;
        private Boolean curfewEditEnabled;
        private Boolean curfewSwitchEnabled;
        private Boolean schoolModeEditEnabled;
        private Boolean schoolModeSwitchEnabled;

        public final Boolean getConfigEditEnabled() {
            return this.configEditEnabled;
        }

        public final Boolean getConfigSwitchEnabled() {
            return this.configSwitchEnabled;
        }

        public final Boolean getCurfewEditEnabled() {
            return this.curfewEditEnabled;
        }

        public final Boolean getCurfewSwitchEnabled() {
            return this.curfewSwitchEnabled;
        }

        public final Boolean getSchoolModeEditEnabled() {
            return this.schoolModeEditEnabled;
        }

        public final Boolean getSchoolModeSwitchEnabled() {
            return this.schoolModeSwitchEnabled;
        }

        public final void setConfigEditEnabled(Boolean bool) {
            this.configEditEnabled = bool;
        }

        public final void setConfigSwitchEnabled(Boolean bool) {
            this.configSwitchEnabled = bool;
        }

        public final void setCurfewEditEnabled(Boolean bool) {
            this.curfewEditEnabled = bool;
        }

        public final void setCurfewSwitchEnabled(Boolean bool) {
            this.curfewSwitchEnabled = bool;
        }

        public final void setSchoolModeEditEnabled(Boolean bool) {
            this.schoolModeEditEnabled = bool;
        }

        public final void setSchoolModeSwitchEnabled(Boolean bool) {
            this.schoolModeSwitchEnabled = bool;
        }
    }

    public final List<AppsBean> getApps() {
        return this.apps;
    }

    public final Boolean getAutoDisableHolidayControl() {
        return this.autoDisableHolidayControl;
    }

    public final ClassCurfewResponseBean getClassCurfewResponse() {
        return this.classCurfewResponse;
    }

    public final ClassModeConfigResponse getClassModeConfigResponse() {
        return this.classModeConfigResponse;
    }

    public final LastTraceResponseBean getLastTraceResponse() {
        return this.lastTraceResponse;
    }

    public final TeacherAuthResponse getTeacherAuthResponse() {
        return this.teacherAuthResponse;
    }

    public final void setApps(List<AppsBean> list) {
        this.apps = list;
    }

    public final void setAutoDisableHolidayControl(Boolean bool) {
        this.autoDisableHolidayControl = bool;
    }

    public final void setClassCurfewResponse(ClassCurfewResponseBean classCurfewResponseBean) {
        this.classCurfewResponse = classCurfewResponseBean;
    }

    public final void setClassModeConfigResponse(ClassModeConfigResponse classModeConfigResponse) {
        this.classModeConfigResponse = classModeConfigResponse;
    }

    public final void setLastTraceResponse(LastTraceResponseBean lastTraceResponseBean) {
        this.lastTraceResponse = lastTraceResponseBean;
    }

    public final void setTeacherAuthResponse(TeacherAuthResponse teacherAuthResponse) {
        this.teacherAuthResponse = teacherAuthResponse;
    }
}
