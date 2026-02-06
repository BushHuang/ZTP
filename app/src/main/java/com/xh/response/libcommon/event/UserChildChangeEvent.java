package com.xh.response.libcommon.event;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/xh/response/libcommon/event/UserChildChangeEvent;", "", "childUserId", "", "(Ljava/lang/Long;)V", "getChildUserId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "copy", "(Ljava/lang/Long;)Lcom/xh/response/libcommon/event/UserChildChangeEvent;", "equals", "", "other", "hashCode", "", "toString", "", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserChildChangeEvent {
    private final Long childUserId;

    public UserChildChangeEvent(Long l) {
        this.childUserId = l;
    }

    public static UserChildChangeEvent copy$default(UserChildChangeEvent userChildChangeEvent, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            l = userChildChangeEvent.childUserId;
        }
        return userChildChangeEvent.copy(l);
    }

    public final Long getChildUserId() {
        return this.childUserId;
    }

    public final UserChildChangeEvent copy(Long childUserId) {
        return new UserChildChangeEvent(childUserId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserChildChangeEvent) && Intrinsics.areEqual(this.childUserId, ((UserChildChangeEvent) other).childUserId);
    }

    public final Long getChildUserId() {
        return this.childUserId;
    }

    public int hashCode() {
        Long l = this.childUserId;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public String toString() {
        return "UserChildChangeEvent(childUserId=" + this.childUserId + ')';
    }
}
