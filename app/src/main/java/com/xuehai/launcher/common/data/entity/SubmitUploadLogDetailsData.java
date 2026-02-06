package com.xuehai.launcher.common.data.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\b\u0010\u0010\u001a\u00020\u0011H\u0016R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/SubmitUploadLogDetailsData;", "", "details", "", "Lcom/xuehai/launcher/common/data/entity/UploadLogData;", "(Ljava/util/List;)V", "getDetails", "()Ljava/util/List;", "setDetails", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SubmitUploadLogDetailsData {
    private List<UploadLogData> details;

    public SubmitUploadLogDetailsData(List<UploadLogData> list) {
        Intrinsics.checkNotNullParameter(list, "details");
        this.details = list;
    }

    public static SubmitUploadLogDetailsData copy$default(SubmitUploadLogDetailsData submitUploadLogDetailsData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = submitUploadLogDetailsData.details;
        }
        return submitUploadLogDetailsData.copy(list);
    }

    public final List<UploadLogData> component1() {
        return this.details;
    }

    public final SubmitUploadLogDetailsData copy(List<UploadLogData> details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return new SubmitUploadLogDetailsData(details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SubmitUploadLogDetailsData) && Intrinsics.areEqual(this.details, ((SubmitUploadLogDetailsData) other).details);
    }

    public final List<UploadLogData> getDetails() {
        return this.details;
    }

    public int hashCode() {
        return this.details.hashCode();
    }

    public final void setDetails(List<UploadLogData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.details = list;
    }

    public String toString() {
        return "SubmitUploadLogDetailsData(details=" + this.details + ')';
    }
}
