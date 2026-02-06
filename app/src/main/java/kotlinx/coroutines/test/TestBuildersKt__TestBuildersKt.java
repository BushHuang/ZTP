package kotlinx.coroutines.test;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.selects.SelectInstance;

@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a_\u0010\u0002\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0006\u001a\u0002H\u00042\u0006\u0010\u0007\u001a\u00020\u00012\u0019\u0010\b\u001a\u0015\u0012\u0004\u0012\u0002H\u0004\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0002\b\u000b2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\rH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0010\u001aQ\u0010\u0011\u001a\u00060\u0003j\u0002`\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0007\u001a\u00020\u00012'\u0010\u0015\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0016¢\u0006\u0002\b\u000bH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001a\u001a\u0089\u0001\u0010\u001b\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0006\u001a\u0002H\u00042\u0006\u0010\u0007\u001a\u00020\u00012\u0019\u0010\b\u001a\u0015\u0012\u0004\u0012\u0002H\u0004\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0002\b\u000b2'\u0010\u0015\u001a#\b\u0001\u0012\u0004\u0012\u0002H\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0016¢\u0006\u0002\b\u000b2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\rH\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001aK\u0010\u0011\u001a\u00060\u0003j\u0002`\u0012*\u00020\u00172\b\b\u0002\u0010\u0007\u001a\u00020\u00012'\u0010\u0015\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0016¢\u0006\u0002\b\u000bH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001d\u001a\u0012\u0010\u001e\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\n0\u000eH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"DEFAULT_DISPATCH_TIMEOUT_MS", "", "handleTimeout", "", "T", "Lkotlinx/coroutines/AbstractCoroutine;", "coroutine", "dispatchTimeoutMs", "tryGetCompletionCause", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "cleanup", "Lkotlin/Function0;", "", "handleTimeout$TestBuildersKt__TestBuildersKt", "(Lkotlinx/coroutines/AbstractCoroutine;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "runTest", "Lkotlinx/coroutines/test/TestResult;", "context", "Lkotlin/coroutines/CoroutineContext;", "testBody", "Lkotlin/Function2;", "Lkotlinx/coroutines/test/TestScope;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/coroutines/CoroutineContext;JLkotlin/jvm/functions/Function2;)V", "runTestCoroutine", "(Lkotlinx/coroutines/AbstractCoroutine;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlinx/coroutines/test/TestScope;JLkotlin/jvm/functions/Function2;)V", "throwAll", "kotlinx-coroutines-test"}, k = 5, mv = {1, 6, 0}, xi = 48, xs = "kotlinx/coroutines/test/TestBuildersKt")
final class TestBuildersKt__TestBuildersKt {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.test.TestBuildersKt__TestBuildersKt", f = "TestBuilders.kt", i = {0, 0, 0, 0, 0, 0}, l = {288}, m = "runTestCoroutine", n = {"coroutine", "tryGetCompletionCause", "cleanup", "scheduler", "completed", "dispatchTimeoutMs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
    static final class AnonymousClass1<T extends AbstractCoroutine<? super Unit>> extends ContinuationImpl {
        long J$0;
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
            return TestBuildersKt.runTestCoroutine(null, 0L, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0003*\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/AbstractCoroutine;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.test.TestBuildersKt__TestBuildersKt$runTestCoroutine$2", f = "TestBuilders.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<T, Continuation<? super Unit>, Object> {
        final Function2<T, Continuation<? super Unit>, Object> $testBody;
        private Object L$0;
        int label;

        AnonymousClass2(Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$testBody = function2;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$testBody, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override
        public Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return invoke((AbstractCoroutine) obj, (Continuation) continuation);
        }

        public final Object invoke(AbstractCoroutine abstractCoroutine, Continuation continuation) {
            return ((AnonymousClass2) create(abstractCoroutine, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AbstractCoroutine abstractCoroutine = (AbstractCoroutine) this.L$0;
                Function2<T, Continuation<? super Unit>, Object> function2 = this.$testBody;
                this.label = 1;
                if (function2.invoke(abstractCoroutine, this) == coroutine_suspended) {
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

    private static final <T extends AbstractCoroutine<? super Unit>> void handleTimeout$TestBuildersKt__TestBuildersKt(T t, long j, Function1<? super T, ? extends Throwable> function1, Function0<? extends List<? extends Throwable>> function0) {
        List<? extends Throwable> listEmptyList;
        try {
            listEmptyList = function0.invoke();
        } catch (UncompletedCoroutinesError unused) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = SequencesKt.toList(SequencesKt.filter(t.getChildren(), TestBuildersKt__TestBuildersKt$handleTimeout$activeChildren$1.INSTANCE));
        Throwable thInvoke = t.isCancelled() ? function1.invoke(t) : null;
        String strStringPlus = "After waiting for " + j + " ms";
        if (thInvoke == null) {
            strStringPlus = Intrinsics.stringPlus(strStringPlus, ", the test coroutine is not completing");
        }
        if (!list.isEmpty()) {
            strStringPlus = strStringPlus + ", there were active child jobs: " + list;
        }
        if (thInvoke != null && list.isEmpty()) {
            if (t.isCompleted()) {
                return;
            } else {
                strStringPlus = Intrinsics.stringPlus(strStringPlus, ", the test coroutine was not completed");
            }
        }
        UncompletedCoroutinesError uncompletedCoroutinesError = new UncompletedCoroutinesError(strStringPlus);
        if (thInvoke != null) {
            ExceptionsKt.addSuppressed(uncompletedCoroutinesError, thInvoke);
        }
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            ExceptionsKt.addSuppressed(uncompletedCoroutinesError, (Throwable) it.next());
        }
        throw uncompletedCoroutinesError;
    }

    public static final void runTest(CoroutineContext coroutineContext, long j, Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        if (coroutineContext.get(RunningInRunTest.INSTANCE) != null) {
            throw new IllegalStateException("Calls to `runTest` can't be nested. Please read the docs on `TestResult` for details.");
        }
        TestBuildersKt.runTest(TestScopeKt.TestScope(coroutineContext.plus(RunningInRunTest.INSTANCE)), j, function2);
    }

    public static final void runTest(TestScope testScope, long j, Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> function2) throws InterruptedException {
        TestScopeImpl testScopeImplAsSpecificImplementation = TestScopeKt.asSpecificImplementation(testScope);
        testScopeImplAsSpecificImplementation.enter();
        TestBuildersJvmKt.createTestResult(new TestBuildersKt__TestBuildersKt$runTest$1$1(testScopeImplAsSpecificImplementation, j, function2, null));
    }

    public static void runTest$default(CoroutineContext coroutineContext, long j, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            j = 60000;
        }
        TestBuildersKt.runTest(coroutineContext, j, (Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object>) function2);
    }

    public static void runTest$default(TestScope testScope, long j, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 60000;
        }
        TestBuildersKt.runTest(testScope, j, (Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object>) function2);
    }

    public static final <T extends AbstractCoroutine<? super Unit>> Object runTestCoroutine(T t, long j, Function1<? super T, ? extends Throwable> function1, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, Function0<? extends List<? extends Throwable>> function0, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        T t2;
        Function0<? extends List<? extends Throwable>> function02;
        TestCoroutineScheduler testCoroutineScheduler;
        AnonymousClass1 anonymousClass12;
        Object obj;
        Ref.BooleanRef booleanRef;
        long j2;
        Function1<? super T, ? extends Throwable> function12;
        List<? extends Throwable> listEmptyList;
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
            CoroutineContext.Element element = t.getCoroutineContext().get(TestCoroutineScheduler.INSTANCE);
            Intrinsics.checkNotNull(element);
            t2 = t;
            t2.start(CoroutineStart.UNDISPATCHED, t2, new AnonymousClass2(function2, null));
            function02 = function0;
            testCoroutineScheduler = (TestCoroutineScheduler) element;
            anonymousClass12 = anonymousClass1;
            obj = coroutine_suspended;
            booleanRef = new Ref.BooleanRef();
            j2 = j;
            function12 = function1;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = anonymousClass1.J$0;
            Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) anonymousClass1.L$4;
            TestCoroutineScheduler testCoroutineScheduler2 = (TestCoroutineScheduler) anonymousClass1.L$3;
            Function0<? extends List<? extends Throwable>> function03 = (Function0) anonymousClass1.L$2;
            Function1<? super T, ? extends Throwable> function13 = (Function1) anonymousClass1.L$1;
            ?? r11 = (AbstractCoroutine) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj2);
            anonymousClass12 = anonymousClass1;
            obj = coroutine_suspended;
            j2 = j3;
            function02 = function03;
            t2 = r11;
            testCoroutineScheduler = testCoroutineScheduler2;
            booleanRef = booleanRef2;
            function12 = function13;
        }
        while (!booleanRef.element) {
            testCoroutineScheduler.advanceUntilIdle();
            if (t2.isCompleted()) {
                booleanRef.element = true;
            } else {
                anonymousClass12.L$0 = t2;
                anonymousClass12.L$1 = function12;
                anonymousClass12.L$2 = function02;
                anonymousClass12.L$3 = testCoroutineScheduler;
                anonymousClass12.L$4 = booleanRef;
                anonymousClass12.J$0 = j2;
                anonymousClass12.label = 1;
                SelectInstance selectInstance = new SelectInstance(anonymousClass12);
                try {
                    SelectInstance selectInstance2 = selectInstance;
                    selectInstance2.invoke(t2.getOnJoin(), new TestBuildersKt__TestBuildersKt$runTestCoroutine$3$1(booleanRef, null));
                    selectInstance2.invoke(testCoroutineScheduler.getOnDispatchEvent$kotlinx_coroutines_test(), new TestBuildersKt__TestBuildersKt$runTestCoroutine$3$2(null));
                    selectInstance2.onTimeout(j2, new TestBuildersKt__TestBuildersKt$runTestCoroutine$3$3(t2, j2, function12, function02, null));
                } catch (Throwable th) {
                    selectInstance.handleBuilderException(th);
                }
                Object result = selectInstance.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass12);
                }
                if (result == obj) {
                    return obj;
                }
            }
        }
        Throwable completionExceptionOrNull = t2.getCompletionExceptionOrNull();
        if (completionExceptionOrNull != null) {
            try {
                listEmptyList = function02.invoke();
            } catch (UncompletedCoroutinesError unused) {
                listEmptyList = CollectionsKt.emptyList();
            }
            TestBuildersKt.throwAll(CollectionsKt.plus((Collection) CollectionsKt.listOf(completionExceptionOrNull), (Iterable) listEmptyList));
        }
        TestBuildersKt.throwAll(function02.invoke());
        return Unit.INSTANCE;
    }

    public static final void throwAll(List<? extends Throwable> list) throws Throwable {
        Throwable th = (Throwable) CollectionsKt.firstOrNull((List) list);
        if (th == null) {
            return;
        }
        Iterator it = CollectionsKt.drop(list, 1).iterator();
        while (it.hasNext()) {
            ExceptionsKt.addSuppressed(th, (Throwable) it.next());
        }
        throw th;
    }
}
