package com.xuehai.launcher.home;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.xuehai.launcher.common.adapter.BaseFragmentAdapter;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.constants.AppLayoutType;
import com.xuehai.launcher.common.data.entity.HomePage;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.widget.NestedScrollableHost;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.home.MyTabLayoutMediator;
import com.xuehai.launcher.platform.R;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0013\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/home/HomePagerFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "adapter", "Lcom/xuehai/launcher/home/AppPagerAdapter;", "homePage", "Lcom/xuehai/launcher/common/data/entity/HomePage;", "homePageItemsJob", "Lkotlinx/coroutines/Job;", "viewModel", "Lcom/xuehai/launcher/home/HomeViewModel;", "getViewModel", "()Lcom/xuehai/launcher/home/HomeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getPageIndex", "", "savedInstanceState", "Landroid/os/Bundle;", "getPageType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "Companion", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class HomePagerFragment extends AbsFragment {

    public static final Companion INSTANCE = new Companion(null);
    private static final String PAGE_INDEX = "pageIndex";
    private static final String PAGE_TYPE = "pageType";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private AppPagerAdapter adapter;
    private HomePage homePage;
    private Job homePageItemsJob;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/home/HomePagerFragment$Companion;", "", "()V", "PAGE_INDEX", "", "PAGE_TYPE", "newInstance", "Lcom/xuehai/launcher/home/HomePagerFragment;", "pageIndex", "", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HomePagerFragment newInstance(int pageIndex) {
            HomePagerFragment homePagerFragment = new HomePagerFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("pageIndex", pageIndex);
            homePagerFragment.setArguments(bundle);
            return homePagerFragment;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomePagerFragment$onViewCreated$1", f = "HomePagerFragment.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomePagerFragment.this.new AnonymousClass1(continuation);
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
                Flow<Map<Integer, List<List<HomeItem>>>> homePageItemsData = HomePagerFragment.this.getViewModel().getHomePageItemsData();
                final HomePagerFragment homePagerFragment = HomePagerFragment.this;
                this.label = 1;
                if (homePageItemsData.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((Map<Integer, ? extends List<? extends List<? extends HomeItem>>>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Map<Integer, ? extends List<? extends List<? extends HomeItem>>> map, Continuation<? super Unit> continuation) {
                        List<List<HomeItem>> homePageItems = homePagerFragment.getViewModel().getHomePageItems(homePagerFragment.homePage);
                        AppPagerAdapter appPagerAdapter = homePagerFragment.adapter;
                        Unit unit = null;
                        if (appPagerAdapter != null) {
                            BaseFragmentAdapter.setDataList$default(appPagerAdapter, homePageItems, false, 2, null);
                            unit = Unit.INSTANCE;
                        }
                        return unit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? unit : Unit.INSTANCE;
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

    public HomePagerFragment() {
        final HomePagerFragment homePagerFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return homePagerFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = FragmentExtKt.createMyViewModelLazy(homePagerFragment, function0, Reflection.getOrCreateKotlinClass(HomeViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = homePagerFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = homePagerFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
    }

    private final HomeViewModel getViewModel() {
        return (HomeViewModel) this.viewModel.getValue();
    }

    private static final void m1002onViewCreated$lambda3$lambda2(HomePagerFragment homePagerFragment, TabLayout.Tab tab, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(homePagerFragment, "this$0");
        Intrinsics.checkNotNullParameter(tab, "tab");
        View viewInflate = homePagerFragment.getLayoutInflater().inflate((ClientConfig.is2C() && i == 0) ? R.layout.home_page_main_indicator_layout : R.layout.home_page_indicator_layout, (ViewGroup) null);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(homePagerFragment.getDimen(R.dimen.home_indicator_width), homePagerFragment.getDimen(R.dimen.home_indicator_height)));
        tab.setCustomView(viewInflate);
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

    public final int getPageType(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            return savedInstanceState.getInt("pageType");
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getInt("pageType");
        }
        return 0;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final int pageIndex = getPageIndex(savedInstanceState);
        final HomePage homePage = getViewModel().getHomePage(pageIndex);
        if (homePage != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
            AppCompatActivityExtKt.transact(childFragmentManager, new Function1<FragmentTransaction, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(FragmentTransaction fragmentTransaction) {
                    invoke2(fragmentTransaction);
                    return Unit.INSTANCE;
                }

                public final void invoke2(FragmentTransaction fragmentTransaction) {
                    Intrinsics.checkNotNullParameter(fragmentTransaction, "$this$transact");
                    Fragment fragmentInvoke = homePage.getTop().invoke(Integer.valueOf(pageIndex));
                    if (fragmentInvoke != null) {
                        fragmentTransaction.replace(R.id.homeTopFragment, fragmentInvoke);
                    }
                }
            });
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "childFragmentManager");
            AppCompatActivityExtKt.transact(childFragmentManager2, new Function1<FragmentTransaction, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(FragmentTransaction fragmentTransaction) {
                    invoke2(fragmentTransaction);
                    return Unit.INSTANCE;
                }

                public final void invoke2(FragmentTransaction fragmentTransaction) {
                    Intrinsics.checkNotNullParameter(fragmentTransaction, "$this$transact");
                    fragmentTransaction.replace(R.id.homeBackgroundFragment, homePage.getBackground().invoke(Integer.valueOf(pageIndex)));
                }
            });
            FragmentManager childFragmentManager3 = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager3, "childFragmentManager");
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycle");
            this.adapter = new AppPagerAdapter(childFragmentManager3, lifecycle, homePage.getAppLayoutType(), null);
        } else {
            homePage = null;
        }
        this.homePage = homePage;
        return inflater.inflate(R.layout.home_pager_frag, container, false);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) throws Resources.NotFoundException {
        View decorView;
        AppLayoutType appLayoutType;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Job job = this.homePageItemsJob;
        TabLayout tabLayout = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.homePageItemsJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
        ((NestedScrollableHost) _$_findCachedViewById(R.id.nestedScrollHost)).registerChildViewPagerOnPageChangeCallback((ViewPager2) _$_findCachedViewById(R.id.homeAppPager));
        View childAt = ((ViewPager2) _$_findCachedViewById(R.id.homeAppPager)).getChildAt(0);
        if (childAt != null) {
            childAt.setOverScrollMode(2);
        }
        ((ViewPager2) _$_findCachedViewById(R.id.homeAppPager)).setOffscreenPageLimit(3);
        ((ViewPager2) _$_findCachedViewById(R.id.homeAppPager)).setAdapter(this.adapter);
        StringBuilder sb = new StringBuilder();
        sb.append("tabLayout_");
        HomePage homePage = this.homePage;
        sb.append((homePage == null || (appLayoutType = homePage.getAppLayoutType()) == null) ? null : Integer.valueOf(appLayoutType.getType()));
        String string = sb.toString();
        try {
            Window window = requireActivity().getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                tabLayout = (TabLayout) decorView.findViewWithTag(string);
            }
        } catch (Exception e) {
            e.printStackTrace();
            tabLayout = (TabLayout) null;
        }
        MyLog.i("[Lc]::", "get " + string + ",  " + tabLayout);
        if (tabLayout != null) {
            new MyTabLayoutMediator(tabLayout, (ViewPager2) _$_findCachedViewById(R.id.homeAppPager), new MyTabLayoutMediator.TabConfigurationStrategy() {
                @Override
                public final void onConfigureTab(TabLayout.Tab tab, int i) throws Resources.NotFoundException {
                    HomePagerFragment.m1002onViewCreated$lambda3$lambda2(this.f$0, tab, i);
                }
            }).attach(true);
        }
    }
}
