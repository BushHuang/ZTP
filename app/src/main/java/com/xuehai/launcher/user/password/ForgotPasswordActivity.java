package com.xuehai.launcher.user.password;

import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.databinding.UserActivityForgotPasswordBinding;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0014R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/user/password/ForgotPasswordActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "viewModel", "Lcom/xuehai/launcher/user/password/ForgotPasswordViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/password/ForgotPasswordViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "statusBarColor", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ForgotPasswordActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy viewModel;

    public ForgotPasswordActivity() {
        final ForgotPasswordActivity forgotPasswordActivity = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return forgotPasswordActivity;
            }
        }, Reflection.getOrCreateKotlinClass(ForgotPasswordViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = forgotPasswordActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = forgotPasswordActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
    }

    private final ForgotPasswordViewModel getViewModel() {
        return (ForgotPasswordViewModel) this.viewModel.getValue();
    }

    private static final void m1384init$lambda1$lambda0(ForgotPasswordActivity forgotPasswordActivity, View view) {
        Intrinsics.checkNotNullParameter(forgotPasswordActivity, "this$0");
        forgotPasswordActivity.onBackPressed();
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        UserActivityForgotPasswordBinding userActivityForgotPasswordBinding = (UserActivityForgotPasswordBinding) DataBindingUtil.setContentView(this, R.layout.user_activity_forgot_password);
        setContentView(R.layout.user_activity_forgot_password);
        ForgotPasswordActivity forgotPasswordActivity = this;
        Toolbar toolbar = userActivityForgotPasswordBinding.userForgotPasswordToolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "binding.userForgotPasswordToolbar");
        AppCompatActivityExtKt.setupActionBar(forgotPasswordActivity, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
                actionBar.setDisplayHomeAsUpEnabled(true);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        Toolbar toolbar2 = userActivityForgotPasswordBinding.userForgotPasswordToolbar;
        toolbar2.setNavigationIcon(R.drawable.nav_back_grey_selector);
        toolbar2.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ForgotPasswordActivity.m1384init$lambda1$lambda0(this.f$0, view);
            }
        });
        AppCompatActivityExtKt.replaceFragmentInActivity(forgotPasswordActivity, R.id.userForgotPasswordFragment, new InputAccountFragment());
        getViewModel().initAccount(getIntent().getStringExtra("account"));
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
