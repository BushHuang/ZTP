package com.xuehai.launcher.common.data.entity;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\b\u0010\u001f\u001a\u00020\u0003H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/xuehai/launcher/common/data/entity/UploadLogData;", "", "logUrl", "", "taskId", "", "mdmVersionName", "osDisplay", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getLogUrl", "()Ljava/lang/String;", "setLogUrl", "(Ljava/lang/String;)V", "getMdmVersionName", "setMdmVersionName", "getOsDisplay", "setOsDisplay", "getTaskId", "()J", "setTaskId", "(J)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UploadLogData {
    private String logUrl;
    private String mdmVersionName;
    private String osDisplay;
    private long taskId;

    public UploadLogData(String str, long j, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "logUrl");
        this.logUrl = str;
        this.taskId = j;
        this.mdmVersionName = str2;
        this.osDisplay = str3;
    }

    public static UploadLogData copy$default(UploadLogData uploadLogData, String str, long j, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uploadLogData.logUrl;
        }
        if ((i & 2) != 0) {
            j = uploadLogData.taskId;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            str2 = uploadLogData.mdmVersionName;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            str3 = uploadLogData.osDisplay;
        }
        return uploadLogData.copy(str, j2, str4, str3);
    }

    public final String getLogUrl() {
        return this.logUrl;
    }

    public final long getTaskId() {
        return this.taskId;
    }

    public final String getMdmVersionName() {
        return this.mdmVersionName;
    }

    public final String getOsDisplay() {
        return this.osDisplay;
    }

    public final UploadLogData copy(String logUrl, long taskId, String mdmVersionName, String osDisplay) {
        Intrinsics.checkNotNullParameter(logUrl, "logUrl");
        return new UploadLogData(logUrl, taskId, mdmVersionName, osDisplay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadLogData)) {
            return false;
        }
        UploadLogData uploadLogData = (UploadLogData) other;
        return Intrinsics.areEqual(this.logUrl, uploadLogData.logUrl) && this.taskId == uploadLogData.taskId && Intrinsics.areEqual(this.mdmVersionName, uploadLogData.mdmVersionName) && Intrinsics.areEqual(this.osDisplay, uploadLogData.osDisplay);
    }

    public final String getLogUrl() {
        return this.logUrl;
    }

    public final String getMdmVersionName() {
        return this.mdmVersionName;
    }

    public final String getOsDisplay() {
        return this.osDisplay;
    }

    public final long getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        int iHashCode = ((this.logUrl.hashCode() * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.taskId)) * 31;
        String str = this.mdmVersionName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.osDisplay;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setLogUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.logUrl = str;
    }

    public final void setMdmVersionName(String str) {
        this.mdmVersionName = str;
    }

    public final void setOsDisplay(String str) {
        this.osDisplay = str;
    }

    public final void setTaskId(long j) {
        this.taskId = j;
    }

    public String toString() {
        return "UploadLogData(logUrl='" + this.logUrl + "', taskId=" + this.taskId + ", mdmVersionName=" + this.mdmVersionName + ", osDisplay=" + this.osDisplay + ')';
    }
}
