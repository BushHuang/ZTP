package com.xh.module.taskrewardstu.modules.quality.net;

import com.xh.module.taskrewardstu.modules.quality.widget.catalog.bean.CatalogBean;
import com.xh.module.taskrewardstu.modules.quality.widget.catalog.bean.CatalogWarp;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0002\u0010\nJ8\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0002J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0001J>\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0013\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J \u0010#\u001a\u00020$2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020 J\t\u0010%\u001a\u00020\u001eHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006'"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/net/QualityBook;", "", "bookId", "", "bookName", "catalogs", "", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogBean;", "catalogWarps", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogWarp;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getBookId", "()Ljava/lang/String;", "getBookName", "getCatalogWarps", "()Ljava/util/List;", "setCatalogWarps", "(Ljava/util/List;)V", "getCatalogs", "bindChild", "id", "select", "component1", "component2", "component3", "component4", "copy", "createTop", "catalog", "index", "", "supAll", "", "equals", "other", "handleWarp", "", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityBook {
    private final String bookId;
    private final String bookName;
    private List<CatalogWarp> catalogWarps;
    private final List<CatalogBean> catalogs;

    public QualityBook() {
        this(null, null, null, null, 15, null);
    }

    public QualityBook(String str, String str2, List<CatalogBean> list, List<CatalogWarp> list2) {
        this.bookId = str;
        this.bookName = str2;
        this.catalogs = list;
        this.catalogWarps = list2;
    }

    public QualityBook(String str, String str2, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2);
    }

    private final List<CatalogWarp> bindChild(String id, List<CatalogBean> catalogs, List<String> select) {
        CatalogWarp catalogWarp;
        String str = id;
        if (str == null || str.length() == 0) {
            return null;
        }
        int i = -1;
        ArrayList arrayList = new ArrayList();
        for (CatalogBean catalogBean : catalogs) {
            if (Intrinsics.areEqual(catalogBean.getParentCatalogId(), id)) {
                i++;
                catalogWarp = new CatalogWarp(1, catalogBean, i, null, null, null, false, 0, 248, null);
                catalogWarp.setSelect(select == null ? false : select.contains(catalogWarp.getCatalogId()));
            } else {
                catalogWarp = (CatalogWarp) null;
            }
            if (catalogWarp != null) {
                arrayList.add(catalogWarp);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((CatalogWarp) t).getSortIndex()), Integer.valueOf(((CatalogWarp) t2).getSortIndex()));
            }
        });
    }

    public static QualityBook copy$default(QualityBook qualityBook, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qualityBook.bookId;
        }
        if ((i & 2) != 0) {
            str2 = qualityBook.bookName;
        }
        if ((i & 4) != 0) {
            list = qualityBook.catalogs;
        }
        if ((i & 8) != 0) {
            list2 = qualityBook.catalogWarps;
        }
        return qualityBook.copy(str, str2, list, list2);
    }

    private final CatalogWarp createTop(CatalogBean catalog, int index, List<CatalogBean> catalogs, List<String> select, boolean supAll) {
        CatalogWarp catalogWarp = new CatalogWarp(0, catalog, index, bindChild(catalog.getCatalogId(), catalogs, select), null, null, false, 0, 240, null);
        if (supAll) {
            catalogWarp.bindSelectWithChild();
        }
        return catalogWarp;
    }

    public static void handleWarp$default(QualityBook qualityBook, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        qualityBook.handleWarp(list, z);
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getBookName() {
        return this.bookName;
    }

    public final List<CatalogBean> component3() {
        return this.catalogs;
    }

    public final List<CatalogWarp> component4() {
        return this.catalogWarps;
    }

    public final QualityBook copy(String bookId, String bookName, List<CatalogBean> catalogs, List<CatalogWarp> catalogWarps) {
        return new QualityBook(bookId, bookName, catalogs, catalogWarps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QualityBook)) {
            return false;
        }
        QualityBook qualityBook = (QualityBook) other;
        return Intrinsics.areEqual(this.bookId, qualityBook.bookId) && Intrinsics.areEqual(this.bookName, qualityBook.bookName) && Intrinsics.areEqual(this.catalogs, qualityBook.catalogs) && Intrinsics.areEqual(this.catalogWarps, qualityBook.catalogWarps);
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getBookName() {
        return this.bookName;
    }

    public final List<CatalogWarp> getCatalogWarps() {
        return this.catalogWarps;
    }

    public final List<CatalogBean> getCatalogs() {
        return this.catalogs;
    }

    public final void handleWarp(List<String> select, boolean supAll) {
        int i;
        CatalogWarp catalogWarpCreateTop;
        List<CatalogBean> list = this.catalogs;
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = -1;
        ArrayList arrayList = new ArrayList();
        for (CatalogBean catalogBean : list) {
            if (catalogBean.isTopLevel()) {
                i = i2 + 1;
                catalogWarpCreateTop = createTop(catalogBean, i, list, select, supAll);
            } else {
                i = i2;
                catalogWarpCreateTop = (CatalogWarp) null;
            }
            if (catalogWarpCreateTop != null) {
                arrayList.add(catalogWarpCreateTop);
            }
            i2 = i;
        }
        this.catalogWarps = CollectionsKt.sortedWith(arrayList, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((CatalogWarp) t).getSortIndex()), Integer.valueOf(((CatalogWarp) t2).getSortIndex()));
            }
        });
    }

    public int hashCode() {
        String str = this.bookId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bookName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<CatalogBean> list = this.catalogs;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<CatalogWarp> list2 = this.catalogWarps;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setCatalogWarps(List<CatalogWarp> list) {
        this.catalogWarps = list;
    }

    public String toString() {
        return "QualityBook(bookId=" + ((Object) this.bookId) + ", bookName=" + ((Object) this.bookName) + ", catalogs=" + this.catalogs + ", catalogWarps=" + this.catalogWarps + ')';
    }
}
