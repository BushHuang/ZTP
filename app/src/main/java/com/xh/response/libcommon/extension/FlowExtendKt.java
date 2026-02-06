package com.xh.response.libcommon.extension;

import com.xh.xhcore.common.util.JsonUtil;
import com.yzy.http.exception.BusinessBean;
import com.yzy.http.exception.XhNetException;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0082\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00062B\u0010\u0007\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\u0013\u0012\u0011H\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\b¢\u0006\u0002\b\u0010H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a\u0082\u0001\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00062B\u0010\u0007\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\u0013\u0012\u0011H\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\b¢\u0006\u0002\b\u0010H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a2\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0015H\u0007\u001a&\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0019H\u0007\u001a\u009f\u0001\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u001b*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00062W\u0010\u0007\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\u0013\u0012\u0011H\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001f¢\u0006\u0002\b\u0010H\u0007ø\u0001\u0000¢\u0006\u0002\u0010!\u001a\u0087\u0001\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001d2W\u0010\u0007\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001f¢\u0006\u0002\b\u0010H\u0007ø\u0001\u0000¢\u0006\u0002\u0010#\u001a\u0084\u0001\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012-\u0010%\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0&¢\u0006\u0002\b\u00102-\u0010'\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0&¢\u0006\u0002\b\u0010H\u0007ø\u0001\u0000¢\u0006\u0002\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, d2 = {"catchInstance", "Lkotlinx/coroutines/flow/Flow;", "T", "R", "", "klass", "Ljava/lang/Class;", "action", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Class;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "catchInstanceSup", "catchXhNet", "block", "Lkotlin/Function1;", "Lcom/yzy/http/exception/XhNetException;", "catchXhNetTip", "tip", "", "onCatch", "Lcom/yzy/http/exception/BusinessBean;", "businessCode", "", "tClass", "Lkotlin/Function4;", "businessBean", "(Lkotlinx/coroutines/flow/Flow;JLjava/lang/Class;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "business", "(Lkotlinx/coroutines/flow/Flow;JLkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "onLoading", "start", "Lkotlin/Function2;", "completion", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class FlowExtendKt {

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "R", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "throwable"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.extension.FlowExtendKt$catchInstance$1", f = "FlowExtend.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1<T> extends SuspendLambda implements Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> {
        final Function3<FlowCollector<? super T>, R, Continuation<? super Unit>, Object> $action;
        final Class<R> $klass;
        private Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Class<R> cls, Function3<? super FlowCollector<? super T>, ? super R, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$klass = cls;
            this.$action = function3;
        }

        @Override
        public final Object invoke(FlowCollector<? super T> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$klass, this.$action, continuation);
            anonymousClass1.L$0 = flowCollector;
            anonymousClass1.L$1 = th;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector<? super T> flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                if (!Intrinsics.areEqual(th.getClass(), this.$klass)) {
                    throw th;
                }
                Function3<FlowCollector<? super T>, R, Continuation<? super Unit>, Object> function3 = this.$action;
                this.L$0 = null;
                this.label = 1;
                if (function3.invoke(flowCollector, th, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "R", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "throwable"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.extension.FlowExtendKt$catchInstanceSup$1", f = "FlowExtend.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1<T> extends SuspendLambda implements Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> {
        final Function3<FlowCollector<? super T>, R, Continuation<? super Unit>, Object> $action;
        final Class<R> $klass;
        private Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Class<R> cls, Function3<? super FlowCollector<? super T>, ? super R, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$klass = cls;
            this.$action = function3;
        }

        @Override
        public final Object invoke(FlowCollector<? super T> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$klass, this.$action, continuation);
            anonymousClass1.L$0 = flowCollector;
            anonymousClass1.L$1 = th;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector<? super T> flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                if (!this.$klass.isInstance(th)) {
                    throw th;
                }
                Function3<FlowCollector<? super T>, R, Continuation<? super Unit>, Object> function3 = this.$action;
                this.L$0 = null;
                this.label = 1;
                if (function3.invoke(flowCollector, th, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "Lcom/yzy/http/exception/XhNetException;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.extension.FlowExtendKt$catchXhNet$1", f = "FlowExtend.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1<T> extends SuspendLambda implements Function3<FlowCollector<? super T>, XhNetException, Continuation<? super Unit>, Object> {
        final Function1<XhNetException, Unit> $block;
        Object L$0;
        int label;

        AnonymousClass1(Function1<? super XhNetException, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$block = function1;
        }

        @Override
        public final Object invoke(FlowCollector<? super T> flowCollector, XhNetException xhNetException, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, continuation);
            anonymousClass1.L$0 = xhNetException;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws XhNetException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            XhNetException xhNetException = (XhNetException) this.L$0;
            this.$block.invoke(xhNetException);
            throw xhNetException;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "T", "R", "Lcom/yzy/http/exception/BusinessBean;", "Lkotlinx/coroutines/flow/FlowCollector;", "xhNetException", "Lcom/yzy/http/exception/XhNetException;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.extension.FlowExtendKt$onCatch$1", f = "FlowExtend.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1<T> extends SuspendLambda implements Function3<FlowCollector<? super T>, XhNetException, Continuation<? super Unit>, Object> {
        final Function4<FlowCollector<? super T>, R, XhNetException, Continuation<? super Unit>, Object> $action;
        final long $businessCode;
        final Class<R> $tClass;
        private Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Class<R> cls, long j, Function4<? super FlowCollector<? super T>, ? super R, ? super XhNetException, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$tClass = cls;
            this.$businessCode = j;
            this.$action = function4;
        }

        @Override
        public final Object invoke(FlowCollector<? super T> flowCollector, XhNetException xhNetException, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$tClass, this.$businessCode, this.$action, continuation);
            anonymousClass1.L$0 = flowCollector;
            anonymousClass1.L$1 = xhNetException;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws XhNetException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector<? super T> flowCollector = (FlowCollector) this.L$0;
                XhNetException xhNetException = (XhNetException) this.L$1;
                BusinessBean businessBean = (BusinessBean) JsonUtil.parseObject(xhNetException.getFailBean().getHttpMsg(), (Class) this.$tClass);
                if (businessBean == null) {
                    throw xhNetException;
                }
                long j = this.$businessCode;
                Long code = businessBean.getCode();
                if (code == null || j != code.longValue()) {
                    throw xhNetException;
                }
                Function4<FlowCollector<? super T>, R, XhNetException, Continuation<? super Unit>, Object> function4 = this.$action;
                this.L$0 = null;
                this.label = 1;
                if (function4.invoke(flowCollector, businessBean, xhNetException, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.extension.FlowExtendKt$onLoading$1", f = "FlowExtend.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        final Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> $start;
        private Object L$0;
        int label;

        AnonymousClass1(Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$start = function2;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$start, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector<? super T> flowCollector = (FlowCollector) this.L$0;
                Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> function2 = this.$start;
                this.label = 1;
                if (function2.invoke(flowCollector, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.extension.FlowExtendKt$onLoading$2", f = "FlowExtend.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> {
        final Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> $completion;
        private Object L$0;
        int label;

        AnonymousClass2(Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$completion = function2;
        }

        @Override
        public final Object invoke(FlowCollector<? super T> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$completion, continuation);
            anonymousClass2.L$0 = flowCollector;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector<? super T> flowCollector = (FlowCollector) this.L$0;
                Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> function2 = this.$completion;
                this.label = 1;
                if (function2.invoke(flowCollector, this) == coroutine_suspended) {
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

    public static final <R extends Throwable, T> Flow<T> catchInstance(Flow<? extends T> flow, Class<R> cls, Function3<? super FlowCollector<? super T>, ? super R, ? super Continuation<? super Unit>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(cls, "klass");
        Intrinsics.checkNotNullParameter(function3, "action");
        return FlowKt.m2971catch(flow, new AnonymousClass1(cls, function3, null));
    }

    public static final <R extends Throwable, T> Flow<T> catchInstanceSup(Flow<? extends T> flow, Class<R> cls, Function3<? super FlowCollector<? super T>, ? super R, ? super Continuation<? super Unit>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(cls, "klass");
        Intrinsics.checkNotNullParameter(function3, "action");
        return FlowKt.m2971catch(flow, new AnonymousClass1(cls, function3, null));
    }

    public static final <T> Flow<T> catchXhNet(Flow<? extends T> flow, Function1<? super XhNetException, Unit> function1) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        return catchInstance(flow, XhNetException.class, new AnonymousClass1(function1, null));
    }

    public static final <T> Flow<T> catchXhNetTip(Flow<? extends T> flow, final String str) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(str, "tip");
        return catchXhNet(flow, new Function1<XhNetException, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(XhNetException xhNetException) {
                invoke2(xhNetException);
                return Unit.INSTANCE;
            }

            public final void invoke2(XhNetException xhNetException) {
                Intrinsics.checkNotNullParameter(xhNetException, "it");
                xhNetException.getFailBean().setTip(str);
            }
        });
    }

    public static final <T, R extends BusinessBean> Flow<T> onCatch(Flow<? extends T> flow, long j, Class<R> cls, Function4<? super FlowCollector<? super T>, ? super R, ? super XhNetException, ? super Continuation<? super Unit>, ? extends Object> function4) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(cls, "tClass");
        Intrinsics.checkNotNullParameter(function4, "action");
        return catchInstance(flow, XhNetException.class, new AnonymousClass1(cls, j, function4, null));
    }

    public static final <T> Flow<T> onCatch(Flow<? extends T> flow, long j, Function4<? super FlowCollector<? super T>, ? super BusinessBean, ? super XhNetException, ? super Continuation<? super Unit>, ? extends Object> function4) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(function4, "action");
        return onCatch(flow, j, BusinessBean.class, function4);
    }

    public static final <T> Flow<T> onLoading(Flow<? extends T> flow, Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function22) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(function2, "start");
        Intrinsics.checkNotNullParameter(function22, "completion");
        return FlowKt.onCompletion(FlowKt.onStart(flow, new AnonymousClass1(function2, null)), new AnonymousClass2(function22, null));
    }
}
