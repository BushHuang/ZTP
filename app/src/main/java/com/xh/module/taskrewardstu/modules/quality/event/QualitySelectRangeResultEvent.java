package com.xh.module.taskrewardstu.modules.quality.event;

import com.xh.module.taskrewardstu.modules.quality.QualityTaskTypeEnum;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskRangeHelper;
import com.xh.module.taskrewardstu.modules.quality.widget.catalog.bean.CatalogWarp;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JI\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/event/QualitySelectRangeResultEvent;", "", "type", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "range", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "bookId", "", "bookName", "catalogs", "", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogWarp;", "(Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getBookId", "()Ljava/lang/String;", "getBookName", "getCatalogs", "()Ljava/util/List;", "getRange", "()Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "getType", "()Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualitySelectRangeResultEvent {
    private final String bookId;
    private final String bookName;
    private final List<CatalogWarp> catalogs;
    private final QualityTaskRangeHelper.SelectRange range;
    private final QualityTaskTypeEnum type;

    public QualitySelectRangeResultEvent(QualityTaskTypeEnum qualityTaskTypeEnum, QualityTaskRangeHelper.SelectRange selectRange, String str, String str2, List<CatalogWarp> list) {
        Intrinsics.checkNotNullParameter(qualityTaskTypeEnum, "type");
        this.type = qualityTaskTypeEnum;
        this.range = selectRange;
        this.bookId = str;
        this.bookName = str2;
        this.catalogs = list;
    }

    public QualitySelectRangeResultEvent(QualityTaskTypeEnum qualityTaskTypeEnum, QualityTaskRangeHelper.SelectRange selectRange, String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(qualityTaskTypeEnum, (i & 2) != 0 ? null : selectRange, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : list);
    }

    public static QualitySelectRangeResultEvent copy$default(QualitySelectRangeResultEvent qualitySelectRangeResultEvent, QualityTaskTypeEnum qualityTaskTypeEnum, QualityTaskRangeHelper.SelectRange selectRange, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            qualityTaskTypeEnum = qualitySelectRangeResultEvent.type;
        }
        if ((i & 2) != 0) {
            selectRange = qualitySelectRangeResultEvent.range;
        }
        QualityTaskRangeHelper.SelectRange selectRange2 = selectRange;
        if ((i & 4) != 0) {
            str = qualitySelectRangeResultEvent.bookId;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = qualitySelectRangeResultEvent.bookName;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            list = qualitySelectRangeResultEvent.catalogs;
        }
        return qualitySelectRangeResultEvent.copy(qualityTaskTypeEnum, selectRange2, str3, str4, list);
    }

    public final QualityTaskTypeEnum getType() {
        return this.type;
    }

    public final QualityTaskRangeHelper.SelectRange getRange() {
        return this.range;
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getBookName() {
        return this.bookName;
    }

    public final List<CatalogWarp> component5() {
        return this.catalogs;
    }

    public final QualitySelectRangeResultEvent copy(QualityTaskTypeEnum type, QualityTaskRangeHelper.SelectRange range, String bookId, String bookName, List<CatalogWarp> catalogs) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new QualitySelectRangeResultEvent(type, range, bookId, bookName, catalogs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QualitySelectRangeResultEvent)) {
            return false;
        }
        QualitySelectRangeResultEvent qualitySelectRangeResultEvent = (QualitySelectRangeResultEvent) other;
        return this.type == qualitySelectRangeResultEvent.type && Intrinsics.areEqual(this.range, qualitySelectRangeResultEvent.range) && Intrinsics.areEqual(this.bookId, qualitySelectRangeResultEvent.bookId) && Intrinsics.areEqual(this.bookName, qualitySelectRangeResultEvent.bookName) && Intrinsics.areEqual(this.catalogs, qualitySelectRangeResultEvent.catalogs);
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getBookName() {
        return this.bookName;
    }

    public final List<CatalogWarp> getCatalogs() {
        return this.catalogs;
    }

    public final QualityTaskRangeHelper.SelectRange getRange() {
        return this.range;
    }

    public final QualityTaskTypeEnum getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        QualityTaskRangeHelper.SelectRange selectRange = this.range;
        int iHashCode2 = (iHashCode + (selectRange == null ? 0 : selectRange.hashCode())) * 31;
        String str = this.bookId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bookName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<CatalogWarp> list = this.catalogs;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "QualitySelectRangeResultEvent(type=" + this.type + ", range=" + this.range + ", bookId=" + ((Object) this.bookId) + ", bookName=" + ((Object) this.bookName) + ", catalogs=" + this.catalogs + ')';
    }
}
