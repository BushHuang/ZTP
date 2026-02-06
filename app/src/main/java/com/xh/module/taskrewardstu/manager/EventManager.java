package com.xh.module.taskrewardstu.manager;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.xh.module.taskrewardstu.manager.EventManager;
import com.xh.response.libcommon.flowbus.FlowBus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J<\u0010\u0003\u001a\u00020\u0004\"\u0006\b\u0000\u0010\u0005\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0004\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u00040\u000bH\u0087\bø\u0001\u0000J`\u0010\u0003\u001a\u00020\u0004\"\u0006\b\u0000\u0010\u0005\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072$\b\u0004\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r2\u0014\b\u0004\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u00040\u000bH\u0087\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0002\u0010\u0010\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/xh/module/taskrewardstu/manager/EventManager;", "", "()V", "onSubscribeEvent", "", "T", "lifecycleScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "timeoutMillis", "", "action", "Lkotlin/Function1;", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Landroidx/lifecycle/LifecycleCoroutineScope;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EventManager {
    public static final EventManager INSTANCE = new EventManager();

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 176)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.manager.EventManager$onSubscribeEvent$1", f = "EventManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Function1<T, Unit> $action;
        final long $timeoutMillis;
        private Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 176)
        @DebugMetadata(c = "com.xh.module.taskrewardstu.manager.EventManager$onSubscribeEvent$1$1", f = "EventManager.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final Function1<T, Unit> $action;
            final long $timeoutMillis;
            int label;

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 6, 0}, xi = 176)
            public static final class C00351<T> implements FlowCollector, SuspendFunction {
                final Function1<T, Unit> $action;

                public C00351(Function1<? super T, Unit> function1) {
                    this.$action = function1;
                }

                @Override
                public final Object emit(T t, Continuation<? super Unit> continuation) {
                    Unit unitInvoke = this.$action.invoke(t);
                    return unitInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? unitInvoke : Unit.INSTANCE;
                }

                public final Object emit$$forInline(T t, final Continuation<? super Unit> continuation) {
                    InlineMarker.mark(4);
                    new ContinuationImpl(this, continuation) {
                        int label;
                        Object result;
                        final EventManager.AnonymousClass1.C00341.C00351<T> this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.emit(null, this);
                        }
                    };
                    InlineMarker.mark(5);
                    this.$action.invoke(t);
                    return Unit.INSTANCE;
                }
            }

            public C00341(long j, Function1<? super T, Unit> function1, Continuation<? super C00341> continuation) {
                super(2, continuation);
                this.$timeoutMillis = j;
                this.$action = function1;
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00341(this.$timeoutMillis, this.$action, continuation);
            }

            @Override
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00341) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Intrinsics.reifiedOperationMarker(4, "T");
                    String name = Object.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "T::class.java.name");
                    Flow<Object> flowObserveEvent = FlowBus.INSTANCE.get().observeEvent(name, false);
                    Intrinsics.needClassReification();
                    this.label = 1;
                    if (FlowKt.debounce(new EventManager$onSubscribeEvent$1$1$invokeSuspend$$inlined$observeEventWith$default$1(flowObserveEvent), this.$timeoutMillis).collect(new C00351(this.$action), this) == coroutine_suspended) {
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

            public final Object invokeSuspend$$forInline(Object obj) {
                Intrinsics.reifiedOperationMarker(4, "T");
                String name = Object.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "T::class.java.name");
                Flow<Object> flowObserveEvent = FlowBus.INSTANCE.get().observeEvent(name, false);
                Intrinsics.needClassReification();
                InlineMarker.mark(0);
                FlowKt.debounce(new EventManager$onSubscribeEvent$1$1$invokeSuspend$$inlined$observeEventWith$default$1(flowObserveEvent), this.$timeoutMillis).collect(new C00351(this.$action), this);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(long j, Function1<? super T, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$timeoutMillis = j;
            this.$action = function1;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$timeoutMillis, this.$action, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Intrinsics.needClassReification();
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C00341(this.$timeoutMillis, this.$action, null), 3, null);
            return Unit.INSTANCE;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Intrinsics.needClassReification();
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C00341(this.$timeoutMillis, this.$action, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 176)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.manager.EventManager$onSubscribeEvent$2", f = "EventManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Function1<T, Unit> $action;
        final Function2<T, Continuation<? super Boolean>, Object> $predicate;
        private Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 176)
        @DebugMetadata(c = "com.xh.module.taskrewardstu.manager.EventManager$onSubscribeEvent$2$1", f = "EventManager.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final Function1<T, Unit> $action;
            final Function2<T, Continuation<? super Boolean>, Object> $predicate;
            int label;

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 6, 0}, xi = 176)
            public static final class C00361<T> implements FlowCollector, SuspendFunction {
                final Function1<T, Unit> $action;

                public C00361(Function1<? super T, Unit> function1) {
                    this.$action = function1;
                }

                @Override
                public final Object emit(T t, Continuation<? super Unit> continuation) {
                    Unit unitInvoke = this.$action.invoke(t);
                    return unitInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? unitInvoke : Unit.INSTANCE;
                }

                public final Object emit$$forInline(T t, final Continuation<? super Unit> continuation) {
                    InlineMarker.mark(4);
                    new ContinuationImpl(this, continuation) {
                        int label;
                        Object result;
                        final EventManager.AnonymousClass2.AnonymousClass1.C00361<T> this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.emit(null, this);
                        }
                    };
                    InlineMarker.mark(5);
                    this.$action.invoke(t);
                    return Unit.INSTANCE;
                }
            }

            public AnonymousClass1(Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, Function1<? super T, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$predicate = function2;
                this.$action = function1;
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$predicate, this.$action, continuation);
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
                    Intrinsics.reifiedOperationMarker(4, "T");
                    String name = Object.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "T::class.java.name");
                    Flow<Object> flowObserveEvent = FlowBus.INSTANCE.get().observeEvent(name, false);
                    Intrinsics.needClassReification();
                    this.label = 1;
                    if (FlowKt.debounce(new EventManager$onSubscribeEvent$2$1$invokeSuspend$$inlined$filter$1(new EventManager$onSubscribeEvent$2$1$invokeSuspend$$inlined$observeEventWith$default$1(flowObserveEvent), this.$predicate), 1000L).collect(new C00361(this.$action), this) == coroutine_suspended) {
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

            public final Object invokeSuspend$$forInline(Object obj) {
                Intrinsics.reifiedOperationMarker(4, "T");
                String name = Object.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "T::class.java.name");
                Flow<Object> flowObserveEvent = FlowBus.INSTANCE.get().observeEvent(name, false);
                Intrinsics.needClassReification();
                InlineMarker.mark(0);
                FlowKt.debounce(new EventManager$onSubscribeEvent$2$1$invokeSuspend$$inlined$filter$1(new EventManager$onSubscribeEvent$2$1$invokeSuspend$$inlined$observeEventWith$default$1(flowObserveEvent), this.$predicate), 1000L).collect(new C00361(this.$action), this);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, Function1<? super T, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$predicate = function2;
            this.$action = function1;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$predicate, this.$action, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Intrinsics.needClassReification();
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$predicate, this.$action, null), 3, null);
            return Unit.INSTANCE;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Intrinsics.needClassReification();
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$predicate, this.$action, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    private EventManager() {
    }

    @JvmStatic
    public static final <T> void onSubscribeEvent(LifecycleCoroutineScope lifecycleScope, long timeoutMillis, Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.needClassReification();
        lifecycleScope.launchWhenResumed(new AnonymousClass1(timeoutMillis, action, null));
    }

    @JvmStatic
    public static final <T> void onSubscribeEvent(LifecycleCoroutineScope lifecycleScope, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate, Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.needClassReification();
        lifecycleScope.launchWhenResumed(new AnonymousClass2(predicate, action, null));
    }

    public static void onSubscribeEvent$default(LifecycleCoroutineScope lifecycleCoroutineScope, long j, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 1000;
        }
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(function1, "action");
        Intrinsics.needClassReification();
        lifecycleCoroutineScope.launchWhenResumed(new AnonymousClass1(j, function1, null));
    }
}
