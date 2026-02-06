package com.xuehai.launcher.home.zhizi;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.data.entity.HomePage;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.home.HomeItem;
import com.xuehai.launcher.home.HomeViewModel;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.platform.databinding.ZhiziPersonalBackgroundFragBinding;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/home/zhizi/ZhiZiPersonalBackgroundFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "dataBinding", "Lcom/xuehai/launcher/platform/databinding/ZhiziPersonalBackgroundFragBinding;", "homePageItemsJob", "Lkotlinx/coroutines/Job;", "viewModel", "Lcom/xuehai/launcher/home/HomeViewModel;", "getViewModel", "()Lcom/xuehai/launcher/home/HomeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getPageIndex", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "Companion", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ZhiZiPersonalBackgroundFragment extends AbsFragment {

    public static final Companion INSTANCE = new Companion(null);
    private static final String PAGE_INDEX = "pageIndex";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ZhiziPersonalBackgroundFragBinding dataBinding;
    private Job homePageItemsJob;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/home/zhizi/ZhiZiPersonalBackgroundFragment$Companion;", "", "()V", "PAGE_INDEX", "", "newInstance", "Lcom/xuehai/launcher/home/zhizi/ZhiZiPersonalBackgroundFragment;", "pageIndex", "", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZhiZiPersonalBackgroundFragment newInstance(int pageIndex) {
            ZhiZiPersonalBackgroundFragment zhiZiPersonalBackgroundFragment = new ZhiZiPersonalBackgroundFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("pageIndex", pageIndex);
            zhiZiPersonalBackgroundFragment.setArguments(bundle);
            return zhiZiPersonalBackgroundFragment;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.zhizi.ZhiZiPersonalBackgroundFragment$onViewCreated$2", f = "ZhiZiPersonalBackgroundFragment.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final HomePage $homePage;
        int label;

        AnonymousClass2(HomePage homePage, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$homePage = homePage;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ZhiZiPersonalBackgroundFragment.this.new AnonymousClass2(this.$homePage, continuation);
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
                Flow<Map<Integer, List<List<HomeItem>>>> homePageItemsData = ZhiZiPersonalBackgroundFragment.this.getViewModel().getHomePageItemsData();
                final ZhiZiPersonalBackgroundFragment zhiZiPersonalBackgroundFragment = ZhiZiPersonalBackgroundFragment.this;
                final HomePage homePage = this.$homePage;
                this.label = 1;
                if (homePageItemsData.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((Map<Integer, ? extends List<? extends List<? extends HomeItem>>>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Map<Integer, ? extends List<? extends List<? extends HomeItem>>> map, Continuation<? super Unit> continuation) {
                        List<List<HomeItem>> homePageItems = zhiZiPersonalBackgroundFragment.getViewModel().getHomePageItems(homePage);
                        List<List<HomeItem>> list = homePageItems;
                        ZhiziPersonalBackgroundFragBinding zhiziPersonalBackgroundFragBinding = null;
                        if (list == null || list.isEmpty()) {
                            ZhiziPersonalBackgroundFragBinding zhiziPersonalBackgroundFragBinding2 = zhiZiPersonalBackgroundFragment.dataBinding;
                            if (zhiziPersonalBackgroundFragBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                                zhiziPersonalBackgroundFragBinding2 = null;
                            }
                            ImageView imageView = zhiziPersonalBackgroundFragBinding2.emptyIv;
                            Intrinsics.checkNotNullExpressionValue(imageView, "dataBinding.emptyIv");
                            ViewExtKt.visible(imageView);
                            ZhiziPersonalBackgroundFragBinding zhiziPersonalBackgroundFragBinding3 = zhiZiPersonalBackgroundFragment.dataBinding;
                            if (zhiziPersonalBackgroundFragBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                            } else {
                                zhiziPersonalBackgroundFragBinding = zhiziPersonalBackgroundFragBinding3;
                            }
                            TextView textView = zhiziPersonalBackgroundFragBinding.emptyTv;
                            Intrinsics.checkNotNullExpressionValue(textView, "dataBinding.emptyTv");
                            ViewExtKt.visible(textView);
                        } else if (homePageItems.size() == 1 && homePageItems.get(0).size() == 1 && (homePageItems.get(0).get(0) instanceof HomeItem.EmptyView)) {
                            ZhiziPersonalBackgroundFragBinding zhiziPersonalBackgroundFragBinding4 = zhiZiPersonalBackgroundFragment.dataBinding;
                            if (zhiziPersonalBackgroundFragBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                                zhiziPersonalBackgroundFragBinding4 = null;
                            }
                            ImageView imageView2 = zhiziPersonalBackgroundFragBinding4.emptyIv;
                            Intrinsics.checkNotNullExpressionValue(imageView2, "dataBinding.emptyIv");
                            ViewExtKt.visible(imageView2);
                            ZhiziPersonalBackgroundFragBinding zhiziPersonalBackgroundFragBinding5 = zhiZiPersonalBackgroundFragment.dataBinding;
                            if (zhiziPersonalBackgroundFragBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                            } else {
                                zhiziPersonalBackgroundFragBinding = zhiziPersonalBackgroundFragBinding5;
                            }
                            TextView textView2 = zhiziPersonalBackgroundFragBinding.emptyTv;
                            Intrinsics.checkNotNullExpressionValue(textView2, "dataBinding.emptyTv");
                            ViewExtKt.visible(textView2);
                        } else {
                            ZhiziPersonalBackgroundFragBinding zhiziPersonalBackgroundFragBinding6 = zhiZiPersonalBackgroundFragment.dataBinding;
                            if (zhiziPersonalBackgroundFragBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                                zhiziPersonalBackgroundFragBinding6 = null;
                            }
                            ImageView imageView3 = zhiziPersonalBackgroundFragBinding6.emptyIv;
                            Intrinsics.checkNotNullExpressionValue(imageView3, "dataBinding.emptyIv");
                            ViewExtKt.gone(imageView3);
                            ZhiziPersonalBackgroundFragBinding zhiziPersonalBackgroundFragBinding7 = zhiZiPersonalBackgroundFragment.dataBinding;
                            if (zhiziPersonalBackgroundFragBinding7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                            } else {
                                zhiziPersonalBackgroundFragBinding = zhiziPersonalBackgroundFragBinding7;
                            }
                            TextView textView3 = zhiziPersonalBackgroundFragBinding.emptyTv;
                            Intrinsics.checkNotNullExpressionValue(textView3, "dataBinding.emptyTv");
                            ViewExtKt.gone(textView3);
                        }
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

    public ZhiZiPersonalBackgroundFragment() {
        final ZhiZiPersonalBackgroundFragment zhiZiPersonalBackgroundFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return zhiZiPersonalBackgroundFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = FragmentExtKt.createMyViewModelLazy(zhiZiPersonalBackgroundFragment, function0, Reflection.getOrCreateKotlinClass(HomeViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = zhiZiPersonalBackgroundFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = zhiZiPersonalBackgroundFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
    }

    private final HomeViewModel getViewModel() {
        return (HomeViewModel) this.viewModel.getValue();
    }

    private static final void m1025onViewCreated$lambda0(ZhiZiPersonalBackgroundFragment zhiZiPersonalBackgroundFragment, View view, Integer num) throws Resources.NotFoundException {
        Drawable background;
        Intrinsics.checkNotNullParameter(zhiZiPersonalBackgroundFragment, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        if (num == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = null;
        if (num.intValue() == R.style.CustomTheme_ZhiZi_Default) {
            Context context = zhiZiPersonalBackgroundFragment.getContext();
            if (context != null) {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.CustomTheme_ZhiZi_Personal, new int[]{R.attr.mainBackground});
            }
        } else {
            Context context2 = zhiZiPersonalBackgroundFragment.getContext();
            if (context2 != null) {
                typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(num.intValue(), new int[]{R.attr.mainBackground});
            }
        }
        if (typedArrayObtainStyledAttributes == null || (background = typedArrayObtainStyledAttributes.getDrawable(0)) == null) {
            background = view.getBackground();
        }
        view.setBackground(background);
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

    public final int getPageIndex(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            return savedInstanceState.getInt("pageIndex");
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getInt("pageIndex");
        }
        return 0;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ZhiziPersonalBackgroundFragBinding zhiziPersonalBackgroundFragBindingInflate = ZhiziPersonalBackgroundFragBinding.inflate(inflater.cloneInContext(new ContextThemeWrapper(requireActivity(), R.style.CustomTheme_ZhiZi_Personal)));
        Intrinsics.checkNotNullExpressionValue(zhiziPersonalBackgroundFragBindingInflate, "inflate(inflater.cloneIn…ext(contextThemeWrapper))");
        this.dataBinding = zhiziPersonalBackgroundFragBindingInflate;
        if (zhiziPersonalBackgroundFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            zhiziPersonalBackgroundFragBindingInflate = null;
        }
        View root = zhiziPersonalBackgroundFragBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "dataBinding.root");
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        HomePage homePage = getViewModel().getHomePage(getPageIndex(savedInstanceState));
        getViewModel().getThemeData().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                ZhiZiPersonalBackgroundFragment.m1025onViewCreated$lambda0(this.f$0, view, (Integer) obj);
            }
        });
        Job job = this.homePageItemsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.homePageItemsJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass2(homePage, null), 3, null);
    }
}
