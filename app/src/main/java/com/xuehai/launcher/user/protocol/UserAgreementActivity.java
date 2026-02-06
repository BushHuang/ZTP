package com.xuehai.launcher.user.protocol;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.customview.widget.Openable;
import androidx.databinding.DataBindingUtil;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.ActivityKt;
import androidx.navigation.ui.AppBarConfiguration;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.ext.ViewExt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.databinding.UserAgreementActBinding;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/user/protocol/UserAgreementActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "myNavController", "Landroidx/navigation/NavController;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "onSupportNavigateUp", "", "statusBarColor", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserAgreementActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private NavController myNavController;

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
        NavController navController;
        UserAgreementActBinding userAgreementActBinding = (UserAgreementActBinding) DataBindingUtil.setContentView(this, R.layout.user_agreement_act);
        UserAgreementActivity userAgreementActivity = this;
        Toolbar toolbar = userAgreementActBinding.toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "binding.toolbar");
        AppCompatActivityExtKt.setupActionBar(userAgreementActivity, toolbar, new Function1<ActionBar, Unit>() {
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
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host);
        if (navHostFragment == null || (navController = navHostFragment.getNavController()) == null) {
            return;
        }
        this.myNavController = navController;
        NavGraph graph = navController.getGraph();
        Intrinsics.checkNotNullExpressionValue(graph, "navController.graph");
        final UserAgreementActivity$init$$inlined$AppBarConfiguration$default$1 userAgreementActivity$init$$inlined$AppBarConfiguration$default$1 = new Function0<Boolean>() {
            @Override
            public Boolean invoke() {
                return Boolean.valueOf(invoke2());
            }

            public final boolean invoke2() {
                return false;
            }
        };
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder(graph).setOpenableLayout((Openable) null).setFallbackOnNavigateUpListener(new AppBarConfiguration.OnNavigateUpListener() {
            @Override
            public final boolean onNavigateUp() {
                Object objInvoke = userAgreementActivity$init$$inlined$AppBarConfiguration$default$1.invoke();
                Intrinsics.checkExpressionValueIsNotNull(objInvoke, "invoke(...)");
                return ((Boolean) objInvoke).booleanValue();
            }
        }).build();
        Intrinsics.checkExpressionValueIsNotNull(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        ActivityKt.setupActionBarWithNavController(userAgreementActivity, navController, appBarConfigurationBuild);
        TextView textView = userAgreementActBinding.sureTv;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        TextView textView2 = textView;
        ViewExt.setRippleColor$default(textView2, null, 1, null);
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
                this.this$0.onBackPressed();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = this.myNavController;
        return navController != null ? navController.navigateUp() : super.onSupportNavigateUp();
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
