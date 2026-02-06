package com.xuehai.launcher.home;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.constants.UserType;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.home.HomeViewData;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.platform.databinding.HomeTopFragBinding;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.theme.widgets.TintImageView;
import com.xuehai.launcher.theme.widgets.TintTextView;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/home/HomeTopFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "batteryStatusJob", "Lkotlinx/coroutines/Job;", "clockTimeJob", "logoJob", "messageCountJob", "networkStateJob", "topViewModel", "Lcom/xuehai/launcher/home/HomeTopViewModel;", "getTopViewModel", "()Lcom/xuehai/launcher/home/HomeTopViewModel;", "topViewModel$delegate", "Lkotlin/Lazy;", "userInfoJob", "viewModel", "Lcom/xuehai/launcher/home/HomeViewModel;", "getViewModel", "()Lcom/xuehai/launcher/home/HomeViewModel;", "viewModel$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HomeTopFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Job batteryStatusJob;
    private Job clockTimeJob;
    private Job logoJob;
    private Job messageCountJob;
    private Job networkStateJob;

    private final Lazy topViewModel;
    private Job userInfoJob;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeTopFragment$onCreateView$11", f = "HomeTopFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass11(Continuation<? super AnonymousClass11> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeTopFragment.this.new AnonymousClass11(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass11) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HomeTopFragment.this.getTopViewModel().load();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeTopFragment$onCreateView$3", f = "HomeTopFragment.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final HomeTopFragBinding $dataBinding;
        int label;

        AnonymousClass3(HomeTopFragBinding homeTopFragBinding, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$dataBinding = homeTopFragBinding;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeTopFragment.this.new AnonymousClass3(this.$dataBinding, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<HomeViewData.UserInfo> userInfo = HomeTopFragment.this.getTopViewModel().getUserInfo();
                final HomeTopFragBinding homeTopFragBinding = this.$dataBinding;
                this.label = 1;
                if (userInfo.collect(new FlowCollector() {
                    public final Object emit(HomeViewData.UserInfo userInfo2, Continuation<? super Unit> continuation) {
                        TintTextView tintTextView = homeTopFragBinding.homeUserInfoTv;
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str = String.format(userInfo2.getSchoolName() + " · " + UserType.getUserTypeName(userInfo2.getUserType()) + " · " + userInfo2.getUsername(), Arrays.copyOf(new Object[0], 0));
                        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                        tintTextView.setText(str);
                        String platformEdition = userInfo2.getPlatformEdition();
                        if (platformEdition.length() == 0) {
                            homeTopFragBinding.homePlatformEditionTv.setVisibility(8);
                        } else {
                            homeTopFragBinding.homePlatformEditionTv.setVisibility(0);
                            homeTopFragBinding.homePlatformEditionTv.setText(platformEdition);
                        }
                        homeTopFragBinding.homePlatformEditionTv.setVisibility(8);
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((HomeViewData.UserInfo) obj2, (Continuation<? super Unit>) continuation);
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
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeTopFragment$onCreateView$4", f = "HomeTopFragment.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final HomeTopFragBinding $dataBinding;
        int label;

        AnonymousClass4(HomeTopFragBinding homeTopFragBinding, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$dataBinding = homeTopFragBinding;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeTopFragment.this.new AnonymousClass4(this.$dataBinding, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<Bitmap> logo = HomeTopFragment.this.getTopViewModel().getLogo();
                final HomeTopFragBinding homeTopFragBinding = this.$dataBinding;
                this.label = 1;
                if (logo.collect(new FlowCollector() {
                    public final Object emit(Bitmap bitmap, Continuation<? super Unit> continuation) {
                        homeTopFragBinding.homeLogoIv.setImageBitmap(bitmap);
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((Bitmap) obj2, (Continuation<? super Unit>) continuation);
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
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeTopFragment$onCreateView$5", f = "HomeTopFragment.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final HomeTopFragBinding $dataBinding;
        int label;

        AnonymousClass5(HomeTopFragBinding homeTopFragBinding, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$dataBinding = homeTopFragBinding;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeTopFragment.this.new AnonymousClass5(this.$dataBinding, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<HomeViewData.ClockTime> clockTime = HomeTopFragment.this.getTopViewModel().getClockTime();
                final HomeTopFragBinding homeTopFragBinding = this.$dataBinding;
                this.label = 1;
                if (clockTime.collect(new FlowCollector() {
                    public final Object emit(HomeViewData.ClockTime clockTime2, Continuation<? super Unit> continuation) {
                        homeTopFragBinding.homeClockTv.setText(clockTime2.getClock());
                        homeTopFragBinding.homeDateTimeTv.setText(clockTime2.getDay());
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((HomeViewData.ClockTime) obj2, (Continuation<? super Unit>) continuation);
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
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeTopFragment$onCreateView$6", f = "HomeTopFragment.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final HomeTopFragBinding $dataBinding;
        int label;

        AnonymousClass6(HomeTopFragBinding homeTopFragBinding, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$dataBinding = homeTopFragBinding;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeTopFragment.this.new AnonymousClass6(this.$dataBinding, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<Integer> messageCount = HomeTopFragment.this.getTopViewModel().getMessageCount();
                final HomeTopFragBinding homeTopFragBinding = this.$dataBinding;
                this.label = 1;
                if (messageCount.collect(new FlowCollector() {
                    public final Object emit(int i2, Continuation<? super Unit> continuation) {
                        if (i2 <= 0) {
                            homeTopFragBinding.homeRedPoint.setVisibility(8);
                        } else {
                            homeTopFragBinding.homeRedPoint.setVisibility(0);
                        }
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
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
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeTopFragment$onCreateView$7", f = "HomeTopFragment.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final HomeTopFragBinding $dataBinding;
        int label;

        AnonymousClass7(HomeTopFragBinding homeTopFragBinding, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$dataBinding = homeTopFragBinding;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeTopFragment.this.new AnonymousClass7(this.$dataBinding, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<HomeViewData.Battery> batteryStatus = HomeTopFragment.this.getTopViewModel().getBatteryStatus();
                final HomeTopFragBinding homeTopFragBinding = this.$dataBinding;
                this.label = 1;
                if (batteryStatus.collect(new FlowCollector() {
                    public final Object emit(HomeViewData.Battery battery, Continuation<? super Unit> continuation) {
                        homeTopFragBinding.homeBatteryPercentTv.setText(battery.getPercent());
                        homeTopFragBinding.homeBatteryStatusIv.setImageResource(battery.getIconRes());
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((HomeViewData.Battery) obj2, (Continuation<? super Unit>) continuation);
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeTopFragment$onCreateView$8", f = "HomeTopFragment.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final HomeTopFragBinding $dataBinding;
        int label;

        AnonymousClass8(HomeTopFragBinding homeTopFragBinding, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.$dataBinding = homeTopFragBinding;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeTopFragment.this.new AnonymousClass8(this.$dataBinding, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<HomeViewData.Network> networkState = HomeTopFragment.this.getTopViewModel().getNetworkState();
                final HomeTopFragBinding homeTopFragBinding = this.$dataBinding;
                this.label = 1;
                if (networkState.collect(new FlowCollector() {
                    public final Object emit(HomeViewData.Network network, Continuation<? super Unit> continuation) {
                        homeTopFragBinding.homeNetStatusIv.setImageResource(network.getIconRes());
                        if (network.getIconTintRes() <= 0) {
                            homeTopFragBinding.homeNetStatusIv.resetImage();
                        } else {
                            homeTopFragBinding.homeNetStatusIv.setImageTintList(network.getIconTintRes());
                        }
                        if (network.getBackgroundTintRes() <= 0) {
                            homeTopFragBinding.homeNetStatusIv.resetBackground();
                        } else {
                            homeTopFragBinding.homeNetStatusIv.setBackgroundTintList(network.getBackgroundTintRes());
                        }
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((HomeViewData.Network) obj2, (Continuation<? super Unit>) continuation);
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

    public HomeTopFragment() {
        final HomeTopFragment homeTopFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return homeTopFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = FragmentExtKt.createMyViewModelLazy(homeTopFragment, function0, Reflection.getOrCreateKotlinClass(HomeViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = homeTopFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = homeTopFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
        Function0<ComponentActivity> function03 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return homeTopFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.topViewModel = FragmentExtKt.createMyViewModelLazy(homeTopFragment, function03, Reflection.getOrCreateKotlinClass(HomeTopViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = homeTopFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function04 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = homeTopFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function04);
    }

    private final HomeTopViewModel getTopViewModel() {
        return (HomeTopViewModel) this.topViewModel.getValue();
    }

    private final HomeViewModel getViewModel() {
        return (HomeViewModel) this.viewModel.getValue();
    }

    private static final void m1003onCreateView$lambda1(HomeTopFragBinding homeTopFragBinding, Integer num) {
        Intrinsics.checkNotNullParameter(homeTopFragBinding, "$dataBinding");
        int i = (num != null && num.intValue() == R.style.CustomTheme_Dark) ? R.color.home_small_icon_bg_dark : R.color.home_small_icon_bg_light;
        homeTopFragBinding.homeBatteryStatusIv.setBackgroundTintList(i);
        homeTopFragBinding.homeNetStatusIv.setBackgroundTintList(i);
        homeTopFragBinding.homePlatformEditionTv.setBackgroundTintList(i);
        homeTopFragBinding.homeDebugBtn.setBackgroundTintList(i);
    }

    private static final void m1004onCreateView$lambda2(HomeTopFragment homeTopFragment, View view) {
        Intrinsics.checkNotNullParameter(homeTopFragment, "this$0");
        Postcard.navigate$default(ZRouter.build("app/debug"), homeTopFragment.requireActivity(), 0, null, 6, null);
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final HomeTopFragBinding homeTopFragBindingInflate = HomeTopFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(homeTopFragBindingInflate, "inflate(inflater, container, false)");
        TintImageView tintImageView = homeTopFragBindingInflate.homeNetStatusIv;
        Intrinsics.checkNotNullExpressionValue(tintImageView, "dataBinding.homeNetStatusIv");
        ViewExtKt.onClick(tintImageView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                HomeTopFragment.this.getTopViewModel().selectWifi();
            }
        });
        int[] referencedIds = homeTopFragBindingInflate.homeUserInfoGroup.getReferencedIds();
        Intrinsics.checkNotNullExpressionValue(referencedIds, "dataBinding.homeUserInfoGroup.referencedIds");
        for (int i : referencedIds) {
            View viewFindViewById = homeTopFragBindingInflate.getRoot().findViewById(i);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "dataBinding.root.findViewById<View>(it)");
            ViewExtKt.onClick(viewFindViewById, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    Postcard.navigate$default(ZRouter.build("/user/center"), this.this$0.getActivity(), 0, null, 6, null);
                }
            });
        }
        Job job = this.userInfoJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        HomeTopFragment homeTopFragment = this;
        this.userInfoJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeTopFragment), null, null, new AnonymousClass3(homeTopFragBindingInflate, null), 3, null);
        Job job2 = this.logoJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.logoJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeTopFragment), null, null, new AnonymousClass4(homeTopFragBindingInflate, null), 3, null);
        Job job3 = this.clockTimeJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.clockTimeJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeTopFragment), null, null, new AnonymousClass5(homeTopFragBindingInflate, null), 3, null);
        Job job4 = this.messageCountJob;
        if (job4 != null) {
            Job.DefaultImpls.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        this.messageCountJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeTopFragment), null, null, new AnonymousClass6(homeTopFragBindingInflate, null), 3, null);
        Job job5 = this.batteryStatusJob;
        if (job5 != null) {
            Job.DefaultImpls.cancel$default(job5, (CancellationException) null, 1, (Object) null);
        }
        this.batteryStatusJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeTopFragment), null, null, new AnonymousClass7(homeTopFragBindingInflate, null), 3, null);
        Job job6 = this.networkStateJob;
        if (job6 != null) {
            Job.DefaultImpls.cancel$default(job6, (CancellationException) null, 1, (Object) null);
        }
        this.networkStateJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeTopFragment), null, null, new AnonymousClass8(homeTopFragBindingInflate, null), 3, null);
        getViewModel().getThemeData().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                HomeTopFragment.m1003onCreateView$lambda1(homeTopFragBindingInflate, (Integer) obj);
            }
        });
        if (Permission.isDebugMode()) {
            TintTextView tintTextView = homeTopFragBindingInflate.homeDebugBtn;
            Intrinsics.checkNotNullExpressionValue(tintTextView, "dataBinding.homeDebugBtn");
            ViewExtKt.visible(tintTextView);
            homeTopFragBindingInflate.homeDebugBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    HomeTopFragment.m1004onCreateView$lambda2(this.f$0, view);
                }
            });
        }
        LifecycleOwnerKt.getLifecycleScope(homeTopFragment).launchWhenResumed(new AnonymousClass11(null));
        View root = homeTopFragBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "dataBinding.root");
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onResume() {
        super.onResume();
        getTopViewModel().onResume();
    }
}
