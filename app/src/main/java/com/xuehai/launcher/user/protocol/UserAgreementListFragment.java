package com.xuehai.launcher.user.protocol;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.databinding.UserAgreementListFragBinding;
import com.xuehai.launcher.user.protocol.UserAgreementListFragment;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/user/protocol/UserAgreementListFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/UserAgreementListFragBinding;", "indicator", "Lcom/google/android/material/tabs/TabLayoutMediator;", "viewModel", "Lcom/xuehai/launcher/user/protocol/UserAgreementViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/protocol/UserAgreementViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserAgreementListFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private UserAgreementListFragBinding binding;
    private TabLayoutMediator indicator;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.protocol.UserAgreementListFragment$onViewCreated$1", f = "UserAgreementListFragment.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final TabLayout $tabLayout;
        final ViewPager2 $viewPager;
        int label;

        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "it", "", "Lkotlin/Pair;", "", "emit", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        static final class C01621<T> implements FlowCollector {
            final TabLayout $tabLayout;
            final ViewPager2 $viewPager;
            final UserAgreementListFragment this$0;

            C01621(UserAgreementListFragment userAgreementListFragment, TabLayout tabLayout, ViewPager2 viewPager2) {
                this.this$0 = userAgreementListFragment;
                this.$tabLayout = tabLayout;
                this.$viewPager = viewPager2;
            }

            private static final void m1422emit$lambda0(List list, TabLayout.Tab tab, int i) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(list, "$it");
                Intrinsics.checkNotNullParameter(tab, "tab");
                tab.setText((CharSequence) ((Pair) list.get(i)).getFirst());
            }

            @Override
            public Object emit(Object obj, Continuation continuation) {
                return emit((List<Pair<String, String>>) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(final List<Pair<String, String>> list, Continuation<? super Unit> continuation) throws Resources.NotFoundException {
                Unit unit;
                TabLayoutMediator tabLayoutMediator = this.this$0.indicator;
                if (tabLayoutMediator != null) {
                    tabLayoutMediator.detach();
                }
                this.this$0.indicator = new TabLayoutMediator(this.$tabLayout, this.$viewPager, new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public final void onConfigureTab(TabLayout.Tab tab, int i) throws Resources.NotFoundException {
                        UserAgreementListFragment.AnonymousClass1.C01621.m1422emit$lambda0(list, tab, i);
                    }
                });
                ViewPager2 viewPager2 = this.$viewPager;
                FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                Lifecycle lifecycle = this.this$0.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycle");
                viewPager2.setAdapter(new UserAgreementAdapter(childFragmentManager, lifecycle, list));
                TabLayoutMediator tabLayoutMediator2 = this.this$0.indicator;
                if (tabLayoutMediator2 != null) {
                    tabLayoutMediator2.attach();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                return unit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? unit : Unit.INSTANCE;
            }
        }

        AnonymousClass1(TabLayout tabLayout, ViewPager2 viewPager2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$tabLayout = tabLayout;
            this.$viewPager = viewPager2;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserAgreementListFragment.this.new AnonymousClass1(this.$tabLayout, this.$viewPager, continuation);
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
                if (UserAgreementListFragment.this.getViewModel().getProtocols().collect(new C01621(UserAgreementListFragment.this, this.$tabLayout, this.$viewPager), this) == coroutine_suspended) {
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

    public UserAgreementListFragment() {
        final UserAgreementListFragment userAgreementListFragment = this;
        this.viewModel = FragmentExtKt.createMyViewModelLazy(userAgreementListFragment, new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return userAgreementListFragment.getActivity();
            }
        }, Reflection.getOrCreateKotlinClass(UserAgreementViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = userAgreementListFragment.getViewModelStore();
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

    private final UserAgreementViewModel getViewModel() {
        return (UserAgreementViewModel) this.viewModel.getValue();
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
        UserAgreementListFragBinding userAgreementListFragBindingInflate = UserAgreementListFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(userAgreementListFragBindingInflate, "inflate(inflater, container, false)");
        this.binding = userAgreementListFragBindingInflate;
        if (userAgreementListFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userAgreementListFragBindingInflate = null;
        }
        View root = userAgreementListFragBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "binding.root");
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        UserAgreementListFragBinding userAgreementListFragBinding = this.binding;
        if (userAgreementListFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userAgreementListFragBinding = null;
        }
        TabLayout tabLayout = userAgreementListFragBinding.tabs;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "binding.tabs");
        UserAgreementListFragBinding userAgreementListFragBinding2 = this.binding;
        if (userAgreementListFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userAgreementListFragBinding2 = null;
        }
        ViewPager2 viewPager2 = userAgreementListFragBinding2.viewPager;
        Intrinsics.checkNotNullExpressionValue(viewPager2, "binding.viewPager");
        viewPager2.setUserInputEnabled(false);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(tabLayout, viewPager2, null), 3, null);
        getViewModel().loadProtocols();
    }
}
