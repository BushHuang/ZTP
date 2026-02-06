package com.xh.module.taskrewardstu.flutter.ui;

import com.xh.module.taskrewardstu.event.FlutterChannelEvents;
import com.xh.module.taskrewardstu.flutter.channel.PlanMethodChannel;
import com.xh.response.libcommon.flowbus.FlowBus;
import com.xh.xhcore.common.http.strategy.LogUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u008a@¨\u0006\u0004"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;", "com/xh/module/taskrewardstu/manager/EventManager$onSubscribeEvent$1"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xh.module.taskrewardstu.flutter.ui.FlutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$2", f = "FlutterPlanAct.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class FlutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final long $timeoutMillis;
    private Object L$0;
    int label;
    final FlutterPlanAct this$0;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u008a@¨\u0006\u0004"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;", "com/xh/module/taskrewardstu/manager/EventManager$onSubscribeEvent$1$1"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.flutter.ui.FlutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$2$1", f = "FlutterPlanAct.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final long $timeoutMillis;
        int label;
        final FlutterPlanAct this$0;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "it", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "com/xh/module/taskrewardstu/manager/EventManager$onSubscribeEvent$1$1$1"}, k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
            final FlutterPlanAct this$0;

            public AnonymousClass2(FlutterPlanAct flutterPlanAct) {
                this.this$0 = flutterPlanAct;
            }

            @Override
            public final Object emit(T t, Continuation<? super Unit> continuation) {
                Unit unit;
                FlutterChannelEvents flutterChannelEvents = (FlutterChannelEvents) t;
                LogUtils.INSTANCE.i("收到 FlutterChannelEvents事件通知");
                PlanMethodChannel planMethodChannel = this.this$0.mPlanMethodChannel;
                if (planMethodChannel == null) {
                    unit = null;
                } else {
                    planMethodChannel.invokeMethod(flutterChannelEvents.getMethod(), flutterChannelEvents.getArguments());
                    unit = Unit.INSTANCE;
                }
                return unit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? unit : Unit.INSTANCE;
            }
        }

        public AnonymousClass1(long j, Continuation continuation, FlutterPlanAct flutterPlanAct) {
            super(2, continuation);
            this.$timeoutMillis = j;
            this.this$0 = flutterPlanAct;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$timeoutMillis, continuation, this.this$0);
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
                String name = FlutterChannelEvents.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "T::class.java.name");
                final Flow<Object> flowObserveEvent = FlowBus.INSTANCE.get().observeEvent(name, false);
                this.label = 1;
                if (FlowKt.debounce(new Flow<Object>() {

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2", "kotlinx/coroutines/flow/FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2", "com/xh/response/libcommon/flowbus/FlowBus$observeWith$$inlined$filterIsInstance$1$2", "com/xh/response/libcommon/flowbus/FlowBusExtKt$observeEventWith$$inlined$observeWith$1$2", "com/xh/module/taskrewardstu/manager/EventManager$onSubscribeEvent$1$1$invokeSuspend$$inlined$observeEventWith$default$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                        final FlowCollector $this_unsafeFlow;

                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "com.xh.module.taskrewardstu.flutter.ui.FlutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$2$1$1$2", f = "FlutterPlanAct.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                        public static final class C00271 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            Object result;

                            public C00271(Continuation continuation) {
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
                            C00271 c00271;
                            if (continuation instanceof C00271) {
                                c00271 = (C00271) continuation;
                                if ((c00271.label & Integer.MIN_VALUE) != 0) {
                                    c00271.label -= Integer.MIN_VALUE;
                                } else {
                                    c00271 = new C00271(continuation);
                                }
                            }
                            Object obj2 = c00271.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = c00271.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                if (obj instanceof FlutterChannelEvents) {
                                    c00271.label = 1;
                                    if (flowCollector.emit(obj, c00271) == coroutine_suspended) {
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
                }, this.$timeoutMillis).collect(new AnonymousClass2(this.this$0), this) == coroutine_suspended) {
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

    public FlutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$2(long j, Continuation continuation, FlutterPlanAct flutterPlanAct) {
        super(2, continuation);
        this.$timeoutMillis = j;
        this.this$0 = flutterPlanAct;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FlutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$2 flutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$2 = new FlutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$2(this.$timeoutMillis, continuation, this.this$0);
        flutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$2.L$0 = obj;
        return flutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$2;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FlutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new AnonymousClass1(this.$timeoutMillis, null, this.this$0), 3, null);
        return Unit.INSTANCE;
    }
}
