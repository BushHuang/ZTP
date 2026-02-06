package com.xh.module.taskrewardstu.modules.quality.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/bean/QualityCatalogBean;", "Ljava/io/Serializable;", "catalogId", "", "catalogName", "bookId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBookId", "()Ljava/lang/String;", "setBookId", "(Ljava/lang/String;)V", "getCatalogId", "setCatalogId", "getCatalogName", "setCatalogName", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityCatalogBean implements Serializable {
    private static final long serialVersionUID = -51;
    private String bookId;
    private String catalogId;
    private String catalogName;

    public QualityCatalogBean() {
        this(null, null, null, 7, null);
    }

    public QualityCatalogBean(String str, String str2, String str3) {
        this.catalogId = str;
        this.catalogName = str2;
        this.bookId = str3;
    }

    public QualityCatalogBean(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }

    public static QualityCatalogBean copy$default(QualityCatalogBean qualityCatalogBean, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qualityCatalogBean.catalogId;
        }
        if ((i & 2) != 0) {
            str2 = qualityCatalogBean.catalogName;
        }
        if ((i & 4) != 0) {
            str3 = qualityCatalogBean.bookId;
        }
        return qualityCatalogBean.copy(str, str2, str3);
    }

    public final String getCatalogId() {
        return this.catalogId;
    }

    public final String getCatalogName() {
        return this.catalogName;
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final QualityCatalogBean copy(String catalogId, String catalogName, String bookId) {
        return new QualityCatalogBean(catalogId, catalogName, bookId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QualityCatalogBean)) {
            return false;
        }
        QualityCatalogBean qualityCatalogBean = (QualityCatalogBean) other;
        return Intrinsics.areEqual(this.catalogId, qualityCatalogBean.catalogId) && Intrinsics.areEqual(this.catalogName, qualityCatalogBean.catalogName) && Intrinsics.areEqual(this.bookId, qualityCatalogBean.bookId);
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getCatalogId() {
        return this.catalogId;
    }

    public final String getCatalogName() {
        return this.catalogName;
    }

    public int hashCode() {
        String str = this.catalogId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.catalogName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bookId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setBookId(String str) {
        this.bookId = str;
    }

    public final void setCatalogId(String str) {
        this.catalogId = str;
    }

    public final void setCatalogName(String str) {
        this.catalogName = str;
    }

    public String toString() {
        return "QualityCatalogBean(catalogId=" + ((Object) this.catalogId) + ", catalogName=" + ((Object) this.catalogName) + ", bookId=" + ((Object) this.bookId) + ')';
    }
}
