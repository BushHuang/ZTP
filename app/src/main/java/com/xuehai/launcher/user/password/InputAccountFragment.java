package com.xuehai.launcher.user.password;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.TextWatchAdapter;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.databinding.UserFragmentInputAccountBinding;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/user/password/InputAccountFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/UserFragmentInputAccountBinding;", "viewModel", "Lcom/xuehai/launcher/user/password/ForgotPasswordViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/password/ForgotPasswordViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class InputAccountFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private UserFragmentInputAccountBinding binding;

    private final Lazy viewModel;

    public InputAccountFragment() {
        final InputAccountFragment inputAccountFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return inputAccountFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = FragmentExtKt.createMyViewModelLazy(inputAccountFragment, function0, Reflection.getOrCreateKotlinClass(ForgotPasswordViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = inputAccountFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = inputAccountFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
    }

    private final ForgotPasswordViewModel getViewModel() {
        return (ForgotPasswordViewModel) this.viewModel.getValue();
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
        UserFragmentInputAccountBinding userFragmentInputAccountBindingInflate = UserFragmentInputAccountBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(userFragmentInputAccountBindingInflate, "inflate(inflater, container, false)");
        this.binding = userFragmentInputAccountBindingInflate;
        if (userFragmentInputAccountBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userFragmentInputAccountBindingInflate = null;
        }
        View root = userFragmentInputAccountBindingInflate.getRoot();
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
        UserFragmentInputAccountBinding userFragmentInputAccountBinding = this.binding;
        UserFragmentInputAccountBinding userFragmentInputAccountBinding2 = null;
        if (userFragmentInputAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userFragmentInputAccountBinding = null;
        }
        userFragmentInputAccountBinding.userEtAccount.setText(getViewModel().getAccount());
        UserFragmentInputAccountBinding userFragmentInputAccountBinding3 = this.binding;
        if (userFragmentInputAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userFragmentInputAccountBinding3 = null;
        }
        userFragmentInputAccountBinding3.userEtAccount.setEnabled(getViewModel().getAccountEnable());
        UserFragmentInputAccountBinding userFragmentInputAccountBinding4 = this.binding;
        if (userFragmentInputAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userFragmentInputAccountBinding4 = null;
        }
        userFragmentInputAccountBinding4.userEtAccount.addTextChangedListener(new TextWatchAdapter(new Function1<Editable, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Editable editable) {
                invoke2(editable);
                return Unit.INSTANCE;
            }

            public final void invoke2(Editable editable) {
                UserFragmentInputAccountBinding userFragmentInputAccountBinding5 = InputAccountFragment.this.binding;
                if (userFragmentInputAccountBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    userFragmentInputAccountBinding5 = null;
                }
                userFragmentInputAccountBinding5.userInputAccountNext.setEnabled(!TextUtils.isEmpty(editable != null ? editable.toString() : null));
            }
        }));
        UserFragmentInputAccountBinding userFragmentInputAccountBinding5 = this.binding;
        if (userFragmentInputAccountBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userFragmentInputAccountBinding5 = null;
        }
        TextView textView = userFragmentInputAccountBinding5.userInputAccountNext;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.userInputAccountNext");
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
                String string;
                Intrinsics.checkNotNullParameter(view2, "it");
                ForgotPasswordViewModel viewModel = InputAccountFragment.this.getViewModel();
                UserFragmentInputAccountBinding userFragmentInputAccountBinding6 = InputAccountFragment.this.binding;
                if (userFragmentInputAccountBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    userFragmentInputAccountBinding6 = null;
                }
                Editable text = userFragmentInputAccountBinding6.userEtAccount.getText();
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                viewModel.inputAccountFinish(string);
            }
        });
        UserFragmentInputAccountBinding userFragmentInputAccountBinding6 = this.binding;
        if (userFragmentInputAccountBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            userFragmentInputAccountBinding2 = userFragmentInputAccountBinding6;
        }
        userFragmentInputAccountBinding2.userInputAccountNext.setEnabled(!getViewModel().getAccountEnable());
    }
}
