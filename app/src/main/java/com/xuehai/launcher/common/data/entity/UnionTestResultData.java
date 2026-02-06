package com.xuehai.launcher.common.data.entity;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u0016¨\u0006'"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/UnionTestResultData;", "", "totalScore", "", "rankInClass", "rankInSchool", "rank", "examinationId", "reportId", "reportName", "reportTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExaminationId", "()Ljava/lang/String;", "getRank", "getRankInClass", "getRankInSchool", "getReportId", "getReportName", "getReportTime", "getTotalScore", "setTotalScore", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "AsData", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UnionTestResultData {

    public static final Companion INSTANCE = new Companion(null);
    private static final String NA = "";
    private final String examinationId;
    private final String rank;
    private final String rankInClass;
    private final String rankInSchool;
    private final String reportId;
    private final String reportName;
    private final String reportTime;
    private String totalScore;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/UnionTestResultData$AsData;", "Lcom/xuehai/launcher/common/data/entity/BannerDataAsObject;", "Lcom/xuehai/launcher/common/data/entity/UnionTestResultData;", "()V", "NA", "", "asObject", "data", "", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements BannerDataAsObject<UnionTestResultData> {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override
        public UnionTestResultData asObject(Map<String, String> data) {
            if (data == null) {
                return new UnionTestResultData("", "", "", "", "", "", "", "");
            }
            String str = data.get("totalScore");
            if (str == null) {
                str = "";
            }
            String str2 = data.get("classRank");
            if (str2 == null) {
                str2 = "";
            }
            String str3 = data.get("schoolRank");
            if (str3 == null) {
                str3 = "";
            }
            String str4 = data.get("examinationRank");
            if (str4 == null) {
                str4 = "";
            }
            String str5 = data.get("examinationId");
            if (str5 == null) {
                str5 = "";
            }
            String str6 = data.get("reportId");
            if (str6 == null) {
                str6 = "";
            }
            String str7 = data.get("reportName");
            if (str7 == null) {
                str7 = "";
            }
            String str8 = data.get("time");
            return new UnionTestResultData(str, str2, str3, str4, str5, str6, str7, str8 == null ? "" : str8);
        }

        @Override
        public UnionTestResultData asObject(Map map) {
            return asObject((Map<String, String>) map);
        }
    }

    public UnionTestResultData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(str, "totalScore");
        Intrinsics.checkNotNullParameter(str2, "rankInClass");
        Intrinsics.checkNotNullParameter(str3, "rankInSchool");
        Intrinsics.checkNotNullParameter(str4, "rank");
        Intrinsics.checkNotNullParameter(str5, "examinationId");
        Intrinsics.checkNotNullParameter(str6, "reportId");
        Intrinsics.checkNotNullParameter(str7, "reportName");
        Intrinsics.checkNotNullParameter(str8, "reportTime");
        this.totalScore = str;
        this.rankInClass = str2;
        this.rankInSchool = str3;
        this.rank = str4;
        this.examinationId = str5;
        this.reportId = str6;
        this.reportName = str7;
        this.reportTime = str8;
    }

    public final String getTotalScore() {
        return this.totalScore;
    }

    public final String getRankInClass() {
        return this.rankInClass;
    }

    public final String getRankInSchool() {
        return this.rankInSchool;
    }

    public final String getRank() {
        return this.rank;
    }

    public final String getExaminationId() {
        return this.examinationId;
    }

    public final String getReportId() {
        return this.reportId;
    }

    public final String getReportName() {
        return this.reportName;
    }

    public final String getReportTime() {
        return this.reportTime;
    }

    public final UnionTestResultData copy(String totalScore, String rankInClass, String rankInSchool, String rank, String examinationId, String reportId, String reportName, String reportTime) {
        Intrinsics.checkNotNullParameter(totalScore, "totalScore");
        Intrinsics.checkNotNullParameter(rankInClass, "rankInClass");
        Intrinsics.checkNotNullParameter(rankInSchool, "rankInSchool");
        Intrinsics.checkNotNullParameter(rank, "rank");
        Intrinsics.checkNotNullParameter(examinationId, "examinationId");
        Intrinsics.checkNotNullParameter(reportId, "reportId");
        Intrinsics.checkNotNullParameter(reportName, "reportName");
        Intrinsics.checkNotNullParameter(reportTime, "reportTime");
        return new UnionTestResultData(totalScore, rankInClass, rankInSchool, rank, examinationId, reportId, reportName, reportTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnionTestResultData)) {
            return false;
        }
        UnionTestResultData unionTestResultData = (UnionTestResultData) other;
        return Intrinsics.areEqual(this.totalScore, unionTestResultData.totalScore) && Intrinsics.areEqual(this.rankInClass, unionTestResultData.rankInClass) && Intrinsics.areEqual(this.rankInSchool, unionTestResultData.rankInSchool) && Intrinsics.areEqual(this.rank, unionTestResultData.rank) && Intrinsics.areEqual(this.examinationId, unionTestResultData.examinationId) && Intrinsics.areEqual(this.reportId, unionTestResultData.reportId) && Intrinsics.areEqual(this.reportName, unionTestResultData.reportName) && Intrinsics.areEqual(this.reportTime, unionTestResultData.reportTime);
    }

    public final String getExaminationId() {
        return this.examinationId;
    }

    public final String getRank() {
        return this.rank;
    }

    public final String getRankInClass() {
        return this.rankInClass;
    }

    public final String getRankInSchool() {
        return this.rankInSchool;
    }

    public final String getReportId() {
        return this.reportId;
    }

    public final String getReportName() {
        return this.reportName;
    }

    public final String getReportTime() {
        return this.reportTime;
    }

    public final String getTotalScore() {
        return this.totalScore;
    }

    public int hashCode() {
        return (((((((((((((this.totalScore.hashCode() * 31) + this.rankInClass.hashCode()) * 31) + this.rankInSchool.hashCode()) * 31) + this.rank.hashCode()) * 31) + this.examinationId.hashCode()) * 31) + this.reportId.hashCode()) * 31) + this.reportName.hashCode()) * 31) + this.reportTime.hashCode();
    }

    public final void setTotalScore(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.totalScore = str;
    }

    public String toString() {
        return "UnionTestResultData(totalScore=" + this.totalScore + ", rankInClass=" + this.rankInClass + ", rankInSchool=" + this.rankInSchool + ", rank=" + this.rank + ", examinationId=" + this.examinationId + ", reportId=" + this.reportId + ", reportName=" + this.reportName + ", reportTime=" + this.reportTime + ')';
    }
}
