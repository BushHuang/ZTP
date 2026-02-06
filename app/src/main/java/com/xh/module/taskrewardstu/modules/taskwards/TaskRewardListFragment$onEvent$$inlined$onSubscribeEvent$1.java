package com.xh.module.taskrewardstu.modules.taskwards;

import com.xh.module.taskrewardstu.event.RefreshTaskListEvent;
import com.xh.response.libcommon.flowbus.FlowBus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u008a@¨\u0006\u0004"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;", "com/xh/module/taskrewardstu/manager/EventManager$onSubscribeEvent$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1", f = "TaskRewardListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class TaskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    int label;
    final TaskRewardListFragment this$0;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u008a@¨\u0006\u0004"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;", "com/xh/module/taskrewardstu/manager/EventManager$onSubscribeEvent$2$1"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1$1", f = "TaskRewardListFragment.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final TaskRewardListFragment this$0;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "it", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "com/xh/module/taskrewardstu/manager/EventManager$onSubscribeEvent$2$1$1"}, k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class AnonymousClass3<T> implements FlowCollector, SuspendFunction {
            final TaskRewardListFragment this$0;

            public AnonymousClass3(TaskRewardListFragment taskRewardListFragment) {
                this.this$0 = taskRewardListFragment;
            }

            @Override
            public final Object emit(T t, Continuation<? super Unit> continuation) {
                this.this$0.reload();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation, TaskRewardListFragment taskRewardListFragment, TaskRewardListFragment taskRewardListFragment2) {
            super(2, continuation);
            this.this$0 = taskRewardListFragment;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            TaskRewardListFragment taskRewardListFragment = this.this$0;
            return new AnonymousClass1(continuation, taskRewardListFragment, taskRewardListFragment);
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
                String name = RefreshTaskListEvent.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "T::class.java.name");
                final Flow<Object> flowObserveEvent = FlowBus.INSTANCE.get().observeEvent(name, false);
                final Flow<Object> flow = new Flow<Object>() {

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2", "kotlinx/coroutines/flow/FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2", "com/xh/response/libcommon/flowbus/FlowBus$observeWith$$inlined$filterIsInstance$1$2", "com/xh/response/libcommon/flowbus/FlowBusExtKt$observeEventWith$$inlined$observeWith$1$2", "com/xh/module/taskrewardstu/manager/EventManager$onSubscribeEvent$2$1$invokeSuspend$$inlined$observeEventWith$default$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                        final FlowCollector $this_unsafeFlow;

                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1$1$1$2", f = "TaskRewardListFragment.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                        public static final class C00721 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            Object result;

                            public C00721(Continuation continuation) {
                                super(continuation);
                            }

                            @Override
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        @Override
                        public final Object emit(Object obj, Continuation continuation) {
                            C00721 c00721;
                            if (continuation instanceof C00721) {
                                c00721 = (C00721) continuation;
                                if ((c00721.label & Integer.MIN_VALUE) != 0) {
                                    c00721.label -= Integer.MIN_VALUE;
                                } else {
                                    c00721 = new C00721(continuation);
                                }
                            }
                            Object obj2 = c00721.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = c00721.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                if (obj instanceof RefreshTaskListEvent) {
                                    c00721.label = 1;
                                    if (flowCollector.emit(obj, c00721) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override
                    public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                        Object objCollect = flowObserveEvent.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                final TaskRewardListFragment taskRewardListFragment = this.this$0;
                this.label = 1;
                if (FlowKt.debounce(new Flow<RefreshTaskListEvent>() {

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2", "com/xh/module/taskrewardstu/manager/EventManager$onSubscribeEvent$2$1$invokeSuspend$$inlined$filter$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    public static final class C00732<T> implements FlowCollector, SuspendFunction {
                        final FlowCollector $this_unsafeFlow;
                        final TaskRewardListFragment this$0;

                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1$1$2$2", f = "TaskRewardListFragment.kt", i = {0, 0, 0}, l = {223, 224}, m = "emit", n = {"this", "value", "$this$filter_u24lambda_u2d0"}, s = {"L$0", "L$1", "L$2"})
                        public static final class C00741 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            int label;
                            Object result;

                            public C00741(Continuation continuation) {
                                super(continuation);
                            }

                            @Override
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return C00732.this.emit(null, this);
                            }
                        }

                        public C00732(FlowCollector flowCollector, TaskRewardListFragment taskRewardListFragment) {
                            this.$this_unsafeFlow = flowCollector;
                            this.this$0 = taskRewardListFragment;
                        }

                        @Override
                        public final Object emit(Object obj, Continuation continuation) {
                            C00741 c00741;
                            Object obj2;
                            FlowCollector flowCollector;
                            if (continuation instanceof C00741) {
                                c00741 = (C00741) continuation;
                                if ((c00741.label & Integer.MIN_VALUE) != 0) {
                                    c00741.label -= Integer.MIN_VALUE;
                                } else {
                                    c00741 = new C00741(continuation);
                                }
                            }
                            Object obj3 = c00741.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = c00741.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj3);
                                FlowCollector flowCollector2 = this.$this_unsafeFlow;
                                c00741.L$0 = this;
                                c00741.L$1 = obj;
                                c00741.L$2 = flowCollector2;
                                c00741.label = 1;
                                Boolean boolBoxBoolean = Boxing.boxBoolean(this.this$0.filterRefresh((RefreshTaskListEvent) obj));
                                if (boolBoxBoolean == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj2 = obj;
                                flowCollector = flowCollector2;
                                obj3 = boolBoxBoolean;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj3);
                                    return Unit.INSTANCE;
                                }
                                FlowCollector flowCollector3 = (FlowCollector) c00741.L$2;
                                obj2 = c00741.L$1;
                                ResultKt.throwOnFailure(obj3);
                                flowCollector = flowCollector3;
                            }
                            if (((Boolean) obj3).booleanValue()) {
                                c00741.L$0 = null;
                                c00741.L$1 = null;
                                c00741.L$2 = null;
                                c00741.label = 2;
                                if (flowCollector.emit(obj2, c00741) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override
                    public Object collect(FlowCollector<? super RefreshTaskListEvent> flowCollector, Continuation continuation) {
                        Object objCollect = flow.collect(new C00732(flowCollector, taskRewardListFragment), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                }, 1000L).collect(new AnonymousClass3(this.this$0), this) == coroutine_suspended) {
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

    public TaskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1(Continuation continuation, TaskRewardListFragment taskRewardListFragment, TaskRewardListFragment taskRewardListFragment2) {
        super(2, continuation);
        this.this$0 = taskRewardListFragment;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TaskRewardListFragment taskRewardListFragment = this.this$0;
        TaskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1 taskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1 = new TaskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1(continuation, taskRewardListFragment, taskRewardListFragment);
        taskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1.L$0 = obj;
        return taskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        TaskRewardListFragment taskRewardListFragment = this.this$0;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null, taskRewardListFragment, taskRewardListFragment), 3, null);
        return Unit.INSTANCE;
    }
}
