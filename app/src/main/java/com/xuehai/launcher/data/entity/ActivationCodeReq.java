package com.xuehai.launcher.data.entity;

import android.content.pm.PackageInfo;
import android.os.Build;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.EncryptUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/xuehai/launcher/data/entity/ActivationCodeReq;", "", "()V", "Status", "Verify", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class ActivationCodeReq {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u001d\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0012HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0007R\u0011\u0010\u001d\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\rR\u0011\u0010\u001f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\rR\u0011\u0010!\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\rR\u0011\u0010#\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0007¨\u0006/"}, d2 = {"Lcom/xuehai/launcher/data/entity/ActivationCodeReq$Status;", "", "code", "", "deviceId", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "currentTime", "", "getCurrentTime", "()J", "getDeviceId", "installTime", "getInstallTime", "mdmVersionCode", "", "getMdmVersionCode", "()I", "mdmVersionName", "getMdmVersionName", "model", "getModel", "osDisplay", "getOsDisplay", "packageName", "getPackageName", "schoolId", "getSchoolId", "updateTime", "getUpdateTime", "userId", "getUserId", "versionCode", "getVersionCode", "versionName", "getVersionName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Status {
        private String code;
        private final long currentTime;
        private final String deviceId;
        private final long installTime;
        private final int mdmVersionCode;
        private final String mdmVersionName;
        private final String model;
        private final String osDisplay;
        private final String packageName;
        private final long schoolId;
        private final long updateTime;
        private final long userId;
        private final int versionCode;
        private final String versionName;

        public Status(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "code");
            Intrinsics.checkNotNullParameter(str2, "deviceId");
            this.code = str;
            this.deviceId = str2;
            this.userId = SessionData.getUserId();
            this.schoolId = SessionData.getSchoolId();
            this.versionName = ClientConfig.INSTANCE.getAppVersion();
            this.versionCode = ClientConfig.INSTANCE.getAppVersionCode();
            String packageName = ClientConfig.INSTANCE.getPackageName();
            this.packageName = packageName;
            PackageInfo packageInfo = ApplicationUtil.getPackageInfo(packageName);
            this.installTime = packageInfo != null ? packageInfo.firstInstallTime : 0L;
            this.updateTime = packageInfo != null ? packageInfo.lastUpdateTime : 0L;
            PackageInfo packageInfo2 = ApplicationUtil.getPackageInfo(ClientConfig.INSTANCE.getMdmPackageName());
            String str3 = packageInfo2 != null ? packageInfo2.versionName : null;
            this.mdmVersionName = str3 == null ? "" : str3;
            this.mdmVersionCode = packageInfo2 != null ? packageInfo2.versionCode : 0;
            this.currentTime = System.currentTimeMillis();
            String str4 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(str4, "MODEL");
            this.model = str4;
            String str5 = Build.DISPLAY;
            Intrinsics.checkNotNullExpressionValue(str5, "DISPLAY");
            this.osDisplay = str5;
        }

        public static Status copy$default(Status status, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = status.code;
            }
            if ((i & 2) != 0) {
                str2 = status.deviceId;
            }
            return status.copy(str, str2);
        }

        public final String getCode() {
            return this.code;
        }

        public final String getDeviceId() {
            return this.deviceId;
        }

        public final Status copy(String code, String deviceId) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            return new Status(code, deviceId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Status)) {
                return false;
            }
            Status status = (Status) other;
            return Intrinsics.areEqual(this.code, status.code) && Intrinsics.areEqual(this.deviceId, status.deviceId);
        }

        public final String getCode() {
            return this.code;
        }

        public final long getCurrentTime() {
            return this.currentTime;
        }

        public final String getDeviceId() {
            return this.deviceId;
        }

        public final long getInstallTime() {
            return this.installTime;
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

        public final long getSchoolId() {
            return this.schoolId;
        }

        public final long getUpdateTime() {
            return this.updateTime;
        }

        public final long getUserId() {
            return this.userId;
        }

        public final int getVersionCode() {
            return this.versionCode;
        }

        public final String getVersionName() {
            return this.versionName;
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + this.deviceId.hashCode();
        }

        public final void setCode(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.code = str;
        }

        public String toString() {
            return "Status(code=" + this.code + ", deviceId=" + this.deviceId + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u001d\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u001aHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0011\u0010\u0015\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u0011\u0010\u0017\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\rR\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007¨\u0006'"}, d2 = {"Lcom/xuehai/launcher/data/entity/ActivationCodeReq$Verify;", "", "code", "", "deviceId", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "currentTime", "", "getCurrentTime", "()J", "getDeviceId", "installTime", "getInstallTime", "model", "getModel", "packageName", "getPackageName", "updateTime", "getUpdateTime", "userId", "getUserId", "versionCode", "", "getVersionCode", "()I", "versionName", "getVersionName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Verify {
        private String code;
        private final long currentTime;
        private final String deviceId;
        private final long installTime;
        private final String model;
        private final String packageName;
        private final long updateTime;
        private final long userId;
        private final int versionCode;
        private final String versionName;

        public Verify(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "code");
            Intrinsics.checkNotNullParameter(str2, "deviceId");
            this.code = str;
            this.deviceId = str2;
            String strEncrypt = EncryptUtils.encrypt(str);
            Intrinsics.checkNotNullExpressionValue(strEncrypt, "encrypt(code)");
            this.code = strEncrypt;
            this.userId = SessionData.getUserId();
            this.versionName = ClientConfig.INSTANCE.getAppVersion();
            this.versionCode = ClientConfig.INSTANCE.getAppVersionCode();
            String packageName = ClientConfig.INSTANCE.getPackageName();
            this.packageName = packageName;
            PackageInfo packageInfo = ApplicationUtil.getPackageInfo(packageName);
            this.installTime = packageInfo != null ? packageInfo.firstInstallTime : 0L;
            this.updateTime = packageInfo != null ? packageInfo.lastUpdateTime : 0L;
            this.currentTime = System.currentTimeMillis();
            String str3 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(str3, "MODEL");
            this.model = str3;
        }

        public static Verify copy$default(Verify verify, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = verify.code;
            }
            if ((i & 2) != 0) {
                str2 = verify.deviceId;
            }
            return verify.copy(str, str2);
        }

        public final String getCode() {
            return this.code;
        }

        public final String getDeviceId() {
            return this.deviceId;
        }

        public final Verify copy(String code, String deviceId) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            return new Verify(code, deviceId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Verify)) {
                return false;
            }
            Verify verify = (Verify) other;
            return Intrinsics.areEqual(this.code, verify.code) && Intrinsics.areEqual(this.deviceId, verify.deviceId);
        }

        public final String getCode() {
            return this.code;
        }

        public final long getCurrentTime() {
            return this.currentTime;
        }

        public final String getDeviceId() {
            return this.deviceId;
        }

        public final long getInstallTime() {
            return this.installTime;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final long getUpdateTime() {
            return this.updateTime;
        }

        public final long getUserId() {
            return this.userId;
        }

        public final int getVersionCode() {
            return this.versionCode;
        }

        public final String getVersionName() {
            return this.versionName;
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + this.deviceId.hashCode();
        }

        public final void setCode(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.code = str;
        }

        public String toString() {
            return "Verify(code=" + this.code + ", deviceId=" + this.deviceId + ')';
        }
    }
}
