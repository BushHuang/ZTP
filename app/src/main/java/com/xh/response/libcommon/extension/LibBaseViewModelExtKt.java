package com.xh.response.libcommon.extension;

import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.BaseViewState;
import com.xh.response.libcommon.exception.CustomException;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.yzy.http.exception.ApiPathNullException;
import com.yzy.http.exception.XhNetException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a?\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\u00072\u0006\u0010\t\u001a\u00020\u00022\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b\"\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a&\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0007\u001a\u0012\u0010\u000f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011\u001a#\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b\"\u00020\f¢\u0006\u0002\u0010\u0013\u001a\u0012\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\f¨\u0006\u0015"}, d2 = {"catchDef", "", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "throwable", "", "hideProgress", "loading", "Lkotlinx/coroutines/flow/Flow;", "T", "libBaseViewModel", "args", "", "", "(Lkotlinx/coroutines/flow/Flow;Lcom/xh/response/libcommon/base/LibBaseViewModel;[Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "onCatchDef", "requestFailed", "msg", "Lcom/yzy/http/exception/XhNetException;", "showProgress", "(Lcom/xh/response/libcommon/base/LibBaseViewModel;[Ljava/lang/String;)V", "toast", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class LibBaseViewModelExtKt {

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.extension.LibBaseViewModelExtKt$loading$1", f = "LibBaseViewModelExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        final String[] $args;
        final LibBaseViewModel $libBaseViewModel;
        int label;

        AnonymousClass1(LibBaseViewModel libBaseViewModel, String[] strArr, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$libBaseViewModel = libBaseViewModel;
            this.$args = strArr;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$libBaseViewModel, this.$args, continuation);
        }

        @Override
        public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LibBaseViewModel libBaseViewModel = this.$libBaseViewModel;
            String[] strArr = this.$args;
            LibBaseViewModelExtKt.showProgress(libBaseViewModel, (String[]) Arrays.copyOf(strArr, strArr.length));
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.extension.LibBaseViewModelExtKt$loading$2", f = "LibBaseViewModelExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        final LibBaseViewModel $libBaseViewModel;
        int label;

        AnonymousClass2(LibBaseViewModel libBaseViewModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$libBaseViewModel = libBaseViewModel;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$libBaseViewModel, continuation);
        }

        @Override
        public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LibBaseViewModelExtKt.hideProgress(this.$libBaseViewModel);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.extension.LibBaseViewModelExtKt$onCatchDef$1", f = "LibBaseViewModelExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1<T> extends SuspendLambda implements Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> {
        final LibBaseViewModel $libBaseViewModel;
        Object L$0;
        int label;

        AnonymousClass1(LibBaseViewModel libBaseViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$libBaseViewModel = libBaseViewModel;
        }

        @Override
        public final Object invoke(FlowCollector<? super T> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$libBaseViewModel, continuation);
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
            LibBaseViewModelExtKt.catchDef(this.$libBaseViewModel, (Throwable) this.L$0);
            return Unit.INSTANCE;
        }
    }

    public static final void catchDef(LibBaseViewModel libBaseViewModel, Throwable th) {
        Intrinsics.checkNotNullParameter(libBaseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(th, "throwable");
        LogUtils.INSTANCE.e(Intrinsics.stringPlus("发生异常：", th.getMessage()));
        th.printStackTrace();
        if (th instanceof XhNetException) {
            requestFailed(libBaseViewModel, (XhNetException) th);
            return;
        }
        if (th instanceof CustomException) {
            String strShowMsg = ((CustomException) th).showMsg();
            String str = strShowMsg;
            if (str == null || StringsKt.isBlank(str)) {
                return;
            }
            toast(libBaseViewModel, strShowMsg);
            return;
        }
        if (!(th instanceof ApiPathNullException)) {
            toast(libBaseViewModel, "出现未知异常，请稍后再试");
            return;
        }
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        toast(libBaseViewModel, message);
    }

    public static final void hideProgress(LibBaseViewModel libBaseViewModel) {
        Intrinsics.checkNotNullParameter(libBaseViewModel, "<this>");
        libBaseViewModel.getBaseViewState().setValue(BaseViewState.HideProgress.INSTANCE);
    }

    public static final <T> Flow<T> loading(Flow<? extends T> flow, LibBaseViewModel libBaseViewModel, String... strArr) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(libBaseViewModel, "libBaseViewModel");
        Intrinsics.checkNotNullParameter(strArr, "args");
        return FlowExtendKt.onLoading(flow, new AnonymousClass1(libBaseViewModel, strArr, null), new AnonymousClass2(libBaseViewModel, null));
    }

    public static final <T> Flow<T> onCatchDef(Flow<? extends T> flow, LibBaseViewModel libBaseViewModel) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(libBaseViewModel, "libBaseViewModel");
        return FlowKt.m2971catch(flow, new AnonymousClass1(libBaseViewModel, null));
    }

    public static final void requestFailed(LibBaseViewModel libBaseViewModel, XhNetException xhNetException) {
        Intrinsics.checkNotNullParameter(libBaseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(xhNetException, "msg");
        libBaseViewModel.getBaseViewState().setValue(new BaseViewState.RequestFailed(LibRequestFailBeanExtendKt.getFailedContentList(xhNetException.getFailBean())));
    }

    public static final void showProgress(LibBaseViewModel libBaseViewModel, String... strArr) {
        Intrinsics.checkNotNullParameter(libBaseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(strArr, "args");
        libBaseViewModel.getBaseViewState().setValue(new BaseViewState.ShowProgress(ArraysKt.toList(strArr)));
    }

    public static final void toast(LibBaseViewModel libBaseViewModel, String str) {
        Intrinsics.checkNotNullParameter(libBaseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(str, "msg");
        libBaseViewModel.getBaseViewState().setValue(new BaseViewState.Toast(str));
    }
}
