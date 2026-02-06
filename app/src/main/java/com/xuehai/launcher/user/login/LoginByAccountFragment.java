package com.xuehai.launcher.user.login;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.xh.inputmethod.InputMethodConfig;
import com.xh.inputmethod.constant.BooleanExtras;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.ext.XXPermissionsExtKt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.entity.LoginRequest;
import com.xuehai.launcher.data.util.InputMethodUtil;
import com.xuehai.launcher.data.util.TextWatchAdapter;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.databinding.UserLoginByAccountFragBinding;
import com.xuehai.launcher.user.utils.QrUtil;
import com.xuehai.launcher.user.utils.UserCenterExtKt;
import com.zaze.utils.ZOnClickHelper;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0011\u0010\u0012¨\u0006\""}, d2 = {"Lcom/xuehai/launcher/user/login/LoginByAccountFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "dataBinding", "Lcom/xuehai/launcher/user/databinding/UserLoginByAccountFragBinding;", "loginViewModel", "Lcom/xuehai/launcher/user/login/LoginViewModel;", "getLoginViewModel", "()Lcom/xuehai/launcher/user/login/LoginViewModel;", "loginViewModel$delegate", "Lkotlin/Lazy;", "qrScannerRequest", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "viewModel", "Lcom/xuehai/launcher/user/login/LoginByAccountViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/login/LoginByAccountViewModel;", "viewModel$delegate", "getInputAccountName", "", "getInputPassword", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoginByAccountFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private UserLoginByAccountFragBinding dataBinding;

    private final Lazy loginViewModel;
    private final ActivityResultLauncher<Intent> qrScannerRequest;

    private final Lazy viewModel;

    public LoginByAccountFragment() {
        final LoginByAccountFragment loginByAccountFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return loginByAccountFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.loginViewModel = FragmentExtKt.createMyViewModelLazy(loginByAccountFragment, function0, Reflection.getOrCreateKotlinClass(LoginViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = loginByAccountFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = loginByAccountFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
        this.viewModel = FragmentExtKt.createMyViewModelLazy(loginByAccountFragment, new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return loginByAccountFragment.getActivity();
            }
        }, Reflection.getOrCreateKotlinClass(LoginByAccountViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = loginByAccountFragment.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "this.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        });
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() {
            @Override
            public final void onActivityResult(Object obj) {
                LoginByAccountFragment.m1357qrScannerRequest$lambda0(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…annerResult(it)\n        }");
        this.qrScannerRequest = activityResultLauncherRegisterForActivityResult;
    }

    private final String getInputAccountName() {
        UserLoginByAccountFragBinding userLoginByAccountFragBinding = this.dataBinding;
        if (userLoginByAccountFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding = null;
        }
        String string = userLoginByAccountFragBinding.loginAccountEdt.getText().toString();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    private final String getInputPassword() {
        UserLoginByAccountFragBinding userLoginByAccountFragBinding = this.dataBinding;
        if (userLoginByAccountFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding = null;
        }
        return userLoginByAccountFragBinding.loginPasswordEdt.getText().toString();
    }

    private final LoginViewModel getLoginViewModel() {
        return (LoginViewModel) this.loginViewModel.getValue();
    }

    private final LoginByAccountViewModel getViewModel() {
        return (LoginByAccountViewModel) this.viewModel.getValue();
    }

    private static final boolean m1349onCreateView$lambda1(LoginByAccountFragment loginByAccountFragment, View view) {
        Intrinsics.checkNotNullParameter(loginByAccountFragment, "this$0");
        loginByAccountFragment.getLoginViewModel().doCheckDeviceIsValid();
        return true;
    }

    private static final void m1350onViewCreated$lambda2(LoginByAccountFragment loginByAccountFragment, String str) {
        Intrinsics.checkNotNullParameter(loginByAccountFragment, "this$0");
        String str2 = str;
        if (!(str2 == null || str2.length() == 0)) {
            UserLoginByAccountFragBinding userLoginByAccountFragBinding = loginByAccountFragment.dataBinding;
            UserLoginByAccountFragBinding userLoginByAccountFragBinding2 = null;
            if (userLoginByAccountFragBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                userLoginByAccountFragBinding = null;
            }
            userLoginByAccountFragBinding.loginAccountEdt.setText(str2);
            UserLoginByAccountFragBinding userLoginByAccountFragBinding3 = loginByAccountFragment.dataBinding;
            if (userLoginByAccountFragBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                userLoginByAccountFragBinding3 = null;
            }
            EditText editText = userLoginByAccountFragBinding3.loginAccountEdt;
            UserLoginByAccountFragBinding userLoginByAccountFragBinding4 = loginByAccountFragment.dataBinding;
            if (userLoginByAccountFragBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            } else {
                userLoginByAccountFragBinding2 = userLoginByAccountFragBinding4;
            }
            editText.setSelection(userLoginByAccountFragBinding2.loginAccountEdt.getText().length());
        }
        loginByAccountFragment.getLoginViewModel().processUserAgreement(loginByAccountFragment.getInputAccountName());
    }

    private static final void m1351onViewCreated$lambda4(LoginByAccountFragment loginByAccountFragment, String str) {
        Intrinsics.checkNotNullParameter(loginByAccountFragment, "this$0");
        if (str != null) {
            UserLoginByAccountFragBinding userLoginByAccountFragBinding = loginByAccountFragment.dataBinding;
            if (userLoginByAccountFragBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                userLoginByAccountFragBinding = null;
            }
            userLoginByAccountFragBinding.loginPasswordEdt.setText(str);
        }
    }

    private static final void m1352onViewCreated$lambda5(LoginByAccountFragment loginByAccountFragment, Object obj) {
        Intrinsics.checkNotNullParameter(loginByAccountFragment, "this$0");
        LoginViewModel loginViewModel = loginByAccountFragment.getLoginViewModel();
        LoginRequest.Companion companion = LoginRequest.INSTANCE;
        String inputAccountName = loginByAccountFragment.getInputAccountName();
        String inputPassword = loginByAccountFragment.getInputPassword();
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        loginViewModel.login(companion.passwordLogin(inputAccountName, inputPassword, deviceId));
    }

    private static final void m1353onViewCreated$lambda6(LoginByAccountFragment loginByAccountFragment, Boolean bool) {
        Intrinsics.checkNotNullParameter(loginByAccountFragment, "this$0");
        UserLoginByAccountFragBinding userLoginByAccountFragBinding = loginByAccountFragment.dataBinding;
        if (userLoginByAccountFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding = null;
        }
        ImageView imageView = userLoginByAccountFragBinding.loginPointIv;
        Intrinsics.checkNotNullExpressionValue(imageView, "dataBinding.loginPointIv");
        ViewExtKt.showView(imageView, bool);
    }

    private static final void m1354onViewCreated$lambda7(LoginByAccountFragment loginByAccountFragment, String str) {
        Intrinsics.checkNotNullParameter(loginByAccountFragment, "this$0");
        UserLoginByAccountFragBinding userLoginByAccountFragBinding = loginByAccountFragment.dataBinding;
        if (userLoginByAccountFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding = null;
        }
        userLoginByAccountFragBinding.loginTipTv.setText(str);
    }

    private static final void m1355onViewCreated$lambda9(final LoginByAccountFragment loginByAccountFragment, Boolean bool) {
        Intrinsics.checkNotNullParameter(loginByAccountFragment, "this$0");
        UserLoginByAccountFragBinding userLoginByAccountFragBinding = null;
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            UserLoginByAccountFragBinding userLoginByAccountFragBinding2 = loginByAccountFragment.dataBinding;
            if (userLoginByAccountFragBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                userLoginByAccountFragBinding2 = null;
            }
            userLoginByAccountFragBinding2.loginQrScannerIv.setVisibility(0);
            UserLoginByAccountFragBinding userLoginByAccountFragBinding3 = loginByAccountFragment.dataBinding;
            if (userLoginByAccountFragBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            } else {
                userLoginByAccountFragBinding = userLoginByAccountFragBinding3;
            }
            ZOnClickHelper.setOnClickListener(userLoginByAccountFragBinding.loginQrScannerIv, new View.OnClickListener() {
                @Override
                public final void onClick(View view) throws NoSuchMethodException, SecurityException {
                    LoginByAccountFragment.m1356onViewCreated$lambda9$lambda8(this.f$0, view);
                }
            });
            return;
        }
        UserLoginByAccountFragBinding userLoginByAccountFragBinding4 = loginByAccountFragment.dataBinding;
        if (userLoginByAccountFragBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding4 = null;
        }
        userLoginByAccountFragBinding4.loginQrScannerIv.setVisibility(8);
        UserLoginByAccountFragBinding userLoginByAccountFragBinding5 = loginByAccountFragment.dataBinding;
        if (userLoginByAccountFragBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding5 = null;
        }
        userLoginByAccountFragBinding5.loginQrScannerIv.setOnClickListener(null);
    }

    private static final void m1356onViewCreated$lambda9$lambda8(final LoginByAccountFragment loginByAccountFragment, View view) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(loginByAccountFragment, "this$0");
        if (loginByAccountFragment.getLoginViewModel().checkAndActiveAdmin()) {
            FragmentActivity fragmentActivityRequireActivity = loginByAccountFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
            XXPermissionsExtKt.requestCameraPermission$default(fragmentActivityRequireActivity, null, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    BuryDetail.onClick("10003");
                    this.this$0.qrScannerRequest.launch(QrUtil.createScanIntent(this.this$0.requireContext()));
                }
            }, 1, null);
        }
    }

    private static final void m1357qrScannerRequest$lambda0(LoginByAccountFragment loginByAccountFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(loginByAccountFragment, "this$0");
        LoginByAccountViewModel viewModel = loginByAccountFragment.getViewModel();
        Intrinsics.checkNotNullExpressionValue(activityResult, "it");
        viewModel.qrScannerResult(activityResult);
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
        UserLoginByAccountFragBinding userLoginByAccountFragBindingInflate = UserLoginByAccountFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(userLoginByAccountFragBindingInflate, "inflate(inflater, container, false)");
        this.dataBinding = userLoginByAccountFragBindingInflate;
        UserLoginByAccountFragBinding userLoginByAccountFragBinding = null;
        if (userLoginByAccountFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBindingInflate = null;
        }
        userLoginByAccountFragBindingInflate.setViewModel(getViewModel());
        UserLoginByAccountFragBinding userLoginByAccountFragBinding2 = this.dataBinding;
        if (userLoginByAccountFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding2 = null;
        }
        userLoginByAccountFragBinding2.setLifecycleOwner(this);
        UserLoginByAccountFragBinding userLoginByAccountFragBinding3 = this.dataBinding;
        if (userLoginByAccountFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding3 = null;
        }
        userLoginByAccountFragBinding3.loginTv.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                return LoginByAccountFragment.m1349onCreateView$lambda1(this.f$0, view);
            }
        });
        UserLoginByAccountFragBinding userLoginByAccountFragBinding4 = this.dataBinding;
        if (userLoginByAccountFragBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding4 = null;
        }
        TextView textView = userLoginByAccountFragBinding4.loginByAccountBtn;
        Intrinsics.checkNotNullExpressionValue(textView, "dataBinding.loginByAccountBtn");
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
                FragmentActivity activity;
                Intrinsics.checkNotNullParameter(view, "it");
                LoginByAccountFragment loginByAccountFragment = LoginByAccountFragment.this;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    activity = loginByAccountFragment.getActivity();
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
                if (activity == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.base.AbsActivity");
                }
                ((AbsActivity) activity).progress(loginByAccountFragment.getString(R.string.user_login_waiting));
                Result.m1512constructorimpl(Unit.INSTANCE);
                InputMethodUtil.dismiss(LoginByAccountFragment.this.requireActivity());
                LoginViewModel loginViewModel = LoginByAccountFragment.this.getLoginViewModel();
                LoginRequest.Companion companion3 = LoginRequest.INSTANCE;
                String inputAccountName = LoginByAccountFragment.this.getInputAccountName();
                String inputPassword = LoginByAccountFragment.this.getInputPassword();
                String deviceId = XhApplication.getInstance().getDeviceId();
                Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
                loginViewModel.login(companion3.passwordLogin(inputAccountName, inputPassword, deviceId));
            }
        });
        UserLoginByAccountFragBinding userLoginByAccountFragBinding5 = this.dataBinding;
        if (userLoginByAccountFragBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding5 = null;
        }
        userLoginByAccountFragBinding5.loginForgetPwdTv.setVisibility(0);
        UserLoginByAccountFragBinding userLoginByAccountFragBinding6 = this.dataBinding;
        if (userLoginByAccountFragBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding6 = null;
        }
        TextView textView2 = userLoginByAccountFragBinding6.loginForgetPwdTv;
        Intrinsics.checkNotNullExpressionValue(textView2, "dataBinding.loginForgetPwdTv");
        ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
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
                BuryDetail.onClick("10004");
                Postcard postcardBuild = ZRouter.build("/library/password/forget");
                LoginByAccountFragment loginByAccountFragment = LoginByAccountFragment.this;
                Bundle bundle = new Bundle();
                bundle.putString("account", loginByAccountFragment.getInputAccountName());
                postcardBuild.setExtras(bundle);
                Postcard.navigate$default(postcardBuild, LoginByAccountFragment.this.getActivity(), 0, null, 6, null);
            }
        });
        UserLoginByAccountFragBinding userLoginByAccountFragBinding7 = this.dataBinding;
        if (userLoginByAccountFragBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding7 = null;
        }
        userLoginByAccountFragBinding7.loginAccountEdt.addTextChangedListener(new TextWatchAdapter(new Function1<Editable, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Editable editable) {
                invoke2(editable);
                return Unit.INSTANCE;
            }

            public final void invoke2(Editable editable) {
                LoginByAccountFragment.this.getLoginViewModel().processUserAgreement(LoginByAccountFragment.this.getInputAccountName());
            }
        }));
        UserLoginByAccountFragBinding userLoginByAccountFragBinding8 = this.dataBinding;
        if (userLoginByAccountFragBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding8 = null;
        }
        InputMethodConfig.updateInputExtras(userLoginByAccountFragBinding8.loginAccountEdt, BooleanExtras.SUGGESTION_ENABLE, false);
        UserLoginByAccountFragBinding userLoginByAccountFragBinding9 = this.dataBinding;
        if (userLoginByAccountFragBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            userLoginByAccountFragBinding = userLoginByAccountFragBinding9;
        }
        View root = userLoginByAccountFragBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "dataBinding.root");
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
        getViewModel().getAccountNameData().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginByAccountFragment.m1350onViewCreated$lambda2(this.f$0, (String) obj);
            }
        });
        getViewModel().getPasswordData().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginByAccountFragment.m1351onViewCreated$lambda4(this.f$0, (String) obj);
            }
        });
        getViewModel().getLoginAction().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginByAccountFragment.m1352onViewCreated$lambda5(this.f$0, obj);
            }
        });
        getLoginViewModel().getShowRedPoint().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginByAccountFragment.m1353onViewCreated$lambda6(this.f$0, (Boolean) obj);
            }
        });
        getLoginViewModel().getShowLocalKey().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginByAccountFragment.m1354onViewCreated$lambda7(this.f$0, (String) obj);
            }
        });
        getLoginViewModel().getShowQRScanner().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginByAccountFragment.m1355onViewCreated$lambda9(this.f$0, (Boolean) obj);
            }
        });
        UserLoginByAccountFragBinding userLoginByAccountFragBinding = this.dataBinding;
        UserLoginByAccountFragBinding userLoginByAccountFragBinding2 = null;
        if (userLoginByAccountFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginByAccountFragBinding = null;
        }
        EditText editText = userLoginByAccountFragBinding.loginPasswordEdt;
        Intrinsics.checkNotNullExpressionValue(editText, "dataBinding.loginPasswordEdt");
        UserLoginByAccountFragBinding userLoginByAccountFragBinding3 = this.dataBinding;
        if (userLoginByAccountFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            userLoginByAccountFragBinding2 = userLoginByAccountFragBinding3;
        }
        ImageView imageView = userLoginByAccountFragBinding2.loginShowPasswordIv;
        Intrinsics.checkNotNullExpressionValue(imageView, "dataBinding.loginShowPasswordIv");
        UserCenterExtKt.setupPasswordTransformation(editText, imageView);
        getViewModel().loadLocalData();
    }
}
