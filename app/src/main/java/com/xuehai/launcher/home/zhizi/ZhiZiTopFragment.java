package com.xuehai.launcher.home.zhizi;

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
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.home.HomeViewModel;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.platform.databinding.ZhiziHomeTopFragBinding;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.theme.widgets.TintImageView;
import com.xuehai.launcher.theme.widgets.TintTextView;
import com.zaze.utils.ZOnClickHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/home/zhizi/ZhiZiTopFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "batteryStatusJob", "Lkotlinx/coroutines/Job;", "dataBinding", "Lcom/xuehai/launcher/platform/databinding/ZhiziHomeTopFragBinding;", "topViewModel", "Lcom/xuehai/launcher/home/zhizi/ZhiZiHomeTopViewModel;", "getTopViewModel", "()Lcom/xuehai/launcher/home/zhizi/ZhiZiHomeTopViewModel;", "topViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/xuehai/launcher/home/HomeViewModel;", "getViewModel", "()Lcom/xuehai/launcher/home/HomeViewModel;", "viewModel$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "", "onViewCreated", "view", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ZhiZiTopFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Job batteryStatusJob;
    private ZhiziHomeTopFragBinding dataBinding;

    private final Lazy topViewModel;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.zhizi.ZhiZiTopFragment$onViewCreated$3", f = "ZhiZiTopFragment.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ZhiZiTopFragment.this.new AnonymousClass3(continuation);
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
                Flow<Pair<String, Integer>> batteryStatus = ZhiZiTopFragment.this.getTopViewModel().getBatteryStatus();
                final ZhiZiTopFragment zhiZiTopFragment = ZhiZiTopFragment.this;
                this.label = 1;
                if (batteryStatus.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((Pair<String, Integer>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Pair<String, Integer> pair, Continuation<? super Unit> continuation) {
                        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding = zhiZiTopFragment.dataBinding;
                        if (zhiziHomeTopFragBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                            zhiziHomeTopFragBinding = null;
                        }
                        zhiziHomeTopFragBinding.homeBatteryStatusIv.setImageResource(pair.getSecond().intValue());
                        return Unit.INSTANCE;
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

    public ZhiZiTopFragment() {
        final ZhiZiTopFragment zhiZiTopFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return zhiZiTopFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = FragmentExtKt.createMyViewModelLazy(zhiZiTopFragment, function0, Reflection.getOrCreateKotlinClass(HomeViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = zhiZiTopFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = zhiZiTopFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
        this.topViewModel = FragmentExtKt.createMyViewModelLazy(zhiZiTopFragment, new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return zhiZiTopFragment.getActivity();
            }
        }, Reflection.getOrCreateKotlinClass(ZhiZiHomeTopViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = zhiZiTopFragment.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "this.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        });
    }

    private final ZhiZiHomeTopViewModel getTopViewModel() {
        return (ZhiZiHomeTopViewModel) this.topViewModel.getValue();
    }

    private final HomeViewModel getViewModel() {
        return (HomeViewModel) this.viewModel.getValue();
    }

    private static final void m1032onViewCreated$lambda1$lambda0(ZhiZiTopFragment zhiZiTopFragment, View view) {
        Intrinsics.checkNotNullParameter(zhiZiTopFragment, "this$0");
        Postcard.navigate$default(ZRouter.build("/user/center"), zhiZiTopFragment.getActivity(), 0, null, 6, null);
    }

    private static final void m1033onViewCreated$lambda2(ZhiZiTopFragment zhiZiTopFragment, Integer num) {
        Intrinsics.checkNotNullParameter(zhiZiTopFragment, "this$0");
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding = zhiZiTopFragment.dataBinding;
        if (zhiziHomeTopFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            zhiziHomeTopFragBinding = null;
        }
        TintImageView tintImageView = zhiziHomeTopFragBinding.homeNetStatusIv;
        Intrinsics.checkNotNullExpressionValue(num, "imgRes");
        tintImageView.setImageResource(num.intValue());
    }

    private static final void m1034onViewCreated$lambda3(ZhiZiTopFragment zhiZiTopFragment, Integer num) {
        Intrinsics.checkNotNullParameter(zhiZiTopFragment, "this$0");
        int i = (num != null && num.intValue() == R.style.CustomTheme_Dark) ? R.color.zhizi_home_small_icon_bg_dark : R.color.zhizi_home_small_icon_bg_light;
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding = zhiZiTopFragment.dataBinding;
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding2 = null;
        if (zhiziHomeTopFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            zhiziHomeTopFragBinding = null;
        }
        zhiziHomeTopFragBinding.homeBatteryStatusIv.setBackgroundTintList(i);
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding3 = zhiZiTopFragment.dataBinding;
        if (zhiziHomeTopFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            zhiziHomeTopFragBinding3 = null;
        }
        zhiziHomeTopFragBinding3.homeNetStatusIv.setBackgroundTintList(i);
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding4 = zhiZiTopFragment.dataBinding;
        if (zhiziHomeTopFragBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            zhiziHomeTopFragBinding4 = null;
        }
        zhiziHomeTopFragBinding4.homeLogoutIv.setBackgroundTintList(i);
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding5 = zhiZiTopFragment.dataBinding;
        if (zhiziHomeTopFragBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            zhiziHomeTopFragBinding5 = null;
        }
        zhiziHomeTopFragBinding5.homeDebugBtn.setBackgroundTintList(i);
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding6 = zhiZiTopFragment.dataBinding;
        if (zhiziHomeTopFragBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            zhiziHomeTopFragBinding2 = zhiziHomeTopFragBinding6;
        }
        zhiziHomeTopFragBinding2.homePlatformEditionTv.setBackgroundTintList(i);
    }

    private static final void m1035onViewCreated$lambda4(ZhiZiTopFragment zhiZiTopFragment, Integer num) {
        Intrinsics.checkNotNullParameter(zhiZiTopFragment, "this$0");
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding = null;
        if (num == null || num.intValue() <= 0) {
            ZhiziHomeTopFragBinding zhiziHomeTopFragBinding2 = zhiZiTopFragment.dataBinding;
            if (zhiziHomeTopFragBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            } else {
                zhiziHomeTopFragBinding = zhiziHomeTopFragBinding2;
            }
            zhiziHomeTopFragBinding.ivRedPoint.setVisibility(8);
            return;
        }
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding3 = zhiZiTopFragment.dataBinding;
        if (zhiziHomeTopFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            zhiziHomeTopFragBinding = zhiziHomeTopFragBinding3;
        }
        zhiziHomeTopFragBinding.ivRedPoint.setVisibility(0);
    }

    private static final void m1036onViewCreated$lambda5(ZhiZiTopFragment zhiZiTopFragment, View view) {
        Intrinsics.checkNotNullParameter(zhiZiTopFragment, "this$0");
        Postcard.navigate$default(ZRouter.build("app/debug"), zhiZiTopFragment.requireActivity(), 0, null, 6, null);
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
        ZhiziHomeTopFragBinding zhiziHomeTopFragBindingInflate = ZhiziHomeTopFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(zhiziHomeTopFragBindingInflate, "inflate(inflater, container, false)");
        this.dataBinding = zhiziHomeTopFragBindingInflate;
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding = null;
        if (zhiziHomeTopFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            zhiziHomeTopFragBindingInflate = null;
        }
        zhiziHomeTopFragBindingInflate.setLifecycleOwner(getViewLifecycleOwner());
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding2 = this.dataBinding;
        if (zhiziHomeTopFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            zhiziHomeTopFragBinding2 = null;
        }
        zhiziHomeTopFragBinding2.setViewModel(getTopViewModel());
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding3 = this.dataBinding;
        if (zhiziHomeTopFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            zhiziHomeTopFragBinding = zhiziHomeTopFragBinding3;
        }
        View root = zhiziHomeTopFragBinding.getRoot();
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

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding = this.dataBinding;
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding2 = null;
        if (zhiziHomeTopFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            zhiziHomeTopFragBinding = null;
        }
        int[] referencedIds = zhiziHomeTopFragBinding.homeUserInfoGroup.getReferencedIds();
        Intrinsics.checkNotNullExpressionValue(referencedIds, "dataBinding.homeUserInfoGroup.referencedIds");
        for (int i : referencedIds) {
            ZOnClickHelper.setOnClickListener(view.findViewById(i), new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    ZhiZiTopFragment.m1032onViewCreated$lambda1$lambda0(this.f$0, view2);
                }
            });
        }
        getTopViewModel().getNetStatusRes().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ZhiZiTopFragment.m1033onViewCreated$lambda2(this.f$0, (Integer) obj);
            }
        });
        Job job = this.batteryStatusJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.batteryStatusJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass3(null), 3, null);
        getViewModel().getThemeData().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ZhiZiTopFragment.m1034onViewCreated$lambda3(this.f$0, (Integer) obj);
            }
        });
        getTopViewModel().getMessageRedCount().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ZhiZiTopFragment.m1035onViewCreated$lambda4(this.f$0, (Integer) obj);
            }
        });
        if (Permission.isDebugMode()) {
            ZhiziHomeTopFragBinding zhiziHomeTopFragBinding3 = this.dataBinding;
            if (zhiziHomeTopFragBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                zhiziHomeTopFragBinding3 = null;
            }
            TintTextView tintTextView = zhiziHomeTopFragBinding3.homeDebugBtn;
            Intrinsics.checkNotNullExpressionValue(tintTextView, "dataBinding.homeDebugBtn");
            ViewExtKt.visible(tintTextView);
            ZhiziHomeTopFragBinding zhiziHomeTopFragBinding4 = this.dataBinding;
            if (zhiziHomeTopFragBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                zhiziHomeTopFragBinding4 = null;
            }
            zhiziHomeTopFragBinding4.homeDebugBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    ZhiZiTopFragment.m1036onViewCreated$lambda5(this.f$0, view2);
                }
            });
        }
        ZhiziHomeTopFragBinding zhiziHomeTopFragBinding5 = this.dataBinding;
        if (zhiziHomeTopFragBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            zhiziHomeTopFragBinding2 = zhiziHomeTopFragBinding5;
        }
        TintImageView tintImageView = zhiziHomeTopFragBinding2.homeLogoutIv;
        Intrinsics.checkNotNullExpressionValue(tintImageView, "dataBinding.homeLogoutIv");
        ViewExtKt.onClick(tintImageView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                AbsViewModel.logout$default(ZhiZiTopFragment.this.getViewModel(), false, false, false, null, 15, null);
            }
        });
        getTopViewModel().load();
    }
}
