package com.xuehai.launcher.user.protocol;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.fragment.FragmentKt;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.databinding.ProtocolListFragBinding;
import com.xuehai.launcher.user.databinding.ProtocolTabLayoutBinding;
import com.xuehai.launcher.user.protocol.ProtocolListFragment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/user/protocol/ProtocolListFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/ProtocolListFragBinding;", "indicator", "Lcom/google/android/material/tabs/TabLayoutMediator;", "tabList", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/user/databinding/ProtocolTabLayoutBinding;", "Lkotlin/collections/ArrayList;", "viewModel", "Lcom/xuehai/launcher/user/protocol/ProtocolViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/protocol/ProtocolViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ProtocolListFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ProtocolListFragBinding binding;
    private TabLayoutMediator indicator;
    private final ArrayList<ProtocolTabLayoutBinding> tabList;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolListFragment$onViewCreated$5", f = "ProtocolListFragment.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final TabLayout $tabLayout;
        final ViewPager2 $viewPager;
        int label;

        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "it", "", "Lkotlin/Pair;", "", "emit", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        static final class AnonymousClass1<T> implements FlowCollector {
            final TabLayout $tabLayout;
            final ViewPager2 $viewPager;
            final ProtocolListFragment this$0;

            AnonymousClass1(ProtocolListFragment protocolListFragment, TabLayout tabLayout, ViewPager2 viewPager2) {
                this.this$0 = protocolListFragment;
                this.$tabLayout = tabLayout;
                this.$viewPager = viewPager2;
            }

            private static final void m1420emit$lambda0(ProtocolListFragment protocolListFragment, List list, TabLayout.Tab tab, int i) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(protocolListFragment, "this$0");
                Intrinsics.checkNotNullParameter(list, "$it");
                Intrinsics.checkNotNullParameter(tab, "tab");
                ProtocolTabLayoutBinding protocolTabLayoutBindingInflate = ProtocolTabLayoutBinding.inflate(LayoutInflater.from(protocolListFragment.requireContext()), null, false);
                Intrinsics.checkNotNullExpressionValue(protocolTabLayoutBindingInflate, "inflate(\n               …lse\n                    )");
                protocolTabLayoutBindingInflate.text.setText((CharSequence) ((Pair) list.get(i)).getFirst());
                tab.setCustomView(protocolTabLayoutBindingInflate.getRoot());
                protocolListFragment.tabList.add(protocolTabLayoutBindingInflate);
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
                this.this$0.tabList.clear();
                final ProtocolListFragment protocolListFragment = this.this$0;
                protocolListFragment.indicator = new TabLayoutMediator(this.$tabLayout, this.$viewPager, new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public final void onConfigureTab(TabLayout.Tab tab, int i) throws Resources.NotFoundException {
                        ProtocolListFragment.AnonymousClass5.AnonymousClass1.m1420emit$lambda0(protocolListFragment, list, tab, i);
                    }
                });
                ViewPager2 viewPager2 = this.$viewPager;
                FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                Lifecycle lifecycle = this.this$0.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycle");
                viewPager2.setAdapter(new ProtocolAdapter(childFragmentManager, lifecycle, list));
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

        AnonymousClass5(TabLayout tabLayout, ViewPager2 viewPager2, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$tabLayout = tabLayout;
            this.$viewPager = viewPager2;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProtocolListFragment.this.new AnonymousClass5(this.$tabLayout, this.$viewPager, continuation);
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
                this.label = 1;
                if (ProtocolListFragment.this.getViewModel().getProtocols().collect(new AnonymousClass1(ProtocolListFragment.this, this.$tabLayout, this.$viewPager), this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolListFragment$onViewCreated$6", f = "ProtocolListFragment.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProtocolListFragment.this.new AnonymousClass6(continuation);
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
                MutableSharedFlow<Boolean> mutableSharedFlowIsSigned = ProtocolListFragment.this.getViewModel().isSigned();
                final ProtocolListFragment protocolListFragment = ProtocolListFragment.this;
                this.label = 1;
                if (mutableSharedFlowIsSigned.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        if (z) {
                            ProtocolListFragBinding protocolListFragBinding = protocolListFragment.binding;
                            if (protocolListFragBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                protocolListFragBinding = null;
                            }
                            Button button = protocolListFragBinding.signFinishBtn;
                            Intrinsics.checkNotNullExpressionValue(button, "binding.signFinishBtn");
                            ViewExtKt.visible(button);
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
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolListFragment$onViewCreated$7", f = "ProtocolListFragment.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProtocolListFragment.this.new AnonymousClass7(continuation);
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
                MutableSharedFlow<Set<String>> hasReadProtocols = ProtocolListFragment.this.getViewModel().getHasReadProtocols();
                final ProtocolListFragment protocolListFragment = ProtocolListFragment.this;
                this.label = 1;
                if (hasReadProtocols.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((Set<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Set<String> set, Continuation<? super Unit> continuation) {
                        for (ProtocolTabLayoutBinding protocolTabLayoutBinding : protocolListFragment.tabList) {
                            if (CollectionsKt.contains(set, protocolTabLayoutBinding.text.getText())) {
                                protocolTabLayoutBinding.text.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.tri, 0);
                            }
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
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolListFragment$onViewCreated$8", f = "ProtocolListFragment.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProtocolListFragment.this.new AnonymousClass8(continuation);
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
                MutableSharedFlow<Boolean> signEnable = ProtocolListFragment.this.getViewModel().getSignEnable();
                final ProtocolListFragment protocolListFragment = ProtocolListFragment.this;
                this.label = 1;
                if (signEnable.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        boolean z2;
                        ProtocolListFragBinding protocolListFragBinding = protocolListFragment.binding;
                        ProtocolListFragBinding protocolListFragBinding2 = null;
                        if (protocolListFragBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            protocolListFragBinding = null;
                        }
                        Button button = protocolListFragBinding.signBtn;
                        if (z) {
                            ProtocolListFragBinding protocolListFragBinding3 = protocolListFragment.binding;
                            if (protocolListFragBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                protocolListFragBinding2 = protocolListFragBinding3;
                            }
                            if (protocolListFragBinding2.selfCheckbox.isChecked()) {
                                z2 = true;
                            }
                        } else {
                            z2 = false;
                        }
                        button.setEnabled(z2);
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
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolListFragment$onViewCreated$9", f = "ProtocolListFragment.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final TabLayout $tabLayout;
        int label;

        AnonymousClass9(TabLayout tabLayout, Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
            this.$tabLayout = tabLayout;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProtocolListFragment.this.new AnonymousClass9(this.$tabLayout, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<Integer> tabIndex = ProtocolListFragment.this.getViewModel().getTabIndex();
                final ProtocolListFragment protocolListFragment = ProtocolListFragment.this;
                final TabLayout tabLayout = this.$tabLayout;
                this.label = 1;
                if (tabIndex.collect(new FlowCollector() {
                    public final Object emit(int i2, Continuation<? super Unit> continuation) {
                        Unit unit;
                        if (i2 < protocolListFragment.tabList.size()) {
                            TabLayout.Tab tabAt = tabLayout.getTabAt(i2);
                            if (tabAt != null) {
                                tabAt.select();
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            if (unit == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return unit;
                            }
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

    public ProtocolListFragment() {
        final ProtocolListFragment protocolListFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return protocolListFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = FragmentExtKt.createMyViewModelLazy(protocolListFragment, function0, Reflection.getOrCreateKotlinClass(ProtocolViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = protocolListFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = protocolListFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
        this.tabList = new ArrayList<>();
    }

    private final ProtocolViewModel getViewModel() {
        return (ProtocolViewModel) this.viewModel.getValue();
    }

    private static final void m1419onViewCreated$lambda0(ProtocolListFragment protocolListFragment, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(protocolListFragment, "this$0");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(protocolListFragment), null, null, new ProtocolListFragment$onViewCreated$1$1(protocolListFragment, null), 3, null);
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
        ProtocolListFragBinding protocolListFragBindingInflate = ProtocolListFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(protocolListFragBindingInflate, "inflate(inflater, container, false)");
        this.binding = protocolListFragBindingInflate;
        if (protocolListFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            protocolListFragBindingInflate = null;
        }
        View root = protocolListFragBindingInflate.getRoot();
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
        ProtocolListFragBinding protocolListFragBinding = this.binding;
        if (protocolListFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            protocolListFragBinding = null;
        }
        protocolListFragBinding.selfCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ProtocolListFragment.m1419onViewCreated$lambda0(this.f$0, compoundButton, z);
            }
        });
        ProtocolListFragBinding protocolListFragBinding2 = this.binding;
        if (protocolListFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            protocolListFragBinding2 = null;
        }
        Button button = protocolListFragBinding2.signBtn;
        Intrinsics.checkNotNullExpressionValue(button, "binding.signBtn");
        ViewExtKt.onClick(button, new Function1<View, Unit>() {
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
                FragmentKt.findNavController(ProtocolListFragment.this).navigate(ProtocolListFragmentDirections.INSTANCE.signAction());
            }
        });
        ProtocolListFragBinding protocolListFragBinding3 = this.binding;
        if (protocolListFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            protocolListFragBinding3 = null;
        }
        Button button2 = protocolListFragBinding3.signFinishBtn;
        Intrinsics.checkNotNullExpressionValue(button2, "binding.signFinishBtn");
        ViewExtKt.onClick(button2, new Function1<View, Unit>() {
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
                Postcard postcard = new Postcard("/app/home");
                postcard.setFinish(true);
                Postcard.navigate$default(postcard, ProtocolListFragment.this.requireContext(), 0, null, 6, null);
            }
        });
        ProtocolListFragBinding protocolListFragBinding4 = this.binding;
        if (protocolListFragBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            protocolListFragBinding4 = null;
        }
        TabLayout tabLayout = protocolListFragBinding4.tabs;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "binding.tabs");
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab != null) {
                    ProtocolListFragment protocolListFragment = ProtocolListFragment.this;
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(protocolListFragment), null, null, new ProtocolListFragment$onViewCreated$4$onTabSelected$1$1(protocolListFragment, tab, null), 3, null);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }
        });
        ProtocolListFragBinding protocolListFragBinding5 = this.binding;
        if (protocolListFragBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            protocolListFragBinding5 = null;
        }
        ViewPager2 viewPager2 = protocolListFragBinding5.viewPager;
        Intrinsics.checkNotNullExpressionValue(viewPager2, "binding.viewPager");
        viewPager2.setUserInputEnabled(false);
        ProtocolListFragment protocolListFragment = this;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(protocolListFragment), null, null, new AnonymousClass5(tabLayout, viewPager2, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(protocolListFragment), null, null, new AnonymousClass6(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(protocolListFragment), null, null, new AnonymousClass7(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(protocolListFragment), null, null, new AnonymousClass8(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(protocolListFragment), null, null, new AnonymousClass9(tabLayout, null), 3, null);
    }
}
