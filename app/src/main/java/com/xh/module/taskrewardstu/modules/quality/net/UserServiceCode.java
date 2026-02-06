package com.xh.module.taskrewardstu.modules.quality.net;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/net/UserServiceCode;", "", "serviceVersioncode", "", "(Ljava/lang/String;)V", "getServiceVersioncode", "()Ljava/lang/String;", "checkNext", "", "component1", "copy", "equals", "other", "hashCode", "", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserServiceCode {
    private final String serviceVersioncode;

    public UserServiceCode() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public UserServiceCode(String str) {
        this.serviceVersioncode = str;
    }

    public UserServiceCode(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public static UserServiceCode copy$default(UserServiceCode userServiceCode, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userServiceCode.serviceVersioncode;
        }
        return userServiceCode.copy(str);
    }

    public final boolean checkNext() {
        return !Intrinsics.areEqual("campus_version", this.serviceVersioncode);
    }

    public final String getServiceVersioncode() {
        return this.serviceVersioncode;
    }

    public final UserServiceCode copy(String serviceVersioncode) {
        return new UserServiceCode(serviceVersioncode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserServiceCode) && Intrinsics.areEqual(this.serviceVersioncode, ((UserServiceCode) other).serviceVersioncode);
    }

    public final String getServiceVersioncode() {
        return this.serviceVersioncode;
    }

    public int hashCode() {
        String str = this.serviceVersioncode;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "UserServiceCode(serviceVersioncode=" + ((Object) this.serviceVersioncode) + ')';
    }
}
