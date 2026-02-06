package com.xuehai.launcher.user.password;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.event.LogoutEvent;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.InputMethodUtil;
import com.xuehai.launcher.data.util.TextWatchAdapter;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.databinding.ActivityModifyPwdBinding;
import com.xuehai.launcher.user.password.PasswordSetState;
import com.xuehai.launcher.user.utils.UserCenterExtKt;
import com.xuehai.launcher.user.vm.ModifyPwdViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0012\u0010\u0013\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u0014\u001a\u00020\fH\u0014J\b\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/user/password/ModifyPasswordActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/ActivityModifyPwdBinding;", "viewModel", "Lcom/xuehai/launcher/user/vm/ModifyPwdViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/vm/ModifyPwdViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "logout", "event", "Lcom/xuehai/launcher/common/event/LogoutEvent;", "onBackPressed", "onCreate", "onDestroy", "onHomeKeyDown", "statusBarColor", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ModifyPasswordActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ActivityModifyPwdBinding binding;

    private final Lazy viewModel;

    public ModifyPasswordActivity() {
        final ModifyPasswordActivity modifyPasswordActivity = this;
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
                return modifyPasswordActivity;
            }
        }, Reflection.getOrCreateKotlinClass(ModifyPwdViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = modifyPasswordActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = modifyPasswordActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
    }

    private final ModifyPwdViewModel getViewModel() {
        return (ModifyPwdViewModel) this.viewModel.getValue();
    }

    private static final void m1385init$lambda0(ModifyPasswordActivity modifyPasswordActivity, View view) {
        Intrinsics.checkNotNullParameter(modifyPasswordActivity, "this$0");
        InputMethodUtil.dismiss(modifyPasswordActivity);
        modifyPasswordActivity.onBackPressed();
    }

    private static final void m1386init$lambda1(ModifyPasswordActivity modifyPasswordActivity, View view) {
        Intrinsics.checkNotNullParameter(modifyPasswordActivity, "this$0");
        ModifyPwdViewModel viewModel = modifyPasswordActivity.getViewModel();
        ActivityModifyPwdBinding activityModifyPwdBinding = modifyPasswordActivity.binding;
        ActivityModifyPwdBinding activityModifyPwdBinding2 = null;
        if (activityModifyPwdBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding = null;
        }
        String string = activityModifyPwdBinding.etOldPassword.getText().toString();
        ActivityModifyPwdBinding activityModifyPwdBinding3 = modifyPasswordActivity.binding;
        if (activityModifyPwdBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding3 = null;
        }
        String string2 = activityModifyPwdBinding3.etNewPassword.getText().toString();
        ActivityModifyPwdBinding activityModifyPwdBinding4 = modifyPasswordActivity.binding;
        if (activityModifyPwdBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityModifyPwdBinding2 = activityModifyPwdBinding4;
        }
        viewModel.commit(string, string2, activityModifyPwdBinding2.etNewPasswordAgain.getText().toString());
    }

    private static final void m1387init$lambda3(final ModifyPasswordActivity modifyPasswordActivity, View view, boolean z) {
        Intrinsics.checkNotNullParameter(modifyPasswordActivity, "this$0");
        if (z) {
            ActivityModifyPwdBinding activityModifyPwdBinding = modifyPasswordActivity.binding;
            if (activityModifyPwdBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityModifyPwdBinding = null;
            }
            activityModifyPwdBinding.scrollView.postDelayed(new Runnable() {
                @Override
                public final void run() {
                    ModifyPasswordActivity.m1388init$lambda3$lambda2(this.f$0);
                }
            }, 100L);
        }
    }

    private static final void m1388init$lambda3$lambda2(ModifyPasswordActivity modifyPasswordActivity) {
        Intrinsics.checkNotNullParameter(modifyPasswordActivity, "this$0");
        ActivityModifyPwdBinding activityModifyPwdBinding = modifyPasswordActivity.binding;
        ActivityModifyPwdBinding activityModifyPwdBinding2 = null;
        if (activityModifyPwdBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding = null;
        }
        ScrollView scrollView = activityModifyPwdBinding.scrollView;
        ActivityModifyPwdBinding activityModifyPwdBinding3 = modifyPasswordActivity.binding;
        if (activityModifyPwdBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding3 = null;
        }
        float y = activityModifyPwdBinding3.tvFinish.getY();
        ActivityModifyPwdBinding activityModifyPwdBinding4 = modifyPasswordActivity.binding;
        if (activityModifyPwdBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityModifyPwdBinding2 = activityModifyPwdBinding4;
        }
        scrollView.scrollTo(0, (int) (y + activityModifyPwdBinding2.tvFinish.getHeight()));
    }

    private static final void m1389init$lambda4(ModifyPasswordActivity modifyPasswordActivity, PasswordSetState passwordSetState) {
        Intrinsics.checkNotNullParameter(modifyPasswordActivity, "this$0");
        ActivityModifyPwdBinding activityModifyPwdBinding = null;
        if (passwordSetState instanceof PasswordSetState.PasswordOldError) {
            ActivityModifyPwdBinding activityModifyPwdBinding2 = modifyPasswordActivity.binding;
            if (activityModifyPwdBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityModifyPwdBinding = activityModifyPwdBinding2;
            }
            TextView textView = activityModifyPwdBinding.userOldPasswordErrTv;
            Intrinsics.checkNotNullExpressionValue(textView, "binding.userOldPasswordErrTv");
            ViewExtKt.visible(textView);
            return;
        }
        ActivityModifyPwdBinding activityModifyPwdBinding3 = modifyPasswordActivity.binding;
        if (activityModifyPwdBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityModifyPwdBinding = activityModifyPwdBinding3;
        }
        TextView textView2 = activityModifyPwdBinding.userOldPasswordErrTv;
        Intrinsics.checkNotNullExpressionValue(textView2, "binding.userOldPasswordErrTv");
        ViewExtKt.invisible(textView2);
    }

    private static final void m1390init$lambda5(ModifyPasswordActivity modifyPasswordActivity, PasswordSetState passwordSetState) {
        Intrinsics.checkNotNullParameter(modifyPasswordActivity, "this$0");
        ActivityModifyPwdBinding activityModifyPwdBinding = null;
        if (passwordSetState instanceof PasswordSetState.PasswordFormatError) {
            ActivityModifyPwdBinding activityModifyPwdBinding2 = modifyPasswordActivity.binding;
            if (activityModifyPwdBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityModifyPwdBinding2 = null;
            }
            activityModifyPwdBinding2.userNewPasswordErrTv.setText(modifyPasswordActivity.getText(R.string.user_password_err_type_tip1));
            ActivityModifyPwdBinding activityModifyPwdBinding3 = modifyPasswordActivity.binding;
            if (activityModifyPwdBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityModifyPwdBinding = activityModifyPwdBinding3;
            }
            TextView textView = activityModifyPwdBinding.userNewPasswordErrTv;
            Intrinsics.checkNotNullExpressionValue(textView, "binding.userNewPasswordErrTv");
            ViewExtKt.visible(textView);
            return;
        }
        if (!(passwordSetState instanceof PasswordSetState.PasswordNewEqualsOldError)) {
            ActivityModifyPwdBinding activityModifyPwdBinding4 = modifyPasswordActivity.binding;
            if (activityModifyPwdBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityModifyPwdBinding = activityModifyPwdBinding4;
            }
            TextView textView2 = activityModifyPwdBinding.userNewPasswordErrTv;
            Intrinsics.checkNotNullExpressionValue(textView2, "binding.userNewPasswordErrTv");
            ViewExtKt.invisible(textView2);
            return;
        }
        ActivityModifyPwdBinding activityModifyPwdBinding5 = modifyPasswordActivity.binding;
        if (activityModifyPwdBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding5 = null;
        }
        activityModifyPwdBinding5.userNewPasswordErrTv.setText(modifyPasswordActivity.getText(R.string.user_password_err_type_tip2));
        ActivityModifyPwdBinding activityModifyPwdBinding6 = modifyPasswordActivity.binding;
        if (activityModifyPwdBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityModifyPwdBinding = activityModifyPwdBinding6;
        }
        TextView textView3 = activityModifyPwdBinding.userNewPasswordErrTv;
        Intrinsics.checkNotNullExpressionValue(textView3, "binding.userNewPasswordErrTv");
        ViewExtKt.visible(textView3);
    }

    private static final void m1391init$lambda6(ModifyPasswordActivity modifyPasswordActivity, PasswordSetState passwordSetState) {
        Intrinsics.checkNotNullParameter(modifyPasswordActivity, "this$0");
        ActivityModifyPwdBinding activityModifyPwdBinding = null;
        if (passwordSetState instanceof PasswordSetState.PasswordDiffError) {
            ActivityModifyPwdBinding activityModifyPwdBinding2 = modifyPasswordActivity.binding;
            if (activityModifyPwdBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityModifyPwdBinding = activityModifyPwdBinding2;
            }
            TextView textView = activityModifyPwdBinding.userNewPasswordAgainErrTv;
            Intrinsics.checkNotNullExpressionValue(textView, "binding.userNewPasswordAgainErrTv");
            ViewExtKt.visible(textView);
            return;
        }
        ActivityModifyPwdBinding activityModifyPwdBinding3 = modifyPasswordActivity.binding;
        if (activityModifyPwdBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityModifyPwdBinding = activityModifyPwdBinding3;
        }
        TextView textView2 = activityModifyPwdBinding.userNewPasswordAgainErrTv;
        Intrinsics.checkNotNullExpressionValue(textView2, "binding.userNewPasswordAgainErrTv");
        ViewExtKt.invisible(textView2);
    }

    private static final void m1392init$lambda7(ModifyPasswordActivity modifyPasswordActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(modifyPasswordActivity, "this$0");
        ActivityModifyPwdBinding activityModifyPwdBinding = modifyPasswordActivity.binding;
        if (activityModifyPwdBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding = null;
        }
        TextView textView = activityModifyPwdBinding.tvFinish;
        Intrinsics.checkNotNullExpressionValue(bool, "it");
        textView.setEnabled(bool.booleanValue());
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
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_modify_pwd);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(this, R.layout.activity_modify_pwd)");
        this.binding = (ActivityModifyPwdBinding) contentView;
        EventBus.getDefault().register(this);
        ActivityModifyPwdBinding activityModifyPwdBinding = this.binding;
        ActivityModifyPwdBinding activityModifyPwdBinding2 = null;
        if (activityModifyPwdBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding = null;
        }
        activityModifyPwdBinding.tvTitle.setText(R.string.title_modify_pwd);
        ModifyPasswordActivity modifyPasswordActivity = this;
        ActivityModifyPwdBinding activityModifyPwdBinding3 = this.binding;
        if (activityModifyPwdBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding3 = null;
        }
        Toolbar toolbar = activityModifyPwdBinding3.toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "binding.toolbar");
        AppCompatActivityExtKt.setupActionBar(modifyPasswordActivity, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
                actionBar.setDisplayHomeAsUpEnabled(false);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        ActivityModifyPwdBinding activityModifyPwdBinding4 = this.binding;
        if (activityModifyPwdBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding4 = null;
        }
        activityModifyPwdBinding4.toolbar.setNavigationIcon(R.drawable.nav_back_grey_selector);
        ActivityModifyPwdBinding activityModifyPwdBinding5 = this.binding;
        if (activityModifyPwdBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding5 = null;
        }
        activityModifyPwdBinding5.toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ModifyPasswordActivity.m1385init$lambda0(this.f$0, view);
            }
        });
        ActivityModifyPwdBinding activityModifyPwdBinding6 = this.binding;
        if (activityModifyPwdBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding6 = null;
        }
        activityModifyPwdBinding6.tvFinish.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ModifyPasswordActivity.m1386init$lambda1(this.f$0, view);
            }
        });
        ActivityModifyPwdBinding activityModifyPwdBinding7 = this.binding;
        if (activityModifyPwdBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding7 = null;
        }
        activityModifyPwdBinding7.etOldPassword.addTextChangedListener(new TextWatchAdapter(new Function1<Editable, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Editable editable) {
                invoke2(editable);
                return Unit.INSTANCE;
            }

            public final void invoke2(Editable editable) {
                String string;
                ModifyPwdViewModel viewModel = ModifyPasswordActivity.this.getViewModel();
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                viewModel.passwordChange(0, string);
            }
        }));
        ActivityModifyPwdBinding activityModifyPwdBinding8 = this.binding;
        if (activityModifyPwdBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding8 = null;
        }
        EditText editText = activityModifyPwdBinding8.etOldPassword;
        Intrinsics.checkNotNullExpressionValue(editText, "binding.etOldPassword");
        ActivityModifyPwdBinding activityModifyPwdBinding9 = this.binding;
        if (activityModifyPwdBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding9 = null;
        }
        ImageView imageView = activityModifyPwdBinding9.showOldPasswordIv;
        Intrinsics.checkNotNullExpressionValue(imageView, "binding.showOldPasswordIv");
        UserCenterExtKt.setupPasswordTransformation(editText, imageView);
        ActivityModifyPwdBinding activityModifyPwdBinding10 = this.binding;
        if (activityModifyPwdBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding10 = null;
        }
        activityModifyPwdBinding10.etNewPassword.addTextChangedListener(new TextWatchAdapter(new Function1<Editable, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Editable editable) {
                invoke2(editable);
                return Unit.INSTANCE;
            }

            public final void invoke2(Editable editable) {
                String string;
                ModifyPwdViewModel viewModel = ModifyPasswordActivity.this.getViewModel();
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                viewModel.passwordChange(1, string);
            }
        }));
        ActivityModifyPwdBinding activityModifyPwdBinding11 = this.binding;
        if (activityModifyPwdBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding11 = null;
        }
        EditText editText2 = activityModifyPwdBinding11.etNewPassword;
        Intrinsics.checkNotNullExpressionValue(editText2, "binding.etNewPassword");
        ActivityModifyPwdBinding activityModifyPwdBinding12 = this.binding;
        if (activityModifyPwdBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding12 = null;
        }
        ImageView imageView2 = activityModifyPwdBinding12.showNewPasswordIv;
        Intrinsics.checkNotNullExpressionValue(imageView2, "binding.showNewPasswordIv");
        UserCenterExtKt.setupPasswordTransformation(editText2, imageView2);
        ActivityModifyPwdBinding activityModifyPwdBinding13 = this.binding;
        if (activityModifyPwdBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding13 = null;
        }
        activityModifyPwdBinding13.etNewPasswordAgain.addTextChangedListener(new TextWatchAdapter(new Function1<Editable, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Editable editable) {
                invoke2(editable);
                return Unit.INSTANCE;
            }

            public final void invoke2(Editable editable) {
                String string;
                ModifyPwdViewModel viewModel = ModifyPasswordActivity.this.getViewModel();
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                viewModel.passwordChange(2, string);
            }
        }));
        ActivityModifyPwdBinding activityModifyPwdBinding14 = this.binding;
        if (activityModifyPwdBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding14 = null;
        }
        EditText editText3 = activityModifyPwdBinding14.etNewPasswordAgain;
        Intrinsics.checkNotNullExpressionValue(editText3, "binding.etNewPasswordAgain");
        ActivityModifyPwdBinding activityModifyPwdBinding15 = this.binding;
        if (activityModifyPwdBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityModifyPwdBinding15 = null;
        }
        ImageView imageView3 = activityModifyPwdBinding15.showNewRePasswordIv;
        Intrinsics.checkNotNullExpressionValue(imageView3, "binding.showNewRePasswordIv");
        UserCenterExtKt.setupPasswordTransformation(editText3, imageView3);
        ActivityModifyPwdBinding activityModifyPwdBinding16 = this.binding;
        if (activityModifyPwdBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityModifyPwdBinding2 = activityModifyPwdBinding16;
        }
        activityModifyPwdBinding2.etNewPasswordAgain.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public final void onFocusChange(View view, boolean z) {
                ModifyPasswordActivity.m1387init$lambda3(this.f$0, view, z);
            }
        });
        ModifyPasswordActivity modifyPasswordActivity2 = this;
        getViewModel().getOldPasswordSetState().observe(modifyPasswordActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ModifyPasswordActivity.m1389init$lambda4(this.f$0, (PasswordSetState) obj);
            }
        });
        getViewModel().getNewPasswordSetState().observe(modifyPasswordActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ModifyPasswordActivity.m1390init$lambda5(this.f$0, (PasswordSetState) obj);
            }
        });
        getViewModel().getNewPasswordAgainSetState().observe(modifyPasswordActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ModifyPasswordActivity.m1391init$lambda6(this.f$0, (PasswordSetState) obj);
            }
        });
        getViewModel().getEnableState().observe(modifyPasswordActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ModifyPasswordActivity.m1392init$lambda7(this.f$0, (Boolean) obj);
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void logout(LogoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        finish();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        BuryDetail.onClick("10198");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        setTheme(ModelFactory.getViewPageModel().getPageTheme().getUserCenter());
        super.onCreate(savedInstanceState);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public void onHomeKeyDown() {
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
