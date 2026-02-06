package com.xuehai.launcher.control;

import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.LongTimeAndNightForbid;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.receiver.ScreenReceiver;
import com.xuehai.launcher.component.receiver.ScreenState;
import com.xuehai.launcher.control.task.ReportDataTask;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.db.room.entities.ControlMode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JY\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\r\u0018\u00010\u00132\u0018\b\u0002\u0010\u0015\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\r\u0018\u00010\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u0006\u0010\u0017\u001a\u00020\u0011J\b\u0010\u0018\u001a\u00020\rH\u0007R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/control/ControlsHelper;", "", "()V", "controlModeDetail", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid;", "getControlModeDetail", "()Lkotlinx/coroutines/flow/Flow;", "controlModeDetail$delegate", "Lkotlin/Lazy;", "reportDataTask", "Lcom/xuehai/launcher/control/task/ReportDataTask;", "report", "", "appInfo", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "sampling", "", "doSuccess", "Lkotlin/Function1;", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "doFinally", "(Lcom/xuehai/launcher/common/data/entity/AppInfo;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenOn", "start", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlsHelper {
    public static final ControlsHelper INSTANCE = new ControlsHelper();

    private static final Lazy controlModeDetail = LazyKt.lazy(new Function0<Flow<? extends LongTimeAndNightForbid>>() {
        @Override
        public final Flow<? extends LongTimeAndNightForbid> invoke() {
            return ModelFactory.getControlModel().controlModeDetail();
        }
    });
    private static ReportDataTask reportDataTask;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.ControlsHelper$start$1", f = "ControlsHelper.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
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
                MyLog.d("[Lc]::Control", "开始stu2b管控数据变化的监听");
                this.label = 1;
                if (ControlsHelper.INSTANCE.getControlModeDetail().collect(new FlowCollector() {
                    public final Object emit(LongTimeAndNightForbid longTimeAndNightForbid, Continuation<? super Unit> continuation) {
                        MyLog.d("[Lc]::Control", "stu2b管控数据变化 :" + longTimeAndNightForbid);
                        if (ControlsHelper.reportDataTask == null) {
                            ReportDataTask reportDataTask = new ReportDataTask(longTimeAndNightForbid.getLastSyncTime());
                            MyLog.d("[Lc]::Control", "开始stu2b应用时长上报任务");
                            ControlsHelper controlsHelper = ControlsHelper.INSTANCE;
                            ControlsHelper.reportDataTask = reportDataTask;
                            TaskPlugins.addLooperTask(reportDataTask);
                            if (reportDataTask == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return reportDataTask;
                            }
                        }
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((LongTimeAndNightForbid) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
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

    private ControlsHelper() {
    }

    private final Flow<LongTimeAndNightForbid> getControlModeDetail() {
        return (Flow) controlModeDetail.getValue();
    }

    @JvmStatic
    public static final void start() {
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), ThreadPlugins.INSTANCE.getControlExecutorStub().getCoroutineDispatcher(), null, new AnonymousClass1(null), 2, null);
    }

    public final Object report(AppInfo appInfo, boolean z, Function1<? super ControlMode, Unit> function1, Function1<? super ControlMode, Unit> function12, Continuation<? super Unit> continuation) {
        ReportDataTask reportDataTask2 = reportDataTask;
        if (reportDataTask2 != null) {
            Object objReport = reportDataTask2.report(appInfo, z, function1, function12, continuation);
            return objReport == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objReport : Unit.INSTANCE;
        }
        if (IntrinsicsKt.getCOROUTINE_SUSPENDED() == null) {
            return null;
        }
        return Unit.INSTANCE;
    }

    public final boolean screenOn() {
        return !Intrinsics.areEqual(ScreenReceiver.INSTANCE.getScreenState().getValue(), ScreenState.ScreenOff.INSTANCE);
    }
}
