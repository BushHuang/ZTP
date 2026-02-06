package com.xh.response.libcommon.base.core;

import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.xh.response.libcommon.extension.LibBaseViewModelExtKt;
import com.yzy.http.exception.BusinessBean;
import com.yzy.http.exception.XhNetException;
import java.util.Arrays;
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

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007JR\u0010\u000e\u001a\u00020\u000f2B\u0010\u0010\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0011¢\u0006\u0002\b\u0018ø\u0001\u0000¢\u0006\u0002\u0010\u0019Jj\u0010\u001a\u001a\u00020\u000f\"\b\b\u0001\u0010\u001b*\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001d2B\u0010\u0010\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0013\u0012\u0011H\u001b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0011¢\u0006\u0002\b\u0018ø\u0001\u0000¢\u0006\u0002\u0010\u001eJj\u0010\u001f\u001a\u00020\u000f\"\b\b\u0001\u0010\u001b*\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001d2B\u0010\u0010\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0013\u0012\u0011H\u001b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0011¢\u0006\u0002\b\u0018ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ+\u0010 \u001a\u00020\u000f2#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000f0!J\t\u0010\"\u001a\u00020\u0004HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0003J)\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0002HÖ\u0003J)\u0010(\u001a\u00020\u000f2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000f0!J\t\u0010)\u001a\u00020*HÖ\u0001J\u001f\u0010+\u001a\u00020\u000f2\u0012\u0010,\u001a\n\u0012\u0006\b\u0001\u0012\u00020.0-\"\u00020.¢\u0006\u0002\u0010/J\u0087\u0001\u00100\u001a\u00020\u000f\"\b\b\u0001\u0010\u001b*\u0002012\u0006\u00102\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001d2W\u0010\u0010\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0013\u0012\u0011H\u001b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(6\u0012\u0013\u0012\u001107¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u000205¢\u0006\u0002\b\u0018ø\u0001\u0000¢\u0006\u0002\u00108Jo\u00100\u001a\u00020\u000f2\u0006\u00102\u001a\u0002032W\u0010\u0010\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0013\u0012\u001101¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(9\u0012\u0013\u0012\u001107¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u000205¢\u0006\u0002\b\u0018ø\u0001\u0000¢\u0006\u0002\u0010:J\u0006\u0010;\u001a\u00020\u000fJ=\u0010<\u001a\u00020\u000f2-\u0010\u0010\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00020=¢\u0006\u0002\b\u0018ø\u0001\u0000¢\u0006\u0002\u0010>J2\u0010?\u001a\u00020\u000f2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00020=ø\u0001\u0000¢\u0006\u0002\u0010>J\t\u0010@\u001a\u00020.HÖ\u0001R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006A"}, d2 = {"Lcom/xh/response/libcommon/base/core/ViewModelReqBuilder;", "T", "", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "req", "Lkotlinx/coroutines/flow/Flow;", "(Lcom/xh/response/libcommon/base/LibBaseViewModel;Lkotlinx/coroutines/flow/Flow;)V", "getReq", "()Lkotlinx/coroutines/flow/Flow;", "setReq", "(Lkotlinx/coroutines/flow/Flow;)V", "getViewModel", "()Lcom/xh/response/libcommon/base/LibBaseViewModel;", "catch", "", "action", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function3;)V", "catchInstance", "R", "klass", "Ljava/lang/Class;", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function3;)V", "catchInstanceSup", "completion", "Lkotlin/Function1;", "component1", "component2", "copy", "equals", "", "other", "error", "hashCode", "", "loading", "args", "", "", "([Ljava/lang/String;)V", "onBusinessCode", "Lcom/yzy/http/exception/BusinessBean;", "businessCode", "", "tClass", "Lkotlin/Function4;", "businessBean", "Lcom/yzy/http/exception/XhNetException;", "(JLjava/lang/Class;Lkotlin/jvm/functions/Function4;)V", "business", "(JLkotlin/jvm/functions/Function4;)V", "onCatchDef", "start", "Lkotlin/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "success", "toString", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ViewModelReqBuilder<T> {
    private Flow<? extends T> req;
    private final LibBaseViewModel viewModel;

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.base.core.ViewModelReqBuilder$completion$1", f = "ViewModelReqs.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> {
        final Function1<Throwable, Unit> $action;
        Object L$0;
        int label;

        AnonymousClass1(Function1<? super Throwable, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$action = function1;
        }

        @Override
        public final Object invoke(FlowCollector<? super T> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$action, continuation);
            anonymousClass1.L$0 = th;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$action.invoke((Throwable) this.L$0);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.base.core.ViewModelReqBuilder$error$1", f = "ViewModelReqs.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> {
        final Function1<Throwable, Unit> $action;
        Object L$0;
        int label;

        AnonymousClass1(Function1<? super Throwable, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$action = function1;
        }

        @Override
        public final Object invoke(FlowCollector<? super T> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$action, continuation);
            anonymousClass1.L$0 = th;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Throwable th = (Throwable) this.L$0;
            this.$action.invoke(th);
            throw th;
        }
    }

    public ViewModelReqBuilder(LibBaseViewModel libBaseViewModel, Flow<? extends T> flow) {
        Intrinsics.checkNotNullParameter(libBaseViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(flow, "req");
        this.viewModel = libBaseViewModel;
        this.req = flow;
    }

    public static ViewModelReqBuilder copy$default(ViewModelReqBuilder viewModelReqBuilder, LibBaseViewModel libBaseViewModel, Flow flow, int i, Object obj) {
        if ((i & 1) != 0) {
            libBaseViewModel = viewModelReqBuilder.viewModel;
        }
        if ((i & 2) != 0) {
            flow = viewModelReqBuilder.req;
        }
        return viewModelReqBuilder.copy(libBaseViewModel, flow);
    }

    public final void m282catch(Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.req = FlowKt.m2971catch(this.req, action);
    }

    public final <R extends Throwable> void catchInstance(Class<R> klass, Function3<? super FlowCollector<? super T>, ? super R, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(action, "action");
        this.req = FlowExtendKt.catchInstance(this.req, klass, action);
    }

    public final <R extends Throwable> void catchInstanceSup(Class<R> klass, Function3<? super FlowCollector<? super T>, ? super R, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(action, "action");
        this.req = FlowExtendKt.catchInstanceSup(this.req, klass, action);
    }

    public final void completion(Function1<? super Throwable, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.req = FlowKt.onCompletion(this.req, new AnonymousClass1(action, null));
    }

    public final LibBaseViewModel getViewModel() {
        return this.viewModel;
    }

    public final Flow<T> component2() {
        return this.req;
    }

    public final ViewModelReqBuilder<T> copy(LibBaseViewModel viewModel, Flow<? extends T> req) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(req, "req");
        return new ViewModelReqBuilder<>(viewModel, req);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewModelReqBuilder)) {
            return false;
        }
        ViewModelReqBuilder viewModelReqBuilder = (ViewModelReqBuilder) other;
        return Intrinsics.areEqual(this.viewModel, viewModelReqBuilder.viewModel) && Intrinsics.areEqual(this.req, viewModelReqBuilder.req);
    }

    public final void error(Function1<? super Throwable, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.req = FlowKt.m2971catch(this.req, new AnonymousClass1(action, null));
    }

    public final Flow<T> getReq() {
        return this.req;
    }

    public final LibBaseViewModel getViewModel() {
        return this.viewModel;
    }

    public int hashCode() {
        return (this.viewModel.hashCode() * 31) + this.req.hashCode();
    }

    public final void loading(String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        this.req = LibBaseViewModelExtKt.loading(this.req, this.viewModel, (String[]) Arrays.copyOf(args, args.length));
    }

    public final <R extends BusinessBean> void onBusinessCode(long businessCode, Class<R> tClass, Function4<? super FlowCollector<? super T>, ? super R, ? super XhNetException, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        Intrinsics.checkNotNullParameter(action, "action");
        this.req = FlowExtendKt.onCatch(this.req, businessCode, tClass, action);
    }

    public final void onBusinessCode(long businessCode, Function4<? super FlowCollector<? super T>, ? super BusinessBean, ? super XhNetException, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        onBusinessCode(businessCode, BusinessBean.class, action);
    }

    public final void onCatchDef() {
        this.req = LibBaseViewModelExtKt.onCatchDef(this.req, this.viewModel);
    }

    public final void setReq(Flow<? extends T> flow) {
        Intrinsics.checkNotNullParameter(flow, "<set-?>");
        this.req = flow;
    }

    public final void start(Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.req = FlowKt.onStart(this.req, action);
    }

    public final void success(Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.req = FlowKt.onEach(this.req, action);
    }

    public String toString() {
        return "ViewModelReqBuilder(viewModel=" + this.viewModel + ", req=" + this.req + ')';
    }
}
