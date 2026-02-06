package com.xuehai.launcher.user.signature;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.NavArgsLazy;
import androidx.navigation.ViewKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.adapter.SignatrueDeviceInfosAdapter;
import com.xuehai.launcher.user.databinding.SignatureDeviceInfoFragBinding;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureDeviceInfoFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/SignatureDeviceInfoFragBinding;", "viewModel", "Lcom/xuehai/launcher/user/signature/SignatureViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/signature/SignatureViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "module-user_studentToBRelease", "safeArgs", "Lcom/xuehai/launcher/user/signature/SignatureDeviceInfoFragmentArgs;"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureDeviceInfoFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private SignatureDeviceInfoFragBinding binding;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.signature.SignatureDeviceInfoFragment$onViewCreated$3", f = "SignatureDeviceInfoFragment.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SignatureDeviceInfoFragment.this.new AnonymousClass3(continuation);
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
                Flow<List<Map.Entry<String, String>>> deviceInfo = SignatureDeviceInfoFragment.this.getViewModel().getDeviceInfo();
                final SignatureDeviceInfoFragment signatureDeviceInfoFragment = SignatureDeviceInfoFragment.this;
                this.label = 1;
                if (deviceInfo.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((List<? extends Map.Entry<String, String>>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<? extends Map.Entry<String, String>> list, Continuation<? super Unit> continuation) {
                        SignatureDeviceInfoFragBinding signatureDeviceInfoFragBinding = signatureDeviceInfoFragment.binding;
                        if (signatureDeviceInfoFragBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            signatureDeviceInfoFragBinding = null;
                        }
                        RecyclerView recyclerView = signatureDeviceInfoFragBinding.deviceInfoRv;
                        Context contextRequireContext = signatureDeviceInfoFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                        recyclerView.setAdapter(new SignatrueDeviceInfosAdapter(contextRequireContext, list));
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

    public SignatureDeviceInfoFragment() {
        final SignatureDeviceInfoFragment signatureDeviceInfoFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return signatureDeviceInfoFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = FragmentExtKt.createMyViewModelLazy(signatureDeviceInfoFragment, function0, Reflection.getOrCreateKotlinClass(SignatureViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = signatureDeviceInfoFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = signatureDeviceInfoFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
    }

    private final SignatureViewModel getViewModel() {
        return (SignatureViewModel) this.viewModel.getValue();
    }

    private static final void m1438onViewCreated$lambda0(SignatureDeviceInfoFragment signatureDeviceInfoFragment, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(signatureDeviceInfoFragment, "this$0");
        SignatureDeviceInfoFragBinding signatureDeviceInfoFragBinding = signatureDeviceInfoFragment.binding;
        if (signatureDeviceInfoFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureDeviceInfoFragBinding = null;
        }
        signatureDeviceInfoFragBinding.submitTv.setEnabled(z);
    }

    private static final SignatureDeviceInfoFragmentArgs m1439onViewCreated$lambda1(NavArgsLazy<SignatureDeviceInfoFragmentArgs> navArgsLazy) {
        return navArgsLazy.getValue();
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
        SignatureDeviceInfoFragBinding signatureDeviceInfoFragBindingInflate = SignatureDeviceInfoFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(signatureDeviceInfoFragBindingInflate, "inflate(inflater, container, false)");
        this.binding = signatureDeviceInfoFragBindingInflate;
        SignatureDeviceInfoFragBinding signatureDeviceInfoFragBinding = null;
        if (signatureDeviceInfoFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureDeviceInfoFragBindingInflate = null;
        }
        signatureDeviceInfoFragBindingInflate.setTitle(getResources().getText(R.string.user_please_sure_table_is_ok).toString());
        SignatureDeviceInfoFragBinding signatureDeviceInfoFragBinding2 = this.binding;
        if (signatureDeviceInfoFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureDeviceInfoFragBinding2 = null;
        }
        signatureDeviceInfoFragBinding2.setLifecycleOwner(this);
        SignatureDeviceInfoFragBinding signatureDeviceInfoFragBinding3 = this.binding;
        if (signatureDeviceInfoFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            signatureDeviceInfoFragBinding = signatureDeviceInfoFragBinding3;
        }
        View root = signatureDeviceInfoFragBinding.getRoot();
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
        SignatureDeviceInfoFragBinding signatureDeviceInfoFragBinding = this.binding;
        if (signatureDeviceInfoFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureDeviceInfoFragBinding = null;
        }
        signatureDeviceInfoFragBinding.deviceInfoRv.setLayoutManager(new LinearLayoutManager(getActivity()));
        SignatureDeviceInfoFragBinding signatureDeviceInfoFragBinding2 = this.binding;
        if (signatureDeviceInfoFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureDeviceInfoFragBinding2 = null;
        }
        signatureDeviceInfoFragBinding2.checkbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SignatureDeviceInfoFragment.m1438onViewCreated$lambda0(this.f$0, compoundButton, z);
            }
        });
        final SignatureDeviceInfoFragment signatureDeviceInfoFragment = this;
        final int partsStatus = m1439onViewCreated$lambda1(new NavArgsLazy(Reflection.getOrCreateKotlinClass(SignatureDeviceInfoFragmentArgs.class), new Function0<Bundle>() {
            {
                super(0);
            }

            @Override
            public final Bundle invoke() {
                Bundle arguments = signatureDeviceInfoFragment.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + signatureDeviceInfoFragment + " has null arguments");
            }
        })).getPartsStatus();
        SignatureDeviceInfoFragBinding signatureDeviceInfoFragBinding3 = this.binding;
        if (signatureDeviceInfoFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureDeviceInfoFragBinding3 = null;
        }
        TextView textView = signatureDeviceInfoFragBinding3.submitTv;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.submitTv");
        ViewExtKt.onClick(textView, new Function1<View, Unit>() {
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
                SignatureDeviceInfoFragBinding signatureDeviceInfoFragBinding4 = SignatureDeviceInfoFragment.this.binding;
                if (signatureDeviceInfoFragBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    signatureDeviceInfoFragBinding4 = null;
                }
                if (signatureDeviceInfoFragBinding4.checkbox.isChecked()) {
                    if (partsStatus == 1) {
                        ViewKt.findNavController(view2).navigate(SignatureDeviceInfoFragmentDirections.INSTANCE.signaturePartsAction());
                    } else {
                        ViewKt.findNavController(view2).navigate(SignatureDeviceInfoFragmentDirections.INSTANCE.signatureContactAction());
                    }
                }
            }
        });
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new AnonymousClass3(null));
    }
}
