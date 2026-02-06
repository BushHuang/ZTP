package com.xh.response.libcommon.base.core;

import androidx.lifecycle.ViewModelKt;
import com.xh.response.libcommon.base.LibBaseViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u001d\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f\u001a=\u0010\r\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u001d\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f\u001a=\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u001d\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¨\u0006\u000f"}, d2 = {"request", "Lkotlinx/coroutines/Job;", "T", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "req", "Lkotlinx/coroutines/flow/Flow;", "loadingMsg", "", "block", "Lkotlin/Function1;", "Lcom/xh/response/libcommon/base/core/ViewModelReqBuilder;", "", "Lkotlin/ExtensionFunctionType;", "requestCustom", "requestNoLoading", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ViewModelReqsKt {

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.base.core.ViewModelReqsKt$requestCustom$1", f = "ViewModelReqs.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final ViewModelReqBuilder<T> $builder;
        int label;

        AnonymousClass1(ViewModelReqBuilder<T> viewModelReqBuilder, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$builder = viewModelReqBuilder;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$builder, continuation);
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
                this.label = 1;
                if (FlowKt.collect(this.$builder.getReq(), this) == coroutine_suspended) {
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

    public static final <T> Job request(LibBaseViewModel libBaseViewModel, Flow<? extends T> flow, final String str, final Function1<? super ViewModelReqBuilder<T>, Unit> function1) {
        Intrinsics.checkNotNullParameter(libBaseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(flow, "req");
        Intrinsics.checkNotNullParameter(function1, "block");
        return requestCustom(libBaseViewModel, flow, new Function1<ViewModelReqBuilder<T>, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Object obj) {
                invoke((ViewModelReqBuilder) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(ViewModelReqBuilder<T> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestCustom");
                function1.invoke(viewModelReqBuilder);
                String str2 = str;
                if (str2 == null || StringsKt.isBlank(str2)) {
                    viewModelReqBuilder.loading(new String[0]);
                } else {
                    viewModelReqBuilder.loading(str);
                }
                viewModelReqBuilder.onCatchDef();
            }
        });
    }

    public static Job request$default(LibBaseViewModel libBaseViewModel, Flow flow, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return request(libBaseViewModel, flow, str, function1);
    }

    public static final <T> Job requestCustom(LibBaseViewModel libBaseViewModel, Flow<? extends T> flow, Function1<? super ViewModelReqBuilder<T>, Unit> function1) {
        Intrinsics.checkNotNullParameter(libBaseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(flow, "req");
        Intrinsics.checkNotNullParameter(function1, "block");
        ViewModelReqBuilder viewModelReqBuilder = new ViewModelReqBuilder(libBaseViewModel, flow);
        function1.invoke(viewModelReqBuilder);
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(libBaseViewModel), null, null, new AnonymousClass1(viewModelReqBuilder, null), 3, null);
    }

    public static final <T> Job requestNoLoading(LibBaseViewModel libBaseViewModel, Flow<? extends T> flow, final Function1<? super ViewModelReqBuilder<T>, Unit> function1) {
        Intrinsics.checkNotNullParameter(libBaseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(flow, "req");
        Intrinsics.checkNotNullParameter(function1, "block");
        return requestCustom(libBaseViewModel, flow, new Function1<ViewModelReqBuilder<T>, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Object obj) {
                invoke((ViewModelReqBuilder) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(ViewModelReqBuilder<T> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestCustom");
                function1.invoke(viewModelReqBuilder);
                viewModelReqBuilder.onCatchDef();
            }
        });
    }
}
