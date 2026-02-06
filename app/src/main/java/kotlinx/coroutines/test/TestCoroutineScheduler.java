package kotlinx.coroutines.test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.AbstractLongTimeSource;
import kotlin.time.DurationUnit;
import kotlin.time.TimeSource;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;
import kotlinx.coroutines.selects.SelectClause1;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u0000 92\u00020;2\u00020<:\u00019B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\u0002J\u0019\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fJE\u0010\u0019\u001a\u00020\u0016\"\b\b\u0000\u0010\u000f*\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u00002\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001a\u0010\u0002J\u000f\u0010\u001c\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u001b\u0010\u0002J\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR*\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00038F@BX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010\u0002\u001a\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u00060\u000ej\u0002`,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R \u00104\u001a\u0002038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u00105\u0012\u0004\b8\u0010\u0002\u001a\u0004\b6\u00107¨\u0006:"}, d2 = {"Lkotlinx/coroutines/test/TestCoroutineScheduler;", "<init>", "()V", "", "delayTimeMillis", "", "advanceTimeBy", "(J)V", "advanceUntilIdle", "", "strict", "isIdle$kotlinx_coroutines_test", "(Z)Z", "isIdle", "", "T", "Lkotlinx/coroutines/test/TestDispatcher;", "dispatcher", "timeDeltaMillis", "marker", "Lkotlin/Function1;", "isCancelled", "Lkotlinx/coroutines/DisposableHandle;", "registerEvent$kotlinx_coroutines_test", "(Lkotlinx/coroutines/test/TestDispatcher;JLjava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "registerEvent", "runCurrent", "sendDispatchEvent$kotlinx_coroutines_test", "sendDispatchEvent", "tryRunNextTask", "()Z", "<set-?>", "currentTime", "J", "getCurrentTime", "()J", "getCurrentTime$annotations", "Lkotlinx/coroutines/channels/Channel;", "dispatchEvents", "Lkotlinx/coroutines/channels/Channel;", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/test/TestDispatchEvent;", "events", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/internal/SynchronizedObject;", "lock", "Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnDispatchEvent$kotlinx_coroutines_test", "()Lkotlinx/coroutines/selects/SelectClause1;", "onDispatchEvent", "Lkotlin/time/TimeSource;", "timeSource", "Lkotlin/time/TimeSource;", "getTimeSource", "()Lkotlin/time/TimeSource;", "getTimeSource$annotations", "Key", "kotlinx-coroutines-test", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlin/coroutines/CoroutineContext$Element;"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TestCoroutineScheduler extends AbstractCoroutineContextElement implements CoroutineContext.Element {

    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicLongFieldUpdater count$FU = AtomicLongFieldUpdater.newUpdater(TestCoroutineScheduler.class, "count");
    private volatile long count;
    private long currentTime;
    private final Channel<Unit> dispatchEvents;
    private final ThreadSafeHeap<TestDispatchEvent<Object>> events;
    private final Object lock;
    private final TimeSource timeSource;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/test/TestCoroutineScheduler$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlinx/coroutines/test/TestCoroutineScheduler;", "()V", "kotlinx-coroutines-test"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements CoroutineContext.Key<TestCoroutineScheduler> {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public TestCoroutineScheduler() {
        super(INSTANCE);
        this.events = new ThreadSafeHeap<>();
        this.lock = new Object();
        this.count = 0L;
        this.dispatchEvents = ChannelKt.Channel$default(-1, null, null, 6, null);
        final DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        this.timeSource = new AbstractLongTimeSource(durationUnit) {
            @Override
            protected long read() {
                return this.this$0.getCurrentTime();
            }
        };
    }

    public static void getCurrentTime$annotations() {
    }

    public static void getTimeSource$annotations() {
    }

    public static boolean isIdle$kotlinx_coroutines_test$default(TestCoroutineScheduler testCoroutineScheduler, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return testCoroutineScheduler.isIdle$kotlinx_coroutines_test(z);
    }

    private static final void m3008registerEvent$lambda4$lambda3(TestCoroutineScheduler testCoroutineScheduler, TestDispatchEvent testDispatchEvent) {
        synchronized (testCoroutineScheduler.lock) {
            testCoroutineScheduler.events.remove(testDispatchEvent);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final boolean tryRunNextTask() {
        synchronized (this.lock) {
            TestDispatchEvent testDispatchEvent = (TestDispatchEvent) this.events.removeFirstOrNull();
            if (testDispatchEvent == null) {
                return false;
            }
            if (getCurrentTime() > testDispatchEvent.time) {
                TestCoroutineSchedulerKt.currentTimeAheadOfEvents();
                throw new KotlinNothingValueException();
            }
            this.currentTime = testDispatchEvent.time;
            testDispatchEvent.dispatcher.processEvent$kotlinx_coroutines_test(testDispatchEvent.time, testDispatchEvent.marker);
            return true;
        }
    }

    public final void advanceTimeBy(long delayTimeMillis) {
        ThreadSafeHeapNode threadSafeHeapNodeRemoveAtImpl;
        TestDispatchEvent testDispatchEvent;
        if (!(delayTimeMillis >= 0)) {
            throw new IllegalArgumentException(Intrinsics.stringPlus("Can not advance time by a negative delay: ", Long.valueOf(delayTimeMillis)).toString());
        }
        long jAddClamping = TestCoroutineSchedulerKt.addClamping(getCurrentTime(), delayTimeMillis);
        while (true) {
            synchronized (this.lock) {
                long currentTime = getCurrentTime();
                ThreadSafeHeap<TestDispatchEvent<Object>> threadSafeHeap = this.events;
                synchronized (threadSafeHeap) {
                    ThreadSafeHeapNode threadSafeHeapNodeFirstImpl = threadSafeHeap.firstImpl();
                    threadSafeHeapNodeRemoveAtImpl = null;
                    if (threadSafeHeapNodeFirstImpl != null) {
                        threadSafeHeapNodeRemoveAtImpl = (jAddClamping > ((TestDispatchEvent) threadSafeHeapNodeFirstImpl).time ? 1 : (jAddClamping == ((TestDispatchEvent) threadSafeHeapNodeFirstImpl).time ? 0 : -1)) > 0 ? threadSafeHeap.removeAtImpl(0) : (ThreadSafeHeapNode) null;
                    }
                }
                testDispatchEvent = (TestDispatchEvent) threadSafeHeapNodeRemoveAtImpl;
                if (testDispatchEvent == null) {
                    this.currentTime = jAddClamping;
                    return;
                } else {
                    if (currentTime > testDispatchEvent.time) {
                        TestCoroutineSchedulerKt.currentTimeAheadOfEvents();
                        throw new KotlinNothingValueException();
                    }
                    this.currentTime = testDispatchEvent.time;
                }
            }
            testDispatchEvent.dispatcher.processEvent$kotlinx_coroutines_test(testDispatchEvent.time, testDispatchEvent.marker);
        }
    }

    public final void advanceUntilIdle() {
        boolean zIsEmpty;
        while (true) {
            synchronized (this.lock) {
                zIsEmpty = this.events.isEmpty();
            }
            if (zIsEmpty) {
                return;
            } else {
                tryRunNextTask();
            }
        }
    }

    public final long getCurrentTime() {
        long j;
        synchronized (this.lock) {
            j = this.currentTime;
        }
        return j;
    }

    public final SelectClause1<Unit> getOnDispatchEvent$kotlinx_coroutines_test() {
        return this.dispatchEvents.getOnReceive();
    }

    public final TimeSource getTimeSource() {
        return this.timeSource;
    }

    public final boolean isIdle$kotlinx_coroutines_test(boolean strict) {
        synchronized (this.lock) {
            if (strict) {
                return this.events.isEmpty();
            }
            ArrayList arrayList = new ArrayList();
            while (true) {
                ArrayList arrayList2 = arrayList;
                TestDispatchEvent testDispatchEvent = (TestDispatchEvent) this.events.removeFirstOrNull();
                if (testDispatchEvent == null) {
                    break;
                }
                arrayList2.add(testDispatchEvent);
            }
            ArrayList arrayList3 = arrayList;
            boolean z = true;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                Iterator it = arrayList3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!((TestDispatchEvent) it.next()).isCancelled.invoke().booleanValue()) {
                        z = false;
                        break;
                    }
                }
            }
            return z;
        }
    }

    public final <T> DisposableHandle registerEvent$kotlinx_coroutines_test(TestDispatcher dispatcher, long timeDeltaMillis, final T marker, final Function1<? super T, Boolean> isCancelled) {
        DisposableHandle disposableHandle;
        if (!(timeDeltaMillis >= 0)) {
            throw new IllegalArgumentException(("Attempted scheduling an event earlier in time (with the time delta " + timeDeltaMillis + ')').toString());
        }
        long andIncrement = count$FU.getAndIncrement(this);
        synchronized (this.lock) {
            final TestDispatchEvent testDispatchEvent = new TestDispatchEvent(dispatcher, andIncrement, TestCoroutineSchedulerKt.addClamping(getCurrentTime(), timeDeltaMillis), marker, new Function0<Boolean>() {
                {
                    super(0);
                }

                @Override
                public final Boolean invoke() {
                    return isCancelled.invoke(marker);
                }
            });
            this.events.addLast(testDispatchEvent);
            sendDispatchEvent$kotlinx_coroutines_test();
            disposableHandle = new DisposableHandle() {
                @Override
                public final void dispose() {
                    TestCoroutineScheduler.m3008registerEvent$lambda4$lambda3(this.f$0, testDispatchEvent);
                }
            };
        }
        return disposableHandle;
    }

    public final void runCurrent() {
        long currentTime;
        ThreadSafeHeapNode threadSafeHeapNodeRemoveAtImpl;
        TestDispatchEvent testDispatchEvent;
        synchronized (this.lock) {
            currentTime = getCurrentTime();
        }
        while (true) {
            synchronized (this.lock) {
                ThreadSafeHeap<TestDispatchEvent<Object>> threadSafeHeap = this.events;
                synchronized (threadSafeHeap) {
                    ThreadSafeHeapNode threadSafeHeapNodeFirstImpl = threadSafeHeap.firstImpl();
                    threadSafeHeapNodeRemoveAtImpl = null;
                    if (threadSafeHeapNodeFirstImpl != null) {
                        threadSafeHeapNodeRemoveAtImpl = (((TestDispatchEvent) threadSafeHeapNodeFirstImpl).time > currentTime ? 1 : (((TestDispatchEvent) threadSafeHeapNodeFirstImpl).time == currentTime ? 0 : -1)) <= 0 ? threadSafeHeap.removeAtImpl(0) : (ThreadSafeHeapNode) null;
                    }
                }
                testDispatchEvent = (TestDispatchEvent) threadSafeHeapNodeRemoveAtImpl;
            }
            if (testDispatchEvent == null) {
                return;
            } else {
                testDispatchEvent.dispatcher.processEvent$kotlinx_coroutines_test(testDispatchEvent.time, testDispatchEvent.marker);
            }
        }
    }

    public final void sendDispatchEvent$kotlinx_coroutines_test() {
        this.dispatchEvents.mo2947trySendJP2dKIU(Unit.INSTANCE);
    }
}
