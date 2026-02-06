package com.xuehai.launcher.home;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.common.util.BatteryStatus;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.receiver.BatteryReceiver;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.xuehai.launcher.data.util.ZOptional;
import com.xuehai.launcher.data.util.app.SpecialApp;
import com.xuehai.launcher.data.util.plugins.LooperTask;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.home.HomeViewData;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.user.utils.LogoWidget;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0010\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u001fH\u0014J\u0006\u0010\"\u001a\u00020\u001fJ\b\u0010#\u001a\u00020\u001fH\u0002J\u0006\u0010$\u001a\u00020\u001fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000e¨\u0006%"}, d2 = {"Lcom/xuehai/launcher/home/HomeTopViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "batteryStatus", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/home/HomeViewData$Battery;", "getBatteryStatus", "()Lkotlinx/coroutines/flow/Flow;", "clockTime", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/xuehai/launcher/home/HomeViewData$ClockTime;", "getClockTime", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "dateTimeTask", "com/xuehai/launcher/home/HomeTopViewModel$dateTimeTask$1", "Lcom/xuehai/launcher/home/HomeTopViewModel$dateTimeTask$1;", "logo", "Landroid/graphics/Bitmap;", "getLogo", "messageCount", "", "getMessageCount", "networkState", "Lcom/xuehai/launcher/home/HomeViewData$Network;", "getNetworkState", "userInfo", "Lcom/xuehai/launcher/home/HomeViewData$UserInfo;", "getUserInfo", "load", "", "loadLogo", "onCleared", "onResume", "openWifi", "selectWifi", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HomeTopViewModel extends AbsAndroidViewModel {
    private final Flow<HomeViewData.Battery> batteryStatus;
    private final MutableSharedFlow<HomeViewData.ClockTime> clockTime;
    private final HomeTopViewModel$dateTimeTask$1 dateTimeTask;
    private final MutableSharedFlow<Bitmap> logo;
    private final MutableSharedFlow<Integer> messageCount;
    private final Flow<HomeViewData.Network> networkState;
    private final MutableSharedFlow<HomeViewData.UserInfo> userInfo;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeTopViewModel$load$1", f = "HomeTopViewModel.kt", i = {}, l = {140, 149}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeTopViewModel.this.new AnonymousClass1(continuation);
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
                Account accountReloadAccountInfo = SessionData.reloadAccountInfo();
                MutableSharedFlow<HomeViewData.UserInfo> userInfo = HomeTopViewModel.this.getUserInfo();
                String userName = accountReloadAccountInfo.getUserName();
                Intrinsics.checkNotNullExpressionValue(userName, "account.userName");
                int userType = accountReloadAccountInfo.getUserType();
                String uISchoolName = accountReloadAccountInfo.getUISchoolName();
                Intrinsics.checkNotNullExpressionValue(uISchoolName, "account.uiSchoolName");
                String platformEdition = accountReloadAccountInfo.getPlatformEdition();
                Intrinsics.checkNotNullExpressionValue(platformEdition, "account.platformEdition");
                this.label = 1;
                if (userInfo.emit(new HomeViewData.UserInfo(userName, userType, uISchoolName, platformEdition), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    throw new KotlinNothingValueException();
                }
                ResultKt.throwOnFailure(obj);
            }
            SharedFlow<Integer> messageRedCount = ModelFactory.getMessageModel().getMessageRedCount();
            final HomeTopViewModel homeTopViewModel = HomeTopViewModel.this;
            this.label = 2;
            if (messageRedCount.collect(new FlowCollector() {
                public final Object emit(int i2, Continuation<? super Unit> continuation) {
                    Object objEmit = homeTopViewModel.getMessageCount().emit(Boxing.boxInt(i2), continuation);
                    return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                }

                @Override
                public Object emit(Object obj2, Continuation continuation) {
                    return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw new KotlinNothingValueException();
        }
    }

    public HomeTopViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.userInfo = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.logo = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.clockTime = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.messageCount = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        final Flow<BatteryStatus> batteryStatus = BatteryReceiver.INSTANCE.getBatteryStatus();
        this.batteryStatus = new Flow<HomeViewData.Battery>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.home.HomeTopViewModel$special$$inlined$map$1$2", f = "HomeTopViewModel.kt", i = {}, l = {250}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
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
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        BatteryStatus batteryStatus = (BatteryStatus) obj;
                        int percent = batteryStatus.getPercent();
                        int i2 = batteryStatus.isCharging() ? percent <= 20 ? R.drawable.ic_battery_lesscharging : R.drawable.ic_battery_charging : percent > 50 ? R.drawable.ic_battery_more : percent > 20 ? R.drawable.ic_battery_normal : R.drawable.ic_battery_less;
                        StringBuilder sb = new StringBuilder();
                        sb.append(percent);
                        sb.append('%');
                        HomeViewData.Battery battery = new HomeViewData.Battery(sb.toString(), i2);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(battery, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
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
            public Object collect(FlowCollector<? super HomeViewData.Battery> flowCollector, Continuation continuation) {
                Object objCollect = batteryStatus.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        final Flow<NetworkType> networkType = NetworkUtil.INSTANCE.getNetworkType();
        this.networkState = new Flow<HomeViewData.Network>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.home.HomeTopViewModel$special$$inlined$map$2$2", f = "HomeTopViewModel.kt", i = {}, l = {247}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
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
                    AnonymousClass1 anonymousClass1;
                    int i;
                    int i2;
                    int i3;
                    int i4;
                    HomeViewData.Network network;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i5 = anonymousClass1.label;
                    if (i5 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        NetworkType networkType = (NetworkType) obj;
                        int i6 = -1;
                        if (networkType.isDisable() || !networkType.getAuthState()) {
                            i = R.drawable.ic_network_break;
                            i2 = R.color.white;
                            i3 = R.color.red;
                        } else {
                            if (networkType instanceof NetworkType.Wifi) {
                                i = R.drawable.ic_network_wifi;
                            } else if (networkType instanceof NetworkType.Mobile) {
                                i = R.drawable.ic_network_phone;
                            } else {
                                if (!(networkType instanceof NetworkType.Null)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                i = R.drawable.ic_network_break;
                                i2 = R.color.white;
                                i3 = R.color.red;
                            }
                            i4 = -1;
                            network = new HomeViewData.Network(networkType, i, i6, i4);
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(network, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        int i7 = i3;
                        i4 = i2;
                        i6 = i7;
                        network = new HomeViewData.Network(networkType, i, i6, i4);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(network, anonymousClass1) == coroutine_suspended) {
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super HomeViewData.Network> flowCollector, Continuation continuation) {
                Object objCollect = networkType.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        this.dateTimeTask = new LooperTask() {
            @Override
            protected long calculateNextDelay() {
                return 60000 - (System.currentTimeMillis() % 60000);
            }

            @Override
            protected long initialDelay() {
                return 0L;
            }

            @Override
            public void run() {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.this$0), null, null, new HomeTopViewModel$dateTimeTask$1$run$1(this.this$0, null), 3, null);
            }
        };
    }

    private static final void m1005load$lambda2(JSONObject jSONObject) {
        MyLog.d("[Lc]::MDM", "智通云配置变更，重新远程配置MDM规则");
        ModelFactory.getMdmModel().runConfigurableMdmRules();
    }

    private static final void m1006load$lambda3(HomeTopViewModel homeTopViewModel) {
        Intrinsics.checkNotNullParameter(homeTopViewModel, "this$0");
        homeTopViewModel.loadLogo();
    }

    private final void loadLogo() {
        LogoWidget.INSTANCE.loadLogo(getApplication(), R.drawable.zty_logo).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return HomeTopViewModel.m1007loadLogo$lambda4(this.f$0, (ZOptional) obj);
            }
        }).subscribe(new MyObserver(getCompositeDisposable()));
    }

    private static final Job m1007loadLogo$lambda4(HomeTopViewModel homeTopViewModel, ZOptional zOptional) {
        Intrinsics.checkNotNullParameter(homeTopViewModel, "this$0");
        Intrinsics.checkNotNullParameter(zOptional, "it");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(homeTopViewModel), null, null, new HomeTopViewModel$loadLogo$1$1(homeTopViewModel, zOptional, null), 3, null);
    }

    private final void openWifi() {
        SpecialApp.INSTANCE.startConnectWifi(getApplication(), new Function1<String, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                HomeTopViewModel.this.showProgress(str);
            }
        }, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                AbsViewModel.hideProgress$default(HomeTopViewModel.this, 0L, 1, null);
            }
        });
    }

    public final Flow<HomeViewData.Battery> getBatteryStatus() {
        return this.batteryStatus;
    }

    public final MutableSharedFlow<HomeViewData.ClockTime> getClockTime() {
        return this.clockTime;
    }

    public final MutableSharedFlow<Bitmap> getLogo() {
        return this.logo;
    }

    public final MutableSharedFlow<Integer> getMessageCount() {
        return this.messageCount;
    }

    public final Flow<HomeViewData.Network> getNetworkState() {
        return this.networkState;
    }

    public final MutableSharedFlow<HomeViewData.UserInfo> getUserInfo() {
        return this.userInfo;
    }

    public final void load() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getIoDispatcher(), null, new AnonymousClass1(null), 2, null);
        ModelFactory.getResourceUpdateModel().reqConfig(SessionData.getSchoolId()).doOnNext(new Consumer() {
            @Override
            public final void accept(Object obj) {
                HomeTopViewModel.m1005load$lambda2((JSONObject) obj);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                HomeTopViewModel.m1006load$lambda3(this.f$0);
            }
        }).subscribe(new MyObserver(getCompositeDisposable()));
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        TaskPlugins.removeLooperTask(this.dateTimeTask);
    }

    public final void onResume() {
        TaskPlugins.addLooperTask(this.dateTimeTask);
    }

    public final void selectWifi() {
        NetworkType networkType = SessionData.INSTANCE.getNetworkType();
        if (networkType.isDisable()) {
            openWifi();
        } else if (networkType.getIsAvailable() && networkType.getAuthState()) {
            openWifi();
        } else {
            SpecialApp.authenticationNetwork(getApplication());
        }
    }
}
