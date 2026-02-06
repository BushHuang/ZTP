package com.xh.module.taskrewardstu.modules.reciver;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/reciver/PushRefreshBean;", "", "refreshStartTime", "", "refreshEndTime", "content", "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getRefreshEndTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRefreshStartTime", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/xh/module/taskrewardstu/modules/reciver/PushRefreshBean;", "equals", "", "other", "hashCode", "", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PushRefreshBean {
    private final String content;
    private final Long refreshEndTime;
    private final Long refreshStartTime;

    public PushRefreshBean(Long l, Long l2, String str) {
        this.refreshStartTime = l;
        this.refreshEndTime = l2;
        this.content = str;
    }

    public static PushRefreshBean copy$default(PushRefreshBean pushRefreshBean, Long l, Long l2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            l = pushRefreshBean.refreshStartTime;
        }
        if ((i & 2) != 0) {
            l2 = pushRefreshBean.refreshEndTime;
        }
        if ((i & 4) != 0) {
            str = pushRefreshBean.content;
        }
        return pushRefreshBean.copy(l, l2, str);
    }

    public final Long getRefreshStartTime() {
        return this.refreshStartTime;
    }

    public final Long getRefreshEndTime() {
        return this.refreshEndTime;
    }

    public final String getContent() {
        return this.content;
    }

    public final PushRefreshBean copy(Long refreshStartTime, Long refreshEndTime, String content) {
        return new PushRefreshBean(refreshStartTime, refreshEndTime, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushRefreshBean)) {
            return false;
        }
        PushRefreshBean pushRefreshBean = (PushRefreshBean) other;
        return Intrinsics.areEqual(this.refreshStartTime, pushRefreshBean.refreshStartTime) && Intrinsics.areEqual(this.refreshEndTime, pushRefreshBean.refreshEndTime) && Intrinsics.areEqual(this.content, pushRefreshBean.content);
    }

    public final String getContent() {
        return this.content;
    }

    public final Long getRefreshEndTime() {
        return this.refreshEndTime;
    }

    public final Long getRefreshStartTime() {
        return this.refreshStartTime;
    }

    public int hashCode() {
        Long l = this.refreshStartTime;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.refreshEndTime;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.content;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PushRefreshBean(refreshStartTime=" + this.refreshStartTime + ", refreshEndTime=" + this.refreshEndTime + ", content=" + ((Object) this.content) + ')';
    }
}
