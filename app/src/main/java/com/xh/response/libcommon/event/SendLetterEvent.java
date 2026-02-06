package com.xh.response.libcommon.event;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J?\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/xh/response/libcommon/event/SendLetterEvent;", "", "toId", "", "letterId", "sessionType", "ext", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getExt", "()Ljava/util/Map;", "getLetterId", "()Ljava/lang/String;", "getSessionType", "getToId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SendLetterEvent {
    private final Map<String, String> ext;
    private final String letterId;
    private final String sessionType;
    private final String toId;

    public SendLetterEvent(String str, String str2, String str3, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "toId");
        Intrinsics.checkNotNullParameter(str2, "letterId");
        Intrinsics.checkNotNullParameter(str3, "sessionType");
        this.toId = str;
        this.letterId = str2;
        this.sessionType = str3;
        this.ext = map;
    }

    public SendLetterEvent(String str, String str2, String str3, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "SINGLE" : str3, (i & 8) != 0 ? null : map);
    }

    public static SendLetterEvent copy$default(SendLetterEvent sendLetterEvent, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sendLetterEvent.toId;
        }
        if ((i & 2) != 0) {
            str2 = sendLetterEvent.letterId;
        }
        if ((i & 4) != 0) {
            str3 = sendLetterEvent.sessionType;
        }
        if ((i & 8) != 0) {
            map = sendLetterEvent.ext;
        }
        return sendLetterEvent.copy(str, str2, str3, map);
    }

    public final String getToId() {
        return this.toId;
    }

    public final String getLetterId() {
        return this.letterId;
    }

    public final String getSessionType() {
        return this.sessionType;
    }

    public final Map<String, String> component4() {
        return this.ext;
    }

    public final SendLetterEvent copy(String toId, String letterId, String sessionType, Map<String, String> ext) {
        Intrinsics.checkNotNullParameter(toId, "toId");
        Intrinsics.checkNotNullParameter(letterId, "letterId");
        Intrinsics.checkNotNullParameter(sessionType, "sessionType");
        return new SendLetterEvent(toId, letterId, sessionType, ext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendLetterEvent)) {
            return false;
        }
        SendLetterEvent sendLetterEvent = (SendLetterEvent) other;
        return Intrinsics.areEqual(this.toId, sendLetterEvent.toId) && Intrinsics.areEqual(this.letterId, sendLetterEvent.letterId) && Intrinsics.areEqual(this.sessionType, sendLetterEvent.sessionType) && Intrinsics.areEqual(this.ext, sendLetterEvent.ext);
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final String getLetterId() {
        return this.letterId;
    }

    public final String getSessionType() {
        return this.sessionType;
    }

    public final String getToId() {
        return this.toId;
    }

    public int hashCode() {
        int iHashCode = ((((this.toId.hashCode() * 31) + this.letterId.hashCode()) * 31) + this.sessionType.hashCode()) * 31;
        Map<String, String> map = this.ext;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return "SendLetterEvent(toId=" + this.toId + ", letterId=" + this.letterId + ", sessionType=" + this.sessionType + ", ext=" + this.ext + ')';
    }
}
