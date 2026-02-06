package com.xuehai.launcher.user.login;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.data.entity.CheckDeviceRequest;
import com.xuehai.launcher.common.data.entity.CheckDeviceResponse;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.SystemModel;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001#B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u00020 H\u0004J\u0006\u0010\"\u001a\u00020 R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00180\u00180\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/user/login/StuLoginViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_checkDeviceResponse", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/xuehai/launcher/common/data/entity/CheckDeviceResponse;", "_showQRScanner", "Landroidx/lifecycle/MutableLiveData;", "", "get_showQRScanner", "()Landroidx/lifecycle/MutableLiveData;", "checkDeviceResponse", "Lkotlinx/coroutines/flow/Flow;", "getCheckDeviceResponse", "()Lkotlinx/coroutines/flow/Flow;", "lastRefreshTime", "", "getLastRefreshTime", "()J", "setLastRefreshTime", "(J)V", "refreshStatus", "Lcom/xuehai/launcher/user/login/StuLoginViewModel$RefreshStatus;", "kotlin.jvm.PlatformType", "getRefreshStatus", "showQRScanner", "Landroidx/lifecycle/LiveData;", "getShowQRScanner", "()Landroidx/lifecycle/LiveData;", "doCheckDeviceIsValid", "", "reqScanAbility", "syncLoginModes", "RefreshStatus", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class StuLoginViewModel extends AbsAndroidViewModel {
    private final MutableSharedFlow<CheckDeviceResponse> _checkDeviceResponse;
    private final MutableLiveData<Boolean> _showQRScanner;
    private final Flow<CheckDeviceResponse> checkDeviceResponse;
    private long lastRefreshTime;
    private final MutableLiveData<RefreshStatus> refreshStatus;
    private final LiveData<Boolean> showQRScanner;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/user/login/StuLoginViewModel$RefreshStatus;", "", "(Ljava/lang/String;I)V", "NOT_SET", "Loading", "Succeed", "Failed", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public enum RefreshStatus {
        NOT_SET,
        Loading,
        Succeed,
        Failed
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.StuLoginViewModel$doCheckDeviceIsValid$1", f = "StuLoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StuLoginViewModel.this.new AnonymousClass1(continuation);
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
            StuLoginViewModel.this.reqScanAbility();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.StuLoginViewModel$syncLoginModes$2", f = "StuLoginViewModel.kt", i = {}, l = {74, 77}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StuLoginViewModel.this.new AnonymousClass2(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MyLog.d("[Lc]::Login", "更新登录模式 " + StuLoginViewModel.this.getRefreshStatus().getValue());
                if (TextUtils.isEmpty(XhApplication.getInstance().getDeviceId())) {
                    this.label = 1;
                    if (DelayKt.delay(200L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
            SystemModel systemModel = ModelFactory.getSystemModel();
            String deviceId = XhApplication.getInstance().getDeviceId();
            Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
            Flow<CheckDeviceResponse> flowCheckDevice = systemModel.checkDevice(new CheckDeviceRequest(deviceId, null, false, null, Boxing.boxBoolean(true), 14, null));
            final StuLoginViewModel stuLoginViewModel = StuLoginViewModel.this;
            this.label = 2;
            if (HttpRequestExtKt.doRequest(flowCheckDevice, new Function1<FlowRequestBuilder<CheckDeviceResponse>, Unit>() {

                @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/common/data/entity/CheckDeviceResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.login.StuLoginViewModel$syncLoginModes$2$1$1", f = "StuLoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class C01581 extends SuspendLambda implements Function2<FlowCollector<? super CheckDeviceResponse>, Continuation<? super Unit>, Object> {
                    int label;

                    C01581(Continuation<? super C01581> continuation) {
                        super(2, continuation);
                    }

                    @Override
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C01581(continuation);
                    }

                    @Override
                    public final Object invoke(FlowCollector<? super CheckDeviceResponse> flowCollector, Continuation<? super Unit> continuation) {
                        return ((C01581) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                }

                @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/common/data/entity/CheckDeviceResponse;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.login.StuLoginViewModel$syncLoginModes$2$1$2", f = "StuLoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class C01592 extends SuspendLambda implements Function3<FlowCollector<? super CheckDeviceResponse>, Throwable, Continuation<? super Unit>, Object> {
                    Object L$0;
                    int label;
                    final StuLoginViewModel this$0;

                    C01592(StuLoginViewModel stuLoginViewModel, Continuation<? super C01592> continuation) {
                        super(3, continuation);
                        this.this$0 = stuLoginViewModel;
                    }

                    @Override
                    public final Object invoke(FlowCollector<? super CheckDeviceResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                        C01592 c01592 = new C01592(this.this$0, continuation);
                        c01592.L$0 = th;
                        return c01592.invokeSuspend(Unit.INSTANCE);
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
                            LiveDataExtKt.set(this.this$0.getTipDialog(), DialogProvider.Builder.positive$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), message, 0, 2, null), "确定", null, 2, null));
                        }
                        LiveDataExtKt.set(this.this$0.getRefreshStatus(), RefreshStatus.Failed);
                        return Unit.INSTANCE;
                    }
                }

                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xuehai/launcher/common/data/entity/CheckDeviceResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.login.StuLoginViewModel$syncLoginModes$2$1$3", f = "StuLoginViewModel.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass3 extends SuspendLambda implements Function2<CheckDeviceResponse, Continuation<? super Unit>, Object> {
                    Object L$0;
                    int label;
                    final StuLoginViewModel this$0;

                    AnonymousClass3(StuLoginViewModel stuLoginViewModel, Continuation<? super AnonymousClass3> continuation) {
                        super(2, continuation);
                        this.this$0 = stuLoginViewModel;
                    }

                    @Override
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
                        anonymousClass3.L$0 = obj;
                        return anonymousClass3;
                    }

                    @Override
                    public final Object invoke(CheckDeviceResponse checkDeviceResponse, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass3) create(checkDeviceResponse, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            CheckDeviceResponse checkDeviceResponse = (CheckDeviceResponse) this.L$0;
                            if (checkDeviceResponse != null) {
                                MutableSharedFlow mutableSharedFlow = this.this$0._checkDeviceResponse;
                                this.L$0 = checkDeviceResponse;
                                this.label = 1;
                                if (mutableSharedFlow.emit(checkDeviceResponse, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        LiveDataExtKt.set(this.this$0.getRefreshStatus(), RefreshStatus.Succeed);
                        return Unit.INSTANCE;
                    }
                }

                {
                    super(1);
                }

                @Override
                public Unit invoke(FlowRequestBuilder<CheckDeviceResponse> flowRequestBuilder) {
                    invoke2(flowRequestBuilder);
                    return Unit.INSTANCE;
                }

                public final void invoke2(FlowRequestBuilder<CheckDeviceResponse> flowRequestBuilder) {
                    Intrinsics.checkNotNullParameter(flowRequestBuilder, "$this$doRequest");
                    flowRequestBuilder.onStart(new C01581(null));
                    flowRequestBuilder.onError(new C01592(stuLoginViewModel, null));
                    flowRequestBuilder.onSuccess(new AnonymousClass3(stuLoginViewModel, null));
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public StuLoginViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._showQRScanner = mutableLiveData;
        this.showQRScanner = mutableLiveData;
        this.refreshStatus = new MutableLiveData<>(RefreshStatus.NOT_SET);
        MutableSharedFlow<CheckDeviceResponse> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        this._checkDeviceResponse = mutableSharedFlowMutableSharedFlow$default;
        this.checkDeviceResponse = mutableSharedFlowMutableSharedFlow$default;
    }

    public final void doCheckDeviceIsValid() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final Flow<CheckDeviceResponse> getCheckDeviceResponse() {
        return this.checkDeviceResponse;
    }

    public final long getLastRefreshTime() {
        return this.lastRefreshTime;
    }

    public final MutableLiveData<RefreshStatus> getRefreshStatus() {
        return this.refreshStatus;
    }

    public final LiveData<Boolean> getShowQRScanner() {
        return this.showQRScanner;
    }

    protected final MutableLiveData<Boolean> get_showQRScanner() {
        return this._showQRScanner;
    }

    protected final void reqScanAbility() {
        ModelFactory.getSystemModel().reqScanAbility().subscribe(new MyObserver<Boolean>(getCompositeDisposable()) {
            @Override
            public void onNext(Object obj) {
                onNext(((Boolean) obj).booleanValue());
            }

            public void onNext(boolean result) {
                super.onNext((AnonymousClass1) Boolean.valueOf(result));
                StuLoginViewModel.this.get_showQRScanner().postValue(Boolean.valueOf(result));
            }
        });
    }

    public final void setLastRefreshTime(long j) {
        this.lastRefreshTime = j;
    }

    public final void syncLoginModes() {
        if (System.currentTimeMillis() - this.lastRefreshTime < 60000) {
            return;
        }
        synchronized (this) {
            if (this.refreshStatus.getValue() == RefreshStatus.Loading) {
                return;
            }
            this.refreshStatus.setValue(RefreshStatus.Loading);
            this.lastRefreshTime = System.currentTimeMillis();
            Unit unit = Unit.INSTANCE;
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getIoDispatcher(), null, new AnonymousClass2(null), 2, null);
        }
    }
}
