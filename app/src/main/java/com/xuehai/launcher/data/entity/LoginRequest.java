package com.xuehai.launcher.data.entity;

import android.content.pm.PackageInfo;
import android.os.Build;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.qr.LoginQr;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.NetworkUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b)\u0018\u0000 M2\u00020\u0001:\u0002MNB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0006\u0010K\u001a\u00020\u001dJ\u0006\u0010L\u001a\u00020\u001dR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\nR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\fR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0017\u0010\fR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\nR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0011\u0010#\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\nR\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u001dX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010-\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\nR\u0011\u0010/\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010,R\u0011\u00101\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\nR\u001e\u00103\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0011\u00109\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\nR\u001a\u0010;\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\n\"\u0004\b=\u0010\fR\u0011\u0010>\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010,R\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\n\"\u0004\bB\u0010\fR\u001c\u0010C\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\n\"\u0004\bE\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\nR\u0011\u0010G\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010,R\u0011\u0010I\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010,¨\u0006O"}, d2 = {"Lcom/xuehai/launcher/data/entity/LoginRequest;", "", "loginType", "", "deviceId", "", "tenantCode", "(ILjava/lang/String;Ljava/lang/String;)V", "accountName", "getAccountName", "()Ljava/lang/String;", "setAccountName", "(Ljava/lang/String;)V", "activationCode", "getActivationCode", "setActivationCode", "ap", "getAp", "boundTenantAppCode", "getBoundTenantAppCode", "setBoundTenantAppCode", "boundTenantCode", "getBoundTenantCode", "setBoundTenantCode", "code", "getCode", "setCode", "getDeviceId", "forceActivateBenefit", "", "getForceActivateBenefit", "()Ljava/lang/Boolean;", "setForceActivateBenefit", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "imei", "getImei", "installTime", "", "getInstallTime", "()J", "isNew", "()Z", "getLoginType", "()I", "mac", "getMac", "mdmVersionCode", "getMdmVersionCode", "mdmVersionName", "getMdmVersionName", "operatorId", "getOperatorId", "()Ljava/lang/Long;", "setOperatorId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "osDisplay", "getOsDisplay", "password", "getPassword", "setPassword", "schoolId", "getSchoolId", "smsCode", "getSmsCode", "setSmsCode", "state", "getState", "setState", "getTenantCode", "userId", "getUserId", "versionCode", "getVersionCode", "isPasswordLogin", "isPhoneSmsLogin", "Companion", "LoginType", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoginRequest {

    public static final Companion INSTANCE = new Companion(null);
    private String accountName;
    private String activationCode;
    private final String ap;
    private String boundTenantAppCode;
    private String boundTenantCode;
    private String code;
    private final String deviceId;
    private Boolean forceActivateBenefit;
    private final String imei;
    private final long installTime;
    private final boolean isNew;
    private final int loginType;
    private final String mac;
    private final int mdmVersionCode;
    private final String mdmVersionName;
    private Long operatorId;
    private final String osDisplay;
    private String password;
    private final int schoolId;
    private String smsCode;
    private String state;
    private final String tenantCode;
    private final int userId;
    private final int versionCode;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u001e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\"\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006J\u0016\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u0016\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u001e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/data/entity/LoginRequest$Companion;", "", "()V", "passwordLogin", "Lcom/xuehai/launcher/data/entity/LoginRequest;", "account", "", "passwordIn", "deviceId", "phoneSMSLogin", "phone", "mobileCode", "tianYiLogin", "code", "state", "weChatLogin", "sceneId", "yueQingLogin", "userId", "zheShuLogin", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LoginRequest passwordLogin(String account, String passwordIn, String deviceId) {
            Intrinsics.checkNotNullParameter(account, "account");
            Intrinsics.checkNotNullParameter(passwordIn, "passwordIn");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            LoginRequest loginRequest = new LoginRequest(5, deviceId, null, 4, null);
            loginRequest.setAccountName(account);
            loginRequest.setPassword(passwordIn);
            return loginRequest;
        }

        public final LoginRequest phoneSMSLogin(String phone, String mobileCode, String deviceId) {
            Intrinsics.checkNotNullParameter(phone, "phone");
            Intrinsics.checkNotNullParameter(mobileCode, "mobileCode");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            LoginRequest loginRequest = new LoginRequest(4, deviceId, null, 4, null);
            loginRequest.setAccountName(phone);
            loginRequest.setSmsCode(mobileCode);
            return loginRequest;
        }

        public final LoginRequest tianYiLogin(String code, String state, String deviceId) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            LoginRequest loginRequest = new LoginRequest(15, deviceId, null, 4, null);
            if (code == null) {
                code = "";
            }
            loginRequest.setAccountName(code);
            if (state == null) {
                state = "";
            }
            loginRequest.setState(state);
            return loginRequest;
        }

        public final LoginRequest weChatLogin(String sceneId, String deviceId) {
            Intrinsics.checkNotNullParameter(sceneId, "sceneId");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            LoginRequest loginRequest = new LoginRequest(6, deviceId, null, 4, null);
            loginRequest.setAccountName(sceneId);
            return loginRequest;
        }

        public final LoginRequest yueQingLogin(String userId, String deviceId) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            LoginRequest loginRequest = new LoginRequest(13, deviceId, null, 4, null);
            loginRequest.setAccountName(userId);
            return loginRequest;
        }

        public final LoginRequest zheShuLogin(String account, String passwordIn, String deviceId) {
            Intrinsics.checkNotNullParameter(account, "account");
            Intrinsics.checkNotNullParameter(passwordIn, "passwordIn");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            LoginRequest loginRequest = new LoginRequest(9, deviceId, null, 4, null);
            loginRequest.setAccountName(account);
            loginRequest.setPassword(passwordIn);
            loginRequest.setBoundTenantAppCode("SA002001");
            loginRequest.setBoundTenantCode("CM0f9d23fd8cebd9b9");
            return loginRequest;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/data/entity/LoginRequest$LoginType;", "", "()V", "ACCOUNT", "", "ACCOUNT_OR_PHONE", "EDU_CLOUD", "PHONE", "PHONE_SMS", "QR_XY", "TIAN_YI", "UN_KNOW", "WE_CHAT", "YUE_QING", "ZSCM", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class LoginType {
        public static final int ACCOUNT = 1;
        public static final int ACCOUNT_OR_PHONE = 5;
        public static final int EDU_CLOUD = 99;
        public static final LoginType INSTANCE = new LoginType();
        public static final int PHONE = 3;
        public static final int PHONE_SMS = 4;
        public static final int QR_XY = 10;
        public static final int TIAN_YI = 15;
        public static final int UN_KNOW = 0;
        public static final int WE_CHAT = 6;
        public static final int YUE_QING = 13;
        public static final int ZSCM = 9;

        private LoginType() {
        }
    }

    public LoginRequest(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "deviceId");
        Intrinsics.checkNotNullParameter(str2, "tenantCode");
        this.loginType = i;
        this.deviceId = str;
        this.tenantCode = str2;
        this.accountName = "";
        this.password = "";
        this.isNew = true;
        this.activationCode = "";
        this.forceActivateBenefit = false;
        this.state = "";
        if (Intrinsics.areEqual(this.accountName, SessionData.getAccountName())) {
            this.userId = (int) SessionData.getUserId();
            this.schoolId = (int) SessionData.getSchoolId();
        } else {
            this.userId = -1;
            this.schoolId = -1;
        }
        String str3 = Build.DISPLAY;
        Intrinsics.checkNotNullExpressionValue(str3, "DISPLAY");
        this.osDisplay = str3;
        this.imei = ModelFactory.getMdmModel().getImei();
        this.ap = NetworkUtil.getNetworkType(BaseApplication.INSTANCE.getInstance()).getTypeName();
        this.mac = BaseApplication.INSTANCE.getInstance().getMacAddress();
        LoginQr loginQr = SessionData.INSTANCE.getLoginQr();
        if (loginQr != null) {
            this.code = loginQr.getCode();
            this.operatorId = Long.valueOf(loginQr.getCurrentId());
        }
        PackageInfo packageInfo = ApplicationUtil.getPackageInfo(ClientConfig.INSTANCE.getPackageName());
        this.installTime = packageInfo != null ? packageInfo.firstInstallTime : 0L;
        this.versionCode = ClientConfig.INSTANCE.getAppVersionCode();
        PackageInfo packageInfo2 = ApplicationUtil.getPackageInfo(ClientConfig.INSTANCE.getMdmPackageName());
        String str4 = packageInfo2 != null ? packageInfo2.versionName : null;
        this.mdmVersionName = str4 != null ? str4 : "";
        this.mdmVersionCode = packageInfo2 != null ? packageInfo2.versionCode : 0;
    }

    public LoginRequest(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? SessionData.getPlatformMode() : str2);
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final String getActivationCode() {
        return this.activationCode;
    }

    public final String getAp() {
        return this.ap;
    }

    public final String getBoundTenantAppCode() {
        return this.boundTenantAppCode;
    }

    public final String getBoundTenantCode() {
        return this.boundTenantCode;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final Boolean getForceActivateBenefit() {
        return this.forceActivateBenefit;
    }

    public final String getImei() {
        return this.imei;
    }

    public final long getInstallTime() {
        return this.installTime;
    }

    public final int getLoginType() {
        return this.loginType;
    }

    public final String getMac() {
        return this.mac;
    }

    public final int getMdmVersionCode() {
        return this.mdmVersionCode;
    }

    public final String getMdmVersionName() {
        return this.mdmVersionName;
    }

    public final Long getOperatorId() {
        return this.operatorId;
    }

    public final String getOsDisplay() {
        return this.osDisplay;
    }

    public final String getPassword() {
        return this.password;
    }

    public final int getSchoolId() {
        return this.schoolId;
    }

    public final String getSmsCode() {
        return this.smsCode;
    }

    public final String getState() {
        return this.state;
    }

    public final String getTenantCode() {
        return this.tenantCode;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final boolean getIsNew() {
        return this.isNew;
    }

    public final boolean isPasswordLogin() {
        int i = this.loginType;
        return i == 5 || i == 1 || i == 3;
    }

    public final boolean isPhoneSmsLogin() {
        return this.loginType == 4;
    }

    public final void setAccountName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accountName = str;
    }

    public final void setActivationCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.activationCode = str;
    }

    public final void setBoundTenantAppCode(String str) {
        this.boundTenantAppCode = str;
    }

    public final void setBoundTenantCode(String str) {
        this.boundTenantCode = str;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setForceActivateBenefit(Boolean bool) {
        this.forceActivateBenefit = bool;
    }

    public final void setOperatorId(Long l) {
        this.operatorId = l;
    }

    public final void setPassword(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.password = str;
    }

    public final void setSmsCode(String str) {
        this.smsCode = str;
    }

    public final void setState(String str) {
        this.state = str;
    }
}
