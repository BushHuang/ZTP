package com.xuehai.launcher.user.countdown;

import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.event.EventObject;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.CountDown;
import com.xuehai.launcher.data.CountDownConfig;
import com.xuehai.launcher.ext.FlowRequestBuilder;
import com.xuehai.launcher.ext.HttpRequestExtKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00040\n¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/user/countdown/CountDownViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "()V", "requestSwitchCountDown", "", "id", "", "enabled", "", "result", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CountDownViewModel extends AbsViewModel {

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.countdown.CountDownViewModel$requestSwitchCountDown$1", f = "CountDownViewModel.kt", i = {}, l = {25, 25}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final boolean $enabled;
        final long $id;
        final Function1<Boolean, Unit> $result;
        int label;
        final CountDownViewModel this$0;

        AnonymousClass1(long j, boolean z, CountDownViewModel countDownViewModel, Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = j;
            this.$enabled = z;
            this.this$0 = countDownViewModel;
            this.$result = function1;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$id, this.$enabled, this.this$0, this.$result, continuation);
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
                obj = ModelFactory.getUserModel().switchCountdownStatus(this.$id, this.$enabled, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            final CountDownViewModel countDownViewModel = this.this$0;
            final Function1<Boolean, Unit> function1 = this.$result;
            this.label = 2;
            if (HttpRequestExtKt.doRequest((Flow) obj, new Function1<FlowRequestBuilder<CountDown>, Unit>() {

                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xuehai/launcher/data/CountDown;"}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.countdown.CountDownViewModel$requestSwitchCountDown$1$1$1", f = "CountDownViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class C01521 extends SuspendLambda implements Function2<CountDown, Continuation<? super Unit>, Object> {
                    final Function1<Boolean, Unit> $result;
                    Object L$0;
                    int label;
                    final CountDownViewModel this$0;

                    C01521(CountDownViewModel countDownViewModel, Function1<? super Boolean, Unit> function1, Continuation<? super C01521> continuation) {
                        super(2, continuation);
                        this.this$0 = countDownViewModel;
                        this.$result = function1;
                    }

                    @Override
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C01521 c01521 = new C01521(this.this$0, this.$result, continuation);
                        c01521.L$0 = obj;
                        return c01521;
                    }

                    @Override
                    public final Object invoke(CountDown countDown, Continuation<? super Unit> continuation) {
                        return ((C01521) create(countDown, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        CountDown countDown = (CountDown) this.L$0;
                        if (countDown == null || !countDown.isEnabled()) {
                            this.this$0.toastMessage("学校已关闭倒计时");
                        }
                        this.$result.invoke(Boxing.boxBoolean(countDown != null && countDown.isPersonalSwitchEnabled()));
                        CountDownConfig.getInstance().saveCountDown(countDown);
                        EventBus.getDefault().post(EventObject.CountDownSwitchEvent.INSTANCE);
                        return Unit.INSTANCE;
                    }
                }

                @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/data/CountDown;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.countdown.CountDownViewModel$requestSwitchCountDown$1$1$2", f = "CountDownViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super CountDown>, Throwable, Continuation<? super Unit>, Object> {
                    Object L$0;
                    int label;
                    final CountDownViewModel this$0;

                    AnonymousClass2(CountDownViewModel countDownViewModel, Continuation<? super AnonymousClass2> continuation) {
                        super(3, continuation);
                        this.this$0 = countDownViewModel;
                    }

                    @Override
                    public final Object invoke(FlowCollector<? super CountDown> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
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
                        String message = ((Throwable) this.L$0).getMessage();
                        if (message != null) {
                            this.this$0.toastMessage(message);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/data/CountDown;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.countdown.CountDownViewModel$requestSwitchCountDown$1$1$3", f = "CountDownViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super CountDown>, Throwable, Continuation<? super Unit>, Object> {
                    int label;
                    final CountDownViewModel this$0;

                    AnonymousClass3(CountDownViewModel countDownViewModel, Continuation<? super AnonymousClass3> continuation) {
                        super(3, continuation);
                        this.this$0 = countDownViewModel;
                    }

                    @Override
                    public final Object invoke(FlowCollector<? super CountDown> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                        return new AnonymousClass3(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        AbsViewModel.hideProgress$default(this.this$0, 0L, 1, null);
                        return Unit.INSTANCE;
                    }
                }

                {
                    super(1);
                }

                @Override
                public Unit invoke(FlowRequestBuilder<CountDown> flowRequestBuilder) {
                    invoke2(flowRequestBuilder);
                    return Unit.INSTANCE;
                }

                public final void invoke2(FlowRequestBuilder<CountDown> flowRequestBuilder) {
                    Intrinsics.checkNotNullParameter(flowRequestBuilder, "$this$doRequest");
                    flowRequestBuilder.onSuccess(new C01521(countDownViewModel, function1, null));
                    flowRequestBuilder.onError(new AnonymousClass2(countDownViewModel, null));
                    flowRequestBuilder.onComplete(new AnonymousClass3(countDownViewModel, null));
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public final void requestSwitchCountDown(long id, boolean enabled, Function1<? super Boolean, Unit> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        showProgress("加载中...");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(id, enabled, this, result, null), 3, null);
    }
}
