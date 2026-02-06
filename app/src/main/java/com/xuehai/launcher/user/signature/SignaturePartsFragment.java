package com.xuehai.launcher.user.signature;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.adapter.SignatrueFittingsAdapter;
import com.xuehai.launcher.user.databinding.SignaturePartsFragBinding;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignaturePartsFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/SignaturePartsFragBinding;", "fittingsAdapter", "Lcom/xuehai/launcher/user/adapter/SignatrueFittingsAdapter;", "viewModel", "Lcom/xuehai/launcher/user/signature/SignaturePartsViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/signature/SignaturePartsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "initView", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignaturePartsFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private SignaturePartsFragBinding binding;
    private SignatrueFittingsAdapter fittingsAdapter;

    private final Lazy viewModel;

    public SignaturePartsFragment() {
        final SignaturePartsFragment signaturePartsFragment = this;
        this.viewModel = FragmentExtKt.createMyViewModelLazy(signaturePartsFragment, new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return signaturePartsFragment.getActivity();
            }
        }, Reflection.getOrCreateKotlinClass(SignaturePartsViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = signaturePartsFragment.getViewModelStore();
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

    private final SignaturePartsViewModel getViewModel() {
        return (SignaturePartsViewModel) this.viewModel.getValue();
    }

    private final void initView() {
        SignaturePartsFragBinding signaturePartsFragBinding = this.binding;
        SignaturePartsFragBinding signaturePartsFragBinding2 = null;
        if (signaturePartsFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signaturePartsFragBinding = null;
        }
        signaturePartsFragBinding.rvFittings.setLayoutManager(new LinearLayoutManager(requireContext()));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        this.fittingsAdapter = new SignatrueFittingsAdapter(contextRequireContext, CollectionsKt.emptyList());
        SignaturePartsFragBinding signaturePartsFragBinding3 = this.binding;
        if (signaturePartsFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signaturePartsFragBinding3 = null;
        }
        RecyclerView recyclerView = signaturePartsFragBinding3.rvFittings;
        SignatrueFittingsAdapter signatrueFittingsAdapter = this.fittingsAdapter;
        if (signatrueFittingsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fittingsAdapter");
            signatrueFittingsAdapter = null;
        }
        recyclerView.setAdapter(signatrueFittingsAdapter);
        SignaturePartsFragBinding signaturePartsFragBinding4 = this.binding;
        if (signaturePartsFragBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signaturePartsFragBinding4 = null;
        }
        signaturePartsFragBinding4.checkbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SignaturePartsFragment.m1442initView$lambda2(this.f$0, compoundButton, z);
            }
        });
        SignaturePartsFragBinding signaturePartsFragBinding5 = this.binding;
        if (signaturePartsFragBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signaturePartsFragBinding5 = null;
        }
        TextView textView = signaturePartsFragBinding5.submitTv;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.submitTv");
        ViewExtKt.onClick(textView, new Function1<View, Unit>() {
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
                FragmentKt.findNavController(SignaturePartsFragment.this).navigate(SignaturePartsFragmentDirections.INSTANCE.signatureContactAction());
            }
        });
        SignaturePartsFragBinding signaturePartsFragBinding6 = this.binding;
        if (signaturePartsFragBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            signaturePartsFragBinding2 = signaturePartsFragBinding6;
        }
        signaturePartsFragBinding2.tvBaseOfflineRefresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SignaturePartsFragment.m1443initView$lambda3(this.f$0, view);
            }
        });
    }

    private static final void m1442initView$lambda2(SignaturePartsFragment signaturePartsFragment, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(signaturePartsFragment, "this$0");
        SignaturePartsFragBinding signaturePartsFragBinding = signaturePartsFragment.binding;
        if (signaturePartsFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signaturePartsFragBinding = null;
        }
        signaturePartsFragBinding.submitTv.setEnabled(z);
    }

    private static final void m1443initView$lambda3(SignaturePartsFragment signaturePartsFragment, View view) {
        Intrinsics.checkNotNullParameter(signaturePartsFragment, "this$0");
        signaturePartsFragment.getViewModel().m1447getFittingsList();
    }

    private static final void m1445onViewCreated$lambda0(SignaturePartsFragment signaturePartsFragment, List list) {
        Intrinsics.checkNotNullParameter(signaturePartsFragment, "this$0");
        SignatrueFittingsAdapter signatrueFittingsAdapter = signaturePartsFragment.fittingsAdapter;
        if (signatrueFittingsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fittingsAdapter");
            signatrueFittingsAdapter = null;
        }
        signatrueFittingsAdapter.setDataList(list);
    }

    private static final void m1446onViewCreated$lambda1(SignaturePartsFragment signaturePartsFragment, Boolean bool) {
        Intrinsics.checkNotNullParameter(signaturePartsFragment, "this$0");
        SignaturePartsFragBinding signaturePartsFragBinding = signaturePartsFragment.binding;
        if (signaturePartsFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signaturePartsFragBinding = null;
        }
        LinearLayout linearLayout = signaturePartsFragBinding.offlineLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "binding.offlineLayout");
        ViewExtKt.showView(linearLayout, bool);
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
        SignaturePartsFragBinding signaturePartsFragBindingInflate = SignaturePartsFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(signaturePartsFragBindingInflate, "inflate(inflater, container, false)");
        this.binding = signaturePartsFragBindingInflate;
        SignaturePartsFragBinding signaturePartsFragBinding = null;
        if (signaturePartsFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signaturePartsFragBindingInflate = null;
        }
        signaturePartsFragBindingInflate.setTitle(getResources().getText(R.string.user_please_sure_fittings_all_in_readiness).toString());
        SignaturePartsFragBinding signaturePartsFragBinding2 = this.binding;
        if (signaturePartsFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signaturePartsFragBinding2 = null;
        }
        signaturePartsFragBinding2.setLifecycleOwner(this);
        SignaturePartsFragBinding signaturePartsFragBinding3 = this.binding;
        if (signaturePartsFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            signaturePartsFragBinding = signaturePartsFragBinding3;
        }
        View root = signaturePartsFragBinding.getRoot();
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
        initView();
        getViewModel().getFittingsList().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SignaturePartsFragment.m1445onViewCreated$lambda0(this.f$0, (List) obj);
            }
        });
        getViewModel().isShowErrorFragment().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SignaturePartsFragment.m1446onViewCreated$lambda1(this.f$0, (Boolean) obj);
            }
        });
        getViewModel().m1447getFittingsList();
    }
}
