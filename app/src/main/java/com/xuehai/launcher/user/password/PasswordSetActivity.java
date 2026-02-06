package com.xuehai.launcher.user.password;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ActivityUtil;
import com.xuehai.launcher.data.util.TextWatchAdapter;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.databinding.UserFragmentSetNewPasswordBinding;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordSetActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/UserFragmentSetNewPasswordBinding;", "viewModel", "Lcom/xuehai/launcher/user/password/PasswordSetViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "statusBarColor", "", "verifyPassword", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PasswordSetActivity extends AbsActivity {
    private static final String ACCOUNT = "account";

    public static final Companion INSTANCE = new Companion(null);
    private static final String PHONE_NUMBER = "phoneNumber";
    private static final String VERIFY_CODE = "verifyCode";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private UserFragmentSetNewPasswordBinding binding;
    private PasswordSetViewModel viewModel;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004J\"\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordSetActivity$Companion;", "", "()V", "ACCOUNT", "", "PHONE_NUMBER", "VERIFY_CODE", "startByPhone", "", "context", "Landroid/content/Context;", "account", "phoneNumber", "verifyCode", "startByVerifyCode", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startByPhone(Context context, String account, String phoneNumber, String verifyCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) PasswordSetActivity.class);
            intent.putExtra("account", account);
            intent.putExtra("phoneNumber", phoneNumber);
            intent.putExtra("verifyCode", verifyCode);
            intent.putExtra("verifyCode", verifyCode);
            ActivityUtil.startActivity(context, intent);
        }

        public final void startByVerifyCode(Context context, String account, String verifyCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) PasswordSetActivity.class);
            intent.putExtra("account", account);
            intent.putExtra("verifyCode", verifyCode);
            ActivityUtil.startActivity(context, intent);
        }
    }

    private static final void m1400init$lambda1$lambda0(PasswordSetActivity passwordSetActivity, View view) {
        Intrinsics.checkNotNullParameter(passwordSetActivity, "this$0");
        passwordSetActivity.onBackPressed();
    }

    private final void verifyPassword() {
        boolean z;
        UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding = this.binding;
        UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding2 = null;
        if (userFragmentSetNewPasswordBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userFragmentSetNewPasswordBinding = null;
        }
        TextView textView = userFragmentSetNewPasswordBinding.userForgotPasswordFinish;
        UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding3 = this.binding;
        if (userFragmentSetNewPasswordBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userFragmentSetNewPasswordBinding3 = null;
        }
        if (TextUtils.isEmpty(userFragmentSetNewPasswordBinding3.userEtPassword.getText())) {
            z = false;
        } else {
            UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding4 = this.binding;
            if (userFragmentSetNewPasswordBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                userFragmentSetNewPasswordBinding2 = userFragmentSetNewPasswordBinding4;
            }
            if (!TextUtils.isEmpty(userFragmentSetNewPasswordBinding2.userEtPasswordAgain.getText())) {
                z = true;
            }
        }
        textView.setEnabled(z);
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
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.user_fragment_set_new_password);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(this, R.l…ragment_set_new_password)");
        UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding = (UserFragmentSetNewPasswordBinding) contentView;
        this.binding = userFragmentSetNewPasswordBinding;
        PasswordSetActivity passwordSetActivity = this;
        UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding2 = null;
        if (userFragmentSetNewPasswordBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userFragmentSetNewPasswordBinding = null;
        }
        Toolbar toolbar = userFragmentSetNewPasswordBinding.passwordSetToolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "binding.passwordSetToolbar");
        AppCompatActivityExtKt.setupActionBar(passwordSetActivity, toolbar, new Function1<ActionBar, Unit>() {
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
        UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding3 = this.binding;
        if (userFragmentSetNewPasswordBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userFragmentSetNewPasswordBinding3 = null;
        }
        Toolbar toolbar2 = userFragmentSetNewPasswordBinding3.passwordSetToolbar;
        toolbar2.setNavigationIcon(R.drawable.nav_back_grey_selector);
        toolbar2.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                PasswordSetActivity.m1400init$lambda1$lambda0(this.f$0, view);
            }
        });
        PasswordSetViewModel passwordSetViewModel = (PasswordSetViewModel) ViewModelFactoryKt.obtainViewModel(passwordSetActivity, PasswordSetViewModel.class);
        this.viewModel = passwordSetViewModel;
        if (passwordSetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            passwordSetViewModel = null;
        }
        passwordSetViewModel.setup(getIntent().getStringExtra("account"), getIntent().getStringExtra("phoneNumber"), getIntent().getStringExtra("verifyCode"));
        TextWatchAdapter textWatchAdapter = new TextWatchAdapter(new Function1<Editable, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Editable editable) {
                invoke2(editable);
                return Unit.INSTANCE;
            }

            public final void invoke2(Editable editable) {
                this.this$0.verifyPassword();
            }
        });
        UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding4 = this.binding;
        if (userFragmentSetNewPasswordBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userFragmentSetNewPasswordBinding4 = null;
        }
        TextWatchAdapter textWatchAdapter2 = textWatchAdapter;
        userFragmentSetNewPasswordBinding4.userEtPasswordAgain.addTextChangedListener(textWatchAdapter2);
        UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding5 = this.binding;
        if (userFragmentSetNewPasswordBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userFragmentSetNewPasswordBinding5 = null;
        }
        userFragmentSetNewPasswordBinding5.userEtPassword.addTextChangedListener(textWatchAdapter2);
        UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding6 = this.binding;
        if (userFragmentSetNewPasswordBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userFragmentSetNewPasswordBinding6 = null;
        }
        TextView textView = userFragmentSetNewPasswordBinding6.userForgotPasswordFinish;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.userForgotPasswordFinish");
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
                PasswordSetViewModel passwordSetViewModel2 = PasswordSetActivity.this.viewModel;
                UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding7 = null;
                if (passwordSetViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    passwordSetViewModel2 = null;
                }
                UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding8 = PasswordSetActivity.this.binding;
                if (userFragmentSetNewPasswordBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    userFragmentSetNewPasswordBinding8 = null;
                }
                String string = userFragmentSetNewPasswordBinding8.userEtPassword.getText().toString();
                UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding9 = PasswordSetActivity.this.binding;
                if (userFragmentSetNewPasswordBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    userFragmentSetNewPasswordBinding7 = userFragmentSetNewPasswordBinding9;
                }
                passwordSetViewModel2.commit(string, userFragmentSetNewPasswordBinding7.userEtPasswordAgain.getText().toString());
            }
        });
        UserFragmentSetNewPasswordBinding userFragmentSetNewPasswordBinding7 = this.binding;
        if (userFragmentSetNewPasswordBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            userFragmentSetNewPasswordBinding2 = userFragmentSetNewPasswordBinding7;
        }
        userFragmentSetNewPasswordBinding2.userForgotPasswordFinish.setEnabled(false);
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
