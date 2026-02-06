package com.xh.module.taskrewardstu.http.request;

import com.xh.module.taskrewardstu.modules.quality.bean.QualityCatalogBean;
import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bT\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bí\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001cJ\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\tHÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010.J\u0011\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003J\u0010\u0010W\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00103J\u0011\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00103J\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\\\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010]\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00103J\t\u0010^\u001a\u00020\u0005HÆ\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010.J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010b\u001a\u00020\tHÆ\u0003J\u0010\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0080\u0002\u0010g\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010hJ\u0013\u0010i\u001a\u00020j2\b\u0010k\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010l\u001a\u00020\tHÖ\u0001J\u000e\u0010C\u001a\u00020m2\u0006\u0010n\u001a\u00020jJ\t\u0010o\u001a\u00020\u0005HÖ\u0001R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\"\"\u0004\b8\u0010$R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\"\"\u0004\b:\u0010$R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010$R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b=\u00103\"\u0004\b>\u00105R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\"\"\u0004\b@\u0010$R\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010B\"\u0004\bF\u0010DR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\bG\u0010.\"\u0004\bH\u00100R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\bI\u0010.\"\u0004\bJ\u00100R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\bK\u0010.\"\u0004\bL\u00100R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\"\"\u0004\bN\u0010$R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\bO\u00103\"\u0004\bP\u00105R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\bQ\u00103\"\u0004\bR\u00105¨\u0006p"}, d2 = {"Lcom/xh/module/taskrewardstu/http/request/DailyTaskEditRequest;", "", "continueTime", "", "localId", "", "name", "remark", "rewardStar", "", "startDateTime", "startTaskTime", "studentTaskId", "editType", "repeatSwitch", "studentId", "actualDayList", "", "qualityType", "catalogList", "", "Lcom/xh/module/taskrewardstu/modules/quality/bean/QualityCatalogBean;", "catalogJson", "gradeId", "gradeName", "studyTarget", "unit", "endTaskTime", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)V", "getActualDayList", "()Ljava/util/List;", "setActualDayList", "(Ljava/util/List;)V", "getCatalogJson", "()Ljava/lang/String;", "setCatalogJson", "(Ljava/lang/String;)V", "getCatalogList", "setCatalogList", "getContinueTime", "()J", "setContinueTime", "(J)V", "getEditType", "setEditType", "getEndTaskTime", "()Ljava/lang/Long;", "setEndTaskTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getGradeId", "()Ljava/lang/Integer;", "setGradeId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getGradeName", "setGradeName", "getLocalId", "setLocalId", "getName", "setName", "getQualityType", "setQualityType", "getRemark", "setRemark", "getRepeatSwitch", "()I", "setRepeatSwitch", "(I)V", "getRewardStar", "setRewardStar", "getStartDateTime", "setStartDateTime", "getStartTaskTime", "setStartTaskTime", "getStudentId", "setStudentId", "getStudentTaskId", "setStudentTaskId", "getStudyTarget", "setStudyTarget", "getUnit", "setUnit", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)Lcom/xh/module/taskrewardstu/http/request/DailyTaskEditRequest;", "equals", "", "other", "hashCode", "", "isChecked", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DailyTaskEditRequest {
    private List<Long> actualDayList;
    private String catalogJson;
    private List<QualityCatalogBean> catalogList;
    private long continueTime;
    private String editType;
    private Long endTaskTime;
    private Integer gradeId;
    private String gradeName;
    private String localId;
    private String name;
    private Integer qualityType;
    private String remark;
    private int repeatSwitch;
    private int rewardStar;
    private Long startDateTime;
    private Long startTaskTime;
    private Long studentId;
    private String studentTaskId;
    private Integer studyTarget;
    private Integer unit;

    public DailyTaskEditRequest(long j, String str, String str2, String str3, int i, Long l, Long l2, String str4, String str5, int i2, Long l3, List<Long> list, Integer num, List<QualityCatalogBean> list2, String str6, Integer num2, String str7, Integer num3, Integer num4, Long l4) {
        Intrinsics.checkNotNullParameter(str, "localId");
        Intrinsics.checkNotNullParameter(str2, "name");
        this.continueTime = j;
        this.localId = str;
        this.name = str2;
        this.remark = str3;
        this.rewardStar = i;
        this.startDateTime = l;
        this.startTaskTime = l2;
        this.studentTaskId = str4;
        this.editType = str5;
        this.repeatSwitch = i2;
        this.studentId = l3;
        this.actualDayList = list;
        this.qualityType = num;
        this.catalogList = list2;
        this.catalogJson = str6;
        this.gradeId = num2;
        this.gradeName = str7;
        this.studyTarget = num3;
        this.unit = num4;
        this.endTaskTime = l4;
    }

    public DailyTaskEditRequest(long j, String str, String str2, String str3, int i, Long l, Long l2, String str4, String str5, int i2, Long l3, List list, Integer num, List list2, String str6, Integer num2, String str7, Integer num3, Integer num4, Long l4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, str3, i, (i3 & 32) != 0 ? null : l, (i3 & 64) != 0 ? null : l2, (i3 & 128) != 0 ? null : str4, (i3 & 256) != 0 ? null : str5, (i3 & 512) != 0 ? 1 : i2, (i3 & 1024) != 0 ? null : l3, (i3 & 2048) != 0 ? null : list, (i3 & 4096) != 0 ? null : num, (i3 & 8192) != 0 ? null : list2, (i3 & 16384) != 0 ? null : str6, (32768 & i3) != 0 ? null : num2, (65536 & i3) != 0 ? null : str7, (131072 & i3) != 0 ? null : num3, (262144 & i3) != 0 ? null : num4, (i3 & 524288) != 0 ? null : l4);
    }

    public final long getContinueTime() {
        return this.continueTime;
    }

    public final int getRepeatSwitch() {
        return this.repeatSwitch;
    }

    public final Long getStudentId() {
        return this.studentId;
    }

    public final List<Long> component12() {
        return this.actualDayList;
    }

    public final Integer getQualityType() {
        return this.qualityType;
    }

    public final List<QualityCatalogBean> component14() {
        return this.catalogList;
    }

    public final String getCatalogJson() {
        return this.catalogJson;
    }

    public final Integer getGradeId() {
        return this.gradeId;
    }

    public final String getGradeName() {
        return this.gradeName;
    }

    public final Integer getStudyTarget() {
        return this.studyTarget;
    }

    public final Integer getUnit() {
        return this.unit;
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final Long getEndTaskTime() {
        return this.endTaskTime;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final int getRewardStar() {
        return this.rewardStar;
    }

    public final Long getStartDateTime() {
        return this.startDateTime;
    }

    public final Long getStartTaskTime() {
        return this.startTaskTime;
    }

    public final String getStudentTaskId() {
        return this.studentTaskId;
    }

    public final String getEditType() {
        return this.editType;
    }

    public final DailyTaskEditRequest copy(long continueTime, String localId, String name, String remark, int rewardStar, Long startDateTime, Long startTaskTime, String studentTaskId, String editType, int repeatSwitch, Long studentId, List<Long> actualDayList, Integer qualityType, List<QualityCatalogBean> catalogList, String catalogJson, Integer gradeId, String gradeName, Integer studyTarget, Integer unit, Long endTaskTime) {
        Intrinsics.checkNotNullParameter(localId, "localId");
        Intrinsics.checkNotNullParameter(name, "name");
        return new DailyTaskEditRequest(continueTime, localId, name, remark, rewardStar, startDateTime, startTaskTime, studentTaskId, editType, repeatSwitch, studentId, actualDayList, qualityType, catalogList, catalogJson, gradeId, gradeName, studyTarget, unit, endTaskTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskEditRequest)) {
            return false;
        }
        DailyTaskEditRequest dailyTaskEditRequest = (DailyTaskEditRequest) other;
        return this.continueTime == dailyTaskEditRequest.continueTime && Intrinsics.areEqual(this.localId, dailyTaskEditRequest.localId) && Intrinsics.areEqual(this.name, dailyTaskEditRequest.name) && Intrinsics.areEqual(this.remark, dailyTaskEditRequest.remark) && this.rewardStar == dailyTaskEditRequest.rewardStar && Intrinsics.areEqual(this.startDateTime, dailyTaskEditRequest.startDateTime) && Intrinsics.areEqual(this.startTaskTime, dailyTaskEditRequest.startTaskTime) && Intrinsics.areEqual(this.studentTaskId, dailyTaskEditRequest.studentTaskId) && Intrinsics.areEqual(this.editType, dailyTaskEditRequest.editType) && this.repeatSwitch == dailyTaskEditRequest.repeatSwitch && Intrinsics.areEqual(this.studentId, dailyTaskEditRequest.studentId) && Intrinsics.areEqual(this.actualDayList, dailyTaskEditRequest.actualDayList) && Intrinsics.areEqual(this.qualityType, dailyTaskEditRequest.qualityType) && Intrinsics.areEqual(this.catalogList, dailyTaskEditRequest.catalogList) && Intrinsics.areEqual(this.catalogJson, dailyTaskEditRequest.catalogJson) && Intrinsics.areEqual(this.gradeId, dailyTaskEditRequest.gradeId) && Intrinsics.areEqual(this.gradeName, dailyTaskEditRequest.gradeName) && Intrinsics.areEqual(this.studyTarget, dailyTaskEditRequest.studyTarget) && Intrinsics.areEqual(this.unit, dailyTaskEditRequest.unit) && Intrinsics.areEqual(this.endTaskTime, dailyTaskEditRequest.endTaskTime);
    }

    public final List<Long> getActualDayList() {
        return this.actualDayList;
    }

    public final String getCatalogJson() {
        return this.catalogJson;
    }

    public final List<QualityCatalogBean> getCatalogList() {
        return this.catalogList;
    }

    public final long getContinueTime() {
        return this.continueTime;
    }

    public final String getEditType() {
        return this.editType;
    }

    public final Long getEndTaskTime() {
        return this.endTaskTime;
    }

    public final Integer getGradeId() {
        return this.gradeId;
    }

    public final String getGradeName() {
        return this.gradeName;
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getQualityType() {
        return this.qualityType;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final int getRepeatSwitch() {
        return this.repeatSwitch;
    }

    public final int getRewardStar() {
        return this.rewardStar;
    }

    public final Long getStartDateTime() {
        return this.startDateTime;
    }

    public final Long getStartTaskTime() {
        return this.startTaskTime;
    }

    public final Long getStudentId() {
        return this.studentId;
    }

    public final String getStudentTaskId() {
        return this.studentTaskId;
    }

    public final Integer getStudyTarget() {
        return this.studyTarget;
    }

    public final Integer getUnit() {
        return this.unit;
    }

    public int hashCode() {
        int iHashCode = ((((C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.continueTime) * 31) + this.localId.hashCode()) * 31) + this.name.hashCode()) * 31;
        String str = this.remark;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.rewardStar) * 31;
        Long l = this.startDateTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.startTaskTime;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.studentTaskId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.editType;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.repeatSwitch) * 31;
        Long l3 = this.studentId;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        List<Long> list = this.actualDayList;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.qualityType;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        List<QualityCatalogBean> list2 = this.catalogList;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.catalogJson;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.gradeId;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.gradeName;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num3 = this.studyTarget;
        int iHashCode14 = (iHashCode13 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.unit;
        int iHashCode15 = (iHashCode14 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l4 = this.endTaskTime;
        return iHashCode15 + (l4 != null ? l4.hashCode() : 0);
    }

    public final void setActualDayList(List<Long> list) {
        this.actualDayList = list;
    }

    public final void setCatalogJson(String str) {
        this.catalogJson = str;
    }

    public final void setCatalogList(List<QualityCatalogBean> list) {
        this.catalogList = list;
    }

    public final void setContinueTime(long j) {
        this.continueTime = j;
    }

    public final void setEditType(String str) {
        this.editType = str;
    }

    public final void setEndTaskTime(Long l) {
        this.endTaskTime = l;
    }

    public final void setGradeId(Integer num) {
        this.gradeId = num;
    }

    public final void setGradeName(String str) {
        this.gradeName = str;
    }

    public final void setLocalId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localId = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setQualityType(Integer num) {
        this.qualityType = num;
    }

    public final void setRemark(String str) {
        this.remark = str;
    }

    public final void setRepeatSwitch(int i) {
        this.repeatSwitch = i;
    }

    public final void setRepeatSwitch(boolean isChecked) {
        this.repeatSwitch = isChecked ? 1 : 2;
    }

    public final void setRewardStar(int i) {
        this.rewardStar = i;
    }

    public final void setStartDateTime(Long l) {
        this.startDateTime = l;
    }

    public final void setStartTaskTime(Long l) {
        this.startTaskTime = l;
    }

    public final void setStudentId(Long l) {
        this.studentId = l;
    }

    public final void setStudentTaskId(String str) {
        this.studentTaskId = str;
    }

    public final void setStudyTarget(Integer num) {
        this.studyTarget = num;
    }

    public final void setUnit(Integer num) {
        this.unit = num;
    }

    public String toString() {
        return "DailyTaskEditRequest(continueTime=" + this.continueTime + ", localId=" + this.localId + ", name=" + this.name + ", remark=" + ((Object) this.remark) + ", rewardStar=" + this.rewardStar + ", startDateTime=" + this.startDateTime + ", startTaskTime=" + this.startTaskTime + ", studentTaskId=" + ((Object) this.studentTaskId) + ", editType=" + ((Object) this.editType) + ", repeatSwitch=" + this.repeatSwitch + ", studentId=" + this.studentId + ", actualDayList=" + this.actualDayList + ", qualityType=" + this.qualityType + ", catalogList=" + this.catalogList + ", catalogJson=" + ((Object) this.catalogJson) + ", gradeId=" + this.gradeId + ", gradeName=" + ((Object) this.gradeName) + ", studyTarget=" + this.studyTarget + ", unit=" + this.unit + ", endTaskTime=" + this.endTaskTime + ')';
    }
}
