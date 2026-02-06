package com.xuehai.launcher.application.detail;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.widget.ShadowLayerView;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/application/detail/AppDetailActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "viewModel", "Lcom/xuehai/launcher/application/detail/AppDetailViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "statusBarColor", "", "Companion", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppDetailActivity extends AbsActivity {
    public static final String PACKAGE_NAME = "package_name";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private AppDetailViewModel viewModel;

    private static final void m404init$lambda10(AppDetailActivity appDetailActivity, View view) {
        Intrinsics.checkNotNullParameter(appDetailActivity, "this$0");
        AppDetailViewModel appDetailViewModel = appDetailActivity.viewModel;
        if (appDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appDetailViewModel = null;
        }
        appDetailViewModel.clearData();
    }

    private static final void m405init$lambda6$lambda0(AppDetailActivity appDetailActivity, AppDetailViewModel appDetailViewModel, Boolean bool) {
        Intrinsics.checkNotNullParameter(appDetailActivity, "this$0");
        Intrinsics.checkNotNullParameter(appDetailViewModel, "$viewModel");
        ((TextView) appDetailActivity._$_findCachedViewById(R.id.appDetailClearBtn)).setEnabled(appDetailViewModel.enableClear());
    }

    private static final void m406init$lambda6$lambda1(AppDetailActivity appDetailActivity, AppDetailViewModel appDetailViewModel, Boolean bool) {
        Intrinsics.checkNotNullParameter(appDetailActivity, "this$0");
        Intrinsics.checkNotNullParameter(appDetailViewModel, "$viewModel");
        ((TextView) appDetailActivity._$_findCachedViewById(R.id.appDetailClearBtn)).setEnabled(appDetailViewModel.enableClear());
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            appDetailActivity.progress("正在清理，请稍后···");
        } else {
            appDetailActivity.progress((Boolean) false);
            appDetailActivity.showToast("清理完成");
        }
    }

    private static final void m407init$lambda6$lambda2(AppDetailActivity appDetailActivity, String str) {
        Intrinsics.checkNotNullParameter(appDetailActivity, "this$0");
        appDetailActivity.progress("正在清理" + str + "，请稍后···");
    }

    private static final void m408init$lambda6$lambda3(AppDetailActivity appDetailActivity, String str) {
        Intrinsics.checkNotNullParameter(appDetailActivity, "this$0");
        ((TextView) appDetailActivity._$_findCachedViewById(R.id.appDetailTotalSpace)).setText(str);
    }

    private static final void m409init$lambda6$lambda4(AppDetailActivity appDetailActivity, String str) {
        Intrinsics.checkNotNullParameter(appDetailActivity, "this$0");
        ((TextView) appDetailActivity._$_findCachedViewById(R.id.appDetailClearSpace)).setText(str);
    }

    private static final void m410init$lambda6$lambda5(AppDetailActivity appDetailActivity, AppShortcut appShortcut) {
        Intrinsics.checkNotNullParameter(appDetailActivity, "this$0");
        ((TextView) appDetailActivity._$_findCachedViewById(R.id.appDetailName)).setText(appShortcut != null ? appShortcut.getAppName() : null);
        ((TextView) appDetailActivity._$_findCachedViewById(R.id.appDetailVersion)).setText(appShortcut != null ? appShortcut.getVersionName() : null);
        ShadowLayerView shadowLayerView = (ShadowLayerView) appDetailActivity._$_findCachedViewById(R.id.appDetailIcon);
        Bitmap appIconHasDefault = ApplicationManager.getAppIconHasDefault(appShortcut != null ? appShortcut.getPackageName() : null);
        Intrinsics.checkNotNullExpressionValue(appIconHasDefault, "getAppIconHasDefault(it?.packageName)");
        shadowLayerView.setImageBitmap(appIconHasDefault);
    }

    private static final void m411init$lambda8$lambda7(AppDetailActivity appDetailActivity, View view) {
        Intrinsics.checkNotNullParameter(appDetailActivity, "this$0");
        appDetailActivity.onBackPressed();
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
        String string;
        setContentView(R.layout.app_detail_act);
        getWindow().getDecorView().setBackgroundColor(Color.parseColor("#F5F9FB"));
        AppDetailActivity appDetailActivity = this;
        final AppDetailViewModel appDetailViewModel = (AppDetailViewModel) ViewModelFactoryKt.obtainViewModel(appDetailActivity, AppDetailViewModel.class);
        AppDetailActivity appDetailActivity2 = this;
        appDetailViewModel.getDataLoading().observe(appDetailActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppDetailActivity.m405init$lambda6$lambda0(this.f$0, appDetailViewModel, (Boolean) obj);
            }
        });
        appDetailViewModel.isClearing().observe(appDetailActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppDetailActivity.m406init$lambda6$lambda1(this.f$0, appDetailViewModel, (Boolean) obj);
            }
        });
        appDetailViewModel.getClearProgressMsg().observe(appDetailActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppDetailActivity.m407init$lambda6$lambda2(this.f$0, (String) obj);
            }
        });
        appDetailViewModel.getUsedSpace().observe(appDetailActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppDetailActivity.m408init$lambda6$lambda3(this.f$0, (String) obj);
            }
        });
        appDetailViewModel.getEnableClearSpace().observe(appDetailActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppDetailActivity.m409init$lambda6$lambda4(this.f$0, (String) obj);
            }
        });
        appDetailViewModel.getAppShortcutData().observe(appDetailActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppDetailActivity.m410init$lambda6$lambda5(this.f$0, (AppShortcut) obj);
            }
        });
        this.viewModel = appDetailViewModel;
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.appDetailToolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "it");
        AppCompatActivityExtKt.setupActionBar(appDetailActivity, toolbar, new Function1<ActionBar, Unit>() {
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
                AppDetailActivity.m411init$lambda8$lambda7(this.f$0, view);
            }
        });
        Bundle extras = getIntent().getExtras();
        if (extras != null && (string = extras.getString("package_name")) != null) {
            AppDetailViewModel appDetailViewModel2 = this.viewModel;
            if (appDetailViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                appDetailViewModel2 = null;
            }
            appDetailViewModel2.loadDetail(string);
        }
        ((TextView) _$_findCachedViewById(R.id.appDetailClearBtn)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppDetailActivity.m404init$lambda10(this.f$0, view);
            }
        });
    }

    @Override
    protected int statusBarColor() {
        return R.color.transparent;
    }
}
