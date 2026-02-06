package com.xuehai.launcher.user.password;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\f\u001a\u00020\rH\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordModifyByQuestionActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "account", "", "viewModel", "Lcom/xuehai/launcher/user/password/PasswordModifyByQuestionViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "statusBarColor", "", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PasswordModifyByQuestionActivity extends AbsActivity {
    private static final String ACCOUNT = "account";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private String account;
    private PasswordModifyByQuestionViewModel viewModel;

    private static final void m1396init$lambda1$lambda0(PasswordModifyByQuestionActivity passwordModifyByQuestionActivity, String str) {
        Intrinsics.checkNotNullParameter(passwordModifyByQuestionActivity, "this$0");
        PasswordSetActivity.INSTANCE.startByVerifyCode(passwordModifyByQuestionActivity, passwordModifyByQuestionActivity.account, str);
    }

    private static final void m1397init$lambda3$lambda2(PasswordModifyByQuestionActivity passwordModifyByQuestionActivity, View view) {
        Intrinsics.checkNotNullParameter(passwordModifyByQuestionActivity, "this$0");
        passwordModifyByQuestionActivity.onBackPressed();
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
        setContentView(R.layout.password_modify_by_question_act);
        Intent intent = getIntent();
        this.account = intent != null ? intent.getStringExtra("account") : null;
        PasswordModifyByQuestionActivity passwordModifyByQuestionActivity = this;
        PasswordModifyByQuestionViewModel passwordModifyByQuestionViewModel = (PasswordModifyByQuestionViewModel) ViewModelFactoryKt.obtainViewModel(passwordModifyByQuestionActivity, PasswordModifyByQuestionViewModel.class);
        passwordModifyByQuestionViewModel.getVerifyCodeData().observe(this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PasswordModifyByQuestionActivity.m1396init$lambda1$lambda0(this.f$0, (String) obj);
            }
        });
        this.viewModel = passwordModifyByQuestionViewModel;
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.passwordModifyByQuestionToolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "passwordModifyByQuestionToolbar");
        AppCompatActivityExtKt.setupActionBar(passwordModifyByQuestionActivity, toolbar, new Function1<ActionBar, Unit>() {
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
        Toolbar toolbar2 = (Toolbar) _$_findCachedViewById(R.id.passwordModifyByQuestionToolbar);
        toolbar2.setNavigationIcon(R.drawable.nav_back_grey_selector);
        toolbar2.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                PasswordModifyByQuestionActivity.m1397init$lambda3$lambda2(this.f$0, view);
            }
        });
        AppCompatActivityExtKt.replaceFragmentInActivity(passwordModifyByQuestionActivity, R.id.passwordModifyByQuestionLayout, VerifySecurityQuestionFragment.INSTANCE.getInstance(this.account));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        setTheme(ModelFactory.getViewPageModel().getPageTheme().getUserCenter());
        super.onCreate(savedInstanceState);
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
