package com.xuehai.launcher.data.entity;

import android.content.pm.PackageInfo;
import android.os.Build;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.zaze.utils.EncryptionUtil;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b&\u0018\u0000 N2\u00020\u0001:\u0001NB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0006\u0010L\u001a\u00020)J\u0006\u0010M\u001a\u00020)R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\nR\u001e\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020)X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b(\u0010*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\n\"\u0004\b/\u0010\fR\u0011\u00100\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010,R\u0011\u00102\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\nR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\n\"\u0004\b6\u0010\fR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\n\"\u0004\b9\u0010\fR\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\n\"\u0004\b<\u0010\fR\u001c\u0010=\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\n\"\u0004\b?\u0010\fR\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\n\"\u0004\bB\u0010\fR\u001c\u0010C\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\n\"\u0004\bE\u0010\fR\u001e\u0010F\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\bG\u0010\u0018\"\u0004\bH\u0010\u001aR\u001c\u0010I\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\n\"\u0004\bK\u0010\f¨\u0006O"}, d2 = {"Lcom/xuehai/launcher/data/entity/WeChatBindRequest;", "", "loginType", "", "deviceId", "", "imei", "(ILjava/lang/String;Ljava/lang/String;)V", "account", "getAccount", "()Ljava/lang/String;", "setAccount", "(Ljava/lang/String;)V", "activationCode", "getActivationCode", "setActivationCode", "ap", "getAp", "setAp", "bindAccount", "getBindAccount", "setBindAccount", "bindType", "getBindType", "()Ljava/lang/Integer;", "setBindType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "certification", "getCertification", "setCertification", "getDeviceId", "getImei", "installTime", "", "getInstallTime", "()Ljava/lang/Long;", "setInstallTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "isNew", "", "()Z", "getLoginType", "()I", "mac", "getMac", "setMac", "mdmVersionCode", "getMdmVersionCode", "mdmVersionName", "getMdmVersionName", "model", "getModel", "setModel", "osDisplay", "getOsDisplay", "setOsDisplay", "packageName", "getPackageName", "setPackageName", "password", "getPassword", "setPassword", "smsCode", "getSmsCode", "setSmsCode", "terminalId", "getTerminalId", "setTerminalId", "terminalType", "getTerminalType", "setTerminalType", "versionName", "getVersionName", "setVersionName", "isPasswordLogin", "isPhoneSmsLogin", "Companion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WeChatBindRequest {

    public static final Companion INSTANCE = new Companion(null);
    private String account;
    private String activationCode;
    private String ap;
    private String bindAccount;
    private Integer bindType;
    private String certification;
    private final String deviceId;
    private final String imei;
    private Long installTime;
    private final boolean isNew;
    private final int loginType;
    private String mac;
    private final int mdmVersionCode;
    private final String mdmVersionName;
    private String model;
    private String osDisplay;
    private String packageName;
    private String password;
    private String smsCode;
    private String terminalId;
    private Integer terminalType;
    private String versionName;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J.\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/data/entity/WeChatBindRequest$Companion;", "", "()V", "passwordLogin", "Lcom/xuehai/launcher/data/entity/WeChatBindRequest;", "account", "", "bindAccount", "password", "deviceId", "imei", "phoneLogin", "sms", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WeChatBindRequest passwordLogin(String account, String bindAccount, String password, String deviceId, String imei) {
            Intrinsics.checkNotNullParameter(account, "account");
            Intrinsics.checkNotNullParameter(bindAccount, "bindAccount");
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(imei, "imei");
            WeChatBindRequest weChatBindRequest = new WeChatBindRequest(5, deviceId, imei);
            weChatBindRequest.setAccount(account);
            weChatBindRequest.setBindAccount(bindAccount);
            weChatBindRequest.setPassword(password);
            String md5 = EncryptionUtil.getMD5(StringsKt.trim((CharSequence) password).toString());
            Intrinsics.checkNotNullExpressionValue(md5, "getMD5(password.trim())");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String upperCase = md5.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
            weChatBindRequest.setCertification(upperCase);
            weChatBindRequest.setBindType(1);
            return weChatBindRequest;
        }

        public final WeChatBindRequest phoneLogin(String account, String bindAccount, String sms, String deviceId, String imei) {
            Intrinsics.checkNotNullParameter(account, "account");
            Intrinsics.checkNotNullParameter(bindAccount, "bindAccount");
            Intrinsics.checkNotNullParameter(sms, "sms");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(imei, "imei");
            WeChatBindRequest weChatBindRequest = new WeChatBindRequest(4, deviceId, imei);
            weChatBindRequest.setAccount(account);
            weChatBindRequest.setBindAccount(bindAccount);
            weChatBindRequest.setSmsCode(sms);
            weChatBindRequest.setBindType(1);
            return weChatBindRequest;
        }
    }

    public WeChatBindRequest(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "deviceId");
        this.loginType = i;
        this.deviceId = str;
        this.imei = str2;
        this.isNew = true;
        this.password = "";
        this.model = str;
        this.mac = BaseApplication.INSTANCE.getInstance().getMacAddress();
        this.packageName = BaseApplication.INSTANCE.getInstance().getPackageName();
        this.versionName = BaseApplication.INSTANCE.getInstance().getVersionName();
        this.terminalId = this.deviceId;
        this.terminalType = 2;
        this.osDisplay = Build.DISPLAY;
        this.ap = NetworkUtil.getNetworkType(BaseApplication.INSTANCE.getInstance()).getTypeName();
        PackageInfo packageInfo = ApplicationUtil.getPackageInfo(ClientConfig.INSTANCE.getPackageName());
        this.installTime = Long.valueOf(packageInfo != null ? packageInfo.firstInstallTime : 0L);
        PackageInfo packageInfo2 = ApplicationUtil.getPackageInfo(ClientConfig.INSTANCE.getMdmPackageName());
        String str3 = packageInfo2 != null ? packageInfo2.versionName : null;
        this.mdmVersionName = str3 != null ? str3 : "";
        this.mdmVersionCode = packageInfo2 != null ? packageInfo2.versionCode : 0;
    }

    public final String getAccount() {
        return this.account;
    }

    public final String getActivationCode() {
        return this.activationCode;
    }

    public final String getAp() {
        return this.ap;
    }

    public final String getBindAccount() {
        return this.bindAccount;
    }

    public final Integer getBindType() {
        return this.bindType;
    }

    public final String getCertification() {
        return this.certification;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getImei() {
        return this.imei;
    }

    public final Long getInstallTime() {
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

    public final String getModel() {
        return this.model;
    }

    public final String getOsDisplay() {
        return this.osDisplay;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getSmsCode() {
        return this.smsCode;
    }

    public final String getTerminalId() {
        return this.terminalId;
    }

    public final Integer getTerminalType() {
        return this.terminalType;
    }

    public final String getVersionName() {
        return this.versionName;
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

    public final void setAccount(String str) {
        this.account = str;
    }

    public final void setActivationCode(String str) {
        this.activationCode = str;
    }

    public final void setAp(String str) {
        this.ap = str;
    }

    public final void setBindAccount(String str) {
        this.bindAccount = str;
    }

    public final void setBindType(Integer num) {
        this.bindType = num;
    }

    public final void setCertification(String str) {
        this.certification = str;
    }

    public final void setInstallTime(Long l) {
        this.installTime = l;
    }

    public final void setMac(String str) {
        this.mac = str;
    }

    public final void setModel(String str) {
        this.model = str;
    }

    public final void setOsDisplay(String str) {
        this.osDisplay = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPassword(String str) {
        this.password = str;
    }

    public final void setSmsCode(String str) {
        this.smsCode = str;
    }

    public final void setTerminalId(String str) {
        this.terminalId = str;
    }

    public final void setTerminalType(Integer num) {
        this.terminalType = num;
    }

    public final void setVersionName(String str) {
        this.versionName = str;
    }
}
