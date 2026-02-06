package com.xuehai.launcher.data.util.ext;

import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001aZ\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006H\u0007\u001aF\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u0010\b\b\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\b\n\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006H\u0086\bø\u0001\u0000\u001a\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u0004H\u0087\b\u001a\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u0004H\u0087\b\u001a\u001a\u0010\u0011\u001a\u00020\u0012*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004\u001a3\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0086\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001a"}, d2 = {"createMyViewModelLazy", "Lkotlin/Lazy;", "VM", "Landroidx/lifecycle/ViewModel;", "Landroidx/fragment/app/Fragment;", "activity", "Lkotlin/Function0;", "Landroidx/activity/ComponentActivity;", "viewModelClass", "Lkotlin/reflect/KClass;", "storeProducer", "Landroidx/lifecycle/ViewModelStore;", "factoryProducer", "Landroidx/lifecycle/ViewModelProvider$Factory;", "customActivityViewModels", "myActivityViewModels", "myViewModels", "replaceFragmentInFragment", "", "frameId", "", "fragment", "shareViewModels", "scopeName", "", "factory", "component_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class FragmentExtKt {

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 176)
    public static final class AnonymousClass1 extends Lambda implements Function0<ViewModelStore> {
        final Fragment $this_customActivityViewModels;

        public AnonymousClass1(Fragment fragment) {
            super(0);
            this.$this_customActivityViewModels = fragment;
        }

        @Override
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.$this_customActivityViewModels.requireActivity().getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 176)
    public static final class AnonymousClass2 extends Lambda implements Function0<ViewModelProvider.Factory> {
        final Fragment $this_customActivityViewModels;

        public AnonymousClass2(Fragment fragment) {
            super(0);
            this.$this_customActivityViewModels = fragment;
        }

        @Override
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.$this_customActivityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/activity/ComponentActivity;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 176)
    public static final class AnonymousClass1 extends Lambda implements Function0<ComponentActivity> {
        final Fragment $this_shareViewModels;

        public AnonymousClass1(Fragment fragment) {
            super(0);
            this.$this_shareViewModels = fragment;
        }

        @Override
        public final ComponentActivity invoke() {
            return this.$this_shareViewModels.getActivity();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 176)
    public static final class AnonymousClass2 extends Lambda implements Function0<ViewModelStore> {
        final VMStore $store;

        public AnonymousClass2(VMStore vMStore) {
            super(0);
            this.$store = vMStore;
        }

        @Override
        public final ViewModelStore invoke() {
            return this.$store.getViewModelStore();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 176)
    public static final class AnonymousClass3 extends Lambda implements Function0<ViewModelProvider.Factory> {
        final ViewModelProvider.Factory $factory;

        public AnonymousClass3(ViewModelProvider.Factory factory) {
            super(0);
            this.$factory = factory;
        }

        @Override
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory factory = this.$factory;
            return factory == null ? new ViewModelProvider.NewInstanceFactory() : factory;
        }
    }

    public static final <VM extends ViewModel> Lazy<VM> createMyViewModelLazy(final Fragment fragment, Function0<? extends ComponentActivity> function0, KClass<VM> kClass, Function0<? extends ViewModelStore> function02, Function0<? extends ViewModelProvider.Factory> function03) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(function0, "activity");
        Intrinsics.checkNotNullParameter(kClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(function02, "storeProducer");
        if (function03 == null) {
            function03 = new Function0<ViewModelProvider.Factory>() {
                {
                    super(0);
                }

                @Override
                public final ViewModelProvider.Factory invoke() {
                    ViewModelProvider.Factory defaultViewModelProviderFactory = fragment.getDefaultViewModelProviderFactory();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                    return defaultViewModelProviderFactory;
                }
            };
        }
        return new MyViewModelLazy(function0, kClass, function02, function03);
    }

    public static Lazy createMyViewModelLazy$default(Fragment fragment, Function0 function0, KClass kClass, Function0 function02, Function0 function03, int i, Object obj) {
        if ((i & 8) != 0) {
            function03 = null;
        }
        return createMyViewModelLazy(fragment, function0, kClass, function02, function03);
    }

    public static final <VM extends ViewModel> Lazy<VM> customActivityViewModels(Fragment fragment, Function0<? extends ComponentActivity> function0, Function0<? extends ViewModelProvider.Factory> function02) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(function0, "activity");
        Intrinsics.reifiedOperationMarker(4, "VM");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ViewModel.class);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(fragment);
        if (function02 == null) {
            function02 = new AnonymousClass2(fragment);
        }
        return createMyViewModelLazy(fragment, function0, orCreateKotlinClass, anonymousClass1, function02);
    }

    public static Lazy customActivityViewModels$default(Fragment fragment, Function0 function0, Function0 function02, int i, Object obj) {
        if ((i & 2) != 0) {
            function02 = null;
        }
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(function0, "activity");
        Intrinsics.reifiedOperationMarker(4, "VM");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ViewModel.class);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(fragment);
        if (function02 == null) {
            function02 = new AnonymousClass2(fragment);
        }
        return createMyViewModelLazy(fragment, function0, orCreateKotlinClass, anonymousClass1, function02);
    }

    public static final <VM extends ViewModel> Lazy<VM> myActivityViewModels(final Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return fragment.getActivity();
            }
        };
        AnonymousClass2 anonymousClass2 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        Intrinsics.reifiedOperationMarker(4, "VM");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ViewModel.class);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(fragment);
        if (anonymousClass2 == null) {
            anonymousClass2 = new AnonymousClass2(fragment);
        }
        return createMyViewModelLazy(fragment, function0, orCreateKotlinClass, anonymousClass1, anonymousClass2);
    }

    public static final <VM extends ViewModel> Lazy<VM> myViewModels(final Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return fragment.getActivity();
            }
        };
        Intrinsics.reifiedOperationMarker(4, "VM");
        return createMyViewModelLazy(fragment, function0, Reflection.getOrCreateKotlinClass(ViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = fragment.getViewModelStore();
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

    public static final void replaceFragmentInFragment(Fragment fragment, final int i, final Fragment fragment2) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(fragment2, "fragment");
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        AppCompatActivityExtKt.transactAllowingStateLoss(childFragmentManager, new Function1<FragmentTransaction, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(FragmentTransaction fragmentTransaction) {
                invoke2(fragmentTransaction);
                return Unit.INSTANCE;
            }

            public final void invoke2(FragmentTransaction fragmentTransaction) {
                Intrinsics.checkNotNullParameter(fragmentTransaction, "$this$transactAllowingStateLoss");
                fragmentTransaction.replace(i, fragment2);
            }
        });
    }

    public static final <VM extends ViewModel> Lazy<VM> shareViewModels(Fragment fragment, String str, ViewModelProvider.Factory factory) {
        VMStore vMStore;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "scopeName");
        if (AppCompatActivityExtKt.getVMStores().keySet().contains(str)) {
            VMStore vMStore2 = AppCompatActivityExtKt.getVMStores().get(str);
            Intrinsics.checkNotNull(vMStore2);
            vMStore = vMStore2;
        } else {
            VMStore vMStore3 = new VMStore();
            AppCompatActivityExtKt.getVMStores().put(str, vMStore3);
            vMStore = vMStore3;
        }
        vMStore.register(fragment);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(fragment);
        Intrinsics.reifiedOperationMarker(4, "VM");
        return new MyViewModelLazy(anonymousClass1, Reflection.getOrCreateKotlinClass(ViewModel.class), new AnonymousClass2(vMStore), new AnonymousClass3(factory));
    }

    public static Lazy shareViewModels$default(Fragment fragment, String str, ViewModelProvider.Factory factory, int i, Object obj) {
        VMStore vMStore;
        if ((i & 2) != 0) {
            factory = ViewModelFactoryKt.obtainViewModelFactory();
        }
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "scopeName");
        if (AppCompatActivityExtKt.getVMStores().keySet().contains(str)) {
            VMStore vMStore2 = AppCompatActivityExtKt.getVMStores().get(str);
            Intrinsics.checkNotNull(vMStore2);
            vMStore = vMStore2;
        } else {
            VMStore vMStore3 = new VMStore();
            AppCompatActivityExtKt.getVMStores().put(str, vMStore3);
            vMStore = vMStore3;
        }
        vMStore.register(fragment);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(fragment);
        Intrinsics.reifiedOperationMarker(4, "VM");
        return new MyViewModelLazy(anonymousClass1, Reflection.getOrCreateKotlinClass(ViewModel.class), new AnonymousClass2(vMStore), new AnonymousClass3(factory));
    }
}
