package com.xuehai.launcher.user.lock;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.vm.UserLockViewModel;
import com.zaze.utils.ZOnClickHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/user/lock/UserLockActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "viewModel", "Lcom/xuehai/launcher/user/vm/UserLockViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "statusBarColor", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserLockActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private UserLockViewModel viewModel;

    private static final void m1329init$lambda1$lambda0(UserLockActivity userLockActivity, View view) {
        Intrinsics.checkNotNullParameter(userLockActivity, "this$0");
        userLockActivity.onBackPressed();
    }

    private static final void m1330init$lambda3$lambda2(UserLockActivity userLockActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(userLockActivity, "this$0");
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            ((ImageView) userLockActivity._$_findCachedViewById(R.id.userLockStatusIv)).setImageResource(R.mipmap.toggle_on_ic);
        } else {
            ((ImageView) userLockActivity._$_findCachedViewById(R.id.userLockStatusIv)).setImageResource(R.mipmap.toggle_off_ic);
        }
    }

    private static final void m1331init$lambda4(UserLockActivity userLockActivity, View view) {
        Intrinsics.checkNotNullParameter(userLockActivity, "this$0");
        UserLockViewModel userLockViewModel = userLockActivity.viewModel;
        if (userLockViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            userLockViewModel = null;
        }
        userLockViewModel.changeLockStatus();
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
        setContentView(R.layout.user_lock_act);
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.userLockToolbar);
        UserLockActivity userLockActivity = this;
        Intrinsics.checkNotNullExpressionValue(toolbar, "it");
        AppCompatActivityExtKt.setupActionBar(userLockActivity, toolbar, new Function1<ActionBar, Unit>() {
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
        toolbar.setNavigationIcon(R.drawable.nav_back_grey_selector);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserLockActivity.m1329init$lambda1$lambda0(this.f$0, view);
            }
        });
        UserLockViewModel userLockViewModel = (UserLockViewModel) ViewModelFactoryKt.obtainViewModel(userLockActivity, UserLockViewModel.class);
        userLockViewModel.getUserLockedStatusData().observe(this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserLockActivity.m1330init$lambda3$lambda2(this.f$0, (Boolean) obj);
            }
        });
        this.viewModel = userLockViewModel;
        ZOnClickHelper.setOnClickListener((ImageView) _$_findCachedViewById(R.id.userLockStatusIv), new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserLockActivity.m1331init$lambda4(this.f$0, view);
            }
        });
        UserLockViewModel userLockViewModel2 = this.viewModel;
        if (userLockViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            userLockViewModel2 = null;
        }
        userLockViewModel2.loadData();
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
