package com.xuehai.launcher.ext;

import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.component.MyLog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a=\u0010\u0004\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\t2\u001d\u0010\n\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\r\u001a=\u0010\u000e\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\t2\u001d\u0010\n\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\r¨\u0006\u000f"}, d2 = {"handleException", "", "throwable", "", "sendRequest", "Lkotlinx/coroutines/Job;", "T", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "flow", "Lkotlinx/coroutines/flow/Flow;", "builder", "Lkotlin/Function1;", "Lcom/xuehai/launcher/ext/FlowRequestBuilder;", "Lkotlin/ExtensionFunctionType;", "sendRequestNoProgress", "component_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ViewModelExtKt {

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.ext.ViewModelExtKt$sendRequest$1", f = "ViewModelExt.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Function1<FlowRequestBuilder<T>, Unit> $builder;
        final Flow<T> $flow;
        final AbsViewModel $this_sendRequest;
        int label;

        AnonymousClass1(Flow<? extends T> flow, Function1<? super FlowRequestBuilder<T>, Unit> function1, AbsViewModel absViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$flow = flow;
            this.$builder = function1;
            this.$this_sendRequest = absViewModel;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$flow, this.$builder, this.$this_sendRequest, continuation);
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
                Flow<T> flow = this.$flow;
                final Function1<FlowRequestBuilder<T>, Unit> function1 = this.$builder;
                final AbsViewModel absViewModel = this.$this_sendRequest;
                this.label = 1;
                if (HttpRequestExtKt.doRequest(flow, new Function1<FlowRequestBuilder<T>, Unit>() {

                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xuehai.launcher.ext.ViewModelExtKt$sendRequest$1$1$1", f = "ViewModelExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class C01321 extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
                        final AbsViewModel $this_sendRequest;
                        int label;

                        C01321(AbsViewModel absViewModel, Continuation<? super C01321> continuation) {
                            super(2, continuation);
                            this.$this_sendRequest = absViewModel;
                        }

                        @Override
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new C01321(this.$this_sendRequest, continuation);
                        }

                        @Override
                        public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
                            return ((C01321) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            AbsViewModel.showProgress$default(this.$this_sendRequest, null, 1, null);
                            return Unit.INSTANCE;
                        }
                    }

                    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xuehai.launcher.ext.ViewModelExtKt$sendRequest$1$1$2", f = "ViewModelExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> {
                        Object L$0;
                        int label;

                        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                            super(3, continuation);
                        }

                        @Override
                        public final Object invoke(FlowCollector<? super T> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                            anonymousClass2.L$0 = th;
                            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            ViewModelExtKt.handleException((Throwable) this.L$0);
                            return Unit.INSTANCE;
                        }
                    }

                    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xuehai.launcher.ext.ViewModelExtKt$sendRequest$1$1$3", f = "ViewModelExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> {
                        final AbsViewModel $this_sendRequest;
                        int label;

                        AnonymousClass3(AbsViewModel absViewModel, Continuation<? super AnonymousClass3> continuation) {
                            super(3, continuation);
                            this.$this_sendRequest = absViewModel;
                        }

                        @Override
                        public final Object invoke(FlowCollector<? super T> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                            return new AnonymousClass3(this.$this_sendRequest, continuation).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            AbsViewModel.hideProgress$default(this.$this_sendRequest, 0L, 1, null);
                            return Unit.INSTANCE;
                        }
                    }

                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(Object obj2) {
                        invoke((FlowRequestBuilder) obj2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(FlowRequestBuilder<T> flowRequestBuilder) {
                        Intrinsics.checkNotNullParameter(flowRequestBuilder, "$this$doRequest");
                        function1.invoke(flowRequestBuilder);
                        flowRequestBuilder.onStart(new C01321(absViewModel, null));
                        flowRequestBuilder.onError(new AnonymousClass2(null));
                        flowRequestBuilder.onComplete(new AnonymousClass3(absViewModel, null));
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

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.ext.ViewModelExtKt$sendRequestNoProgress$1", f = "ViewModelExt.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Function1<FlowRequestBuilder<T>, Unit> $builder;
        final Flow<T> $flow;
        int label;

        AnonymousClass1(Flow<? extends T> flow, Function1<? super FlowRequestBuilder<T>, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$flow = flow;
            this.$builder = function1;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$flow, this.$builder, continuation);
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
                Flow<T> flow = this.$flow;
                final Function1<FlowRequestBuilder<T>, Unit> function1 = this.$builder;
                this.label = 1;
                if (HttpRequestExtKt.doRequest(flow, new Function1<FlowRequestBuilder<T>, Unit>() {

                    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xuehai.launcher.ext.ViewModelExtKt$sendRequestNoProgress$1$1$1", f = "ViewModelExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class C01341 extends SuspendLambda implements Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> {
                        Object L$0;
                        int label;

                        C01341(Continuation<? super C01341> continuation) {
                            super(3, continuation);
                        }

                        @Override
                        public final Object invoke(FlowCollector<? super T> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                            C01341 c01341 = new C01341(continuation);
                            c01341.L$0 = th;
                            return c01341.invokeSuspend(Unit.INSTANCE);
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            ViewModelExtKt.handleException((Throwable) this.L$0);
                            return Unit.INSTANCE;
                        }
                    }

                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(Object obj2) {
                        invoke((FlowRequestBuilder) obj2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(FlowRequestBuilder<T> flowRequestBuilder) {
                        Intrinsics.checkNotNullParameter(flowRequestBuilder, "$this$doRequest");
                        function1.invoke(flowRequestBuilder);
                        flowRequestBuilder.onError(new C01341(null));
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

    public static final void handleException(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "throwable");
        MyLog.e("网络异常:" + th.getMessage());
        th.printStackTrace();
        String message = th.getMessage();
        if (message != null) {
            CustomToast.showToast(message);
        }
    }

    public static final <T> Job sendRequest(AbsViewModel absViewModel, Flow<? extends T> flow, Function1<? super FlowRequestBuilder<T>, Unit> function1) {
        Intrinsics.checkNotNullParameter(absViewModel, "<this>");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(function1, "builder");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(absViewModel), null, null, new AnonymousClass1(flow, function1, absViewModel, null), 3, null);
    }

    public static final <T> Job sendRequestNoProgress(AbsViewModel absViewModel, Flow<? extends T> flow, Function1<? super FlowRequestBuilder<T>, Unit> function1) {
        Intrinsics.checkNotNullParameter(absViewModel, "<this>");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(function1, "builder");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(absViewModel), null, null, new AnonymousClass1(flow, function1, null), 3, null);
    }
}
