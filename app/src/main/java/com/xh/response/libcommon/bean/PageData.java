package com.xh.response.libcommon.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006HÆ\u0003J+\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/xh/response/libcommon/bean/PageData;", "T", "", "isRefresh", "", "data", "", "(ZLjava/util/List;)V", "getData", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PageData<T> {
    private final List<T> data;
    private final boolean isRefresh;

    public PageData(boolean z, List<T> list) {
        this.isRefresh = z;
        this.data = list;
    }

    public static PageData copy$default(PageData pageData, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = pageData.isRefresh;
        }
        if ((i & 2) != 0) {
            list = pageData.data;
        }
        return pageData.copy(z, list);
    }

    public final boolean getIsRefresh() {
        return this.isRefresh;
    }

    public final List<T> component2() {
        return this.data;
    }

    public final PageData<T> copy(boolean isRefresh, List<T> data) {
        return new PageData<>(isRefresh, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageData)) {
            return false;
        }
        PageData pageData = (PageData) other;
        return this.isRefresh == pageData.isRefresh && Intrinsics.areEqual(this.data, pageData.data);
    }

    public final List<T> getData() {
        return this.data;
    }

    public int hashCode() {
        boolean z = this.isRefresh;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        List<T> list = this.data;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public String toString() {
        return "PageData(isRefresh=" + this.isRefresh + ", data=" + this.data + ')';
    }
}
