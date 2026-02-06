package com.xuehai.launcher.common.data.entity;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\b\u0010\u001b\u001a\u00020\u0005H\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\n\"\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/LogZipPathData;", "", "taskId", "", "zipFilePath", "", "dirFilePath", "logUrl", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDirFilePath", "()Ljava/lang/String;", "getLogUrl", "setLogUrl", "(Ljava/lang/String;)V", "getTaskId", "()J", "getZipFilePath", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LogZipPathData {
    private final String dirFilePath;
    private String logUrl;
    private final long taskId;
    private final String zipFilePath;

    public LogZipPathData(long j, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "zipFilePath");
        Intrinsics.checkNotNullParameter(str2, "dirFilePath");
        this.taskId = j;
        this.zipFilePath = str;
        this.dirFilePath = str2;
        this.logUrl = str3;
    }

    public LogZipPathData(long j, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, (i & 8) != 0 ? null : str3);
    }

    public static LogZipPathData copy$default(LogZipPathData logZipPathData, long j, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = logZipPathData.taskId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = logZipPathData.zipFilePath;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = logZipPathData.dirFilePath;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = logZipPathData.logUrl;
        }
        return logZipPathData.copy(j2, str4, str5, str3);
    }

    public final long getTaskId() {
        return this.taskId;
    }

    public final String getZipFilePath() {
        return this.zipFilePath;
    }

    public final String getDirFilePath() {
        return this.dirFilePath;
    }

    public final String getLogUrl() {
        return this.logUrl;
    }

    public final LogZipPathData copy(long taskId, String zipFilePath, String dirFilePath, String logUrl) {
        Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
        Intrinsics.checkNotNullParameter(dirFilePath, "dirFilePath");
        return new LogZipPathData(taskId, zipFilePath, dirFilePath, logUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogZipPathData)) {
            return false;
        }
        LogZipPathData logZipPathData = (LogZipPathData) other;
        return this.taskId == logZipPathData.taskId && Intrinsics.areEqual(this.zipFilePath, logZipPathData.zipFilePath) && Intrinsics.areEqual(this.dirFilePath, logZipPathData.dirFilePath) && Intrinsics.areEqual(this.logUrl, logZipPathData.logUrl);
    }

    public final String getDirFilePath() {
        return this.dirFilePath;
    }

    public final String getLogUrl() {
        return this.logUrl;
    }

    public final long getTaskId() {
        return this.taskId;
    }

    public final String getZipFilePath() {
        return this.zipFilePath;
    }

    public int hashCode() {
        int iHashCode = ((((C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.taskId) * 31) + this.zipFilePath.hashCode()) * 31) + this.dirFilePath.hashCode()) * 31;
        String str = this.logUrl;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setLogUrl(String str) {
        this.logUrl = str;
    }

    public String toString() {
        return "LogZipPathData(taskId=" + this.taskId + ", zipFilePath='" + this.zipFilePath + "', dirFilePath='" + this.dirFilePath + "', logUrl=" + this.logUrl + ')';
    }
}
