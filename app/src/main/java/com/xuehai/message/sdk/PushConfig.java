package com.xuehai.message.sdk;

import android.app.Application;
import com.xuehai.message.utils.PnLog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0002\u0010\u000fJ\u0006\u0010#\u001a\u00020$J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003Jc\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0007HÆ\u0001J\u0013\u0010/\u001a\u00020$2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0007HÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0011R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016¨\u00063"}, d2 = {"Lcom/xuehai/message/sdk/PushConfig;", "", "context", "Landroid/app/Application;", "host", "", "port", "", "deviceId", "accessKey", "securityKey", "heartbeatPeriod", "", "userId", "schoolId", "(Landroid/app/Application;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJI)V", "getAccessKey", "()Ljava/lang/String;", "getContext", "()Landroid/app/Application;", "getDeviceId", "getHeartbeatPeriod", "()J", "setHeartbeatPeriod", "(J)V", "getHost", "setHost", "(Ljava/lang/String;)V", "getPort", "()I", "setPort", "(I)V", "getSchoolId", "getSecurityKey", "getUserId", "checkArgs", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class PushConfig {
    private final String accessKey;
    private final Application context;
    private final String deviceId;
    private long heartbeatPeriod;
    private String host;
    private int port;
    private final int schoolId;
    private final String securityKey;
    private final long userId;

    public PushConfig(Application application, String str, int i, String str2, String str3, String str4, long j, long j2, int i2) {
        Intrinsics.checkParameterIsNotNull(application, "context");
        Intrinsics.checkParameterIsNotNull(str, "host");
        Intrinsics.checkParameterIsNotNull(str2, "deviceId");
        Intrinsics.checkParameterIsNotNull(str3, "accessKey");
        Intrinsics.checkParameterIsNotNull(str4, "securityKey");
        this.context = application;
        this.host = str;
        this.port = i;
        this.deviceId = str2;
        this.accessKey = str3;
        this.securityKey = str4;
        this.heartbeatPeriod = j;
        this.userId = j2;
        this.schoolId = i2;
    }

    public PushConfig(Application application, String str, int i, String str2, String str3, String str4, long j, long j2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, str, i, str2, str3, str4, (i3 & 64) != 0 ? 30000L : j, j2, i2);
    }

    public final boolean checkArgs() {
        if (this.host.length() == 0) {
            PnLog.e("PnMessage[]", "推送地址不可为null!!");
            return false;
        }
        if (this.deviceId.length() == 0) {
            PnLog.e("PnMessage[]", "设备号不可为空!!");
            return false;
        }
        if (this.accessKey.length() == 0) {
            PnLog.e("PnMessage[]", "accessKey不可为空!!");
            return false;
        }
        if (!(this.securityKey.length() == 0)) {
            return true;
        }
        PnLog.e("PnMessage[]", "securityKey不可为空!!");
        return false;
    }

    public final Application getContext() {
        return this.context;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final String getSecurityKey() {
        return this.securityKey;
    }

    public final long getHeartbeatPeriod() {
        return this.heartbeatPeriod;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final int getSchoolId() {
        return this.schoolId;
    }

    public final PushConfig copy(Application context, String host, int port, String deviceId, String accessKey, String securityKey, long heartbeatPeriod, long userId, int schoolId) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(deviceId, "deviceId");
        Intrinsics.checkParameterIsNotNull(accessKey, "accessKey");
        Intrinsics.checkParameterIsNotNull(securityKey, "securityKey");
        return new PushConfig(context, host, port, deviceId, accessKey, securityKey, heartbeatPeriod, userId, schoolId);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof PushConfig) {
                PushConfig pushConfig = (PushConfig) other;
                if (Intrinsics.areEqual(this.context, pushConfig.context) && Intrinsics.areEqual(this.host, pushConfig.host)) {
                    if ((this.port == pushConfig.port) && Intrinsics.areEqual(this.deviceId, pushConfig.deviceId) && Intrinsics.areEqual(this.accessKey, pushConfig.accessKey) && Intrinsics.areEqual(this.securityKey, pushConfig.securityKey)) {
                        if (this.heartbeatPeriod == pushConfig.heartbeatPeriod) {
                            if (this.userId == pushConfig.userId) {
                                if (this.schoolId == pushConfig.schoolId) {
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final Application getContext() {
        return this.context;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final long getHeartbeatPeriod() {
        return this.heartbeatPeriod;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    public final int getSchoolId() {
        return this.schoolId;
    }

    public final String getSecurityKey() {
        return this.securityKey;
    }

    public final long getUserId() {
        return this.userId;
    }

    public int hashCode() {
        Application application = this.context;
        int iHashCode = (application != null ? application.hashCode() : 0) * 31;
        String str = this.host;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.port) * 31;
        String str2 = this.deviceId;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.accessKey;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.securityKey;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        long j = this.heartbeatPeriod;
        int i = (iHashCode5 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.userId;
        return ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.schoolId;
    }

    public final void setHeartbeatPeriod(long j) {
        this.heartbeatPeriod = j;
    }

    public final void setHost(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.host = str;
    }

    public final void setPort(int i) {
        this.port = i;
    }

    public String toString() {
        return "PushConfig(context=" + this.context + ", host=" + this.host + ", port=" + this.port + ", deviceId=" + this.deviceId + ", accessKey=" + this.accessKey + ", securityKey=" + this.securityKey + ", heartbeatPeriod=" + this.heartbeatPeriod + ", userId=" + this.userId + ", schoolId=" + this.schoolId + ")";
    }
}
