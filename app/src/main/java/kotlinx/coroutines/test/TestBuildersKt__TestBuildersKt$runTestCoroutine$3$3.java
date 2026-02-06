package kotlinx.coroutines.test;

import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.AbstractCoroutine;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/AbstractCoroutine;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.test.TestBuildersKt__TestBuildersKt$runTestCoroutine$3$3", f = "TestBuilders.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TestBuildersKt__TestBuildersKt$runTestCoroutine$3$3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final Function0<List<Throwable>> $cleanup;

    final AbstractCoroutine $coroutine;
    final long $dispatchTimeoutMs;
    final Function1<T, Throwable> $tryGetCompletionCause;
    int label;

    TestBuildersKt__TestBuildersKt$runTestCoroutine$3$3(AbstractCoroutine abstractCoroutine, long j, Function1 function1, Function0 function0, Continuation continuation) {
        super(1, continuation);
        this.$coroutine = abstractCoroutine;
        this.$dispatchTimeoutMs = j;
        this.$tryGetCompletionCause = function1;
        this.$cleanup = function0;
    }

    @Override
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TestBuildersKt__TestBuildersKt$runTestCoroutine$3$3(this.$coroutine, this.$dispatchTimeoutMs, this.$tryGetCompletionCause, this.$cleanup, continuation);
    }

    @Override
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((TestBuildersKt__TestBuildersKt$runTestCoroutine$3$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        List<Throwable> listEmptyList;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AbstractCoroutine abstractCoroutine = this.$coroutine;
        long j = this.$dispatchTimeoutMs;
        Function1<T, Throwable> function1 = this.$tryGetCompletionCause;
        try {
            listEmptyList = this.$cleanup.invoke();
        } catch (UncompletedCoroutinesError unused) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = SequencesKt.toList(SequencesKt.filter(abstractCoroutine.getChildren(), TestBuildersKt__TestBuildersKt$handleTimeout$activeChildren$1.INSTANCE));
        Throwable thInvoke = abstractCoroutine.isCancelled() ? function1.invoke(abstractCoroutine) : null;
        String strStringPlus = "After waiting for " + j + " ms";
        if (thInvoke == null) {
            strStringPlus = Intrinsics.stringPlus(strStringPlus, ", the test coroutine is not completing");
        }
        if (!list.isEmpty()) {
            strStringPlus = strStringPlus + ", there were active child jobs: " + list;
        }
        if (thInvoke != null && list.isEmpty()) {
            if (abstractCoroutine.isCompleted()) {
                return Unit.INSTANCE;
            }
            strStringPlus = Intrinsics.stringPlus(strStringPlus, ", the test coroutine was not completed");
        }
        UncompletedCoroutinesError uncompletedCoroutinesError = new UncompletedCoroutinesError(strStringPlus);
        if (thInvoke != null) {
            ExceptionsKt.addSuppressed(uncompletedCoroutinesError, thInvoke);
        }
        Iterator<T> it = listEmptyList.iterator();
        while (it.hasNext()) {
            ExceptionsKt.addSuppressed(uncompletedCoroutinesError, (Throwable) it.next());
        }
        throw uncompletedCoroutinesError;
    }
}
