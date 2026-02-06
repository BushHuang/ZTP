package com.xuehai.launcher.control;

import com.xuehai.launcher.common.model.ControlModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.ControlsRefreshManager;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.service.date.DateUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0015\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0010R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/control/ControlsRefreshManager;", "", "()V", "refreshControlRunnable", "Lcom/xuehai/launcher/control/ControlsRefreshManager$RefreshControlRunnable;", "getRefreshControlRunnable", "()Lcom/xuehai/launcher/control/ControlsRefreshManager$RefreshControlRunnable;", "refreshControlRunnable$delegate", "Lkotlin/Lazy;", "getTimeStr", "", "mills", "", "refreshControls", "", "refreshMills", "(Ljava/lang/Long;)V", "RefreshControlRunnable", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlsRefreshManager {
    public static final ControlsRefreshManager INSTANCE = new ControlsRefreshManager();

    private static final Lazy refreshControlRunnable = LazyKt.lazy(new Function0<RefreshControlRunnable>() {
        @Override
        public final ControlsRefreshManager.RefreshControlRunnable invoke() {
            return new ControlsRefreshManager.RefreshControlRunnable();
        }
    });

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/control/ControlsRefreshManager$RefreshControlRunnable;", "Ljava/lang/Runnable;", "()V", "refreshMills", "", "getRefreshMills", "()J", "setRefreshMills", "(J)V", "run", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RefreshControlRunnable implements Runnable {
        private long refreshMills = System.currentTimeMillis();

        public final long getRefreshMills() {
            return this.refreshMills;
        }

        @Override
        public void run() {
            if (SessionData.isLogin()) {
                MyLog.d("[Lc]::Control", "到达指定时间：" + ControlsRefreshManager.INSTANCE.getTimeStr(this.refreshMills) + "，刷新管控数据和模式列表数据！");
                ControlModel controlModel = ModelFactory.getControlModel();
                BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new ControlsRefreshManager$RefreshControlRunnable$run$1(controlModel, null), 3, null);
                controlModel.startControlMode();
                controlModel.updateUserEyeShieldInfo();
            }
        }

        public final void setRefreshMills(long j) {
            this.refreshMills = j;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.ControlsRefreshManager$refreshControls$1", f = "ControlsRefreshManager.kt", i = {}, l = {33, 34}, m = "invokeSuspend", n = {}, s = {})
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
                this.label = 1;
                if (FlowKt.collect(ControlModel.DefaultImpls.reqStudentControlModes$default(ModelFactory.getControlModel(), false, 1, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            this.label = 2;
            if (FlowKt.collect(ModelFactory.getControlModel().getStudentControlModes(), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    private ControlsRefreshManager() {
    }

    private final RefreshControlRunnable getRefreshControlRunnable() {
        return (RefreshControlRunnable) refreshControlRunnable.getValue();
    }

    public final String getTimeStr(long mills) {
        String strTimeMillisToString = DateUtil.timeMillisToString(mills, "yyyy-MM-dd HH:mm:ss");
        Intrinsics.checkNotNullExpressionValue(strTimeMillisToString, "timeMillisToString(mills, \"yyyy-MM-dd HH:mm:ss\")");
        return strTimeMillisToString;
    }

    public final void refreshControls(Long refreshMills) {
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass1(null), 3, null);
        if (refreshMills == null) {
            MyLog.d("[Lc]::Control", "移除刷新管控数据任务!");
            TaskPlugins.removeTask(getRefreshControlRunnable());
            return;
        }
        MyLog.d("[Lc]::Control", "添加刷新管控数据任务 >>> " + getTimeStr(refreshMills.longValue()));
        getRefreshControlRunnable().setRefreshMills(refreshMills.longValue());
        TaskPlugins.postTask(getRefreshControlRunnable(), (refreshMills.longValue() - System.currentTimeMillis()) + ((long) 2000));
    }
}
