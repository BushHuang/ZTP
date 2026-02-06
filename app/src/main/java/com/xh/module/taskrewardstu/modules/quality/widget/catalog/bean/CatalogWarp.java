package com.xh.module.taskrewardstu.modules.quality.widget.catalog.bean;

import com.xh.module.taskrewardstu.http.response.QuickMultipleEntity;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0!2\u0006\u0010\"\u001a\u00020\rH\u0002J\u0006\u0010#\u001a\u00020\u001fJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\bHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003Ja\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\u0006\u00100\u001a\u00020\u0003J\u0006\u00101\u001a\u00020\rJ\t\u00102\u001a\u00020\u0003HÖ\u0001J\u001e\u0010\f\u001a\u00020\r2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0!2\u0006\u0010\"\u001a\u00020\rH\u0002J\u0006\u00103\u001a\u00020\rJ\u0006\u00104\u001a\u00020\u0003J\t\u00105\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013¨\u00066"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogWarp;", "Lcom/xh/module/taskrewardstu/http/response/QuickMultipleEntity;", "level", "", "catalog", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogBean;", "index", "child", "", "catalogId", "", "parentCatalogId", "isSelect", "", "itemType", "(ILcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogBean;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;ZI)V", "getCatalog", "()Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogBean;", "getCatalogId", "()Ljava/lang/String;", "getChild", "()Ljava/util/List;", "getIndex", "()I", "()Z", "setSelect", "(Z)V", "getItemType", "getLevel", "getParentCatalogId", "bindSelect", "", "select", "", "supAll", "bindSelectWithChild", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "getSortIndex", "hasSon", "hashCode", "isTopLevel", "sonCount", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CatalogWarp extends QuickMultipleEntity {
    private final CatalogBean catalog;
    private final String catalogId;
    private final List<CatalogWarp> child;
    private final int index;
    private boolean isSelect;
    private final int itemType;
    private final int level;
    private final String parentCatalogId;

    public CatalogWarp(int i, CatalogBean catalogBean, int i2, List<CatalogWarp> list, String str, String str2, boolean z, int i3) {
        Intrinsics.checkNotNullParameter(catalogBean, "catalog");
        Intrinsics.checkNotNullParameter(str, "catalogId");
        Intrinsics.checkNotNullParameter(str2, "parentCatalogId");
        this.level = i;
        this.catalog = catalogBean;
        this.index = i2;
        this.child = list;
        this.catalogId = str;
        this.parentCatalogId = str2;
        this.isSelect = z;
        this.itemType = i3;
    }

    public CatalogWarp(int i, CatalogBean catalogBean, int i2, List list, String str, String str2, boolean z, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        String str4;
        List list2 = (i4 & 8) != 0 ? null : list;
        if ((i4 & 16) != 0) {
            String catalogId = catalogBean.getCatalogId();
            str3 = catalogId == null ? "" : catalogId;
        } else {
            str3 = str;
        }
        if ((i4 & 32) != 0) {
            String parentCatalogId = catalogBean.getParentCatalogId();
            str4 = parentCatalogId == null ? "" : parentCatalogId;
        } else {
            str4 = str2;
        }
        this(i, catalogBean, i2, list2, str3, str4, (i4 & 64) != 0 ? false : z, (i4 & 128) != 0 ? i : i3);
    }

    private final void bindSelect(List<String> select, boolean supAll) {
        this.isSelect = isSelect(select, supAll);
    }

    private final boolean isSelect(List<String> select, boolean supAll) {
        if (!isTopLevel()) {
            return select.contains(this.catalogId);
        }
        if (!supAll) {
            return false;
        }
        List<CatalogWarp> list = this.child;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<T> it = this.child.iterator();
        while (it.hasNext()) {
            ((CatalogWarp) it.next()).bindSelect(select, supAll);
        }
        List<CatalogWarp> list2 = this.child;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!((CatalogWarp) it2.next()).isSelect()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void bindSelectWithChild() {
        if (isTopLevel()) {
            List<CatalogWarp> list = this.child;
            boolean z = false;
            if (list != null) {
                List<CatalogWarp> list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    z = true;
                } else {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (!((CatalogWarp) it.next()).isSelect()) {
                            break;
                        }
                    }
                    z = true;
                }
            }
            this.isSelect = z;
        }
    }

    public final int getLevel() {
        return this.level;
    }

    public final CatalogBean getCatalog() {
        return this.catalog;
    }

    public final int getIndex() {
        return this.index;
    }

    public final List<CatalogWarp> component4() {
        return this.child;
    }

    public final String getCatalogId() {
        return this.catalogId;
    }

    public final String getParentCatalogId() {
        return this.parentCatalogId;
    }

    public final boolean getIsSelect() {
        return this.isSelect;
    }

    public final int component8() {
        return getItemType();
    }

    public final CatalogWarp copy(int level, CatalogBean catalog, int index, List<CatalogWarp> child, String catalogId, String parentCatalogId, boolean isSelect, int itemType) {
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(catalogId, "catalogId");
        Intrinsics.checkNotNullParameter(parentCatalogId, "parentCatalogId");
        return new CatalogWarp(level, catalog, index, child, catalogId, parentCatalogId, isSelect, itemType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogWarp)) {
            return false;
        }
        CatalogWarp catalogWarp = (CatalogWarp) other;
        return this.level == catalogWarp.level && Intrinsics.areEqual(this.catalog, catalogWarp.catalog) && this.index == catalogWarp.index && Intrinsics.areEqual(this.child, catalogWarp.child) && Intrinsics.areEqual(this.catalogId, catalogWarp.catalogId) && Intrinsics.areEqual(this.parentCatalogId, catalogWarp.parentCatalogId) && this.isSelect == catalogWarp.isSelect && getItemType() == catalogWarp.getItemType();
    }

    public final CatalogBean getCatalog() {
        return this.catalog;
    }

    public final String getCatalogId() {
        return this.catalogId;
    }

    public final List<CatalogWarp> getChild() {
        return this.child;
    }

    public final int getIndex() {
        return this.index;
    }

    @Override
    public int getItemType() {
        return this.itemType;
    }

    public final int getLevel() {
        return this.level;
    }

    public final String getParentCatalogId() {
        return this.parentCatalogId;
    }

    public final int getSortIndex() {
        return this.catalog.getCatalogIndex();
    }

    public final boolean hasSon() {
        List<CatalogWarp> list = this.child;
        return !(list == null || list.isEmpty());
    }

    public int hashCode() {
        int iHashCode = ((((this.level * 31) + this.catalog.hashCode()) * 31) + this.index) * 31;
        List<CatalogWarp> list = this.child;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.catalogId.hashCode()) * 31) + this.parentCatalogId.hashCode()) * 31;
        boolean z = this.isSelect;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((iHashCode2 + i) * 31) + getItemType();
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final boolean isTopLevel() {
        return this.level == 0;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public final int sonCount() {
        List<CatalogWarp> list = this.child;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public String toString() {
        return "CatalogWarp(level=" + this.level + ", catalog=" + this.catalog + ", index=" + this.index + ", child=" + this.child + ", catalogId=" + this.catalogId + ", parentCatalogId=" + this.parentCatalogId + ", isSelect=" + this.isSelect + ", itemType=" + getItemType() + ')';
    }
}
