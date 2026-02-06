package com.xuehai.launcher.common.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/ResourceUpdateBean;", "", "dataCodes", "", "intervalTime", "", "version", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "getDataCodes", "()Ljava/lang/String;", "setDataCodes", "(Ljava/lang/String;)V", "getIntervalTime", "()Ljava/lang/Long;", "setIntervalTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getVersion", "setVersion", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/xuehai/launcher/common/data/entity/ResourceUpdateBean;", "equals", "", "other", "hashCode", "", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ResourceUpdateBean {
    private String dataCodes;
    private Long intervalTime;
    private Long version;

    public ResourceUpdateBean(String str, Long l, Long l2) {
        this.dataCodes = str;
        this.intervalTime = l;
        this.version = l2;
    }

    public static ResourceUpdateBean copy$default(ResourceUpdateBean resourceUpdateBean, String str, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resourceUpdateBean.dataCodes;
        }
        if ((i & 2) != 0) {
            l = resourceUpdateBean.intervalTime;
        }
        if ((i & 4) != 0) {
            l2 = resourceUpdateBean.version;
        }
        return resourceUpdateBean.copy(str, l, l2);
    }

    public final String getDataCodes() {
        return this.dataCodes;
    }

    public final Long getIntervalTime() {
        return this.intervalTime;
    }

    public final Long getVersion() {
        return this.version;
    }

    public final ResourceUpdateBean copy(String dataCodes, Long intervalTime, Long version) {
        return new ResourceUpdateBean(dataCodes, intervalTime, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceUpdateBean)) {
            return false;
        }
        ResourceUpdateBean resourceUpdateBean = (ResourceUpdateBean) other;
        return Intrinsics.areEqual(this.dataCodes, resourceUpdateBean.dataCodes) && Intrinsics.areEqual(this.intervalTime, resourceUpdateBean.intervalTime) && Intrinsics.areEqual(this.version, resourceUpdateBean.version);
    }

    public final String getDataCodes() {
        return this.dataCodes;
    }

    public final Long getIntervalTime() {
        return this.intervalTime;
    }

    public final Long getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.dataCodes;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.intervalTime;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.version;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final void setDataCodes(String str) {
        this.dataCodes = str;
    }

    public final void setIntervalTime(Long l) {
        this.intervalTime = l;
    }

    public final void setVersion(Long l) {
        this.version = l;
    }

    public String toString() {
        return "ResourceUpdateBean(dataCodes=" + this.dataCodes + ", intervalTime=" + this.intervalTime + ", version=" + this.version + ')';
    }
}
