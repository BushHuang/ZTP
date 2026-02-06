package com.xuehai.launcher.user.security.question;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.data.util.InputMethodUtil;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\rH\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/user/security/question/SecurityQuestionActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "adapter", "Lcom/xuehai/launcher/user/security/question/SecurityQuestionAdapter;", "viewModel", "Lcom/xuehai/launcher/user/security/question/SecurityQuestionViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "statusBarColor", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SecurityQuestionActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private SecurityQuestionAdapter adapter;
    private SecurityQuestionViewModel viewModel;

    private static final void m1425init$lambda2$lambda1(SecurityQuestionActivity securityQuestionActivity, SecurityQuestionViewModel securityQuestionViewModel, List list) {
        Intrinsics.checkNotNullParameter(securityQuestionActivity, "this$0");
        Intrinsics.checkNotNullParameter(securityQuestionViewModel, "$vm");
        SecurityQuestionActivity securityQuestionActivity2 = securityQuestionActivity;
        ((RecyclerView) securityQuestionActivity._$_findCachedViewById(R.id.securityQuestionRecyclerView)).setLayoutManager(new LinearLayoutManager(securityQuestionActivity2));
        RecyclerView recyclerView = (RecyclerView) securityQuestionActivity._$_findCachedViewById(R.id.securityQuestionRecyclerView);
        SecurityQuestionAdapter securityQuestionAdapter = securityQuestionActivity.adapter;
        if (securityQuestionAdapter == null) {
            securityQuestionAdapter = new SecurityQuestionAdapter(securityQuestionActivity2, list, securityQuestionViewModel);
            securityQuestionActivity.adapter = securityQuestionAdapter;
        }
        recyclerView.setAdapter(securityQuestionAdapter);
    }

    private static final void m1426init$lambda4$lambda3(SecurityQuestionActivity securityQuestionActivity, View view) {
        Intrinsics.checkNotNullParameter(securityQuestionActivity, "this$0");
        InputMethodUtil.dismiss(securityQuestionActivity);
        securityQuestionActivity.onBackPressed();
    }

    private static final void m1427init$lambda5(SecurityQuestionActivity securityQuestionActivity, View view) {
        Intrinsics.checkNotNullParameter(securityQuestionActivity, "this$0");
        SecurityQuestionViewModel securityQuestionViewModel = securityQuestionActivity.viewModel;
        if (securityQuestionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            securityQuestionViewModel = null;
        }
        SecurityQuestionAdapter securityQuestionAdapter = securityQuestionActivity.adapter;
        securityQuestionViewModel.commit(securityQuestionAdapter != null ? securityQuestionAdapter.getDataList() : null);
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
        setContentView(R.layout.activity_security_question);
        SecurityQuestionActivity securityQuestionActivity = this;
        final SecurityQuestionViewModel securityQuestionViewModel = (SecurityQuestionViewModel) ViewModelFactoryKt.obtainViewModel(securityQuestionActivity, SecurityQuestionViewModel.class);
        securityQuestionViewModel.getQuestionsData().observe(this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SecurityQuestionActivity.m1425init$lambda2$lambda1(this.f$0, securityQuestionViewModel, (List) obj);
            }
        });
        this.viewModel = securityQuestionViewModel;
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.securityQuestionToolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "securityQuestionToolbar");
        AppCompatActivityExtKt.setupActionBar(securityQuestionActivity, toolbar, new Function1<ActionBar, Unit>() {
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
        Toolbar toolbar2 = (Toolbar) _$_findCachedViewById(R.id.securityQuestionToolbar);
        toolbar2.setNavigationIcon(R.drawable.nav_back_grey_selector);
        toolbar2.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SecurityQuestionActivity.m1426init$lambda4$lambda3(this.f$0, view);
            }
        });
        BuryDetail.onClick("10213");
        SecurityQuestionViewModel securityQuestionViewModel2 = this.viewModel;
        SecurityQuestionViewModel securityQuestionViewModel3 = null;
        if (securityQuestionViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            securityQuestionViewModel2 = null;
        }
        securityQuestionViewModel2.setup(getIntent().getBooleanExtra("modifyPassword", false), getIntent().getBooleanExtra("statusIsLogin", false));
        SecurityQuestionViewModel securityQuestionViewModel4 = this.viewModel;
        if (securityQuestionViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            securityQuestionViewModel3 = securityQuestionViewModel4;
        }
        securityQuestionViewModel3.requestQuestion();
        ((TextView) _$_findCachedViewById(R.id.securityQuestionSubmitBtn)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SecurityQuestionActivity.m1427init$lambda5(this.f$0, view);
            }
        });
    }

    @Override
    public void onBackPressed() {
        setResult(0);
        BuryDetail.onClick("10214");
        super.onBackPressed();
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
