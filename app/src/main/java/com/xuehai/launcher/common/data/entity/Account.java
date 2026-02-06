package com.xuehai.launcher.common.data.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Account {
    public static int MAX_TOKEN_REFRESH_COUNT = 3;
    public static final String MODIFY_PASSWORD_STATUS_NEEDLESS = "modify_password_status_needless";
    public static final String MODIFY_PASSWORD_STATUS_ONLY_READ = "modify_password_status_only_read";
    private String accessToken;
    private String accountExpireRemindContent;
    private boolean accountTransition;
    private String activateDate;
    private boolean activated;
    private boolean agreementSigned;
    private String applyJoinSchoolName;
    private String avatarMd5;

    @SerializedName("avatar")
    private String avatarPath;
    private boolean borrowing;
    private boolean campusCodeScanned;
    private long[] classIds;
    private String code;
    private int completedStatus;
    private boolean continueToBind;
    private boolean customer;
    private int disableType;
    private int displaySchoolId;
    private String displaySchoolName;
    private boolean dynamicCodeLogin;
    private long expiresIn;
    private boolean forceJoinSchool;
    private int forcePwdChangeSwitch;
    private int grade;
    private int groupId;
    private String host;
    private boolean hosting;
    private String hotLine;
    private String ip1;
    private String ip2;
    private String ip3;
    private Boolean isAccountLogin;
    private boolean isCodeLoginEnabled;
    private List<String> isEnabledPermissions;
    private boolean isOfflineEnabled;
    private Integer joinSchoolApplicationStatus;
    private String joinSchoolCampusCode;
    private int[] layoutTypes;
    private String managerName;
    private List<MicroAddressDTO> microAddressDTOList;
    private boolean onlyCampusMode;
    private String openId;
    private String parentMobile;
    private String phone;
    private String platformEdition;
    private int purpose;
    private String randomStr;
    private long refreshExpiresIn;
    private String refreshToken;
    private String roles;
    private boolean schoolFabricated;
    private int schoolId;
    private String schoolName;
    private int sex;
    private int signIgnoreRemainingTimes;
    private TimestampDTO timestampDTO;
    private int tokenRefreshCount;
    private int trainSchoolId;
    private String trainSchoolName;
    private boolean training;
    private String upgradeUsernameMessage;
    private int useOnlyLayoutType;
    private long userId;
    private String userName;
    private int userType;
    private String uv;
    private String weChatHeadImgUrl;
    private String weChatNickname;
    private Boolean weChatVerified;
    private boolean wechatMediaPlatformVerified;
    private String zjhAccount;
    private boolean zjhVerified;
    private String serviceVersionCode = null;
    private boolean oauthUserCenter = false;
    private boolean firstAuthorized = false;

    public interface Key {
        public static final String IS_MIRACAST_ENABLED = "IS_MIRACAST_ENABLED";
        public static final String IS_OTA_ENABLED = "IS_OTA_ENABLED";
    }

    public class MicroAddressDTO {
        private List<String> microAddresses;
        private String protocol;
        private String serverType;

        public MicroAddressDTO() {
        }

        public List<String> getMicroAddresses() {
            return this.microAddresses;
        }

        public String getProtocol() {
            return this.protocol;
        }

        public String getServerType() {
            return this.serverType;
        }

        public void setMicroAddresses(List<String> list) {
            this.microAddresses = list;
        }

        public void setProtocol(String str) {
            this.protocol = str;
        }

        public void setServerType(String str) {
            this.serverType = str;
        }
    }

    public class TimestampDTO {
        private String dateTime;
        private String zone;

        public TimestampDTO() {
        }

        public String getDateTime() {
            return this.dateTime;
        }

        public String getZone() {
            return this.zone;
        }

        public void setDateTime(String str) {
            this.dateTime = str;
        }

        public void setZone(String str) {
            this.zone = str;
        }
    }

    public boolean checkCompleted() {
        return (getCompletedStatus() & 1) > 0;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public String getAccountExpireRemindContent() {
        return this.accountExpireRemindContent;
    }

    public Boolean getAccountLogin() {
        return this.isAccountLogin;
    }

    public String getActivateDate() {
        return this.activateDate;
    }

    public String getAvatarMd5() {
        return this.avatarMd5;
    }

    public String getAvatarPath() {
        return this.avatarPath;
    }

    public long[] getClassIds() {
        return this.classIds;
    }

    public String getCode() {
        return this.code;
    }

    public int getCompletedStatus() {
        return this.completedStatus;
    }

    public int getDisableType() {
        return this.disableType;
    }

    public int getDisplaySchoolId() {
        return this.displaySchoolId;
    }

    public String getDisplaySchoolName() {
        return this.displaySchoolName;
    }

    public long getExpiresIn() {
        return this.expiresIn;
    }

    public int getForcePwdChangeSwitch() {
        return this.forcePwdChangeSwitch;
    }

    public int getGrade() {
        return this.grade;
    }

    public int getGroupId() {
        return this.groupId;
    }

    public String getHost() {
        return this.host;
    }

    public String getHotLine() {
        return this.hotLine;
    }

    public String getIp1() {
        return this.ip1;
    }

    public String getIp2() {
        return this.ip2;
    }

    public String getIp3() {
        return this.ip3;
    }

    public List<String> getIsEnabledPermissions() {
        return this.isEnabledPermissions;
    }

    public Integer getJoinSchoolApplicationStatus() {
        return this.joinSchoolApplicationStatus;
    }

    public String getJoinSchoolCampusCode() {
        return this.joinSchoolCampusCode;
    }

    public String getJoinSchoolName() {
        return this.applyJoinSchoolName;
    }

    public int[] getLayoutTypes() {
        return this.layoutTypes;
    }

    public String getManagerName() {
        return this.managerName;
    }

    public List<MicroAddressDTO> getMicroAddressDTOList() {
        return this.microAddressDTOList;
    }

    public String getOpenId() {
        return this.openId;
    }

    public String getParentMobile() {
        return this.parentMobile;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getPlatformEdition() {
        return this.platformEdition;
    }

    public int getPurpose() {
        return this.purpose;
    }

    public String getRandomStr() {
        return this.randomStr;
    }

    public long getRefreshExpiresIn() {
        return this.refreshExpiresIn;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public String getRoles() {
        return this.roles;
    }

    public int getSchoolId() {
        return this.schoolId;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public String getServiceVersionCode() {
        return this.serviceVersionCode;
    }

    public int getSex() {
        return this.sex;
    }

    public int getSignIgnoreRemainingTimes() {
        return this.signIgnoreRemainingTimes;
    }

    public TimestampDTO getTimestampDTO() {
        return this.timestampDTO;
    }

    public int getTokenRefreshCount() {
        return this.tokenRefreshCount;
    }

    public int getTrainSchoolId() {
        return this.trainSchoolId;
    }

    public String getTrainSchoolName() {
        return this.trainSchoolName;
    }

    public String getUISchoolName() {
        String str = this.displaySchoolName;
        return (str == null || str.isEmpty()) ? this.schoolName : this.displaySchoolName;
    }

    public String getUpgradeUsernameMessage() {
        return this.upgradeUsernameMessage;
    }

    public int getUseOnlyLayoutType() {
        return this.useOnlyLayoutType;
    }

    public long getUserId() {
        return this.userId;
    }

    public String getUserName() {
        return !TextUtils.isEmpty(this.userName) ? this.userName.trim() : this.userName;
    }

    public int getUserType() {
        return this.userType;
    }

    public String getUv() {
        return this.uv;
    }

    public String getWeChatHeadImgUrl() {
        return this.weChatHeadImgUrl;
    }

    public String getWeChatNickname() {
        return this.weChatNickname;
    }

    public Boolean getWeChatVerified() {
        return this.weChatVerified;
    }

    public String getZjhAccount() {
        return this.zjhAccount;
    }

    public boolean isAccountTransition() {
        return this.accountTransition;
    }

    public boolean isActivated() {
        return this.activated;
    }

    public boolean isAgreementSigned() {
        return this.agreementSigned;
    }

    public boolean isBorrowing() {
        return this.borrowing;
    }

    public boolean isCampusCodeScanned() {
        return this.campusCodeScanned;
    }

    public boolean isCodeLoginEnabled() {
        return this.isCodeLoginEnabled;
    }

    public boolean isContinueToBind() {
        return this.continueToBind;
    }

    public boolean isCustomer() {
        return this.customer;
    }

    public boolean isDynamicCodeLogin() {
        return this.dynamicCodeLogin;
    }

    public boolean isFirstAuthorized() {
        return this.firstAuthorized;
    }

    public boolean isForceJoinSchool() {
        return this.forceJoinSchool;
    }

    public boolean isHosting() {
        return this.hosting;
    }

    public boolean isOauthUserCenter() {
        return this.oauthUserCenter;
    }

    public boolean isOfflineEnabled() {
        return this.isOfflineEnabled;
    }

    public boolean isOnlyCampusMode() {
        return this.onlyCampusMode;
    }

    public boolean isSchoolFabricated() {
        return this.schoolFabricated;
    }

    public boolean isStudent() {
        return this.userType == 1;
    }

    public boolean isStudentGraduated() {
        return isStudent() && this.disableType == 2;
    }

    public boolean isTraining() {
        return this.training;
    }

    public boolean isWechatMediaPlatformVerified() {
        return this.wechatMediaPlatformVerified;
    }

    public boolean isZjhVerified() {
        return this.zjhVerified;
    }

    @Deprecated
    public boolean needForceModifyPassword() {
        List<String> list = this.isEnabledPermissions;
        return list == null || !(list.contains("modify_password_status_only_read") || this.isEnabledPermissions.contains("modify_password_status_needless"));
    }

    @Deprecated
    public boolean needHintModifyPassword() {
        List<String> list = this.isEnabledPermissions;
        return list != null && list.contains("modify_password_status_only_read");
    }

    public boolean needRefreshToken() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return this.refreshToken != null && this.tokenRefreshCount < MAX_TOKEN_REFRESH_COUNT && jCurrentTimeMillis > this.expiresIn - 86400000 && jCurrentTimeMillis < this.refreshExpiresIn;
    }

    public void refreshAccountInfo(Account account) {
        this.userType = account.userType;
        this.phone = account.phone;
        this.userName = account.userName;
        this.schoolId = account.schoolId;
        this.schoolName = account.schoolName;
        this.schoolFabricated = account.schoolFabricated;
        this.displaySchoolId = account.displaySchoolId;
        this.displaySchoolName = account.displaySchoolName;
        this.accessToken = account.accessToken;
        this.refreshToken = account.refreshToken;
        this.expiresIn = account.expiresIn;
        this.refreshExpiresIn = account.refreshExpiresIn;
        this.completedStatus = account.completedStatus;
        this.hotLine = account.hotLine;
        this.isEnabledPermissions = account.isEnabledPermissions;
        this.timestampDTO = account.timestampDTO;
        this.microAddressDTOList = account.microAddressDTOList;
        this.classIds = account.classIds;
        this.avatarPath = account.avatarPath;
        this.avatarMd5 = account.avatarMd5;
        this.roles = account.roles;
        this.tokenRefreshCount = 0;
        this.platformEdition = account.platformEdition;
        this.weChatHeadImgUrl = account.weChatHeadImgUrl;
        this.weChatNickname = account.weChatNickname;
        this.weChatVerified = account.weChatVerified;
        this.zjhVerified = account.zjhVerified;
        this.zjhAccount = account.zjhAccount;
        this.hosting = account.hosting;
        this.borrowing = account.borrowing;
        this.trainSchoolId = account.trainSchoolId;
        this.trainSchoolName = account.trainSchoolName;
        this.uv = account.uv;
        this.randomStr = account.randomStr;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public void setAccountExpireRemindContent(String str) {
        this.accountExpireRemindContent = str;
    }

    public void setAccountLogin(Boolean bool) {
        this.isAccountLogin = bool;
    }

    public void setAccountTransition(boolean z) {
        this.accountTransition = z;
    }

    public void setActivateDate(String str) {
        this.activateDate = str;
    }

    public void setActivated(boolean z) {
        this.activated = z;
    }

    public void setAgreementSigned(boolean z) {
        this.agreementSigned = z;
    }

    public void setAvatarMd5(String str) {
        this.avatarMd5 = str;
    }

    public void setAvatarPath(String str) {
        this.avatarPath = str;
    }

    public void setBorrowing(boolean z) {
        this.borrowing = z;
    }

    public void setCampusCodeScanned(boolean z) {
        this.campusCodeScanned = z;
    }

    public void setClassIds(long[] jArr) {
        this.classIds = jArr;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setCodeLoginEnabled(boolean z) {
        this.isCodeLoginEnabled = z;
    }

    public void setCompletedStatus(int i) {
        this.completedStatus = i;
    }

    public void setContinueToBind(boolean z) {
        this.continueToBind = z;
    }

    public void setCustomer(boolean z) {
        this.customer = z;
    }

    public void setDisableType(int i) {
        this.disableType = i;
    }

    public void setDisplaySchoolId(int i) {
        this.displaySchoolId = i;
    }

    public void setDisplaySchoolName(String str) {
        this.displaySchoolName = str;
    }

    public void setDynamicCodeLogin(boolean z) {
        this.dynamicCodeLogin = z;
    }

    public void setExpiresIn(long j) {
        this.expiresIn = j;
    }

    public void setFirstAuthorized(boolean z) {
        this.firstAuthorized = z;
    }

    public void setForcePwdChangeSwitch(int i) {
        this.forcePwdChangeSwitch = i;
    }

    public void setGrade(int i) {
        this.grade = i;
    }

    public void setGroupId(int i) {
        this.groupId = i;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setHosting(boolean z) {
        this.hosting = z;
    }

    public void setHotLine(String str) {
        this.hotLine = str;
    }

    public void setIp1(String str) {
        this.ip1 = str;
    }

    public void setIp2(String str) {
        this.ip2 = str;
    }

    public void setIp3(String str) {
        this.ip3 = str;
    }

    public void setIsEnabledPermissions(List<String> list) {
        this.isEnabledPermissions = list;
    }

    public void setJoinSchoolApplicationStatus(Integer num) {
        this.joinSchoolApplicationStatus = num;
    }

    public void setJoinSchoolName(String str) {
        this.applyJoinSchoolName = str;
    }

    public void setLayoutTypes(int[] iArr) {
        this.layoutTypes = iArr;
    }

    public void setManagerName(String str) {
        this.managerName = str;
    }

    public void setMicroAddressDTOList(List<MicroAddressDTO> list) {
        this.microAddressDTOList = list;
    }

    public void setOauthUserCenter(boolean z) {
        this.oauthUserCenter = z;
    }

    public void setOfflineEnabled(boolean z) {
        this.isOfflineEnabled = z;
    }

    public void setOnlyCampusMode(boolean z) {
        this.onlyCampusMode = z;
    }

    public void setOpenId(String str) {
        this.openId = str;
    }

    public void setParentMobile(String str) {
        this.parentMobile = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setPlatformEdition(String str) {
        this.platformEdition = str;
    }

    public void setPurpose(int i) {
        this.purpose = i;
    }

    public void setRandomStr(String str) {
        this.randomStr = str;
    }

    public void setRefreshExpiresIn(long j) {
        this.refreshExpiresIn = j;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public void setRoles(String str) {
        this.roles = str;
    }

    public void setSchoolFabricated(boolean z) {
        this.schoolFabricated = z;
    }

    public void setSchoolId(int i) {
        this.schoolId = i;
    }

    public void setSchoolName(String str) {
        this.schoolName = str;
    }

    public void setServiceVersionCode(String str) {
        this.serviceVersionCode = str;
    }

    public void setSex(int i) {
        this.sex = i;
    }

    public void setSignIgnoreRemainingTimes(int i) {
        this.signIgnoreRemainingTimes = i;
    }

    public void setTimestampDTO(TimestampDTO timestampDTO) {
        this.timestampDTO = timestampDTO;
    }

    public void setTokenRefreshCount(int i) {
        this.tokenRefreshCount = i;
    }

    public void setTrainSchoolId(int i) {
        this.trainSchoolId = i;
    }

    public void setTrainSchoolName(String str) {
        this.trainSchoolName = str;
    }

    public void setTraining(boolean z) {
        this.training = z;
    }

    public void setUpgradeUsernameMessage(String str) {
        this.upgradeUsernameMessage = str;
    }

    public void setUseOnlyLayoutType(int i) {
        this.useOnlyLayoutType = i;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public void setUserType(int i) {
        this.userType = i;
    }

    public void setUv(String str) {
        this.uv = str;
    }

    public void setWeChatHeadImgUrl(String str) {
        this.weChatHeadImgUrl = str;
    }

    public void setWeChatNickname(String str) {
        this.weChatNickname = str;
    }

    public void setWeChatVerified(Boolean bool) {
        this.weChatVerified = bool;
    }

    public void setWechatMediaPlatformVerified(boolean z) {
        this.wechatMediaPlatformVerified = z;
    }

    public void setZjhAccount(String str) {
        this.zjhAccount = str;
    }

    public void setZjhVerified(boolean z) {
        this.zjhVerified = z;
    }
}
