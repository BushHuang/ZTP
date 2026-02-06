package com.xuehai.launcher.control.task;

import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.UserModel;
import com.xuehai.launcher.common.util.CameraUtils;
import com.xuehai.launcher.common.util.GalleryUtils;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.utils.AppUsagesManager;
import com.xuehai.launcher.control.ControlsHelper;
import com.xuehai.launcher.control.state.ReportUsageDataState;
import com.xuehai.launcher.control.task.ReportDataTask;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.data.util.plugins.LooperTask;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.db.room.entities.AppHistory;
import com.xuehai.launcher.db.room.entities.AppUsages;
import com.xuehai.launcher.db.room.entities.ControlMode;
import com.xuehai.service.date.DateUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u0003H\u0014J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016JA\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u001a\u0010\u0019\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001b\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ%\u0010\u001e\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010!J3\u0010\"\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010%JA\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u0017\u001a\u00020\u00182\u001a\u0010\u0019\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001b\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ1\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001b0\u001a2\u0006\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020\u0003H\u0014JY\u0010-\u001a\u00020.2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010/\u001a\u00020\u00142\u0016\b\u0002\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020.\u0018\u0001012\u0018\b\u0002\u00102\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020.\u0018\u000101H\u0086@ø\u0001\u0000¢\u0006\u0002\u00103J\b\u00104\u001a\u00020.H\u0016R\u0014\u0010\u0005\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u00065"}, d2 = {"Lcom/xuehai/launcher/control/task/ReportDataTask;", "Lcom/xuehai/launcher/data/util/plugins/LooperTask;", "lastSyncTime", "", "(J)V", "interval", "getInterval", "()J", "userModel", "Lcom/xuehai/launcher/common/model/UserModel;", "getUserModel", "()Lcom/xuehai/launcher/common/model/UserModel;", "userModel$delegate", "Lkotlin/Lazy;", "calculateNextDelay", "dummyParamsByApp", "Lorg/json/JSONObject;", "appInfo", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "filter", "", "getBodyParams", "", "mode", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "timePairList", "", "Lkotlin/Pair;", "curAppInfo", "(Lcom/xuehai/launcher/db/room/entities/ControlMode;Ljava/util/List;Lcom/xuehai/launcher/common/data/entity/AppInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getParamsByApp", "appUsages", "Lcom/xuehai/launcher/db/room/entities/AppUsages;", "(Lcom/xuehai/launcher/db/room/entities/AppUsages;Lcom/xuehai/launcher/common/data/entity/AppInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getParamsByDay", "start", "end", "(Lcom/xuehai/launcher/db/room/entities/ControlMode;JJLcom/xuehai/launcher/common/data/entity/AppInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getParamsByDays", "Lorg/json/JSONArray;", "getTimePairList", "currTime", "lastReportTime", "(JLjava/lang/Long;)Ljava/util/List;", "initialDelay", "report", "", "sampling", "doSuccess", "Lkotlin/Function1;", "doFinally", "(Lcom/xuehai/launcher/common/data/entity/AppInfo;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ReportDataTask extends LooperTask {
    private long lastSyncTime;

    private final Lazy userModel = LazyKt.lazy(new Function0<UserModel>() {
        @Override
        public final UserModel invoke() {
            return ModelFactory.getUserModel();
        }
    });

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.task.ReportDataTask", f = "ReportDataTask.kt", i = {0}, l = {169}, m = "getBodyParams", n = {"mode"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReportDataTask.this.getBodyParams(null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.task.ReportDataTask", f = "ReportDataTask.kt", i = {0, 0, 0}, l = {262}, m = "getParamsByApp", n = {"curAppInfo", "packageName", "json"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReportDataTask.this.getParamsByApp(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.task.ReportDataTask", f = "ReportDataTask.kt", i = {0, 0, 0, 0, 0, 0}, l = {221}, m = "getParamsByDay", n = {"this", "curAppInfo", "jsonArray", "foundApp", "start", "end"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "J$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReportDataTask.this.getParamsByDay(null, 0L, 0L, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.task.ReportDataTask", f = "ReportDataTask.kt", i = {0, 0, 0, 0}, l = {190}, m = "getParamsByDays", n = {"this", "mode", "curAppInfo", "jsonArray"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReportDataTask.this.getParamsByDays(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.task.ReportDataTask$report$2", f = "ReportDataTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Function0<Unit> $upload;
        int label;

        AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$upload = function0;
        }

        private static final Unit m750invokeSuspend$lambda0(Function0 function0) {
            return (Unit) function0.invoke();
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$upload, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AppUsagesManager appUsagesManager = AppUsagesManager.INSTANCE;
            final Function0<Unit> function0 = this.$upload;
            AppUsagesManager.bakData$default(appUsagesManager, null, new Callable() {
                @Override
                public final Object call() {
                    return ReportDataTask.AnonymousClass2.m750invokeSuspend$lambda0(function0);
                }
            }, null, 5, null);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.task.ReportDataTask$run$1", f = "ReportDataTask.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReportDataTask.this.new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (ReportDataTask.report$default(ReportDataTask.this, null, false, null, null, this, 15, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public ReportDataTask(long j) {
        this.lastSyncTime = j;
    }

    private final JSONObject dummyParamsByApp(AppInfo appInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("packageName", appInfo.getPackageName());
        jSONObject.put("duration", 0);
        jSONObject.put("installTime", 0);
        jSONObject.put("appVersion", appInfo.getVersionName());
        jSONObject.put("lastActiveTime", System.currentTimeMillis());
        return jSONObject;
    }

    private final Object getBodyParams(ControlMode controlMode, List<Pair<Long, Long>> list, AppInfo appInfo, Continuation<? super String> continuation) throws JSONException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object paramsByDays = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(paramsByDays);
            anonymousClass1.L$0 = controlMode;
            anonymousClass1.label = 1;
            paramsByDays = getParamsByDays(controlMode, list, appInfo, anonymousClass1);
            if (paramsByDays == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            controlMode = (ControlMode) anonymousClass1.L$0;
            ResultKt.throwOnFailure(paramsByDays);
        }
        JSONArray jSONArray = (JSONArray) paramsByDays;
        if (jSONArray == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", jSONArray);
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        long userId = SessionData.getUserId();
        jSONObject.put("deviceId", deviceId);
        jSONObject.put("modeId", controlMode.getModeId());
        jSONObject.put("modeName", controlMode.getName());
        jSONObject.put("requestId", deviceId + userId + System.currentTimeMillis());
        jSONObject.put("userId", userId);
        return jSONObject.toString();
    }

    private final long getInterval() {
        return Permission.checkPermission(8192L) ? 20000L : 14400000L;
    }

    private final Object getParamsByApp(AppUsages appUsages, AppInfo appInfo, Continuation<? super JSONObject> continuation) throws JSONException {
        AnonymousClass1 anonymousClass1;
        String packageName;
        String versionName;
        Object obj;
        JSONObject jSONObject;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj2);
            packageName = appUsages.getPackageName();
            if (packageName.length() == 0) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("packageName", packageName);
            jSONObject2.put("duration", appUsages.getActualUsedTimeSeconds());
            if (AppUsagesManager.INSTANCE.needAccumulationUsedTime()) {
                jSONObject2.put("installTime", appUsages.getInstallTime());
            } else {
                jSONObject2.put("installTime", 1);
            }
            if (Intrinsics.areEqual(packageName, "com.xh.zhitongyunstu.negative.screen.taskrewardstu")) {
                versionName = "负一屏SDK";
            } else {
                versionName = appUsages.getVersionName();
                if (versionName == null) {
                    versionName = "";
                }
            }
            jSONObject2.put("appVersion", versionName);
            AppUsagesManager appUsagesManager = AppUsagesManager.INSTANCE;
            anonymousClass1.L$0 = appInfo;
            anonymousClass1.L$1 = packageName;
            anonymousClass1.L$2 = jSONObject2;
            anonymousClass1.label = 1;
            Object appHistory = appUsagesManager.getAppHistory(packageName, anonymousClass1);
            if (appHistory == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = appHistory;
            jSONObject = jSONObject2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONObject = (JSONObject) anonymousClass1.L$2;
            String str = (String) anonymousClass1.L$1;
            AppInfo appInfo2 = (AppInfo) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj2);
            packageName = str;
            appInfo = appInfo2;
            obj = obj2;
        }
        AppHistory appHistory2 = (AppHistory) obj;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = appHistory2 != null ? appHistory2.getLastVisitTime() : 0L;
        if (appInfo != null && Intrinsics.areEqual(appInfo.getPackageName(), packageName)) {
            longRef.element = System.currentTimeMillis();
        }
        jSONObject.put("lastActiveTime", longRef.element);
        return jSONObject;
    }

    private final Object getParamsByDay(ControlMode controlMode, long j, long j2, AppInfo appInfo, Continuation<? super JSONObject> continuation) throws JSONException {
        AnonymousClass1 anonymousClass1;
        ReportDataTask reportDataTask;
        JSONArray jSONArray;
        ReportDataTask reportDataTask2;
        Ref.BooleanRef booleanRef;
        Iterator it;
        AnonymousClass1 anonymousClass12;
        Object obj;
        long j3;
        AppInfo appInfo2;
        long j4 = j;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
                reportDataTask = this;
            } else {
                reportDataTask = this;
                anonymousClass1 = reportDataTask.new AnonymousClass1(continuation);
            }
        }
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj2);
            JSONArray jSONArray2 = new JSONArray();
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            List<AppUsages> listQueryDailyAppUsages = AppUsagesManager.INSTANCE.queryDailyAppUsages(String.valueOf(controlMode.getModeId()), j4);
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : listQueryDailyAppUsages) {
                AppUsages appUsages = (AppUsages) obj3;
                if (Intrinsics.areEqual(appUsages.getPackageName(), appInfo != null ? appInfo.getPackageName() : null)) {
                    booleanRef2.element = true;
                }
                if (booleanRef2.element || ReportUsageDataState.INSTANCE.hasChanged(j4, appUsages)) {
                    arrayList.add(obj3);
                }
            }
            jSONArray = jSONArray2;
            reportDataTask2 = reportDataTask;
            booleanRef = booleanRef2;
            it = arrayList.iterator();
            anonymousClass12 = anonymousClass1;
            obj = coroutine_suspended;
            j3 = j2;
            appInfo2 = appInfo;
            if (it.hasNext()) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j5 = anonymousClass1.J$1;
            long j6 = anonymousClass1.J$0;
            Iterator it2 = (Iterator) anonymousClass1.L$4;
            booleanRef = (Ref.BooleanRef) anonymousClass1.L$3;
            jSONArray = (JSONArray) anonymousClass1.L$2;
            AppInfo appInfo3 = (AppInfo) anonymousClass1.L$1;
            reportDataTask2 = (ReportDataTask) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj2);
            obj = coroutine_suspended;
            it = it2;
            long j7 = j5;
            j4 = j6;
            JSONObject jSONObject = (JSONObject) obj2;
            if (jSONObject != null) {
                jSONArray.put(jSONObject);
            }
            anonymousClass12 = anonymousClass1;
            j3 = j7;
            appInfo2 = appInfo3;
            if (it.hasNext()) {
                AppUsages appUsages2 = (AppUsages) it.next();
                ReportUsageDataState.INSTANCE.updateUsages(j4, appUsages2);
                anonymousClass12.L$0 = reportDataTask2;
                anonymousClass12.L$1 = appInfo2;
                anonymousClass12.L$2 = jSONArray;
                anonymousClass12.L$3 = booleanRef;
                anonymousClass12.L$4 = it;
                anonymousClass12.J$0 = j4;
                anonymousClass12.J$1 = j3;
                anonymousClass12.label = 1;
                Object paramsByApp = reportDataTask2.getParamsByApp(appUsages2, appInfo2, anonymousClass12);
                if (paramsByApp == obj) {
                    return obj;
                }
                appInfo3 = appInfo2;
                anonymousClass1 = anonymousClass12;
                j7 = j3;
                obj2 = paramsByApp;
                JSONObject jSONObject2 = (JSONObject) obj2;
                if (jSONObject2 != null) {
                }
                anonymousClass12 = anonymousClass1;
                j3 = j7;
                appInfo2 = appInfo3;
                if (it.hasNext()) {
                    if (appInfo2 != null && !booleanRef.element) {
                        jSONArray.put(reportDataTask2.dummyParamsByApp(appInfo2));
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("appUsedInfo", jSONArray);
                    jSONObject3.put("beginTime", j4);
                    jSONObject3.put("endTime", j3);
                    return jSONObject3;
                }
            }
        }
    }

    private final Object getParamsByDays(ControlMode controlMode, List<Pair<Long, Long>> list, AppInfo appInfo, Continuation<? super JSONArray> continuation) throws JSONException {
        AnonymousClass1 anonymousClass1;
        ReportDataTask reportDataTask;
        JSONArray jSONArray;
        ReportDataTask reportDataTask2;
        Iterator it;
        ControlMode controlMode2;
        Object obj;
        AnonymousClass1 anonymousClass12;
        AppInfo appInfo2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
                reportDataTask = this;
            } else {
                reportDataTask = this;
                anonymousClass1 = reportDataTask.new AnonymousClass1(continuation);
            }
        }
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj2);
            List<Pair<Long, Long>> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return null;
            }
            jSONArray = new JSONArray();
            reportDataTask2 = reportDataTask;
            it = list.iterator();
            controlMode2 = controlMode;
            obj = coroutine_suspended;
            anonymousClass12 = anonymousClass1;
            appInfo2 = appInfo;
            if (it.hasNext()) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterator it2 = (Iterator) anonymousClass1.L$4;
            JSONArray jSONArray2 = (JSONArray) anonymousClass1.L$3;
            AppInfo appInfo3 = (AppInfo) anonymousClass1.L$2;
            ControlMode controlMode3 = (ControlMode) anonymousClass1.L$1;
            ReportDataTask reportDataTask3 = (ReportDataTask) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj2);
            it = it2;
            jSONArray = jSONArray2;
            reportDataTask2 = reportDataTask3;
            obj = coroutine_suspended;
            anonymousClass12 = anonymousClass1;
            appInfo2 = appInfo3;
            jSONArray.put((JSONObject) obj2);
            controlMode2 = controlMode3;
            if (it.hasNext()) {
                Pair pair = (Pair) it.next();
                long jLongValue = ((Number) pair.getFirst()).longValue();
                long jLongValue2 = ((Number) pair.getSecond()).longValue();
                anonymousClass12.L$0 = reportDataTask2;
                anonymousClass12.L$1 = controlMode2;
                anonymousClass12.L$2 = appInfo2;
                anonymousClass12.L$3 = jSONArray;
                anonymousClass12.L$4 = it;
                anonymousClass12.label = 1;
                ReportDataTask reportDataTask4 = reportDataTask2;
                JSONArray jSONArray3 = jSONArray;
                Object paramsByDay = reportDataTask2.getParamsByDay(controlMode2, jLongValue, jLongValue2, appInfo2, anonymousClass12);
                if (paramsByDay == obj) {
                    return obj;
                }
                controlMode3 = controlMode2;
                obj2 = paramsByDay;
                reportDataTask2 = reportDataTask4;
                jSONArray = jSONArray3;
                jSONArray.put((JSONObject) obj2);
                controlMode2 = controlMode3;
                if (it.hasNext()) {
                    JSONArray jSONArray4 = jSONArray;
                    if (jSONArray4.length() <= 0) {
                        return null;
                    }
                    return jSONArray4;
                }
            }
        }
    }

    private final List<Pair<Long, Long>> getTimePairList(long currTime, Long lastReportTime) {
        long jFloorToDayStart = DayUtils.floorToDayStart((lastReportTime == null || lastReportTime.longValue() <= 0) ? DayUtils.floorToDayStart(currTime) : lastReportTime.longValue());
        ArrayList arrayList = new ArrayList();
        while (jFloorToDayStart < currTime) {
            long j = 86400000 + jFloorToDayStart;
            arrayList.add(new Pair(Long.valueOf(jFloorToDayStart), Long.valueOf(Math.min(j - 1, currTime))));
            jFloorToDayStart = j;
        }
        MyLog.d("[Lc]::", CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, new Function1<Pair<? extends Long, ? extends Long>, CharSequence>() {
            public final CharSequence invoke2(Pair<Long, Long> pair) {
                Intrinsics.checkNotNullParameter(pair, "it");
                return (char) 12304 + DateUtil.timeMillisToString(pair.getFirst().longValue(), "MM-dd HH:mm:ss") + "】 === 【" + DateUtil.timeMillisToString(pair.getSecond().longValue(), "MM-dd HH:mm:ss") + (char) 12305;
            }

            @Override
            public CharSequence invoke(Pair<? extends Long, ? extends Long> pair) {
                return invoke2((Pair<Long, Long>) pair);
            }
        }, 30, null));
        return arrayList;
    }

    private final UserModel getUserModel() {
        return (UserModel) this.userModel.getValue();
    }

    public static Object report$default(ReportDataTask reportDataTask, AppInfo appInfo, boolean z, Function1 function1, Function1 function12, Continuation continuation, int i, Object obj) {
        return reportDataTask.report((i & 1) != 0 ? null : appInfo, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : function1, (i & 8) != 0 ? null : function12, continuation);
    }

    @Override
    protected long calculateNextDelay() {
        return getInterval() - (System.currentTimeMillis() % getInterval());
    }

    @Override
    public boolean filter() {
        return ControlsHelper.INSTANCE.screenOn();
    }

    @Override
    protected long initialDelay() {
        return getInterval() - (System.currentTimeMillis() % getInterval());
    }

    public final Object report(final AppInfo appInfo, boolean z, final Function1<? super ControlMode, Unit> function1, final Function1<? super ControlMode, Unit> function12, Continuation<? super Unit> continuation) {
        final ControlMode stu2b_mode = ControlMode.INSTANCE.getSTU2B_MODE();
        if (SessionData.isDynamicCodeLogin()) {
            if (function12 != null) {
                function12.invoke(stu2b_mode);
            }
            MyLog.w("[Lc]::", "当前用户为动态码登录，不上报使用时长!!");
            return Unit.INSTANCE;
        }
        Unit unit = null;
        if (!SessionData.INSTANCE.isSessionEnable()) {
            if (function12 != null) {
                function12.invoke(stu2b_mode);
                unit = Unit.INSTANCE;
            }
            return unit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? unit : Unit.INSTANCE;
        }
        MyLog.i("[Lc]::", "上报应用使用数据: " + stu2b_mode.getName() + '(' + stu2b_mode.getModeId() + ')');
        Function0<Unit> function0 = new Function0<Unit>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xuehai.launcher.control.task.ReportDataTask$report$upload$1$1", f = "ReportDataTask.kt", i = {0, 1, 1}, l = {87, 99}, m = "invokeSuspend", n = {"currTime", "newBody", "currTime"}, s = {"J$0", "L$4", "J$0"})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final AppInfo $appInfo;
                final Function1<ControlMode, Unit> $doFinally;
                final Function1<ControlMode, Unit> $doSuccess;
                final ControlMode $mode;
                long J$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                final ReportDataTask this$0;

                AnonymousClass1(ReportDataTask reportDataTask, ControlMode controlMode, AppInfo appInfo, Function1<? super ControlMode, Unit> function1, Function1<? super ControlMode, Unit> function12, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = reportDataTask;
                    this.$mode = controlMode;
                    this.$appInfo = appInfo;
                    this.$doSuccess = function1;
                    this.$doFinally = function12;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$mode, this.$appInfo, this.$doSuccess, this.$doFinally, continuation);
                }

                @Override
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) throws JSONException {
                    long jAdjustTime;
                    Object bodyParams;
                    Function1<ControlMode, Unit> function1;
                    String strReplace$default;
                    Object objReportUseInfo;
                    ReportDataTask reportDataTask;
                    long j;
                    ControlMode controlMode;
                    Function1<ControlMode, Unit> function12;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    boolean z = true;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        jAdjustTime = DayUtils.adjustTime(System.currentTimeMillis());
                        ReportDataTask reportDataTask2 = this.this$0;
                        List timePairList = reportDataTask2.getTimePairList(jAdjustTime, Boxing.boxLong(reportDataTask2.lastSyncTime));
                        this.J$0 = jAdjustTime;
                        this.label = 1;
                        bodyParams = this.this$0.getBodyParams(this.$mode, timePairList, this.$appInfo, this);
                        if (bodyParams == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            j = this.J$0;
                            String str = (String) this.L$4;
                            Function1<ControlMode, Unit> function13 = (Function1) this.L$3;
                            function12 = (Function1) this.L$2;
                            controlMode = (ControlMode) this.L$1;
                            reportDataTask = (ReportDataTask) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            function1 = function13;
                            strReplace$default = str;
                            objReportUseInfo = obj;
                            if (((Boolean) objReportUseInfo).booleanValue()) {
                                MyLog.i("[Lc]::Error", "上报应用使用数据: " + controlMode.getName() + '(' + controlMode.getModeId() + ") 失败: " + strReplace$default);
                            } else {
                                MyLog.i("[Lc]::", "上报应用使用数据: " + controlMode.getName() + '(' + controlMode.getModeId() + ") 成功: " + strReplace$default);
                                reportDataTask.lastSyncTime = j;
                                if (function12 != null) {
                                    function12.invoke(controlMode);
                                }
                            }
                            if (function1 != null) {
                                function1.invoke(controlMode);
                            }
                            return Unit.INSTANCE;
                        }
                        jAdjustTime = this.J$0;
                        ResultKt.throwOnFailure(obj);
                        bodyParams = obj;
                    }
                    String strReplace$default2 = (String) bodyParams;
                    if (strReplace$default2 != null) {
                        ReportDataTask reportDataTask3 = this.this$0;
                        ControlMode controlMode2 = this.$mode;
                        Function1<ControlMode, Unit> function14 = this.$doSuccess;
                        function1 = this.$doFinally;
                        String strSearchCamera = CameraUtils.INSTANCE.searchCamera();
                        String str2 = strSearchCamera;
                        if (!(str2 == null || StringsKt.isBlank(str2))) {
                            strReplace$default2 = StringsKt.replace$default(strReplace$default2, strSearchCamera, CameraUtils.INSTANCE.getXhCamera(), false, 4, (Object) null);
                        }
                        String str3 = strReplace$default2;
                        String strSearchGallery = GalleryUtils.INSTANCE.searchGallery();
                        String str4 = strSearchGallery;
                        if (str4 != null && !StringsKt.isBlank(str4)) {
                            z = false;
                        }
                        strReplace$default = !z ? StringsKt.replace$default(str3, strSearchGallery, GalleryUtils.INSTANCE.getXhGallery(), false, 4, (Object) null) : str3;
                        UserModel userModel = reportDataTask3.getUserModel();
                        this.L$0 = reportDataTask3;
                        this.L$1 = controlMode2;
                        this.L$2 = function14;
                        this.L$3 = function1;
                        this.L$4 = strReplace$default;
                        this.J$0 = jAdjustTime;
                        this.label = 2;
                        objReportUseInfo = userModel.reportUseInfo(strReplace$default, this);
                        if (objReportUseInfo == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        reportDataTask = reportDataTask3;
                        j = jAdjustTime;
                        controlMode = controlMode2;
                        function12 = function14;
                        if (((Boolean) objReportUseInfo).booleanValue()) {
                        }
                        if (function1 != null) {
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                ThreadPlugins.INSTANCE.getMyScope().launchInMulti(new AnonymousClass1(this.this$0, stu2b_mode, appInfo, function1, function12, null));
            }
        };
        if (z) {
            Job jobLaunchInMulti = ThreadPlugins.INSTANCE.getMyScope().launchInMulti(new AnonymousClass2(function0, null));
            if (jobLaunchInMulti == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return jobLaunchInMulti;
            }
        } else {
            Unit unitInvoke = function0.invoke();
            if (unitInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return unitInvoke;
            }
        }
        return Unit.INSTANCE;
    }

    @Override
    public void run() {
        ThreadPlugins.INSTANCE.getMyScope().launchInMulti(new AnonymousClass1(null));
    }
}
