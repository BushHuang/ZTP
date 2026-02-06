package com.xuehai.launcher.component.utils;

import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/component/utils/ClockUtil;", "", "()V", "_clockTime", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "clockTime", "Lkotlinx/coroutines/flow/Flow;", "getClockTime", "()Lkotlinx/coroutines/flow/Flow;", "job", "Lkotlinx/coroutines/Job;", "start", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClockUtil {
    public static final ClockUtil INSTANCE = new ClockUtil();
    private static final MutableSharedFlow<Long> _clockTime;
    private static final Flow<Long> clockTime;
    private static Job job;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.utils.ClockUtil$start$1", f = "ClockUtil.kt", i = {0, 0, 1}, l = {25, 26}, m = "invokeSuspend", n = {"$this$launchInMulti", "current", "$this$launchInMulti"}, s = {"L$0", "J$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        long J$0;
        private Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            AnonymousClass1 anonymousClass1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
            } else if (i == 1) {
                long jCurrentTimeMillis = this.J$0;
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                coroutineScope = coroutineScope2;
                anonymousClass1 = this;
                anonymousClass1.L$0 = coroutineScope;
                anonymousClass1.label = 2;
                if (DelayKt.delay(60000 - (jCurrentTimeMillis % 60000), anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    anonymousClass1.L$0 = coroutineScope;
                    anonymousClass1.J$0 = jCurrentTimeMillis;
                    anonymousClass1.label = 1;
                    if (ClockUtil._clockTime.emit(Boxing.boxLong(jCurrentTimeMillis), anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = coroutineScope;
                    anonymousClass1.label = 2;
                    if (DelayKt.delay(60000 - (jCurrentTimeMillis % 60000), anonymousClass1) == coroutine_suspended) {
                    }
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        return Unit.INSTANCE;
                    }
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                coroutineScope = coroutineScope3;
            }
            anonymousClass1 = this;
            if (CoroutineScopeKt.isActive(coroutineScope)) {
            }
        }
    }

    static {
        MutableSharedFlow<Long> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        _clockTime = mutableSharedFlowMutableSharedFlow$default;
        clockTime = mutableSharedFlowMutableSharedFlow$default;
    }

    private ClockUtil() {
    }

    public final Flow<Long> getClockTime() {
        return clockTime;
    }

    public final void start() {
        Job job2 = job;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        job = ThreadPlugins.INSTANCE.getMyScope().launchInMulti(new AnonymousClass1(null));
    }
}
