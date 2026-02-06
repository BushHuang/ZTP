package com.xuehai.launcher.control.data;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.common.data.entity.PeriodConfig;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.data.ControlDataSource;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.cache.UrlCache;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.entity.ControlSwitchRequest;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J8\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0016J'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\u001e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010#\u001a\u00020!H\u0016J&\u0010$\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0'H\u0016J\u0016\u0010(\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0'H\u0016J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u001e\u0010*\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0'H\u0016J&\u0010+\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010,\u001a\u00020!2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0'H\u0016J\u0010\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\bH\u0016J\u0018\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\b2\u0006\u0010.\u001a\u00020\bH\u0016J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010.\u001a\u00020\bH\u0016J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u00103\u001a\u00020\bH\u0016J\u0010\u00104\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\bH\u0016J\u0016\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0011\u00107\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u00108J*\u00109\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010:\u001a\u00020\n2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020=0<H\u0016J\u001e\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010?\u001a\u00020@2\u0006\u0010\u0007\u001a\u00020\bH\u0016J5\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u00103\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010B\u001a\u00020!2\b\u0010C\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010DJ\u001e\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016JK\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010G\u001a\u0004\u0018\u00010\n2\b\u0010H\u001a\u0004\u0018\u00010\n2\u0006\u0010I\u001a\u00020!2\u0006\u0010J\u001a\u00020!H\u0016¢\u0006\u0002\u0010KJ\u000e\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0010\u0010M\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\bH\u0016J\u001e\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u00103\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J)\u0010O\u001a\u00020\u00062\u000e\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0Q2\u0006\u0010?\u001a\u00020@H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010RJC\u0010S\u001a\u00020\u00062\b\u0010T\u001a\u0004\u0018\u00010!2\u000e\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0Q2\b\u0010U\u001a\u0004\u0018\u00010\b2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020X0WH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010YJ&\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u00103\u001a\u00020\b2\u0006\u0010[\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\nH\u0016J-\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010U\u001a\u0004\u0018\u00010\b2\u0006\u0010^\u001a\u00020!H\u0016¢\u0006\u0002\u0010_J&\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016J.\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010b\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\u0006\u0010B\u001a\u00020@H\u0016J&\u0010c\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010d\u001a\u00020e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0'H\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006f"}, d2 = {"Lcom/xuehai/launcher/control/data/ControlRemoteDataSource;", "Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "Lcom/xuehai/launcher/control/data/ControlDataSource$Remote;", "()V", "addAppPeriods", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "classId", "", "className", "", "packageName", "beginTime", "endTime", "changeAppControlStatusByPageName", "request", "Lcom/xuehai/launcher/data/entity/ControlSwitchRequest;", "deleteAppPeriods", "id", "version", "getAppDetailsControlInfo", "(Ljava/lang/Long;Ljava/lang/String;)Lio/reactivex/Observable;", "getAppListControlInfo", "(Ljava/lang/Long;)Lio/reactivex/Observable;", "modifyCurfewTime", "classEntity", "Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "curfewBean", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$CurfewBean;", "modifyPeriodsStatus", "periodsBean", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$PeriodsBean;", "needCheck", "", "modifyTeaControlModel", "planId", "reqAppPeriods", "", "callback", "Lcom/zaze/utils/ZCallback;", "reqControlApps", "reqControlPolicy", "reqCurfews", "reqForbidSwitches", "switchType", "reqForbiddenDetail", "userId", "reqForbiddenDetailV2", "modeId", "reqSceneControlDetail", "reqStuControlDetail", "studentId", "reqStudentControlModes", "reqTeaControlModelList", "reqTeaForbiddenDetail", "reqUserEyeShieldInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestAppControlRule", "method", "map", "", "", "requestChangeHolidayState", "autoCancel", "", "requestChangePersonControlState", "forceAll", "disableDuration", "(JLjava/lang/String;ILjava/lang/Long;)Lio/reactivex/Observable;", "requestCollapseUsageAppUsers", "requestControlRecordData", "strStudentId", "studentName", "page", "size", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lio/reactivex/Observable;", "requestControlRecordFilterData", "requestCurfewTimeDetail", "requestPersonAppControlDetail", "requestSchoolControlHolidayState", "classIds", "", "([Ljava/lang/Long;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestSchoolControlState", "switchMode", "disableUntil", "periods", "", "Lcom/xuehai/launcher/common/data/entity/PeriodConfig;", "(Ljava/lang/Integer;[Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestStudentUseTimeDetail", "startDate", "endDate", "requestUpdateCurfewsStateByClassId", "status", "(JLjava/lang/Long;I)Lio/reactivex/Observable;", "requestUpdateCurfewsTimeByClassId", "toggleStudentForceControlStatus", "operator", "updateForbidSwitches", "switch", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$ForbiddenSwitch;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlRemoteDataSource extends BaseRemoteDataSource implements ControlDataSource.Remote {

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/xuehai/launcher/common/http/LResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRemoteDataSource$reqUserEyeShieldInfo$2", f = "ControlRemoteDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LResponse>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ControlRemoteDataSource.this.new AnonymousClass2(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("schoolId", String.valueOf(SessionData.getSchoolId()));
            String deviceId = XhApplication.getInstance().getDeviceId();
            Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
            linkedHashMap.put("deviceId", deviceId);
            return ControlRemoteDataSource.this.requestWithRestfulSync(new LRequest.Builder().url(ControlRemoteDataSource.this.url() + "/api/v1/platform/student/" + SessionData.getUserId() + "/eyeshield/info", linkedHashMap).build());
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/xuehai/launcher/common/http/LResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRemoteDataSource$requestSchoolControlHolidayState$2", f = "ControlRemoteDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LResponse>, Object> {
        final boolean $autoCancel;
        final Long[] $classIds;
        int label;
        final ControlRemoteDataSource this$0;

        AnonymousClass2(Long[] lArr, boolean z, ControlRemoteDataSource controlRemoteDataSource, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$classIds = lArr;
            this.$autoCancel = z;
            this.this$0 = controlRemoteDataSource;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$classIds, this.$autoCancel, this.this$0, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String strValueOf = String.valueOf(SessionData.getUserId());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("classIds", JsonUtil.toJsonArray(this.$classIds));
            jSONObject.put("operator", strValueOf);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("holidayCancel", this.$autoCancel);
            jSONObject.put("options", jSONObject2);
            LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), this.this$0.url() + "/api/v1/pub/control/classes/modes/options", null, 2, null);
            LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
            Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(body)");
            return this.this$0.requestWithRestfulSync(builderUrl$default.put(lRequestBodyCreate).build());
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/xuehai/launcher/common/http/LResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRemoteDataSource$requestSchoolControlState$2", f = "ControlRemoteDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LResponse>, Object> {
        final Long[] $classIds;
        final Long $disableUntil;
        final List<PeriodConfig> $periods;
        final Integer $switchMode;
        int label;
        final ControlRemoteDataSource this$0;

        AnonymousClass2(Long[] lArr, Long l, Integer num, List<PeriodConfig> list, ControlRemoteDataSource controlRemoteDataSource, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$classIds = lArr;
            this.$disableUntil = l;
            this.$switchMode = num;
            this.$periods = list;
            this.this$0 = controlRemoteDataSource;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$classIds, this.$disableUntil, this.$switchMode, this.$periods, this.this$0, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String strValueOf = String.valueOf(SessionData.getUserId());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("classIds", JsonUtil.toJsonArray(this.$classIds));
            jSONObject.put("operator", strValueOf);
            JSONObject jSONObject2 = new JSONObject();
            Long l = this.$disableUntil;
            if (l == null) {
                Integer num = this.$switchMode;
                if (num != null) {
                    jSONObject2.put("switchMode", String.valueOf(num.intValue()));
                }
            } else {
                jSONObject2.put("unlockDuration", l.toString());
            }
            if (!this.$periods.isEmpty()) {
                jSONObject2.put("periodConfigs", JsonUtil.toJsonArray(this.$periods));
            }
            jSONObject.put("options", jSONObject2);
            LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), this.this$0.url() + "/api/v1/pub/control/classes/modes/options", null, 2, null);
            LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
            Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(body)");
            return this.this$0.requestWithRestfulSync(builderUrl$default.put(lRequestBodyCreate).build());
        }
    }

    @Override
    public Observable<LResponse> addAppPeriods(long classId, String className, String packageName, long beginTime, long endTime) throws JSONException {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("classId", classId);
            jSONObject.put("className", className);
            jSONObject.put("packageName", packageName);
            jSONObject.put("beginTime", beginTime);
            jSONObject.put("endTime", endTime);
            jSONObject.put("schoolId", SessionData.getSchoolId());
            jSONObject.put("schoolName", SessionData.getSchoolName());
            jSONObject.put("userId", SessionData.getUserId());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return postSync("/api/v1/forbidden/periods", jSONObject);
    }

    @Override
    public Observable<LResponse> changeAppControlStatusByPageName(ControlSwitchRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String json = new Gson().toJson(request);
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/teacher/config/status", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(json);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(toJson)");
        return requestWithRestfulByRx(builderUrl$default.post(lRequestBodyCreate).build());
    }

    @Override
    public Observable<LResponse> deleteAppPeriods(long id, long version) {
        HashMap map = new HashMap();
        map.put("userId", String.valueOf(SessionData.getUserId()));
        map.put("version", String.valueOf(version));
        return deleteSync("/api/v1/forbidden/periods/" + id, map);
    }

    @Override
    public Observable<LResponse> getAppDetailsControlInfo(Long classId, String packageName) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("/api/v1/pub/platform/collapse/control/classes/%s/app", Arrays.copyOf(new Object[]{classId + ""}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (packageName == null) {
            packageName = "";
        }
        linkedHashMap.put("packageName", packageName);
        linkedHashMap.put("teacherId", String.valueOf(SessionData.getUserId()));
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + str, linkedHashMap).get().build());
    }

    @Override
    public Observable<LResponse> getAppListControlInfo(Long classId) {
        String str = "/api/v1/pub/platform/collapse/control/classes/" + classId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("teacherId", String.valueOf(SessionData.getUserId()));
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + str, linkedHashMap).get().build());
    }

    @Override
    public Observable<LResponse> modifyCurfewTime(ClassEntity classEntity, ControlEntity.CurfewBean curfewBean) throws JSONException {
        Intrinsics.checkNotNullParameter(classEntity, "classEntity");
        Intrinsics.checkNotNullParameter(curfewBean, "curfewBean");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("className", classEntity.getClassName());
            jSONObject.put("beginTime", curfewBean.getBeginTime());
            jSONObject.put("endTime", curfewBean.getEndTime());
            jSONObject.put("version", curfewBean.getVersion());
            jSONObject.put("schoolId", SessionData.getSchoolId());
            jSONObject.put("schoolName", SessionData.getSchoolName());
            jSONObject.put("userId", SessionData.getUserId());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return postSync("/api/v1/curfews/" + classEntity.getClassId(), jSONObject);
    }

    @Override
    public Observable<LResponse> modifyPeriodsStatus(ControlEntity.PeriodsBean periodsBean, int needCheck) throws JSONException {
        Intrinsics.checkNotNullParameter(periodsBean, "periodsBean");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("beginTime", periodsBean.getBeginTime());
            jSONObject.put("endTime", periodsBean.getEndTime());
            jSONObject.put("status", periodsBean.getStatus());
            jSONObject.put("userId", SessionData.getUserId());
            jSONObject.put("version", periodsBean.getVersion());
            jSONObject.put("needCheck", needCheck);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return putSync("/api/v2/forbidden/periods/" + periodsBean.getId(), null, jSONObject.toString());
    }

    @Override
    public Observable<LResponse> modifyTeaControlModel(long classId, int planId) {
        HashMap map = new HashMap();
        try {
            map.put("classId", String.valueOf(classId));
            map.put("planId", String.valueOf(planId));
            map.put("userId", String.valueOf(SessionData.getUserId()));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return putSync("/api/v1/pub/plan/switch", map, null);
    }

    @Override
    public void reqAppPeriods(long classId, String packageName, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Hashtable hashtable = new Hashtable();
        hashtable.put("classId", String.valueOf(classId));
        hashtable.put("packageName", packageName);
        requestGetFul("/api/v1/forbidden/periods", hashtable, callback);
    }

    @Override
    public void reqControlApps(ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        requestGetFul("/api/v1/forbidden/applications", null, callback);
    }

    @Override
    public Observable<LResponse> reqControlPolicy() {
        return getSync("/api/v1/config/policy", null);
    }

    @Override
    public void reqCurfews(long classId, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        requestGetFul("/api/v1/curfews/" + classId, null, callback);
    }

    @Override
    public void reqForbidSwitches(long classId, int switchType, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        map.put("switchType", String.valueOf(switchType));
        requestGetFul("/api/v1/forbidden/switches/" + classId, map, callback);
    }

    @Override
    public LResponse reqForbiddenDetail(long userId) {
        MyLog.d("[Lc]::Http", "请求长期管控和夜禁数据等详情");
        HashMap map = new HashMap();
        map.put("userId", String.valueOf(userId));
        return requestWithRestfulSync(new LRequest.Builder().url(url() + "/api/v1/pub/platform/users/forbidden/detail", map).build());
    }

    @Override
    public LResponse reqForbiddenDetailV2(long modeId, long userId) {
        MyLog.d("[Lc]::Http", "获取平台使用时长和应用管控等相关信息");
        HashMap map = new HashMap();
        map.put("modeId", String.valueOf(modeId));
        map.put("userId", String.valueOf(userId));
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        map.put("deviceId", deviceId);
        return requestWithRestfulSync(new LRequest.Builder().url(url() + "/api/v2/pub/platform/users/forbidden/detail", map).build());
    }

    @Override
    public Observable<LResponse> reqSceneControlDetail(long userId) {
        MyLog.d("[Lc]::Http", "获取情景管控信息");
        HashMap map = new HashMap();
        map.put("userId", String.valueOf(userId));
        return requestWithRestfulByRx(new LRequest.Builder().url(UrlCache.INSTANCE.getControlUrl() + "/api/v1/pub/scene", map).build());
    }

    @Override
    public Observable<LResponse> reqStuControlDetail(long studentId) {
        return getSync("/api/v1/forbidden/" + studentId + "/fullDetail", null);
    }

    @Override
    public LResponse reqStudentControlModes(long userId) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("onlyCampusMode", String.valueOf(SessionData.INSTANCE.onlyCampusMode()));
        return requestWithRestfulSync(new LRequest.Builder().url(url() + "/api/v1/pub/platform/collapse/users/" + userId + "/modes", linkedHashMap).build());
    }

    @Override
    public Observable<LResponse> reqTeaControlModelList(long classId) {
        HashMap map = new HashMap();
        map.put("classId", String.valueOf(classId));
        map.put("userId", String.valueOf(SessionData.getUserId()));
        return getSync("/api/v1/pub/plan/list", map);
    }

    @Override
    public Observable<LResponse> reqTeaForbiddenDetail(long classId) {
        HashMap map = new HashMap();
        map.put("classId", String.valueOf(classId));
        map.put("userId", String.valueOf(SessionData.getUserId()));
        return getSync("/api/v1/forbidden/" + classId + "/detail", map);
    }

    @Override
    public Object reqUserEyeShieldInfo(Continuation<? super LResponse> continuation) {
        MyLog.d("[Lc]::Control", "获取学生护眼模式信息");
        return BuildersKt.withContext(ThreadPlugins.INSTANCE.getRequestDispatcher(), new AnonymousClass2(null), continuation);
    }

    @Override
    public Observable<LResponse> requestAppControlRule(String method, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(map, "map");
        String json = new Gson().toJson(map);
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/teacher/config/detail", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(json);
        int iHashCode = method.hashCode();
        if (iHashCode != 79599) {
            if (iHashCode != 2461856) {
                if (iHashCode == 2012838315 && method.equals("DELETE")) {
                    builderUrl$default.delete(lRequestBodyCreate);
                }
            } else if (method.equals("POST")) {
                Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "body");
                builderUrl$default.post(lRequestBodyCreate);
            }
        } else if (method.equals("PUT")) {
            Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "body");
            builderUrl$default.put(lRequestBodyCreate);
        }
        return requestWithRestfulByRx(builderUrl$default.build());
    }

    @Override
    public Observable<LResponse> requestChangeHolidayState(boolean autoCancel, long classId) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("classId", Long.valueOf(classId));
        linkedHashMap.put("autoCancel", Boolean.valueOf(autoCancel));
        linkedHashMap.put("operator", Long.valueOf(SessionData.getUserId()));
        String json = new Gson().toJson(linkedHashMap);
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/holiday/switch", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(json);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(toJson)");
        return requestWithRestfulByRx(builderUrl$default.post(lRequestBodyCreate).build());
    }

    @Override
    public Observable<LResponse> requestChangePersonControlState(long studentId, String packageName, int forceAll, Long disableDuration) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("studentId", String.valueOf(studentId));
        linkedHashMap.put("packageName", packageName);
        linkedHashMap.put("forceAll", String.valueOf(forceAll));
        linkedHashMap.put("operator", String.valueOf(SessionData.getUserId()));
        linkedHashMap.put("disableDuration", String.valueOf(disableDuration != null ? disableDuration.longValue() : 0L));
        return putSync("/api/v1/student/auth", linkedHashMap, null);
    }

    @Override
    public Observable<LResponse> requestCollapseUsageAppUsers(long classId, String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("classId", String.valueOf(classId));
        linkedHashMap.put("packageName", packageName);
        linkedHashMap.put("schoolId", String.valueOf(SessionData.getSchoolId()));
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + "/api/v1/pub/platform/collapse/usage/apps/users", linkedHashMap).get().needHeader().build());
    }

    @Override
    public Observable<LResponse> requestControlRecordData(Long classId, String packageName, String strStudentId, String studentName, int page, int size) {
        String str = "/api/v1/pub/controls/teachers/" + SessionData.getUserId() + "/traces";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (classId != null) {
            linkedHashMap.put("classId", classId.toString());
        }
        String str2 = packageName;
        if (!(str2 == null || str2.length() == 0)) {
            linkedHashMap.put("packageName", packageName);
        }
        String str3 = strStudentId;
        if (!(str3 == null || str3.length() == 0) && !TextUtils.equals(str3, "0")) {
            linkedHashMap.put("studentId", strStudentId);
        }
        String str4 = studentName;
        if (!(str4 == null || str4.length() == 0)) {
            linkedHashMap.put("studentName", studentName);
        }
        linkedHashMap.put("page", String.valueOf(page));
        linkedHashMap.put("size", String.valueOf(size));
        return getSync(str, linkedHashMap);
    }

    @Override
    public Observable<LResponse> requestControlRecordFilterData() {
        long schoolId = SessionData.getSchoolId();
        String str = "/api/v1/pub/platform/control/teachers/" + SessionData.getUserId() + "/traces/apps";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("schoolId", String.valueOf(schoolId));
        return getSync(str, linkedHashMap);
    }

    @Override
    public LResponse requestCurfewTimeDetail(long userId) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("classMode", "true");
        return requestWithRestfulSync(new LRequest.Builder().url(url() + "/api/v1/pub/curfews/" + userId, linkedHashMap).get().build());
    }

    @Override
    public Observable<LResponse> requestPersonAppControlDetail(long studentId, String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("packageName", packageName);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("/api/v1/pub/platform/collapse/control/users/%s", Arrays.copyOf(new Object[]{String.valueOf(studentId)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + str, linkedHashMap).get().build());
    }

    @Override
    public Object requestSchoolControlHolidayState(Long[] lArr, boolean z, Continuation<? super LResponse> continuation) {
        return BuildersKt.withContext(ThreadPlugins.INSTANCE.getRequestDispatcher(), new AnonymousClass2(lArr, z, this, null), continuation);
    }

    @Override
    public Object requestSchoolControlState(Integer num, Long[] lArr, Long l, List<PeriodConfig> list, Continuation<? super LResponse> continuation) {
        return BuildersKt.withContext(ThreadPlugins.INSTANCE.getRequestDispatcher(), new AnonymousClass2(lArr, l, num, list, this, null), continuation);
    }

    @Override
    public Observable<LResponse> requestStudentUseTimeDetail(long studentId, String startDate, String endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("startDate", startDate);
        linkedHashMap.put("endDate", endDate);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("/api/v1/pub/platform/collapse/usage/users/%s/apps", Arrays.copyOf(new Object[]{String.valueOf(studentId)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + str, linkedHashMap).needHeader().build());
    }

    @Override
    public Observable<LResponse> requestUpdateCurfewsStateByClassId(long classId, Long disableUntil, int status) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("/api/v1/pub/curfews/status/teacher/%s/set", Arrays.copyOf(new Object[]{String.valueOf(SessionData.getUserId())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("classId", Long.valueOf(classId));
        if (disableUntil != null) {
            linkedHashMap.put("disableDuration", Long.valueOf(disableUntil.longValue()));
        }
        linkedHashMap.put("status", Integer.valueOf(status));
        String json = new Gson().toJson(linkedHashMap);
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + str, null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(json);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(toJson)");
        return requestWithRestfulByRx(builderUrl$default.post(lRequestBodyCreate).build());
    }

    @Override
    public Observable<LResponse> requestUpdateCurfewsTimeByClassId(long classId, long beginTime, long endTime) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("beginTime", Long.valueOf(beginTime));
        linkedHashMap.put("endTime", Long.valueOf(endTime));
        linkedHashMap.put("userId", Long.valueOf(SessionData.getUserId()));
        String json = new Gson().toJson(linkedHashMap);
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/curfews/" + classId, null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(json);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(toJson)");
        return requestWithRestfulByRx(builderUrl$default.post(lRequestBodyCreate).build());
    }

    @Override
    public Observable<LResponse> toggleStudentForceControlStatus(String packageName, long operator, long studentId, boolean forceAll) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        MyLog.d("[Lc]::Http", "开/关学生个体管控: " + forceAll);
        HashMap map = new HashMap();
        map.put("forceAll", String.valueOf(forceAll));
        map.put("operator", String.valueOf(operator));
        map.put("studentId", String.valueOf(studentId));
        map.put("packageName", packageName);
        map.put("disableDuration", "0");
        return putSync("/api/v1/student/auth", map, null);
    }

    @Override
    public void updateForbidSwitches(ClassEntity classEntity, ControlEntity.ForbiddenSwitch forbiddenSwitch, ZCallback<String> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(classEntity, "classEntity");
        Intrinsics.checkNotNullParameter(forbiddenSwitch, "switch");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("className", classEntity.getClassName());
            jSONObject.put("schoolId", SessionData.getSchoolId());
            jSONObject.put("schoolName", SessionData.getSchoolName());
            jSONObject.put("switchType", forbiddenSwitch.getSwitchType());
            jSONObject.put("status", forbiddenSwitch.getStatus());
            jSONObject.put("version", forbiddenSwitch.getVersion());
            jSONObject.put("userId", SessionData.getUserId());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        requestPostFul("/api/v1/forbidden/switches/" + classEntity.getClassId(), jSONObject.toString(), callback);
    }
}
