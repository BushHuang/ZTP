package com.xh.module.taskrewardstu.modules.notification;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/notification/NotificationResp;", "", "content", "", "Lcom/xh/module/taskrewardstu/modules/notification/NotificationDTO;", "(Ljava/util/List;)V", "getContent", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotificationResp {
    private final List<NotificationDTO> content;

    public NotificationResp() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public NotificationResp(List<NotificationDTO> list) {
        this.content = list;
    }

    public NotificationResp(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    public static NotificationResp copy$default(NotificationResp notificationResp, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = notificationResp.content;
        }
        return notificationResp.copy(list);
    }

    public final List<NotificationDTO> component1() {
        return this.content;
    }

    public final NotificationResp copy(List<NotificationDTO> content) {
        return new NotificationResp(content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NotificationResp) && Intrinsics.areEqual(this.content, ((NotificationResp) other).content);
    }

    public final List<NotificationDTO> getContent() {
        return this.content;
    }

    public int hashCode() {
        List<NotificationDTO> list = this.content;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "NotificationResp(content=" + this.content + ')';
    }
}
