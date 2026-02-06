package com.xh.module.taskrewardstu.modules.plan.helper;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.modules.plan.dialog.StudyPlanDownDialog;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.helper.GsonHelper;
import com.xh.response.libcommon.manager.LibUserManager;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\fH\u0002J\u0010\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J9\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u0017\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/xh/module/taskrewardstu/modules/plan/helper/StudyPlanDownHelper;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "TAG", "", "studyPlanDownDialog", "Lcom/xh/module/taskrewardstu/modules/plan/dialog/StudyPlanDownDialog;", "checkShow", "", "context", "Landroid/content/Context;", "block", "Lkotlin/Function1;", "handlePush", "pushMsg", "loadPlanDownData", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/module/taskrewardstu/modules/plan/helper/StudyPlanDownHelper$PlanDownResponse;", "childPlanId", "startDateTime", "", "qualityId", "mock", "showDownDialog", "activity", "Landroid/app/Activity;", "viewModel", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "(Landroid/app/Activity;Lcom/xh/module/taskrewardstu/base/BaseViewModel;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "data", "PlanDownResponse", "PushDto", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudyPlanDownHelper extends BaseRequestModel {
    public static final StudyPlanDownHelper INSTANCE = new StudyPlanDownHelper();
    private static final String TAG = "StudyPlanDownHelper";
    private static StudyPlanDownDialog studyPlanDownDialog;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0019\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010*J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0019\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001a\u0010\u0011¨\u0006."}, d2 = {"Lcom/xh/module/taskrewardstu/modules/plan/helper/StudyPlanDownHelper$PlanDownResponse;", "", "childPlanId", "", "planName", "studyDuration", "", "exceed", "finishDay", "startDateTime", "shareUrl", "shareToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getChildPlanId", "()Ljava/lang/String;", "getExceed", "getFinishDay", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPlanName", "getShareToken", "setShareToken", "(Ljava/lang/String;)V", "getShareUrl", "setShareUrl", "getStartDateTime", "getStudyDuration", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/xh/module/taskrewardstu/modules/plan/helper/StudyPlanDownHelper$PlanDownResponse;", "equals", "", "other", "getPreviewShareUrl", "userId", "(Ljava/lang/Long;)Ljava/lang/String;", "hashCode", "", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PlanDownResponse {
        private final String childPlanId;
        private final String exceed;
        private final Long finishDay;
        private final String planName;
        private String shareToken;
        private String shareUrl;
        private final Long startDateTime;
        private final Long studyDuration;

        public PlanDownResponse() {
            this(null, null, null, null, null, null, null, null, 255, null);
        }

        public PlanDownResponse(String str, String str2, Long l, String str3, Long l2, Long l3, String str4, String str5) {
            this.childPlanId = str;
            this.planName = str2;
            this.studyDuration = l;
            this.exceed = str3;
            this.finishDay = l2;
            this.startDateTime = l3;
            this.shareUrl = str4;
            this.shareToken = str5;
        }

        public PlanDownResponse(String str, String str2, Long l, String str3, Long l2, Long l3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : l2, (i & 32) != 0 ? null : l3, (i & 64) != 0 ? null : str4, (i & 128) == 0 ? str5 : null);
        }

        public static String getPreviewShareUrl$default(PlanDownResponse planDownResponse, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                l = LibUserManager.INSTANCE.get().getUserId();
            }
            return planDownResponse.getPreviewShareUrl(l);
        }

        public final String getChildPlanId() {
            return this.childPlanId;
        }

        public final String getPlanName() {
            return this.planName;
        }

        public final Long getStudyDuration() {
            return this.studyDuration;
        }

        public final String getExceed() {
            return this.exceed;
        }

        public final Long getFinishDay() {
            return this.finishDay;
        }

        public final Long getStartDateTime() {
            return this.startDateTime;
        }

        public final String getShareUrl() {
            return this.shareUrl;
        }

        public final String getShareToken() {
            return this.shareToken;
        }

        public final PlanDownResponse copy(String childPlanId, String planName, Long studyDuration, String exceed, Long finishDay, Long startDateTime, String shareUrl, String shareToken) {
            return new PlanDownResponse(childPlanId, planName, studyDuration, exceed, finishDay, startDateTime, shareUrl, shareToken);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlanDownResponse)) {
                return false;
            }
            PlanDownResponse planDownResponse = (PlanDownResponse) other;
            return Intrinsics.areEqual(this.childPlanId, planDownResponse.childPlanId) && Intrinsics.areEqual(this.planName, planDownResponse.planName) && Intrinsics.areEqual(this.studyDuration, planDownResponse.studyDuration) && Intrinsics.areEqual(this.exceed, planDownResponse.exceed) && Intrinsics.areEqual(this.finishDay, planDownResponse.finishDay) && Intrinsics.areEqual(this.startDateTime, planDownResponse.startDateTime) && Intrinsics.areEqual(this.shareUrl, planDownResponse.shareUrl) && Intrinsics.areEqual(this.shareToken, planDownResponse.shareToken);
        }

        public final String getChildPlanId() {
            return this.childPlanId;
        }

        public final String getExceed() {
            return this.exceed;
        }

        public final Long getFinishDay() {
            return this.finishDay;
        }

        public final String getPlanName() {
            return this.planName;
        }

        public final String getPreviewShareUrl(Long userId) {
            String str = this.shareUrl;
            String str2 = str;
            if (str2 == null || StringsKt.isBlank(str2)) {
                return null;
            }
            StringBuilder sb = new StringBuilder(str);
            sb.append("?");
            StringsKt.append(sb, "childPlanId", "=", this.childPlanId);
            sb.append("&");
            String[] strArr = new String[3];
            strArr[0] = "startDateTime";
            strArr[1] = "=";
            Long l = this.startDateTime;
            strArr[2] = l == null ? null : l.toString();
            StringsKt.append(sb, strArr);
            sb.append("&");
            String[] strArr2 = new String[3];
            strArr2[0] = "userId";
            strArr2[1] = "=";
            strArr2[2] = userId != null ? userId.toString() : null;
            StringsKt.append(sb, strArr2);
            sb.append("&");
            StringsKt.append(sb, "shareToken", "=", this.shareToken);
            return sb.toString();
        }

        public final String getShareToken() {
            return this.shareToken;
        }

        public final String getShareUrl() {
            return this.shareUrl;
        }

        public final Long getStartDateTime() {
            return this.startDateTime;
        }

        public final Long getStudyDuration() {
            return this.studyDuration;
        }

        public int hashCode() {
            String str = this.childPlanId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.planName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l = this.studyDuration;
            int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
            String str3 = this.exceed;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Long l2 = this.finishDay;
            int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Long l3 = this.startDateTime;
            int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
            String str4 = this.shareUrl;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.shareToken;
            return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
        }

        public final void setShareToken(String str) {
            this.shareToken = str;
        }

        public final void setShareUrl(String str) {
            this.shareUrl = str;
        }

        public String toString() {
            return "PlanDownResponse(childPlanId=" + ((Object) this.childPlanId) + ", planName=" + ((Object) this.planName) + ", studyDuration=" + this.studyDuration + ", exceed=" + ((Object) this.exceed) + ", finishDay=" + this.finishDay + ", startDateTime=" + this.startDateTime + ", shareUrl=" + ((Object) this.shareUrl) + ", shareToken=" + ((Object) this.shareToken) + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/plan/helper/StudyPlanDownHelper$PushDto;", "", "planDownResponse", "Lcom/xh/module/taskrewardstu/modules/plan/helper/StudyPlanDownHelper$PlanDownResponse;", "(Lcom/xh/module/taskrewardstu/modules/plan/helper/StudyPlanDownHelper$PlanDownResponse;)V", "getPlanDownResponse", "()Lcom/xh/module/taskrewardstu/modules/plan/helper/StudyPlanDownHelper$PlanDownResponse;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PushDto {
        private final PlanDownResponse planDownResponse;

        public PushDto() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public PushDto(PlanDownResponse planDownResponse) {
            this.planDownResponse = planDownResponse;
        }

        public PushDto(PlanDownResponse planDownResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : planDownResponse);
        }

        public static PushDto copy$default(PushDto pushDto, PlanDownResponse planDownResponse, int i, Object obj) {
            if ((i & 1) != 0) {
                planDownResponse = pushDto.planDownResponse;
            }
            return pushDto.copy(planDownResponse);
        }

        public final PlanDownResponse getPlanDownResponse() {
            return this.planDownResponse;
        }

        public final PushDto copy(PlanDownResponse planDownResponse) {
            return new PushDto(planDownResponse);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PushDto) && Intrinsics.areEqual(this.planDownResponse, ((PushDto) other).planDownResponse);
        }

        public final PlanDownResponse getPlanDownResponse() {
            return this.planDownResponse;
        }

        public int hashCode() {
            PlanDownResponse planDownResponse = this.planDownResponse;
            if (planDownResponse == null) {
                return 0;
            }
            return planDownResponse.hashCode();
        }

        public String toString() {
            return "PushDto(planDownResponse=" + this.planDownResponse + ')';
        }
    }

    private StudyPlanDownHelper() {
    }

    private final void checkShow(Context context, Function1<? super Context, Unit> block) {
        if (!(context instanceof Application)) {
            block.invoke(context);
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            block.invoke(context);
        } else if (Settings.canDrawOverlays(context)) {
            block.invoke(context);
        } else {
            ToastExtendKt.toast$default("没有悬浮窗权限 无法弹出", false, 1, (Object) null);
            LogUtils.Companion.e$default(LogUtils.INSTANCE, "StudyPlanDownHelper", "没有悬浮窗权限 无法弹出", null, 4, null);
        }
    }

    private final Flow<PlanDownResponse> loadPlanDownData(final String childPlanId, final long startDateTime, final String qualityId) {
        return checkUserId(new Function1<Long, Flow<? extends PlanDownResponse>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends PlanDownResponse> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<PlanDownResponse> invoke(long j) {
                IHttpApiRequest iHttpApiRequestAddParams = StudyPlanDownHelper.INSTANCE.getRequest(HttpRequestMethod.GET, "/api/v1/plans/students/" + j + "/finish").addParams("qualityId", qualityId).addParams("childPlanId", childPlanId).addParams("startDateTime", Long.valueOf(startDateTime));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<PlanDownResponse>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new StudyPlanDownHelper$loadPlanDownData$1$invoke$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "获取完成打卡数据失败");
            }
        });
    }

    private final PlanDownResponse mock() {
        return new PlanDownResponse("62d759a7529c2973ce5168f1", "mock的数据", 30L, "99.99", 10000L, Long.valueOf(LocalDate.now().toDate().getTime()), "http://192.168.40.58:3000/#/s/show", null, 128, null);
    }

    public final void handlePush(String pushMsg) {
        Object objM1512constructorimpl;
        PlanDownResponse planDownResponse;
        GsonHelper gsonHelper = GsonHelper.INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson = GsonHelper.INSTANCE.getGson();
            GsonHelper gsonHelper2 = GsonHelper.INSTANCE;
            Type type = new TypeToken<PushDto>() {
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            objM1512constructorimpl = Result.m1512constructorimpl(gson.fromJson(pushMsg, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        PushDto pushDto = (PushDto) objM1512constructorimpl;
        if (pushDto == null || (planDownResponse = pushDto.getPlanDownResponse()) == null) {
            return;
        }
        Context context = XhBaseApplication.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        showDownDialog(planDownResponse, context);
    }

    public final void showDownDialog(final Activity activity, BaseViewModel viewModel, String childPlanId, Long startDateTime, String qualityId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (childPlanId == null || startDateTime == null) {
            return;
        }
        startDateTime.longValue();
        if (activity.isFinishing()) {
            return;
        }
        ViewModelReqsKt.request$default(viewModel, loadPlanDownData(childPlanId, startDateTime.longValue(), qualityId), null, new Function1<ViewModelReqBuilder<PlanDownResponse>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/plan/helper/StudyPlanDownHelper$PlanDownResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.plan.helper.StudyPlanDownHelper$showDownDialog$1$1", f = "StudyPlanDownHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00531 extends SuspendLambda implements Function2<PlanDownResponse, Continuation<? super Unit>, Object> {
                final Activity $activity;
                Object L$0;
                int label;

                C00531(Activity activity, Continuation<? super C00531> continuation) {
                    super(2, continuation);
                    this.$activity = activity;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00531 c00531 = new C00531(this.$activity, continuation);
                    c00531.L$0 = obj;
                    return c00531;
                }

                @Override
                public final Object invoke(PlanDownResponse planDownResponse, Continuation<? super Unit> continuation) {
                    return ((C00531) create(planDownResponse, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    PlanDownResponse planDownResponse = (PlanDownResponse) this.L$0;
                    if (this.$activity.isFinishing()) {
                        return Unit.INSTANCE;
                    }
                    StudyPlanDownHelper.INSTANCE.showDownDialog(planDownResponse, this.$activity);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<PlanDownResponse> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<PlanDownResponse> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00531(activity, null));
            }
        }, 2, null);
    }

    public final void showDownDialog(PlanDownResponse data, Context context) {
        Unit unit;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (studyPlanDownDialog != null) {
                StudyPlanDownDialog studyPlanDownDialog2 = studyPlanDownDialog;
                if (studyPlanDownDialog2 == null) {
                    unit = null;
                } else {
                    studyPlanDownDialog2.changeData(data);
                    unit = Unit.INSTANCE;
                }
            } else {
                INSTANCE.checkShow(context, new StudyPlanDownHelper$showDownDialog$2$1(data));
                unit = Unit.INSTANCE;
            }
            Result.m1512constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }
}
