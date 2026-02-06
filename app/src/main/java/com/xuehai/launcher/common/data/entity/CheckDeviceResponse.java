package com.xuehai.launcher.common.data.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003JD\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\u0006\u0010!\u001a\u00020\u0005J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0004\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/CheckDeviceResponse;", "", "purpose", "", "isValid", "", "serviceVersionCode", "", "additionalLogonAuthorizations", "", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;)V", "getAdditionalLogonAuthorizations", "()Ljava/util/List;", "()Ljava/lang/Boolean;", "setValid", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getPurpose", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getServiceVersionCode", "()Ljava/lang/String;", "setServiceVersionCode", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;)Lcom/xuehai/launcher/common/data/entity/CheckDeviceResponse;", "equals", "other", "hashCode", "isNationServiceVersion", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CheckDeviceResponse {
    private final List<Integer> additionalLogonAuthorizations;
    private Boolean isValid;
    private final Integer purpose;
    private String serviceVersionCode;

    public CheckDeviceResponse(Integer num, Boolean bool, String str, List<Integer> list) {
        this.purpose = num;
        this.isValid = bool;
        this.serviceVersionCode = str;
        this.additionalLogonAuthorizations = list;
    }

    public CheckDeviceResponse(Integer num, Boolean bool, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, bool, (i & 4) != 0 ? null : str, list);
    }

    public static CheckDeviceResponse copy$default(CheckDeviceResponse checkDeviceResponse, Integer num, Boolean bool, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = checkDeviceResponse.purpose;
        }
        if ((i & 2) != 0) {
            bool = checkDeviceResponse.isValid;
        }
        if ((i & 4) != 0) {
            str = checkDeviceResponse.serviceVersionCode;
        }
        if ((i & 8) != 0) {
            list = checkDeviceResponse.additionalLogonAuthorizations;
        }
        return checkDeviceResponse.copy(num, bool, str, list);
    }

    public final Integer getPurpose() {
        return this.purpose;
    }

    public final Boolean getIsValid() {
        return this.isValid;
    }

    public final String getServiceVersionCode() {
        return this.serviceVersionCode;
    }

    public final List<Integer> component4() {
        return this.additionalLogonAuthorizations;
    }

    public final CheckDeviceResponse copy(Integer purpose, Boolean isValid, String serviceVersionCode, List<Integer> additionalLogonAuthorizations) {
        return new CheckDeviceResponse(purpose, isValid, serviceVersionCode, additionalLogonAuthorizations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckDeviceResponse)) {
            return false;
        }
        CheckDeviceResponse checkDeviceResponse = (CheckDeviceResponse) other;
        return Intrinsics.areEqual(this.purpose, checkDeviceResponse.purpose) && Intrinsics.areEqual(this.isValid, checkDeviceResponse.isValid) && Intrinsics.areEqual(this.serviceVersionCode, checkDeviceResponse.serviceVersionCode) && Intrinsics.areEqual(this.additionalLogonAuthorizations, checkDeviceResponse.additionalLogonAuthorizations);
    }

    public final List<Integer> getAdditionalLogonAuthorizations() {
        return this.additionalLogonAuthorizations;
    }

    public final Integer getPurpose() {
        return this.purpose;
    }

    public final String getServiceVersionCode() {
        return this.serviceVersionCode;
    }

    public int hashCode() {
        Integer num = this.purpose;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.isValid;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.serviceVersionCode;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<Integer> list = this.additionalLogonAuthorizations;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final boolean isNationServiceVersion() {
        return Intrinsics.areEqual(this.serviceVersionCode, "national_version");
    }

    public final Boolean isValid() {
        return this.isValid;
    }

    public final void setServiceVersionCode(String str) {
        this.serviceVersionCode = str;
    }

    public final void setValid(Boolean bool) {
        this.isValid = bool;
    }

    public String toString() {
        return "CheckDeviceResponse(purpose=" + this.purpose + ", isValid=" + this.isValid + ", serviceVersionCode=" + this.serviceVersionCode + ", additionalLogonAuthorizations=" + this.additionalLogonAuthorizations + ')';
    }
}
