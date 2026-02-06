package com.xuehai.launcher.home.zhizi;

import android.app.Application;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.signature.StringSignature;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.common.util.BatteryStatus;
import com.xuehai.launcher.component.glide.GlideCircleTransform;
import com.xuehai.launcher.component.receiver.BatteryReceiver;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.LooperTask;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.platform.R;
import com.xuehai.provider.utils.CPVDAvatar;
import com.zaze.utils.date.DateUtil;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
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

@Metadata(d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0018\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010$\u001a\u00020%J\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010'J\b\u0010(\u001a\u00020%H\u0014J\u0006\u0010)\u001a\u00020%R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR#\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014¨\u0006*"}, d2 = {"Lcom/xuehai/launcher/home/zhizi/ZhiZiHomeTopViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "avatarPath", "", "getAvatarPath", "()Ljava/lang/String;", "setAvatarPath", "(Ljava/lang/String;)V", "batteryStatus", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Pair;", "", "getBatteryStatus", "()Lkotlinx/coroutines/flow/Flow;", "clockData", "Landroidx/lifecycle/MutableLiveData;", "getClockData", "()Landroidx/lifecycle/MutableLiveData;", "dateTimeData", "getDateTimeData", "dateTimeTask", "com/xuehai/launcher/home/zhizi/ZhiZiHomeTopViewModel$dateTimeTask$1", "Lcom/xuehai/launcher/home/zhizi/ZhiZiHomeTopViewModel$dateTimeTask$1;", "messageRedCount", "Landroidx/lifecycle/LiveData;", "getMessageRedCount", "()Landroidx/lifecycle/LiveData;", "netStatusRes", "getNetStatusRes", "platformEdition", "getPlatformEdition", "userInfoData", "getUserInfoData", "load", "", "loadAvatar", "Lcom/bumptech/glide/DrawableRequestBuilder;", "onCleared", "onResume", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ZhiZiHomeTopViewModel extends AbsAndroidViewModel {
    private String avatarPath;
    private final Flow<Pair<String, Integer>> batteryStatus;
    private final MutableLiveData<String> clockData;
    private final MutableLiveData<String> dateTimeData;
    private final ZhiZiHomeTopViewModel$dateTimeTask$1 dateTimeTask;
    private final LiveData<Integer> messageRedCount;
    private final LiveData<Integer> netStatusRes;
    private final MutableLiveData<String> platformEdition;
    private final MutableLiveData<String> userInfoData;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.zhizi.ZhiZiHomeTopViewModel$load$1", f = "ZhiZiHomeTopViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ZhiZiHomeTopViewModel.this.new AnonymousClass1(continuation);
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
            Account accountReloadAccountInfo = SessionData.reloadAccountInfo();
            LiveDataExtKt.set(ZhiZiHomeTopViewModel.this.getUserInfoData(), accountReloadAccountInfo.getUISchoolName() + " · " + SessionData.getUserTypeName() + " · " + accountReloadAccountInfo.getUserName());
            LiveDataExtKt.set(ZhiZiHomeTopViewModel.this.getPlatformEdition(), accountReloadAccountInfo.getPlatformEdition());
            NetworkUtil.INSTANCE.refreshNetwork(ZhiZiHomeTopViewModel.this.getApplication(), true);
            return Unit.INSTANCE;
        }
    }

    public ZhiZiHomeTopViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.userInfoData = new MutableLiveData<>();
        this.platformEdition = new MutableLiveData<>();
        this.clockData = new MutableLiveData<>();
        this.dateTimeData = new MutableLiveData<>();
        final Flow<NetworkType> networkType = NetworkUtil.INSTANCE.getNetworkType();
        this.netStatusRes = FlowLiveDataConversions.asLiveData$default(new Flow<Integer>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.home.zhizi.ZhiZiHomeTopViewModel$special$$inlined$map$1$2", f = "ZhiZiHomeTopViewModel.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        NetworkType networkType = (NetworkType) obj;
                        if (networkType.isDisable()) {
                            i = R.drawable.ic_network_break;
                        } else if (networkType instanceof NetworkType.Wifi) {
                            i = R.drawable.ic_network_wifi;
                        } else if (networkType instanceof NetworkType.Mobile) {
                            i = R.drawable.ic_network_phone;
                        } else {
                            if (!(networkType instanceof NetworkType.Null)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i = R.drawable.ic_network_break;
                        }
                        Integer numBoxInt = Boxing.boxInt(i);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(numBoxInt, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super Integer> flowCollector, Continuation continuation) {
                Object objCollect = networkType.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, (CoroutineContext) null, 0L, 3, (Object) null);
        final Flow<BatteryStatus> batteryStatus = BatteryReceiver.INSTANCE.getBatteryStatus();
        this.batteryStatus = (Flow) new Flow<Pair<? extends String, ? extends Integer>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.home.zhizi.ZhiZiHomeTopViewModel$special$$inlined$map$2$2", f = "ZhiZiHomeTopViewModel.kt", i = {}, l = {240}, m = "emit", n = {}, s = {})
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
                        int i2 = batteryStatus.isCharging() ? R.drawable.ic_battery_charging_zhizi : percent > 50 ? R.drawable.ic_battery_more_zhizi : percent > 20 ? R.drawable.ic_battery_normal_zhizi : R.drawable.ic_battery_less_zhizi;
                        StringBuilder sb = new StringBuilder();
                        sb.append(percent);
                        sb.append('%');
                        Pair pair = new Pair(sb.toString(), Boxing.boxInt(i2));
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(pair, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super Pair<? extends String, ? extends Integer>> flowCollector, Continuation continuation) {
                Object objCollect = batteryStatus.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        this.messageRedCount = FlowLiveDataConversions.asLiveData$default(ModelFactory.getMessageModel().getMessageRedCount(), (CoroutineContext) null, 0L, 3, (Object) null);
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
                long jCurrentTimeMillis = System.currentTimeMillis();
                LiveDataExtKt.set(this.this$0.getClockData(), DateUtil.timeMillisToString$default(jCurrentTimeMillis, "HH:mm", null, 4, null));
                LiveDataExtKt.set(this.this$0.getDateTimeData(), DateUtil.timeMillisToString$default(jCurrentTimeMillis, "MM月dd日", null, 4, null) + ' ' + DateUtil.getWeek(jCurrentTimeMillis).getCn_s());
            }
        };
    }

    public final String getAvatarPath() {
        return this.avatarPath;
    }

    public final Flow<Pair<String, Integer>> getBatteryStatus() {
        return this.batteryStatus;
    }

    public final MutableLiveData<String> getClockData() {
        return this.clockData;
    }

    public final MutableLiveData<String> getDateTimeData() {
        return this.dateTimeData;
    }

    public final LiveData<Integer> getMessageRedCount() {
        return this.messageRedCount;
    }

    public final LiveData<Integer> getNetStatusRes() {
        return this.netStatusRes;
    }

    public final MutableLiveData<String> getPlatformEdition() {
        return this.platformEdition;
    }

    public final MutableLiveData<String> getUserInfoData() {
        return this.userInfoData;
    }

    public final void load() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getIoDispatcher(), null, new AnonymousClass1(null), 2, null);
    }

    public final DrawableRequestBuilder<String> loadAvatar() {
        Application application = getApplication();
        Account account = SessionData.getAccount();
        if (Intrinsics.areEqual(this.avatarPath, account.getAvatarPath())) {
            return null;
        }
        this.avatarPath = account.getAvatarPath();
        Application application2 = application;
        return Glide.with(application2).load(account.getAvatarPath()).diskCacheStrategy(DiskCacheStrategy.ALL).signature((Key) new StringSignature(account.getAvatarMd5())).bitmapTransform(new GlideCircleTransform(application2)).placeholder(CPVDAvatar.getPlaceholderAvatar()).dontAnimate().error(SessionData.isStudent() ? CPVDAvatar.getTextAvatarDrawable(application2) : ContextCompat.getDrawable(application2, CPVDAvatar.getErrorAvatar()));
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        TaskPlugins.removeLooperTask(this.dateTimeTask);
    }

    public final void onResume() {
        TaskPlugins.addLooperTask(this.dateTimeTask);
    }

    public final void setAvatarPath(String str) {
        this.avatarPath = str;
    }
}
