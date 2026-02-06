package com.xuehai.launcher.common.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\tHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/NationSchoolTodoItem;", "", "startActivityUri", "", "additionalDisplayInfo", "time", "title", "todoBusinessId", "type", "", "expired", "", "businessId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;)V", "getAdditionalDisplayInfo", "()Ljava/lang/String;", "getBusinessId", "getExpired", "()Z", "getStartActivityUri", "getTime", "getTitle", "getTodoBusinessId", "getType", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NationSchoolTodoItem {
    private final String additionalDisplayInfo;
    private final String businessId;
    private final boolean expired;
    private final String startActivityUri;
    private final String time;
    private final String title;
    private final String todoBusinessId;
    private final int type;

    public NationSchoolTodoItem(String str, String str2, String str3, String str4, String str5, int i, boolean z, String str6) {
        Intrinsics.checkNotNullParameter(str, "startActivityUri");
        Intrinsics.checkNotNullParameter(str2, "additionalDisplayInfo");
        Intrinsics.checkNotNullParameter(str3, "time");
        Intrinsics.checkNotNullParameter(str4, "title");
        Intrinsics.checkNotNullParameter(str5, "todoBusinessId");
        Intrinsics.checkNotNullParameter(str6, "businessId");
        this.startActivityUri = str;
        this.additionalDisplayInfo = str2;
        this.time = str3;
        this.title = str4;
        this.todoBusinessId = str5;
        this.type = i;
        this.expired = z;
        this.businessId = str6;
    }

    public NationSchoolTodoItem(String str, String str2, String str3, String str4, String str5, int i, boolean z, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? -1 : i, (i2 & 64) != 0 ? true : z, str6);
    }

    public final String getStartActivityUri() {
        return this.startActivityUri;
    }

    public final String getAdditionalDisplayInfo() {
        return this.additionalDisplayInfo;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTodoBusinessId() {
        return this.todoBusinessId;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean getExpired() {
        return this.expired;
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final NationSchoolTodoItem copy(String startActivityUri, String additionalDisplayInfo, String time, String title, String todoBusinessId, int type, boolean expired, String businessId) {
        Intrinsics.checkNotNullParameter(startActivityUri, "startActivityUri");
        Intrinsics.checkNotNullParameter(additionalDisplayInfo, "additionalDisplayInfo");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(todoBusinessId, "todoBusinessId");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return new NationSchoolTodoItem(startActivityUri, additionalDisplayInfo, time, title, todoBusinessId, type, expired, businessId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NationSchoolTodoItem)) {
            return false;
        }
        NationSchoolTodoItem nationSchoolTodoItem = (NationSchoolTodoItem) other;
        return Intrinsics.areEqual(this.startActivityUri, nationSchoolTodoItem.startActivityUri) && Intrinsics.areEqual(this.additionalDisplayInfo, nationSchoolTodoItem.additionalDisplayInfo) && Intrinsics.areEqual(this.time, nationSchoolTodoItem.time) && Intrinsics.areEqual(this.title, nationSchoolTodoItem.title) && Intrinsics.areEqual(this.todoBusinessId, nationSchoolTodoItem.todoBusinessId) && this.type == nationSchoolTodoItem.type && this.expired == nationSchoolTodoItem.expired && Intrinsics.areEqual(this.businessId, nationSchoolTodoItem.businessId);
    }

    public final String getAdditionalDisplayInfo() {
        return this.additionalDisplayInfo;
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final boolean getExpired() {
        return this.expired;
    }

    public final String getStartActivityUri() {
        return this.startActivityUri;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTodoBusinessId() {
        return this.todoBusinessId;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.startActivityUri.hashCode() * 31) + this.additionalDisplayInfo.hashCode()) * 31) + this.time.hashCode()) * 31) + this.title.hashCode()) * 31) + this.todoBusinessId.hashCode()) * 31) + this.type) * 31;
        boolean z = this.expired;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((iHashCode + i) * 31) + this.businessId.hashCode();
    }

    public String toString() {
        return "NationSchoolTodoItem(startActivityUri=" + this.startActivityUri + ", additionalDisplayInfo=" + this.additionalDisplayInfo + ", time=" + this.time + ", title=" + this.title + ", todoBusinessId=" + this.todoBusinessId + ", type=" + this.type + ", expired=" + this.expired + ", businessId=" + this.businessId + ')';
    }
}
