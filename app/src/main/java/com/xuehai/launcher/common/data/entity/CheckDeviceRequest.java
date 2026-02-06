package com.xuehai.launcher.common.data.entity;

import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.model.ModelFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000bJD\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/CheckDeviceRequest;", "", "deviceId", "", "imei", "tocPlatform", "", "verifyRegistrationAble", "additionalAuthorization", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Boolean;)V", "getAdditionalAuthorization", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDeviceId", "()Ljava/lang/String;", "getImei", "getTocPlatform", "()Z", "getVerifyRegistrationAble", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Boolean;)Lcom/xuehai/launcher/common/data/entity/CheckDeviceRequest;", "equals", "other", "hashCode", "", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CheckDeviceRequest {
    private final Boolean additionalAuthorization;
    private final String deviceId;
    private final String imei;
    private final boolean tocPlatform;
    private final Boolean verifyRegistrationAble;

    public CheckDeviceRequest(String str, String str2, boolean z, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(str, "deviceId");
        Intrinsics.checkNotNullParameter(str2, "imei");
        this.deviceId = str;
        this.imei = str2;
        this.tocPlatform = z;
        this.verifyRegistrationAble = bool;
        this.additionalAuthorization = bool2;
    }

    public CheckDeviceRequest(String str, String str2, boolean z, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? ModelFactory.getMdmModel().getImei() : str2, (i & 4) != 0 ? ClientConfig.is2C() : z, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : bool2);
    }

    public static CheckDeviceRequest copy$default(CheckDeviceRequest checkDeviceRequest, String str, String str2, boolean z, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkDeviceRequest.deviceId;
        }
        if ((i & 2) != 0) {
            str2 = checkDeviceRequest.imei;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            z = checkDeviceRequest.tocPlatform;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            bool = checkDeviceRequest.verifyRegistrationAble;
        }
        Boolean bool3 = bool;
        if ((i & 16) != 0) {
            bool2 = checkDeviceRequest.additionalAuthorization;
        }
        return checkDeviceRequest.copy(str, str3, z2, bool3, bool2);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getImei() {
        return this.imei;
    }

    public final boolean getTocPlatform() {
        return this.tocPlatform;
    }

    public final Boolean getVerifyRegistrationAble() {
        return this.verifyRegistrationAble;
    }

    public final Boolean getAdditionalAuthorization() {
        return this.additionalAuthorization;
    }

    public final CheckDeviceRequest copy(String deviceId, String imei, boolean tocPlatform, Boolean verifyRegistrationAble, Boolean additionalAuthorization) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(imei, "imei");
        return new CheckDeviceRequest(deviceId, imei, tocPlatform, verifyRegistrationAble, additionalAuthorization);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckDeviceRequest)) {
            return false;
        }
        CheckDeviceRequest checkDeviceRequest = (CheckDeviceRequest) other;
        return Intrinsics.areEqual(this.deviceId, checkDeviceRequest.deviceId) && Intrinsics.areEqual(this.imei, checkDeviceRequest.imei) && this.tocPlatform == checkDeviceRequest.tocPlatform && Intrinsics.areEqual(this.verifyRegistrationAble, checkDeviceRequest.verifyRegistrationAble) && Intrinsics.areEqual(this.additionalAuthorization, checkDeviceRequest.additionalAuthorization);
    }

    public final Boolean getAdditionalAuthorization() {
        return this.additionalAuthorization;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getImei() {
        return this.imei;
    }

    public final boolean getTocPlatform() {
        return this.tocPlatform;
    }

    public final Boolean getVerifyRegistrationAble() {
        return this.verifyRegistrationAble;
    }

    public int hashCode() {
        int iHashCode = ((this.deviceId.hashCode() * 31) + this.imei.hashCode()) * 31;
        boolean z = this.tocPlatform;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        Boolean bool = this.verifyRegistrationAble;
        int iHashCode2 = (i2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.additionalAuthorization;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "CheckDeviceRequest(deviceId=" + this.deviceId + ", imei=" + this.imei + ", tocPlatform=" + this.tocPlatform + ", verifyRegistrationAble=" + this.verifyRegistrationAble + ", additionalAuthorization=" + this.additionalAuthorization + ')';
    }
}
