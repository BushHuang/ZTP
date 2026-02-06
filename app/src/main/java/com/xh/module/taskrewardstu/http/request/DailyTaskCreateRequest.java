package com.xh.module.taskrewardstu.http.request;

import com.xh.module.taskrewardstu.modules.quality.bean.QualityCatalogBean;
import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bh\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B¯\u0002\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010 \u001a\u00020\t\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\"J\u0011\u0010e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u00102J\t\u0010g\u001a\u00020\u0004HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010i\u001a\u00020\tHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010k\u001a\u00020\tHÆ\u0003J\t\u0010l\u001a\u00020\tHÆ\u0003J\t\u0010m\u001a\u00020\tHÆ\u0003J\u0011\u0010n\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010p\u001a\u00020\u0004HÆ\u0003J\u0010\u0010q\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00107J\u0010\u0010r\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00107J\u000b\u0010s\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010t\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00107J\u0010\u0010u\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u00102J\t\u0010v\u001a\u00020\tHÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010x\u001a\u00020\u0007HÆ\u0003J\t\u0010y\u001a\u00020\tHÆ\u0003J\t\u0010z\u001a\u00020\u0007HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010|\u001a\u00020\u0007HÆ\u0003J\t\u0010}\u001a\u00020\tHÆ\u0003J\u0010\u0010~\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u00102J»\u0002\u0010\u007f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010 \u001a\u00020\t2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0003\u0010\u0080\u0001J\u0016\u0010\u0081\u0001\u001a\u00030\u0082\u00012\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0084\u0001\u001a\u00020\tHÖ\u0001J\u0011\u0010R\u001a\u00030\u0085\u00012\b\u0010\u0086\u0001\u001a\u00030\u0082\u0001J\n\u0010\u0087\u0001\u001a\u00020\u0007HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010(\"\u0004\b<\u0010*R\u001c\u0010!\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010(\"\u0004\b>\u0010*R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010(\"\u0004\b@\u0010*R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010(\"\u0004\bF\u0010*R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010(\"\u0004\bH\u0010*R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\bI\u00107\"\u0004\bJ\u00109R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010(\"\u0004\bL\u0010*R\u001a\u0010\u0014\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010B\"\u0004\bN\u0010DR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010(\"\u0004\bP\u0010*R\u001a\u0010 \u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010B\"\u0004\bR\u0010DR\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010B\"\u0004\bT\u0010DR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\bU\u00102\"\u0004\bV\u00104R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\bW\u00102\"\u0004\bX\u00104R\u001a\u0010\u0010\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010.\"\u0004\bZ\u00100R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010(\"\u0004\b\\\u0010*R\u001a\u0010\u0015\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010B\"\u0004\b^\u0010DR\u001a\u0010\u0016\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010B\"\u0004\b`\u0010DR\u001a\u0010\u0012\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010B\"\u0004\bb\u0010DR\u001e\u0010\u001e\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\bc\u00107\"\u0004\bd\u00109¨\u0006\u0088\u0001"}, d2 = {"Lcom/xh/module/taskrewardstu/http/request/DailyTaskCreateRequest;", "", "actualDayList", "", "", "continueTime", "label", "", "labelId", "", "localId", "name", "remark", "rewardStar", "startDateTime", "startTaskTime", "studentId", "studentTaskId", "type", "qualityId", "qualityType", "studyTarget", "taskStatus", "catalogList", "", "Lcom/xh/module/taskrewardstu/modules/quality/bean/QualityCatalogBean;", "catalogJson", "quality", "gradeId", "gradeName", "unit", "endTaskTime", "repeatSwitch", "groupId", "(Ljava/util/List;JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;JLjava/lang/String;ILjava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ILjava/lang/String;)V", "getActualDayList", "()Ljava/util/List;", "setActualDayList", "(Ljava/util/List;)V", "getCatalogJson", "()Ljava/lang/String;", "setCatalogJson", "(Ljava/lang/String;)V", "getCatalogList", "setCatalogList", "getContinueTime", "()J", "setContinueTime", "(J)V", "getEndTaskTime", "()Ljava/lang/Long;", "setEndTaskTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getGradeId", "()Ljava/lang/Integer;", "setGradeId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getGradeName", "setGradeName", "getGroupId", "setGroupId", "getLabel", "setLabel", "getLabelId", "()I", "setLabelId", "(I)V", "getLocalId", "setLocalId", "getName", "setName", "getQuality", "setQuality", "getQualityId", "setQualityId", "getQualityType", "setQualityType", "getRemark", "setRemark", "getRepeatSwitch", "setRepeatSwitch", "getRewardStar", "setRewardStar", "getStartDateTime", "setStartDateTime", "getStartTaskTime", "setStartTaskTime", "getStudentId", "setStudentId", "getStudentTaskId", "setStudentTaskId", "getStudyTarget", "setStudyTarget", "getTaskStatus", "setTaskStatus", "getType", "setType", "getUnit", "setUnit", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/util/List;JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;JLjava/lang/String;ILjava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ILjava/lang/String;)Lcom/xh/module/taskrewardstu/http/request/DailyTaskCreateRequest;", "equals", "", "other", "hashCode", "", "isChecked", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DailyTaskCreateRequest {
    private List<Long> actualDayList;
    private String catalogJson;
    private List<QualityCatalogBean> catalogList;
    private long continueTime;
    private Long endTaskTime;
    private Integer gradeId;
    private String gradeName;
    private String groupId;
    private String label;
    private int labelId;
    private String localId;
    private String name;
    private Integer quality;
    private String qualityId;
    private int qualityType;
    private String remark;
    private int repeatSwitch;
    private int rewardStar;
    private Long startDateTime;
    private Long startTaskTime;
    private long studentId;
    private String studentTaskId;
    private int studyTarget;
    private int taskStatus;
    private int type;
    private Integer unit;

    public DailyTaskCreateRequest(List<Long> list, long j, String str, int i, String str2, String str3, String str4, int i2, Long l, Long l2, long j2, String str5, int i3, String str6, int i4, int i5, int i6, List<QualityCatalogBean> list2, String str7, Integer num, Integer num2, String str8, Integer num3, Long l3, int i7, String str9) {
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(str2, "localId");
        Intrinsics.checkNotNullParameter(str4, "remark");
        this.actualDayList = list;
        this.continueTime = j;
        this.label = str;
        this.labelId = i;
        this.localId = str2;
        this.name = str3;
        this.remark = str4;
        this.rewardStar = i2;
        this.startDateTime = l;
        this.startTaskTime = l2;
        this.studentId = j2;
        this.studentTaskId = str5;
        this.type = i3;
        this.qualityId = str6;
        this.qualityType = i4;
        this.studyTarget = i5;
        this.taskStatus = i6;
        this.catalogList = list2;
        this.catalogJson = str7;
        this.quality = num;
        this.gradeId = num2;
        this.gradeName = str8;
        this.unit = num3;
        this.endTaskTime = l3;
        this.repeatSwitch = i7;
        this.groupId = str9;
    }

    public DailyTaskCreateRequest(List list, long j, String str, int i, String str2, String str3, String str4, int i2, Long l, Long l2, long j2, String str5, int i3, String str6, int i4, int i5, int i6, List list2, String str7, Integer num, Integer num2, String str8, Integer num3, Long l3, int i7, String str9, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? null : list, (i8 & 2) != 0 ? 0L : j, (i8 & 4) != 0 ? "" : str, (i8 & 8) != 0 ? 0 : i, str2, (i8 & 32) != 0 ? null : str3, (i8 & 64) != 0 ? "" : str4, (i8 & 128) != 0 ? 0 : i2, (i8 & 256) != 0 ? null : l, (i8 & 512) != 0 ? null : l2, (i8 & 1024) != 0 ? 0L : j2, (i8 & 2048) != 0 ? null : str5, (i8 & 4096) != 0 ? 0 : i3, (i8 & 8192) != 0 ? null : str6, (i8 & 16384) != 0 ? 0 : i4, (32768 & i8) != 0 ? 0 : i5, (65536 & i8) != 0 ? 0 : i6, (131072 & i8) != 0 ? null : list2, (262144 & i8) != 0 ? null : str7, (524288 & i8) != 0 ? null : num, (1048576 & i8) != 0 ? null : num2, (2097152 & i8) != 0 ? null : str8, (4194304 & i8) != 0 ? null : num3, (8388608 & i8) != 0 ? null : l3, (16777216 & i8) != 0 ? 1 : i7, (i8 & 33554432) == 0 ? str9 : null);
    }

    public final List<Long> component1() {
        return this.actualDayList;
    }

    public final Long getStartTaskTime() {
        return this.startTaskTime;
    }

    public final long getStudentId() {
        return this.studentId;
    }

    public final String getStudentTaskId() {
        return this.studentTaskId;
    }

    public final int getType() {
        return this.type;
    }

    public final String getQualityId() {
        return this.qualityId;
    }

    public final int getQualityType() {
        return this.qualityType;
    }

    public final int getStudyTarget() {
        return this.studyTarget;
    }

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    public final List<QualityCatalogBean> component18() {
        return this.catalogList;
    }

    public final String getCatalogJson() {
        return this.catalogJson;
    }

    public final long getContinueTime() {
        return this.continueTime;
    }

    public final Integer getQuality() {
        return this.quality;
    }

    public final Integer getGradeId() {
        return this.gradeId;
    }

    public final String getGradeName() {
        return this.gradeName;
    }

    public final Integer getUnit() {
        return this.unit;
    }

    public final Long getEndTaskTime() {
        return this.endTaskTime;
    }

    public final int getRepeatSwitch() {
        return this.repeatSwitch;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getLabelId() {
        return this.labelId;
    }

    public final String getLocalId() {
        return this.localId;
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

    public final DailyTaskCreateRequest copy(List<Long> actualDayList, long continueTime, String label, int labelId, String localId, String name, String remark, int rewardStar, Long startDateTime, Long startTaskTime, long studentId, String studentTaskId, int type, String qualityId, int qualityType, int studyTarget, int taskStatus, List<QualityCatalogBean> catalogList, String catalogJson, Integer quality, Integer gradeId, String gradeName, Integer unit, Long endTaskTime, int repeatSwitch, String groupId) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(localId, "localId");
        Intrinsics.checkNotNullParameter(remark, "remark");
        return new DailyTaskCreateRequest(actualDayList, continueTime, label, labelId, localId, name, remark, rewardStar, startDateTime, startTaskTime, studentId, studentTaskId, type, qualityId, qualityType, studyTarget, taskStatus, catalogList, catalogJson, quality, gradeId, gradeName, unit, endTaskTime, repeatSwitch, groupId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskCreateRequest)) {
            return false;
        }
        DailyTaskCreateRequest dailyTaskCreateRequest = (DailyTaskCreateRequest) other;
        return Intrinsics.areEqual(this.actualDayList, dailyTaskCreateRequest.actualDayList) && this.continueTime == dailyTaskCreateRequest.continueTime && Intrinsics.areEqual(this.label, dailyTaskCreateRequest.label) && this.labelId == dailyTaskCreateRequest.labelId && Intrinsics.areEqual(this.localId, dailyTaskCreateRequest.localId) && Intrinsics.areEqual(this.name, dailyTaskCreateRequest.name) && Intrinsics.areEqual(this.remark, dailyTaskCreateRequest.remark) && this.rewardStar == dailyTaskCreateRequest.rewardStar && Intrinsics.areEqual(this.startDateTime, dailyTaskCreateRequest.startDateTime) && Intrinsics.areEqual(this.startTaskTime, dailyTaskCreateRequest.startTaskTime) && this.studentId == dailyTaskCreateRequest.studentId && Intrinsics.areEqual(this.studentTaskId, dailyTaskCreateRequest.studentTaskId) && this.type == dailyTaskCreateRequest.type && Intrinsics.areEqual(this.qualityId, dailyTaskCreateRequest.qualityId) && this.qualityType == dailyTaskCreateRequest.qualityType && this.studyTarget == dailyTaskCreateRequest.studyTarget && this.taskStatus == dailyTaskCreateRequest.taskStatus && Intrinsics.areEqual(this.catalogList, dailyTaskCreateRequest.catalogList) && Intrinsics.areEqual(this.catalogJson, dailyTaskCreateRequest.catalogJson) && Intrinsics.areEqual(this.quality, dailyTaskCreateRequest.quality) && Intrinsics.areEqual(this.gradeId, dailyTaskCreateRequest.gradeId) && Intrinsics.areEqual(this.gradeName, dailyTaskCreateRequest.gradeName) && Intrinsics.areEqual(this.unit, dailyTaskCreateRequest.unit) && Intrinsics.areEqual(this.endTaskTime, dailyTaskCreateRequest.endTaskTime) && this.repeatSwitch == dailyTaskCreateRequest.repeatSwitch && Intrinsics.areEqual(this.groupId, dailyTaskCreateRequest.groupId);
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

    public final Long getEndTaskTime() {
        return this.endTaskTime;
    }

    public final Integer getGradeId() {
        return this.gradeId;
    }

    public final String getGradeName() {
        return this.gradeName;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getLabelId() {
        return this.labelId;
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getQuality() {
        return this.quality;
    }

    public final String getQualityId() {
        return this.qualityId;
    }

    public final int getQualityType() {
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

    public final long getStudentId() {
        return this.studentId;
    }

    public final String getStudentTaskId() {
        return this.studentTaskId;
    }

    public final int getStudyTarget() {
        return this.studyTarget;
    }

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    public final int getType() {
        return this.type;
    }

    public final Integer getUnit() {
        return this.unit;
    }

    public int hashCode() {
        List<Long> list = this.actualDayList;
        int iHashCode = (((((((((list == null ? 0 : list.hashCode()) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.continueTime)) * 31) + this.label.hashCode()) * 31) + this.labelId) * 31) + this.localId.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.remark.hashCode()) * 31) + this.rewardStar) * 31;
        Long l = this.startDateTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.startTaskTime;
        int iHashCode4 = (((iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.studentId)) * 31;
        String str2 = this.studentTaskId;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type) * 31;
        String str3 = this.qualityId;
        int iHashCode6 = (((((((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.qualityType) * 31) + this.studyTarget) * 31) + this.taskStatus) * 31;
        List<QualityCatalogBean> list2 = this.catalogList;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.catalogJson;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.quality;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.gradeId;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.gradeName;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num3 = this.unit;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l3 = this.endTaskTime;
        int iHashCode13 = (((iHashCode12 + (l3 == null ? 0 : l3.hashCode())) * 31) + this.repeatSwitch) * 31;
        String str6 = this.groupId;
        return iHashCode13 + (str6 != null ? str6.hashCode() : 0);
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

    public final void setEndTaskTime(Long l) {
        this.endTaskTime = l;
    }

    public final void setGradeId(Integer num) {
        this.gradeId = num;
    }

    public final void setGradeName(String str) {
        this.gradeName = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.label = str;
    }

    public final void setLabelId(int i) {
        this.labelId = i;
    }

    public final void setLocalId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localId = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setQuality(Integer num) {
        this.quality = num;
    }

    public final void setQualityId(String str) {
        this.qualityId = str;
    }

    public final void setQualityType(int i) {
        this.qualityType = i;
    }

    public final void setRemark(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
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

    public final void setStudentId(long j) {
        this.studentId = j;
    }

    public final void setStudentTaskId(String str) {
        this.studentTaskId = str;
    }

    public final void setStudyTarget(int i) {
        this.studyTarget = i;
    }

    public final void setTaskStatus(int i) {
        this.taskStatus = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUnit(Integer num) {
        this.unit = num;
    }

    public String toString() {
        return "DailyTaskCreateRequest(actualDayList=" + this.actualDayList + ", continueTime=" + this.continueTime + ", label=" + this.label + ", labelId=" + this.labelId + ", localId=" + this.localId + ", name=" + ((Object) this.name) + ", remark=" + this.remark + ", rewardStar=" + this.rewardStar + ", startDateTime=" + this.startDateTime + ", startTaskTime=" + this.startTaskTime + ", studentId=" + this.studentId + ", studentTaskId=" + ((Object) this.studentTaskId) + ", type=" + this.type + ", qualityId=" + ((Object) this.qualityId) + ", qualityType=" + this.qualityType + ", studyTarget=" + this.studyTarget + ", taskStatus=" + this.taskStatus + ", catalogList=" + this.catalogList + ", catalogJson=" + ((Object) this.catalogJson) + ", quality=" + this.quality + ", gradeId=" + this.gradeId + ", gradeName=" + ((Object) this.gradeName) + ", unit=" + this.unit + ", endTaskTime=" + this.endTaskTime + ", repeatSwitch=" + this.repeatSwitch + ", groupId=" + ((Object) this.groupId) + ')';
    }
}
