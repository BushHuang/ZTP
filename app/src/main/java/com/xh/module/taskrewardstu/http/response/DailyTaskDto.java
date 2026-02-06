package com.xh.module.taskrewardstu.http.response;

import com.xh.module.taskrewardstu.modules.quality.QualityTaskTypeEnum;
import com.xh.module.taskrewardstu.modules.quality.bean.QualityCatalogBean;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\bP\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B¥\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\n\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\b\b\u0002\u0010\u0014\u001a\u00020\n\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0017\u001a\u00020\n\u0012\b\b\u0002\u0010\u0018\u001a\u00020\n\u0012\b\b\u0002\u0010\u0019\u001a\u00020\n\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001b\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)\u0012\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010-J\u0006\u0010y\u001a\u00020zJ\u0006\u0010{\u001a\u00020)J\u0006\u0010|\u001a\u00020)J\u0006\u0010}\u001a\u00020)J\u0006\u0010~\u001a\u00020)J\u0006\u0010\u007f\u001a\u00020)J\u0007\u0010\u0080\u0001\u001a\u00020)J\u0007\u0010\u0081\u0001\u001a\u00020)J\u0007\u0010\u0082\u0001\u001a\u00020)J\u0007\u0010\u0083\u0001\u001a\u00020)J\u0007\u0010\u0084\u0001\u001a\u00020)J\u0007\u0010\u0085\u0001\u001a\u00020)R\"\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010/\"\u0004\b9\u00101R\u0013\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u00107R\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010\u0011\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010<\"\u0004\b@\u0010>R\u001a\u0010\u0014\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u00103\"\u0004\bB\u00105R\u0015\u0010!\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010E\u001a\u0004\bC\u0010DR\u001a\u0010\u0013\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u00103\"\u0004\bG\u00105R\u0015\u0010+\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010J\u001a\u0004\bH\u0010IR\u0015\u0010\u001e\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010J\u001a\u0004\bK\u0010IR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u00107R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u00107R\u0015\u0010,\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010J\u001a\u0004\bN\u0010IR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u00107\"\u0004\bP\u0010QR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u00103\"\u0004\bS\u00105R\u0014\u0010T\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u00103R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u00107\"\u0004\bW\u0010QR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u00103\"\u0004\bY\u00105R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u00107\"\u0004\b[\u0010QR\u0019\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010/R\u0015\u0010$\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010J\u001a\u0004\b]\u0010IR\u0013\u0010&\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u00107R\u0013\u0010%\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u00107R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u00107\"\u0004\ba\u0010QR\u001a\u0010\u0017\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u00103\"\u0004\bc\u00105R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u00107\"\u0004\be\u0010QR\u001a\u0010\r\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u00103\"\u0004\bg\u00105R\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010<\"\u0004\bi\u0010>R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bj\u0010D\"\u0004\bk\u0010lR\u001a\u0010\u0018\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u00103\"\u0004\bn\u00105R\u001a\u0010\u0019\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u00103\"\u0004\bp\u00105R\u0015\u0010(\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010s\u001a\u0004\bq\u0010rR\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u00103\"\u0004\bu\u00105R\u0015\u0010 \u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010J\u001a\u0004\bv\u0010IR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010<\"\u0004\bx\u0010>¨\u0006\u0086\u0001"}, d2 = {"Lcom/xh/module/taskrewardstu/http/response/DailyTaskDto;", "Lcom/xh/module/taskrewardstu/http/response/QuickMultipleEntity;", "Ljava/io/Serializable;", "id", "", "userId", "", "name", "label", "labelId", "", "remark", "actualRewardStar", "rewardStar", "startDateTime", "startTaskTime", "continueTime", "createTime", "important", "evaluationSelf", "doneStatus", "type", "qualityId", "qualityType", "studyTarget", "taskStatus", "catalogList", "", "Lcom/xh/module/taskrewardstu/modules/quality/bean/QualityCatalogBean;", "catalogJson", "gradeId", "gradeName", "unit", "endTaskTime", "groupId", "actualDayList", "plan", "planName", "planId", "childPlanId", "turnDown", "", "pictureUrlList", "exitState", "guide", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;IIJLjava/lang/Long;JJIIIILjava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getActualDayList", "()Ljava/util/List;", "setActualDayList", "(Ljava/util/List;)V", "getActualRewardStar", "()I", "setActualRewardStar", "(I)V", "getCatalogJson", "()Ljava/lang/String;", "getCatalogList", "setCatalogList", "getChildPlanId", "getContinueTime", "()J", "setContinueTime", "(J)V", "getCreateTime", "setCreateTime", "getDoneStatus", "setDoneStatus", "getEndTaskTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEvaluationSelf", "setEvaluationSelf", "getExitState", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGradeId", "getGradeName", "getGroupId", "getGuide", "getId", "setId", "(Ljava/lang/String;)V", "getImportant", "setImportant", "itemType", "getItemType", "getLabel", "setLabel", "getLabelId", "setLabelId", "getName", "setName", "getPictureUrlList", "getPlan", "getPlanId", "getPlanName", "getQualityId", "setQualityId", "getQualityType", "setQualityType", "getRemark", "setRemark", "getRewardStar", "setRewardStar", "getStartDateTime", "setStartDateTime", "getStartTaskTime", "setStartTaskTime", "(Ljava/lang/Long;)V", "getStudyTarget", "setStudyTarget", "getTaskStatus", "setTaskStatus", "getTurnDown", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getType", "setType", "getUnit", "getUserId", "setUserId", "getQualityTaskType", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "isAcademicGuidanceTask", "isClassroomTask", "isComTask", "isExiting", "isPlanDownTask", "isPlanTask", "isQualityTask", "isQualityTaskByInstitution", "isReadPlanTask", "isReadTask", "isWorking", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DailyTaskDto extends QuickMultipleEntity implements Serializable {
    private List<Long> actualDayList;
    private int actualRewardStar;
    private final String catalogJson;
    private List<QualityCatalogBean> catalogList;
    private final String childPlanId;
    private long continueTime;
    private long createTime;
    private int doneStatus;
    private final Long endTaskTime;
    private int evaluationSelf;
    private final Integer exitState;
    private final Integer gradeId;
    private final String gradeName;
    private final String groupId;
    private final Integer guide;
    private String id;
    private int important;
    private String label;
    private int labelId;
    private String name;
    private final List<String> pictureUrlList;
    private final Integer plan;
    private final String planId;
    private final String planName;
    private String qualityId;
    private int qualityType;
    private String remark;
    private int rewardStar;
    private long startDateTime;
    private Long startTaskTime;
    private int studyTarget;
    private int taskStatus;
    private final Boolean turnDown;
    private int type;
    private final Integer unit;
    private long userId;

    public DailyTaskDto(String str, long j, String str2, String str3, int i, String str4, int i2, int i3, long j2, Long l, long j3, long j4, int i4, int i5, int i6, int i7, String str5, int i8, int i9, int i10, List<QualityCatalogBean> list, String str6, Integer num, String str7, Integer num2, Long l2, String str8, List<Long> list2, Integer num3, String str9, String str10, String str11, Boolean bool, List<String> list3, Integer num4, Integer num5) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.id = str;
        this.userId = j;
        this.name = str2;
        this.label = str3;
        this.labelId = i;
        this.remark = str4;
        this.actualRewardStar = i2;
        this.rewardStar = i3;
        this.startDateTime = j2;
        this.startTaskTime = l;
        this.continueTime = j3;
        this.createTime = j4;
        this.important = i4;
        this.evaluationSelf = i5;
        this.doneStatus = i6;
        this.type = i7;
        this.qualityId = str5;
        this.qualityType = i8;
        this.studyTarget = i9;
        this.taskStatus = i10;
        this.catalogList = list;
        this.catalogJson = str6;
        this.gradeId = num;
        this.gradeName = str7;
        this.unit = num2;
        this.endTaskTime = l2;
        this.groupId = str8;
        this.actualDayList = list2;
        this.plan = num3;
        this.planName = str9;
        this.planId = str10;
        this.childPlanId = str11;
        this.turnDown = bool;
        this.pictureUrlList = list3;
        this.exitState = num4;
        this.guide = num5;
    }

    public DailyTaskDto(String str, long j, String str2, String str3, int i, String str4, int i2, int i3, long j2, Long l, long j3, long j4, int i4, int i5, int i6, int i7, String str5, int i8, int i9, int i10, List list, String str6, Integer num, String str7, Integer num2, Long l2, String str8, List list2, Integer num3, String str9, String str10, String str11, Boolean bool, List list3, Integer num4, Integer num5, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? 0 : i, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? 0 : i2, (i11 & 128) != 0 ? 0 : i3, (i11 & 256) != 0 ? 0L : j2, (i11 & 512) != 0 ? null : l, (i11 & 1024) != 0 ? 0L : j3, (i11 & 2048) != 0 ? 0L : j4, (i11 & 4096) != 0 ? 2 : i4, (i11 & 8192) != 0 ? 0 : i5, (i11 & 16384) != 0 ? 1 : i6, (32768 & i11) != 0 ? 0 : i7, (65536 & i11) != 0 ? null : str5, (131072 & i11) != 0 ? 0 : i8, (262144 & i11) != 0 ? 0 : i9, (524288 & i11) != 0 ? 0 : i10, (1048576 & i11) != 0 ? null : list, (2097152 & i11) != 0 ? null : str6, (4194304 & i11) != 0 ? null : num, (8388608 & i11) != 0 ? null : str7, (16777216 & i11) != 0 ? null : num2, (33554432 & i11) != 0 ? null : l2, (67108864 & i11) != 0 ? null : str8, (134217728 & i11) != 0 ? null : list2, (268435456 & i11) != 0 ? null : num3, (536870912 & i11) != 0 ? null : str9, (1073741824 & i11) != 0 ? null : str10, (i11 & Integer.MIN_VALUE) != 0 ? null : str11, (i12 & 1) != 0 ? false : bool, (i12 & 2) != 0 ? null : list3, (i12 & 4) != 0 ? 0 : num4, (i12 & 8) != 0 ? null : num5);
    }

    public final List<Long> getActualDayList() {
        return this.actualDayList;
    }

    public final int getActualRewardStar() {
        return this.actualRewardStar;
    }

    public final String getCatalogJson() {
        return this.catalogJson;
    }

    public final List<QualityCatalogBean> getCatalogList() {
        return this.catalogList;
    }

    public final String getChildPlanId() {
        return this.childPlanId;
    }

    public final long getContinueTime() {
        return this.continueTime;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final int getDoneStatus() {
        return this.doneStatus;
    }

    public final Long getEndTaskTime() {
        return this.endTaskTime;
    }

    public final int getEvaluationSelf() {
        return this.evaluationSelf;
    }

    public final Integer getExitState() {
        return this.exitState;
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

    public final Integer getGuide() {
        return this.guide;
    }

    public final String getId() {
        return this.id;
    }

    public final int getImportant() {
        return this.important;
    }

    @Override
    public int getItemType() {
        return 0;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getLabelId() {
        return this.labelId;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getPictureUrlList() {
        return this.pictureUrlList;
    }

    public final Integer getPlan() {
        return this.plan;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final String getPlanName() {
        return this.planName;
    }

    public final String getQualityId() {
        return this.qualityId;
    }

    public final QualityTaskTypeEnum getQualityTaskType() {
        return QualityTaskTypeEnum.INSTANCE.valuesOf(this.qualityType);
    }

    public final int getQualityType() {
        return this.qualityType;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final int getRewardStar() {
        return this.rewardStar;
    }

    public final long getStartDateTime() {
        return this.startDateTime;
    }

    public final Long getStartTaskTime() {
        return this.startTaskTime;
    }

    public final int getStudyTarget() {
        return this.studyTarget;
    }

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    public final Boolean getTurnDown() {
        return this.turnDown;
    }

    public final int getType() {
        return this.type;
    }

    public final Integer getUnit() {
        return this.unit;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final boolean isAcademicGuidanceTask() {
        Integer num = this.guide;
        return num != null && num.intValue() == 1;
    }

    public final boolean isClassroomTask() {
        return this.type == 2;
    }

    public final boolean isComTask() {
        return this.type == 0;
    }

    public final boolean isExiting() {
        Integer num = this.exitState;
        return num != null && num.intValue() == 1;
    }

    public final boolean isPlanDownTask() {
        return isPlanTask() && this.taskStatus == 2;
    }

    public final boolean isPlanTask() {
        return this.plan != null;
    }

    public final boolean isQualityTask() {
        return this.type == 1;
    }

    public final boolean isQualityTaskByInstitution() {
        return this.type == 3;
    }

    public final boolean isReadPlanTask() {
        Integer num = this.plan;
        return num != null && num.intValue() == 2;
    }

    public final boolean isReadTask() {
        return this.type == 4;
    }

    public final boolean isWorking() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = this.startTaskTime;
        return jCurrentTimeMillis > (l == null ? 0L : l.longValue());
    }

    public final void setActualDayList(List<Long> list) {
        this.actualDayList = list;
    }

    public final void setActualRewardStar(int i) {
        this.actualRewardStar = i;
    }

    public final void setCatalogList(List<QualityCatalogBean> list) {
        this.catalogList = list;
    }

    public final void setContinueTime(long j) {
        this.continueTime = j;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setDoneStatus(int i) {
        this.doneStatus = i;
    }

    public final void setEvaluationSelf(int i) {
        this.evaluationSelf = i;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setImportant(int i) {
        this.important = i;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setLabelId(int i) {
        this.labelId = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setQualityId(String str) {
        this.qualityId = str;
    }

    public final void setQualityType(int i) {
        this.qualityType = i;
    }

    public final void setRemark(String str) {
        this.remark = str;
    }

    public final void setRewardStar(int i) {
        this.rewardStar = i;
    }

    public final void setStartDateTime(long j) {
        this.startDateTime = j;
    }

    public final void setStartTaskTime(Long l) {
        this.startTaskTime = l;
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

    public final void setUserId(long j) {
        this.userId = j;
    }
}
