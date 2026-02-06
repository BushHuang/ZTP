package com.xh.module.taskrewardstu.modules.quality.widget.catalog.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003JA\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\u0006\u0010\u001b\u001a\u00020\u0018J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogBean;", "", "catalogId", "", "catalogIndex", "", "catalogName", "parentCatalogId", "successNum", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "getCatalogId", "()Ljava/lang/String;", "getCatalogIndex", "()I", "getCatalogName", "getParentCatalogId", "getSuccessNum", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "isTopLevel", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CatalogBean {
    private final String catalogId;
    private final int catalogIndex;
    private final String catalogName;
    private final String parentCatalogId;
    private final int successNum;

    public CatalogBean() {
        this(null, 0, null, null, 0, 31, null);
    }

    public CatalogBean(String str, int i, String str2, String str3, int i2) {
        this.catalogId = str;
        this.catalogIndex = i;
        this.catalogName = str2;
        this.parentCatalogId = str3;
        this.successNum = i2;
    }

    public CatalogBean(String str, int i, String str2, String str3, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? null : str2, (i3 & 8) == 0 ? str3 : null, (i3 & 16) != 0 ? 0 : i2);
    }

    public static CatalogBean copy$default(CatalogBean catalogBean, String str, int i, String str2, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = catalogBean.catalogId;
        }
        if ((i3 & 2) != 0) {
            i = catalogBean.catalogIndex;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            str2 = catalogBean.catalogName;
        }
        String str4 = str2;
        if ((i3 & 8) != 0) {
            str3 = catalogBean.parentCatalogId;
        }
        String str5 = str3;
        if ((i3 & 16) != 0) {
            i2 = catalogBean.successNum;
        }
        return catalogBean.copy(str, i4, str4, str5, i2);
    }

    public final String getCatalogId() {
        return this.catalogId;
    }

    public final int getCatalogIndex() {
        return this.catalogIndex;
    }

    public final String getCatalogName() {
        return this.catalogName;
    }

    public final String getParentCatalogId() {
        return this.parentCatalogId;
    }

    public final int getSuccessNum() {
        return this.successNum;
    }

    public final CatalogBean copy(String catalogId, int catalogIndex, String catalogName, String parentCatalogId, int successNum) {
        return new CatalogBean(catalogId, catalogIndex, catalogName, parentCatalogId, successNum);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogBean)) {
            return false;
        }
        CatalogBean catalogBean = (CatalogBean) other;
        return Intrinsics.areEqual(this.catalogId, catalogBean.catalogId) && this.catalogIndex == catalogBean.catalogIndex && Intrinsics.areEqual(this.catalogName, catalogBean.catalogName) && Intrinsics.areEqual(this.parentCatalogId, catalogBean.parentCatalogId) && this.successNum == catalogBean.successNum;
    }

    public final String getCatalogId() {
        return this.catalogId;
    }

    public final int getCatalogIndex() {
        return this.catalogIndex;
    }

    public final String getCatalogName() {
        return this.catalogName;
    }

    public final String getParentCatalogId() {
        return this.parentCatalogId;
    }

    public final int getSuccessNum() {
        return this.successNum;
    }

    public int hashCode() {
        String str = this.catalogId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.catalogIndex) * 31;
        String str2 = this.catalogName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.parentCatalogId;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.successNum;
    }

    public final boolean isTopLevel() {
        String str = this.parentCatalogId;
        return (str == null || str.length() == 0) || Intrinsics.areEqual("0", this.parentCatalogId);
    }

    public String toString() {
        return "CatalogBean(catalogId=" + ((Object) this.catalogId) + ", catalogIndex=" + this.catalogIndex + ", catalogName=" + ((Object) this.catalogName) + ", parentCatalogId=" + ((Object) this.parentCatalogId) + ", successNum=" + this.successNum + ')';
    }
}
