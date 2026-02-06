package com.xuehai.launcher.application.applock.locklist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.application.applock.unlock.AppLockPasswordActivity;
import com.xuehai.launcher.application.databinding.ActivityAppLockListBinding;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.widget.refresh.PullToRefreshView;
import com.xuehai.launcher.component.pop.PopUtil;
import com.xuehai.launcher.data.util.DialogUtil;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\bH\u0002J\"\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0010H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/AppLockListActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "adapter", "Lcom/xuehai/launcher/application/applock/locklist/AppLockListAdapter;", "viewModel", "Lcom/xuehai/launcher/application/applock/locklist/AppLockListViewModel;", "closeAppLock", "", "init", "savedInstanceState", "Landroid/os/Bundle;", "initView", "initViewModel", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "statusBarColor", "Companion", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppLockListActivity extends AbsActivity {
    public static final int CLOSE_APP_LOCK_PASSWORD_REQUEST_CODE = 1001;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private AppLockListAdapter adapter;
    private AppLockListViewModel viewModel;

    private final void closeAppLock() {
        BuryDetail.onClick("10047");
        DialogUtil.showCancelDialog(this, "关闭应用锁后,已加锁的应用将不再受密码保护", new DialogUtil.BaseCallBack() {
            @Override
            public void onPositive() {
                BuryDetail.onClick("10048");
                AppLockListActivity appLockListActivity = AppLockListActivity.this;
                Intent intent = new Intent(AppLockListActivity.this, (Class<?>) AppLockPasswordActivity.class);
                intent.putExtra("type", 4);
                appLockListActivity.startActivityForResult(intent, 1001);
            }
        });
    }

    private final void initView() {
        ((Toolbar) _$_findCachedViewById(R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppLockListActivity.m335initView$lambda1(this.f$0, view);
            }
        });
        ((FrameLayout) _$_findCachedViewById(R.id.flCloseAppLock)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppLockListActivity.m336initView$lambda2(this.f$0, view);
            }
        });
        ((FrameLayout) _$_findCachedViewById(R.id.flChangePassword)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppLockListActivity.m337initView$lambda4(this.f$0, view);
            }
        });
        ((PullToRefreshView) _$_findCachedViewById(R.id.refreshlayout)).setOnRefreshListener(new PullToRefreshView.OnRefreshListener() {
            @Override
            public final void onRefresh() {
                AppLockListActivity.m338initView$lambda5(this.f$0);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.tvRefreshButton)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppLockListActivity.m339initView$lambda6(this.f$0, view);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.tvAppLockHint)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppLockListActivity.m340initView$lambda7(view);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.tvHintCloseAppLock)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppLockListActivity.m341initView$lambda8(view);
            }
        });
    }

    private static final void m335initView$lambda1(AppLockListActivity appLockListActivity, View view) {
        Intrinsics.checkNotNullParameter(appLockListActivity, "this$0");
        appLockListActivity.finish();
    }

    private static final void m336initView$lambda2(AppLockListActivity appLockListActivity, View view) {
        Intrinsics.checkNotNullParameter(appLockListActivity, "this$0");
        appLockListActivity.closeAppLock();
    }

    private static final void m337initView$lambda4(AppLockListActivity appLockListActivity, View view) {
        Intrinsics.checkNotNullParameter(appLockListActivity, "this$0");
        BuryDetail.onClick("10040");
        Intent intent = new Intent(appLockListActivity, (Class<?>) AppLockPasswordActivity.class);
        intent.putExtra("type", 3);
        appLockListActivity.startActivity(intent);
    }

    private static final void m338initView$lambda5(AppLockListActivity appLockListActivity) {
        Intrinsics.checkNotNullParameter(appLockListActivity, "this$0");
        AppLockListViewModel appLockListViewModel = appLockListActivity.viewModel;
        if (appLockListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockListViewModel = null;
        }
        appLockListViewModel.reqFitAppLockList();
    }

    private static final void m339initView$lambda6(AppLockListActivity appLockListActivity, View view) {
        Intrinsics.checkNotNullParameter(appLockListActivity, "this$0");
        ((PullToRefreshView) appLockListActivity._$_findCachedViewById(R.id.refreshlayout)).setRefreshing(true, true);
    }

    private static final void m340initView$lambda7(View view) {
        PopUtil popUtil = PopUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(view, "it");
        popUtil.getSignatureExplain(view, PopUtil.INSTANCE.getAPP_LOCK_EXPLAIN());
    }

    private static final void m341initView$lambda8(View view) {
        PopUtil popUtil = PopUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(view, "it");
        popUtil.getSignatureExplain(view, PopUtil.INSTANCE.getCLOSE_APP_LOCK_EXPLAIN());
    }

    private final void initViewModel() {
        AppLockListViewModel appLockListViewModel = (AppLockListViewModel) ViewModelFactoryKt.obtainViewModel(this, AppLockListViewModel.class);
        AppLockListActivity appLockListActivity = this;
        appLockListViewModel.getAppLockList().observe(appLockListActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppLockListActivity.m342initViewModel$lambda12$lambda10(this.f$0, (List) obj);
            }
        });
        appLockListViewModel.getDragLoading().observe(appLockListActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppLockListActivity.m343initViewModel$lambda12$lambda11(this.f$0, (Boolean) obj);
            }
        });
        this.viewModel = appLockListViewModel;
    }

    private static final void m342initViewModel$lambda12$lambda10(AppLockListActivity appLockListActivity, List list) {
        Unit unit;
        Intrinsics.checkNotNullParameter(appLockListActivity, "this$0");
        AppLockListAdapter appLockListAdapter = appLockListActivity.adapter;
        if (appLockListAdapter != null) {
            appLockListAdapter.setDataList(list);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            AppLockListActivity appLockListActivity2 = appLockListActivity;
            AppLockListAdapter appLockListAdapter2 = new AppLockListAdapter(appLockListActivity2, list == null ? CollectionsKt.emptyList() : list);
            ((RecyclerView) appLockListActivity._$_findCachedViewById(R.id.rvCanLockAppList)).setLayoutManager(new LinearLayoutManager(appLockListActivity2));
            ((RecyclerView) appLockListActivity._$_findCachedViewById(R.id.rvCanLockAppList)).setAdapter(appLockListAdapter2);
        }
    }

    private static final void m343initViewModel$lambda12$lambda11(AppLockListActivity appLockListActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(appLockListActivity, "this$0");
        if (Intrinsics.areEqual((Object) false, (Object) bool)) {
            ((PullToRefreshView) appLockListActivity._$_findCachedViewById(R.id.refreshlayout)).setRefreshing(false);
        }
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
        initViewModel();
        ActivityAppLockListBinding activityAppLockListBinding = (ActivityAppLockListBinding) DataBindingUtil.setContentView(this, R.layout.activity_app_lock_list);
        activityAppLockListBinding.setLifecycleOwner(this);
        AppLockListViewModel appLockListViewModel = this.viewModel;
        AppLockListViewModel appLockListViewModel2 = null;
        if (appLockListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockListViewModel = null;
        }
        activityAppLockListBinding.setViewmodel(appLockListViewModel);
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.toolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        AppCompatActivityExtKt.setupActionBar(this, toolbar, new Function1<ActionBar, Unit>() {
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
        ((Toolbar) _$_findCachedViewById(R.id.toolbar)).setNavigationIcon(R.drawable.nav_back_grey_selector);
        initView();
        AppLockListViewModel appLockListViewModel3 = this.viewModel;
        if (appLockListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            appLockListViewModel2 = appLockListViewModel3;
        }
        appLockListViewModel2.reqFitAppLockList();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && resultCode == -1) {
            ModelFactory.getAppLockModel().clearAppLockPassword();
            showToast("关闭应用锁成功");
            finish();
        }
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
