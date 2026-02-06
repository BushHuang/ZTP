package com.xuehai.launcher.common.data.entity;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ$\u0010\u001b\u001a\u0002H\u001c\"\u0006\b\u0000\u0010\u001c\u0018\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u001dH\u0086\b¢\u0006\u0002\u0010\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rHÆ\u0003J_\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010*\u001a\u00020\u0005H\u0016J\u0006\u0010+\u001a\u00020(J\b\u0010,\u001a\u00020\u0007H\u0016R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006-"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/Banner;", "", "id", "", "type", "", "description", "", "title", "createdDate", "detail", "Lcom/xuehai/launcher/common/data/entity/BannerDetail;", "data", "", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuehai/launcher/common/data/entity/BannerDetail;Ljava/util/Map;)V", "getCreatedDate", "()Ljava/lang/String;", "getData", "()Ljava/util/Map;", "getDescription", "getDetail", "()Lcom/xuehai/launcher/common/data/entity/BannerDetail;", "getId", "()J", "getTitle", "getType", "()I", "asObject", "T", "Lcom/xuehai/launcher/common/data/entity/BannerDataAsObject;", "(Lcom/xuehai/launcher/common/data/entity/BannerDataAsObject;)Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "isTypeValid", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Banner {
    private final String createdDate;
    private final Map<String, String> data;
    private final String description;
    private final BannerDetail detail;
    private final long id;
    private final String title;
    private final int type;

    public Banner(long j, int i, String str, String str2, String str3, BannerDetail bannerDetail, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "description");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "createdDate");
        this.id = j;
        this.type = i;
        this.description = str;
        this.title = str2;
        this.createdDate = str3;
        this.detail = bannerDetail;
        this.data = map;
    }

    public Banner(long j, int i, String str, String str2, String str3, BannerDetail bannerDetail, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, i, str, str2, str3, (i2 & 32) != 0 ? null : bannerDetail, (i2 & 64) != 0 ? null : map);
    }

    public final <T> T asObject(BannerDataAsObject<T> description) {
        Intrinsics.checkNotNullParameter(description, "description");
        return description.asObject(getData());
    }

    public final long getId() {
        return this.id;
    }

    public final int getType() {
        return this.type;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getCreatedDate() {
        return this.createdDate;
    }

    public final BannerDetail getDetail() {
        return this.detail;
    }

    public final Map<String, String> component7() {
        return this.data;
    }

    public final Banner copy(long id, int type, String description, String title, String createdDate, BannerDetail detail, Map<String, String> data) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(createdDate, "createdDate");
        return new Banner(id, type, description, title, createdDate, detail, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        if (other != null) {
            return this.id == ((Banner) other).id;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.data.entity.Banner");
    }

    public final String getCreatedDate() {
        return this.createdDate;
    }

    public final Map<String, String> getData() {
        return this.data;
    }

    public final String getDescription() {
        return this.description;
    }

    public final BannerDetail getDetail() {
        return this.detail;
    }

    public final long getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.id);
    }

    public final boolean isTypeValid() {
        int i = this.type;
        return i == 0 || i == 1;
    }

    public String toString() {
        return "Banner(id=" + this.id + ", type=" + this.type + ", description='" + this.description + "', title='" + this.title + "', createdDate='" + this.createdDate + "', detail=" + this.detail + ", data=" + this.data + ')';
    }
}
