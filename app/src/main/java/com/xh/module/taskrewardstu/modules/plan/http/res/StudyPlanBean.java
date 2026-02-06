package com.xh.module.taskrewardstu.modules.plan.http.res;

import com.xh.module.taskrewardstu.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0016J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\fHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010(J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010(JÄ\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010=J\u0013\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010A\u001a\u00020\fJ\t\u0010B\u001a\u00020\fHÖ\u0001J\u0006\u0010C\u001a\u00020?J\u0006\u0010D\u001a\u00020?J\u0006\u0010E\u001a\u00020?J\t\u0010F\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010)\u001a\u0004\b+\u0010(R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0018¨\u0006G"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/plan/http/res/StudyPlanBean;", "", "planId", "", "subPlanId", "bookAuthor", "bookId", "description", "img", "planTitle", "planSubTitle", "status", "", "learnProgressRate", "", "startDate", "planType", "metConditionCount", "planGoals", "", "Lcom/xh/module/taskrewardstu/modules/plan/http/res/KvItem;", "quitPlanStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;IILjava/util/List;Ljava/lang/Integer;)V", "getBookAuthor", "()Ljava/lang/String;", "getBookId", "getDescription", "getImg", "getLearnProgressRate", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMetConditionCount", "()I", "getPlanGoals", "()Ljava/util/List;", "getPlanId", "getPlanSubTitle", "getPlanTitle", "getPlanType", "getQuitPlanStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStartDate", "getStatus", "getSubPlanId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;IILjava/util/List;Ljava/lang/Integer;)Lcom/xh/module/taskrewardstu/modules/plan/http/res/StudyPlanBean;", "equals", "", "other", "getStateRes", "hashCode", "isExiting", "isFinished", "isWorking", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudyPlanBean {
    private final String bookAuthor;
    private final String bookId;
    private final String description;
    private final String img;
    private final Double learnProgressRate;
    private final int metConditionCount;
    private final List<KvItem> planGoals;
    private final String planId;
    private final String planSubTitle;
    private final String planTitle;
    private final int planType;
    private final Integer quitPlanStatus;
    private final String startDate;
    private final Integer status;
    private final String subPlanId;

    public StudyPlanBean() {
        this(null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, 32767, null);
    }

    public StudyPlanBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, Double d, String str9, int i, int i2, List<KvItem> list, Integer num2) {
        this.planId = str;
        this.subPlanId = str2;
        this.bookAuthor = str3;
        this.bookId = str4;
        this.description = str5;
        this.img = str6;
        this.planTitle = str7;
        this.planSubTitle = str8;
        this.status = num;
        this.learnProgressRate = d;
        this.startDate = str9;
        this.planType = i;
        this.metConditionCount = i2;
        this.planGoals = list;
        this.quitPlanStatus = num2;
    }

    public StudyPlanBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, Double d, String str9, int i, int i2, List list, Integer num2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? null : str4, (i3 & 16) != 0 ? null : str5, (i3 & 32) != 0 ? null : str6, (i3 & 64) != 0 ? null : str7, (i3 & 128) != 0 ? null : str8, (i3 & 256) != 0 ? null : num, (i3 & 512) != 0 ? null : d, (i3 & 1024) != 0 ? null : str9, (i3 & 2048) != 0 ? 1 : i, (i3 & 4096) != 0 ? 0 : i2, (i3 & 8192) != 0 ? null : list, (i3 & 16384) != 0 ? 0 : num2);
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final Double getLearnProgressRate() {
        return this.learnProgressRate;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final int getPlanType() {
        return this.planType;
    }

    public final int getMetConditionCount() {
        return this.metConditionCount;
    }

    public final List<KvItem> component14() {
        return this.planGoals;
    }

    public final Integer getQuitPlanStatus() {
        return this.quitPlanStatus;
    }

    public final String getSubPlanId() {
        return this.subPlanId;
    }

    public final String getBookAuthor() {
        return this.bookAuthor;
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getImg() {
        return this.img;
    }

    public final String getPlanTitle() {
        return this.planTitle;
    }

    public final String getPlanSubTitle() {
        return this.planSubTitle;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final StudyPlanBean copy(String planId, String subPlanId, String bookAuthor, String bookId, String description, String img, String planTitle, String planSubTitle, Integer status, Double learnProgressRate, String startDate, int planType, int metConditionCount, List<KvItem> planGoals, Integer quitPlanStatus) {
        return new StudyPlanBean(planId, subPlanId, bookAuthor, bookId, description, img, planTitle, planSubTitle, status, learnProgressRate, startDate, planType, metConditionCount, planGoals, quitPlanStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudyPlanBean)) {
            return false;
        }
        StudyPlanBean studyPlanBean = (StudyPlanBean) other;
        return Intrinsics.areEqual(this.planId, studyPlanBean.planId) && Intrinsics.areEqual(this.subPlanId, studyPlanBean.subPlanId) && Intrinsics.areEqual(this.bookAuthor, studyPlanBean.bookAuthor) && Intrinsics.areEqual(this.bookId, studyPlanBean.bookId) && Intrinsics.areEqual(this.description, studyPlanBean.description) && Intrinsics.areEqual(this.img, studyPlanBean.img) && Intrinsics.areEqual(this.planTitle, studyPlanBean.planTitle) && Intrinsics.areEqual(this.planSubTitle, studyPlanBean.planSubTitle) && Intrinsics.areEqual(this.status, studyPlanBean.status) && Intrinsics.areEqual((Object) this.learnProgressRate, (Object) studyPlanBean.learnProgressRate) && Intrinsics.areEqual(this.startDate, studyPlanBean.startDate) && this.planType == studyPlanBean.planType && this.metConditionCount == studyPlanBean.metConditionCount && Intrinsics.areEqual(this.planGoals, studyPlanBean.planGoals) && Intrinsics.areEqual(this.quitPlanStatus, studyPlanBean.quitPlanStatus);
    }

    public final String getBookAuthor() {
        return this.bookAuthor;
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getImg() {
        return this.img;
    }

    public final Double getLearnProgressRate() {
        return this.learnProgressRate;
    }

    public final int getMetConditionCount() {
        return this.metConditionCount;
    }

    public final List<KvItem> getPlanGoals() {
        return this.planGoals;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final String getPlanSubTitle() {
        return this.planSubTitle;
    }

    public final String getPlanTitle() {
        return this.planTitle;
    }

    public final int getPlanType() {
        return this.planType;
    }

    public final Integer getQuitPlanStatus() {
        return this.quitPlanStatus;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final int getStateRes() {
        return isWorking() ? R.mipmap.taskrewardstu_ic_progress : isFinished() ? R.mipmap.taskrewardstu_ic_done : R.mipmap.taskrewardstu_ic_will_start;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getSubPlanId() {
        return this.subPlanId;
    }

    public int hashCode() {
        String str = this.planId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subPlanId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bookAuthor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bookId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.description;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.img;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.planTitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.planSubTitle;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.status;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.learnProgressRate;
        int iHashCode10 = (iHashCode9 + (d == null ? 0 : d.hashCode())) * 31;
        String str9 = this.startDate;
        int iHashCode11 = (((((iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.planType) * 31) + this.metConditionCount) * 31;
        List<KvItem> list = this.planGoals;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.quitPlanStatus;
        return iHashCode12 + (num2 != null ? num2.hashCode() : 0);
    }

    public final boolean isExiting() {
        Integer num = this.quitPlanStatus;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        Integer num2 = this.quitPlanStatus;
        return num2 != null && num2.intValue() == 2;
    }

    public final boolean isFinished() {
        Integer num = this.status;
        return num != null && 30 == num.intValue();
    }

    public final boolean isWorking() {
        Integer num = this.status;
        return num != null && 20 == num.intValue();
    }

    public String toString() {
        return "StudyPlanBean(planId=" + ((Object) this.planId) + ", subPlanId=" + ((Object) this.subPlanId) + ", bookAuthor=" + ((Object) this.bookAuthor) + ", bookId=" + ((Object) this.bookId) + ", description=" + ((Object) this.description) + ", img=" + ((Object) this.img) + ", planTitle=" + ((Object) this.planTitle) + ", planSubTitle=" + ((Object) this.planSubTitle) + ", status=" + this.status + ", learnProgressRate=" + this.learnProgressRate + ", startDate=" + ((Object) this.startDate) + ", planType=" + this.planType + ", metConditionCount=" + this.metConditionCount + ", planGoals=" + this.planGoals + ", quitPlanStatus=" + this.quitPlanStatus + ')';
    }
}
