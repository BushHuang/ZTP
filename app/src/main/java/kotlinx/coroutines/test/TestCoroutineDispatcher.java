package kotlinx.coroutines.test;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.test.SchedulerAsDelayController;

@Deprecated(level = DeprecationLevel.WARNING, message = "The execution order of `TestCoroutineDispatcher` can be confusing, and the mechanism of pausing is typically misunderstood. Please use `StandardTestDispatcher` or `UnconfinedTestDispatcher` instead.")
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0016J\u001c\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016J/\u0010\u0016\u001a\u00020\u000f2\u001c\u0010\u0012\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0002J\b\u0010\u001d\u001a\u00020\u000fH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, d2 = {"Lkotlinx/coroutines/test/TestCoroutineDispatcher;", "Lkotlinx/coroutines/test/TestDispatcher;", "Lkotlinx/coroutines/Delay;", "Lkotlinx/coroutines/test/SchedulerAsDelayController;", "scheduler", "Lkotlinx/coroutines/test/TestCoroutineScheduler;", "(Lkotlinx/coroutines/test/TestCoroutineScheduler;)V", "value", "", "dispatchImmediately", "setDispatchImmediately", "(Z)V", "getScheduler", "()Lkotlinx/coroutines/test/TestCoroutineScheduler;", "dispatch", "", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dispatchYield", "pauseDispatcher", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "post", "Lkotlinx/coroutines/DisposableHandle;", "resumeDispatcher", "toString", "", "kotlinx-coroutines-test"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TestCoroutineDispatcher extends TestDispatcher implements Delay, SchedulerAsDelayController {
    private boolean dispatchImmediately;
    private final TestCoroutineScheduler scheduler;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.test.TestCoroutineDispatcher", f = "TestCoroutineDispatcher.kt", i = {0, 0}, l = {68}, m = "pauseDispatcher", n = {"this", "previous"}, s = {"L$0", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TestCoroutineDispatcher.this.pauseDispatcher(null, this);
        }
    }

    public TestCoroutineDispatcher() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public TestCoroutineDispatcher(TestCoroutineScheduler testCoroutineScheduler) {
        this.scheduler = testCoroutineScheduler;
        this.dispatchImmediately = true;
    }

    public TestCoroutineDispatcher(TestCoroutineScheduler testCoroutineScheduler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TestCoroutineScheduler() : testCoroutineScheduler);
    }

    private final DisposableHandle post(Runnable block) {
        return getScheduler().registerEvent$kotlinx_coroutines_test(this, 0L, block, new Function1<Runnable, Boolean>() {
            @Override
            public final Boolean invoke(Runnable runnable) {
                return false;
            }
        });
    }

    private final void setDispatchImmediately(boolean z) {
        this.dispatchImmediately = z;
        if (z) {
            getScheduler().advanceUntilIdle();
        }
    }

    @Override
    @Deprecated(level = DeprecationLevel.WARNING, message = "This function delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith = @ReplaceWith(expression = "this.scheduler.apply { advanceTimeBy(delayTimeMillis); runCurrent() }", imports = {}))
    public long advanceTimeBy(long j) {
        return SchedulerAsDelayController.DefaultImpls.advanceTimeBy(this, j);
    }

    @Override
    @Deprecated(level = DeprecationLevel.WARNING, message = "This function delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith = @ReplaceWith(expression = "this.scheduler.advanceUntilIdle()", imports = {}))
    public long advanceUntilIdle() {
        return SchedulerAsDelayController.DefaultImpls.advanceUntilIdle(this);
    }

    @Override
    public void cleanupTestCoroutines() {
        SchedulerAsDelayController.DefaultImpls.cleanupTestCoroutines(this);
    }

    @Override
    public void mo2993dispatch(CoroutineContext context, Runnable block) {
        TestCoroutineSchedulerKt.checkSchedulerInContext(getScheduler(), context);
        if (!this.dispatchImmediately) {
            post(block);
        } else {
            getScheduler().sendDispatchEvent$kotlinx_coroutines_test();
            block.run();
        }
    }

    @Override
    public void dispatchYield(CoroutineContext context, Runnable block) {
        TestCoroutineSchedulerKt.checkSchedulerInContext(getScheduler(), context);
        post(block);
    }

    @Override
    public long getCurrentTime() {
        return SchedulerAsDelayController.DefaultImpls.getCurrentTime(this);
    }

    @Override
    public TestCoroutineScheduler getScheduler() {
        return this.scheduler;
    }

    @Override
    public Object pauseDispatcher(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        TestCoroutineDispatcher testCoroutineDispatcher;
        Throwable th;
        boolean z;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = anonymousClass1.Z$0;
            testCoroutineDispatcher = (TestCoroutineDispatcher) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                testCoroutineDispatcher.setDispatchImmediately(z);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                testCoroutineDispatcher.setDispatchImmediately(z);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        boolean z2 = this.dispatchImmediately;
        setDispatchImmediately(false);
        try {
            anonymousClass1.L$0 = this;
            anonymousClass1.Z$0 = z2;
            anonymousClass1.label = 1;
            if (function1.invoke(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            testCoroutineDispatcher = this;
            z = z2;
            testCoroutineDispatcher.setDispatchImmediately(z);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            testCoroutineDispatcher = this;
            th = th3;
            z = z2;
            testCoroutineDispatcher.setDispatchImmediately(z);
            throw th;
        }
    }

    @Override
    public void pauseDispatcher() {
        setDispatchImmediately(false);
    }

    @Override
    public void resumeDispatcher() {
        setDispatchImmediately(true);
    }

    @Override
    @Deprecated(level = DeprecationLevel.WARNING, message = "This function delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith = @ReplaceWith(expression = "this.scheduler.runCurrent()", imports = {}))
    public void runCurrent() {
        SchedulerAsDelayController.DefaultImpls.runCurrent(this);
    }

    @Override
    public String toString() {
        return "TestCoroutineDispatcher[scheduler=" + getScheduler() + ']';
    }
}
