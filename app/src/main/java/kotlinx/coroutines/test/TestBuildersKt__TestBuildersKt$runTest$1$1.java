package kotlinx.coroutines.test;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.test.TestBuildersKt__TestBuildersKt$runTest$1$1", f = "TestBuilders.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
final class TestBuildersKt__TestBuildersKt$runTest$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final long $dispatchTimeoutMs;
    final TestScopeImpl $it;
    final Function2<TestScope, Continuation<? super Unit>, Object> $testBody;
    int label;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    class AnonymousClass1 extends FunctionReferenceImpl implements Function1<TestScopeImpl, Throwable> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, TestScopeImpl.class, "tryGetCompletionCause", "tryGetCompletionCause()Ljava/lang/Throwable;", 0);
        }

        @Override
        public final Throwable invoke(TestScopeImpl testScopeImpl) {
            return testScopeImpl.tryGetCompletionCause();
        }
    }

    TestBuildersKt__TestBuildersKt$runTest$1$1(TestScopeImpl testScopeImpl, long j, Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super TestBuildersKt__TestBuildersKt$runTest$1$1> continuation) {
        super(1, continuation);
        this.$it = testScopeImpl;
        this.$dispatchTimeoutMs = j;
        this.$testBody = function2;
    }

    @Override
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TestBuildersKt__TestBuildersKt$runTest$1$1(this.$it, this.$dispatchTimeoutMs, this.$testBody, continuation);
    }

    @Override
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((TestBuildersKt__TestBuildersKt$runTest$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TestScopeImpl testScopeImpl = this.$it;
            long j = this.$dispatchTimeoutMs;
            AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
            Function2<TestScope, Continuation<? super Unit>, Object> function2 = this.$testBody;
            final TestScopeImpl testScopeImpl2 = this.$it;
            this.label = 1;
            if (TestBuildersKt.runTestCoroutine(testScopeImpl, j, anonymousClass1, function2, new Function0<List<? extends Throwable>>() {
                {
                    super(0);
                }

                @Override
                public final List<? extends Throwable> invoke() {
                    return testScopeImpl2.leave();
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
