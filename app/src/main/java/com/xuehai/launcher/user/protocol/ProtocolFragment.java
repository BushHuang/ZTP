package com.xuehai.launcher.user.protocol;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.component.webview.WebViewStubFragment;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.databinding.ProtocolFragBinding;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/user/protocol/ProtocolFragment;", "Lcom/xuehai/launcher/component/webview/WebViewStubFragment;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/ProtocolFragBinding;", "hasReadProtocolsJob", "Lkotlinx/coroutines/Job;", "isSignedJob", "viewModel", "Lcom/xuehai/launcher/user/protocol/ProtocolViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/protocol/ProtocolViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "scrollSignIcon", "scrollY", "", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ProtocolFragment extends WebViewStubFragment {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ProtocolFragBinding binding;
    private Job hasReadProtocolsJob;
    private Job isSignedJob;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/user/protocol/ProtocolFragment$Companion;", "", "()V", "newInstance", "Lcom/xuehai/launcher/user/protocol/ProtocolFragment;", "key", "", "url", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ProtocolFragment newInstance(String key, String url) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(url, "url");
            ProtocolFragment protocolFragment = new ProtocolFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key", key);
            bundle.putString("url", url);
            protocolFragment.setArguments(bundle);
            return protocolFragment;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolFragment$onViewCreated$3", f = "ProtocolFragment.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final String $key;
        int label;

        AnonymousClass3(String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$key = str;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProtocolFragment.this.new AnonymousClass3(this.$key, continuation);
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
                MutableSharedFlow<Set<String>> hasReadProtocols = ProtocolFragment.this.getViewModel().getHasReadProtocols();
                final String str = this.$key;
                final ProtocolFragment protocolFragment = ProtocolFragment.this;
                this.label = 1;
                if (hasReadProtocols.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((Set<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Set<String> set, Continuation<? super Unit> continuation) {
                        if (CollectionsKt.contains(set, str)) {
                            ProtocolFragBinding protocolFragBinding = protocolFragment.binding;
                            if (protocolFragBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                protocolFragBinding = null;
                            }
                            TextView textView = protocolFragBinding.moveToBottom;
                            Intrinsics.checkNotNullExpressionValue(textView, "binding.moveToBottom");
                            ViewExtKt.gone(textView);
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
    @DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolFragment$onViewCreated$4", f = "ProtocolFragment.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProtocolFragment.this.new AnonymousClass4(continuation);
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
                MutableSharedFlow<Boolean> mutableSharedFlowIsSigned = ProtocolFragment.this.getViewModel().isSigned();
                final ProtocolFragment protocolFragment = ProtocolFragment.this;
                this.label = 1;
                if (mutableSharedFlowIsSigned.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        if (z) {
                            ProtocolFragBinding protocolFragBinding = protocolFragment.binding;
                            if (protocolFragBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                protocolFragBinding = null;
                            }
                            ImageView imageView = protocolFragBinding.signedIconIv;
                            Intrinsics.checkNotNullExpressionValue(imageView, "binding.signedIconIv");
                            ViewExtKt.visible(imageView);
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

    public ProtocolFragment() {
        final ProtocolFragment protocolFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return protocolFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = FragmentExtKt.createMyViewModelLazy(protocolFragment, function0, Reflection.getOrCreateKotlinClass(ProtocolViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = protocolFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = protocolFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
    }

    private final ProtocolViewModel getViewModel() {
        return (ProtocolViewModel) this.viewModel.getValue();
    }

    private static final void m1417onViewCreated$lambda0(ProtocolFragment protocolFragment, String str, View view, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(protocolFragment, "this$0");
        ProtocolFragBinding protocolFragBinding = null;
        if (i2 > 0) {
            ProtocolFragBinding protocolFragBinding2 = protocolFragment.binding;
            if (protocolFragBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                protocolFragBinding2 = null;
            }
            TextView textView = protocolFragBinding2.moveToBottom;
            Intrinsics.checkNotNullExpressionValue(textView, "binding.moveToBottom");
            ViewExtKt.gone(textView);
        }
        ProtocolFragBinding protocolFragBinding3 = protocolFragment.binding;
        if (protocolFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            protocolFragBinding = protocolFragBinding3;
        }
        if (protocolFragBinding.webViewStub.isBottom()) {
            protocolFragment.getViewModel().read(str);
        }
        protocolFragment.scrollSignIcon(i2);
    }

    private final void scrollSignIcon(int scrollY) {
        ProtocolFragBinding protocolFragBinding = this.binding;
        ProtocolFragBinding protocolFragBinding2 = null;
        if (protocolFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            protocolFragBinding = null;
        }
        ImageView imageView = protocolFragBinding.signedIconIv;
        ProtocolFragBinding protocolFragBinding3 = this.binding;
        if (protocolFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            protocolFragBinding2 = protocolFragBinding3;
        }
        imageView.scrollTo(protocolFragBinding2.signedIconIv.getScrollX(), scrollY);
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
        ProtocolFragBinding protocolFragBindingInflate = ProtocolFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(protocolFragBindingInflate, "inflate(inflater, container, false)");
        this.binding = protocolFragBindingInflate;
        ProtocolFragBinding protocolFragBinding = null;
        if (protocolFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            protocolFragBindingInflate = null;
        }
        protocolFragBindingInflate.webViewStub.setNeedProgressBar(false);
        ProtocolFragBinding protocolFragBinding2 = this.binding;
        if (protocolFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            protocolFragBinding2 = null;
        }
        WebViewStub webViewStub = protocolFragBinding2.webViewStub;
        Intrinsics.checkNotNullExpressionValue(webViewStub, "binding.webViewStub");
        setupWebViewStub(webViewStub);
        ProtocolFragBinding protocolFragBinding3 = this.binding;
        if (protocolFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            protocolFragBinding = protocolFragBinding3;
        }
        View root = protocolFragBinding.getRoot();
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
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        final String string2 = arguments != null ? arguments.getString("key", null) : null;
        if (Build.VERSION.SDK_INT >= 23) {
            ProtocolFragBinding protocolFragBinding = this.binding;
            if (protocolFragBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                protocolFragBinding = null;
            }
            protocolFragBinding.webViewStub.setOnScrollChangeListener(new View.OnScrollChangeListener() {
                @Override
                public final void onScrollChange(View view2, int i, int i2, int i3, int i4) {
                    ProtocolFragment.m1417onViewCreated$lambda0(this.f$0, string2, view2, i, i2, i3, i4);
                }
            });
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string = arguments2.getString("url", null)) != null) {
            ProtocolFragBinding protocolFragBinding2 = this.binding;
            if (protocolFragBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                protocolFragBinding2 = null;
            }
            protocolFragBinding2.webViewStub.loadUrl(string);
        }
        Job job = this.hasReadProtocolsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        ProtocolFragment protocolFragment = this;
        this.hasReadProtocolsJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(protocolFragment), null, null, new AnonymousClass3(string2, null), 3, null);
        Job job2 = this.isSignedJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.isSignedJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(protocolFragment), null, null, new AnonymousClass4(null), 3, null);
    }
}
