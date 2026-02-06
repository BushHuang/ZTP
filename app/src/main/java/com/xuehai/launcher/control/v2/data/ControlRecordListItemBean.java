package com.xuehai.launcher.control.v2.data;

import com.xuehai.launcher.common.data.entity.RecordContentBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ControlRecordListItemBean;", "", "isRefresh", "", "isLastPage", "content", "", "Lcom/xuehai/launcher/common/data/entity/RecordContentBean;", "(ZZLjava/util/List;)V", "getContent", "()Ljava/util/List;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlRecordListItemBean {
    private final List<RecordContentBean> content;
    private final boolean isLastPage;
    private final boolean isRefresh;

    public ControlRecordListItemBean(boolean z, boolean z2, List<RecordContentBean> list) {
        this.isRefresh = z;
        this.isLastPage = z2;
        this.content = list;
    }

    public ControlRecordListItemBean(boolean z, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : list);
    }

    public static ControlRecordListItemBean copy$default(ControlRecordListItemBean controlRecordListItemBean, boolean z, boolean z2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = controlRecordListItemBean.isRefresh;
        }
        if ((i & 2) != 0) {
            z2 = controlRecordListItemBean.isLastPage;
        }
        if ((i & 4) != 0) {
            list = controlRecordListItemBean.content;
        }
        return controlRecordListItemBean.copy(z, z2, list);
    }

    public final boolean getIsRefresh() {
        return this.isRefresh;
    }

    public final boolean getIsLastPage() {
        return this.isLastPage;
    }

    public final List<RecordContentBean> component3() {
        return this.content;
    }

    public final ControlRecordListItemBean copy(boolean isRefresh, boolean isLastPage, List<RecordContentBean> content) {
        return new ControlRecordListItemBean(isRefresh, isLastPage, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ControlRecordListItemBean)) {
            return false;
        }
        ControlRecordListItemBean controlRecordListItemBean = (ControlRecordListItemBean) other;
        return this.isRefresh == controlRecordListItemBean.isRefresh && this.isLastPage == controlRecordListItemBean.isLastPage && Intrinsics.areEqual(this.content, controlRecordListItemBean.content);
    }

    public final List<RecordContentBean> getContent() {
        return this.content;
    }

    public int hashCode() {
        boolean z = this.isRefresh;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.isLastPage;
        int i2 = (i + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        List<RecordContentBean> list = this.content;
        return i2 + (list == null ? 0 : list.hashCode());
    }

    public final boolean isLastPage() {
        return this.isLastPage;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public String toString() {
        return "ControlRecordListItemBean(isRefresh=" + this.isRefresh + ", isLastPage=" + this.isLastPage + ", content=" + this.content + ')';
    }
}
