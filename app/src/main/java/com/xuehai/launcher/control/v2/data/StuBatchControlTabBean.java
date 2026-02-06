package com.xuehai.launcher.control.v2.data;

import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/StuBatchControlTabBean;", "", "tabName", "", "fragment", "Landroidx/fragment/app/Fragment;", "(Ljava/lang/String;Landroidx/fragment/app/Fragment;)V", "getFragment", "()Landroidx/fragment/app/Fragment;", "getTabName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StuBatchControlTabBean {
    private final Fragment fragment;
    private final String tabName;

    public StuBatchControlTabBean(String str, Fragment fragment) {
        Intrinsics.checkNotNullParameter(str, "tabName");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.tabName = str;
        this.fragment = fragment;
    }

    public static StuBatchControlTabBean copy$default(StuBatchControlTabBean stuBatchControlTabBean, String str, Fragment fragment, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stuBatchControlTabBean.tabName;
        }
        if ((i & 2) != 0) {
            fragment = stuBatchControlTabBean.fragment;
        }
        return stuBatchControlTabBean.copy(str, fragment);
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final StuBatchControlTabBean copy(String tabName, Fragment fragment) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new StuBatchControlTabBean(tabName, fragment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StuBatchControlTabBean)) {
            return false;
        }
        StuBatchControlTabBean stuBatchControlTabBean = (StuBatchControlTabBean) other;
        return Intrinsics.areEqual(this.tabName, stuBatchControlTabBean.tabName) && Intrinsics.areEqual(this.fragment, stuBatchControlTabBean.fragment);
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public int hashCode() {
        return (this.tabName.hashCode() * 31) + this.fragment.hashCode();
    }

    public String toString() {
        return "StuBatchControlTabBean(tabName=" + this.tabName + ", fragment=" + this.fragment + ')';
    }
}
