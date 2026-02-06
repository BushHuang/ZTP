package com.xuehai.launcher.application.storage;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.AppStorage;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0014J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\b\u0010\u0011\u001a\u00020\nH\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/application/storage/AppStorageActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "adapter", "Lcom/xuehai/launcher/application/storage/AppStorageAdapter;", "showAll", "", "viewModel", "Lcom/xuehai/launcher/application/storage/AppStorageViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onStorageEvent", "event", "Lcom/xuehai/launcher/application/storage/StorageEvent;", "setDatas", "statusBarColor", "", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppStorageActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private AppStorageAdapter adapter;
    private boolean showAll;
    private AppStorageViewModel viewModel;

    private static final void m424init$lambda12$lambda0(AppStorageActivity appStorageActivity, AppStorageViewModel appStorageViewModel, Boolean bool) {
        Intrinsics.checkNotNullParameter(appStorageActivity, "this$0");
        Intrinsics.checkNotNullParameter(appStorageViewModel, "$viewModel");
        ((TextView) appStorageActivity._$_findCachedViewById(R.id.appStorageClearAll)).setEnabled(appStorageViewModel.enableClear());
    }

    private static final void m425init$lambda12$lambda1(AppStorageActivity appStorageActivity, AppStorageViewModel appStorageViewModel, Boolean bool) {
        Intrinsics.checkNotNullParameter(appStorageActivity, "this$0");
        Intrinsics.checkNotNullParameter(appStorageViewModel, "$viewModel");
        ((TextView) appStorageActivity._$_findCachedViewById(R.id.appStorageClearAll)).setEnabled(appStorageViewModel.enableClear());
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            appStorageActivity.progress("正在清理，请稍后···");
        } else {
            appStorageActivity.progress((Boolean) false);
            appStorageActivity.showToast("清理完成");
        }
    }

    private static final void m426init$lambda12$lambda10(AppStorageActivity appStorageActivity, String str) {
        Intrinsics.checkNotNullParameter(appStorageActivity, "this$0");
        ((TextView) appStorageActivity._$_findCachedViewById(R.id.tvOtherSize)).setText(str);
    }

    private static final void m427init$lambda12$lambda11(AppStorageActivity appStorageActivity, String str) {
        Intrinsics.checkNotNullParameter(appStorageActivity, "this$0");
        ((TextView) appStorageActivity._$_findCachedViewById(R.id.tvScreenShot)).setText(str);
    }

    private static final void m428init$lambda12$lambda2(AppStorageActivity appStorageActivity, String str) {
        Intrinsics.checkNotNullParameter(appStorageActivity, "this$0");
        appStorageActivity.progress(str);
    }

    private static final void m429init$lambda12$lambda3(AppStorageActivity appStorageActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(appStorageActivity, "this$0");
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            appStorageActivity.startService(new Intent(appStorageActivity, (Class<?>) AppStorageService.class));
        }
    }

    private static final void m430init$lambda12$lambda4(AppStorageActivity appStorageActivity, String str) {
        Intrinsics.checkNotNullParameter(appStorageActivity, "this$0");
        ((TextView) appStorageActivity._$_findCachedViewById(R.id.appStorageDescribe)).setText(str);
    }

    private static final void m431init$lambda12$lambda5(AppStorageActivity appStorageActivity, Integer num) {
        Intrinsics.checkNotNullParameter(appStorageActivity, "this$0");
        ((ProgressBar) appStorageActivity._$_findCachedViewById(R.id.appStorageUsedProgress)).setProgress(num == null ? 0 : num.intValue());
    }

    private static final void m432init$lambda12$lambda7(AppStorageActivity appStorageActivity, Integer num) {
        Intrinsics.checkNotNullParameter(appStorageActivity, "this$0");
        if (num != null) {
            num.intValue();
            if (Build.VERSION.SDK_INT >= 21) {
                ((ProgressBar) appStorageActivity._$_findCachedViewById(R.id.appStorageUsedProgress)).setProgressTintList(ColorStateList.valueOf(num.intValue()));
            }
        }
    }

    private static final void m433init$lambda12$lambda8(AppStorageActivity appStorageActivity, List list) {
        Intrinsics.checkNotNullParameter(appStorageActivity, "this$0");
        appStorageActivity.setDatas();
    }

    private static final void m434init$lambda12$lambda9(AppStorageActivity appStorageActivity, Void r1) {
        Intrinsics.checkNotNullParameter(appStorageActivity, "this$0");
        ((TextView) appStorageActivity._$_findCachedViewById(R.id.appStorageUsedTip)).setVisibility(0);
    }

    private static final void m435init$lambda13(AppStorageActivity appStorageActivity, View view) {
        Intrinsics.checkNotNullParameter(appStorageActivity, "this$0");
        AppStorageViewModel appStorageViewModel = appStorageActivity.viewModel;
        if (appStorageViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appStorageViewModel = null;
        }
        appStorageViewModel.clearAllData();
    }

    private final void setDatas() {
        AppStorageViewModel appStorageViewModel = this.viewModel;
        Unit unit = null;
        if (appStorageViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appStorageViewModel = null;
        }
        List<AppStorage> value = appStorageViewModel.getAppStorageListData().getValue();
        if (!this.showAll && value != null && value.size() > 5) {
            value = value.subList(0, 5);
        }
        AppStorageAdapter appStorageAdapter = this.adapter;
        if (appStorageAdapter != null) {
            appStorageAdapter.setDataList(value);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            AppStorageActivity appStorageActivity = this;
            this.adapter = new AppStorageAdapter(appStorageActivity, value);
            ((RecyclerView) _$_findCachedViewById(R.id.appStorageListView)).setLayoutManager(new LinearLayoutManager(appStorageActivity));
            ((RecyclerView) _$_findCachedViewById(R.id.appStorageListView)).setAdapter(this.adapter);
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
        setContentView(R.layout.app_storage_act);
        getWindow().getDecorView().setBackgroundColor(Color.parseColor("#F5F9FB"));
        EventBus.getDefault().register(this);
        final AppStorageViewModel appStorageViewModel = (AppStorageViewModel) ViewModelFactoryKt.obtainViewModel(this, AppStorageViewModel.class);
        AppStorageActivity appStorageActivity = this;
        appStorageViewModel.getDataLoading().observe(appStorageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppStorageActivity.m424init$lambda12$lambda0(this.f$0, appStorageViewModel, (Boolean) obj);
            }
        });
        appStorageViewModel.isClearing().observe(appStorageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppStorageActivity.m425init$lambda12$lambda1(this.f$0, appStorageViewModel, (Boolean) obj);
            }
        });
        appStorageViewModel.getClearProgressMsg().observe(appStorageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppStorageActivity.m428init$lambda12$lambda2(this.f$0, (String) obj);
            }
        });
        appStorageViewModel.getNeedScan().observe(appStorageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppStorageActivity.m429init$lambda12$lambda3(this.f$0, (Boolean) obj);
            }
        });
        appStorageViewModel.getSpaceUsedMessage().observe(appStorageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppStorageActivity.m430init$lambda12$lambda4(this.f$0, (String) obj);
            }
        });
        appStorageViewModel.getSpaceUsedPercent().observe(appStorageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppStorageActivity.m431init$lambda12$lambda5(this.f$0, (Integer) obj);
            }
        });
        appStorageViewModel.getProgressColor().observe(appStorageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppStorageActivity.m432init$lambda12$lambda7(this.f$0, (Integer) obj);
            }
        });
        appStorageViewModel.getAppStorageListData().observe(appStorageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppStorageActivity.m433init$lambda12$lambda8(this.f$0, (List) obj);
            }
        });
        appStorageViewModel.getShowNoMoreClearDataError().observe(appStorageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppStorageActivity.m434init$lambda12$lambda9(this.f$0, (Void) obj);
            }
        });
        appStorageViewModel.getUnloadedAppsSize().observe(appStorageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppStorageActivity.m426init$lambda12$lambda10(this.f$0, (String) obj);
            }
        });
        appStorageViewModel.getScreenShotsSize().observe(appStorageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppStorageActivity.m427init$lambda12$lambda11(this.f$0, (String) obj);
            }
        });
        this.viewModel = appStorageViewModel;
        ((TextView) _$_findCachedViewById(R.id.appStorageClearAll)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppStorageActivity.m435init$lambda13(this.f$0, view);
            }
        });
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvShowMore);
        Intrinsics.checkNotNullExpressionValue(textView, "tvShowMore");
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
                AppStorageActivity.this.showAll = !r2.showAll;
                ((TextView) AppStorageActivity.this._$_findCachedViewById(R.id.tvShowMore)).setSelected(AppStorageActivity.this.showAll);
                if (AppStorageActivity.this.showAll) {
                    ((TextView) AppStorageActivity.this._$_findCachedViewById(R.id.tvShowMore)).setText("收起");
                } else {
                    ((TextView) AppStorageActivity.this._$_findCachedViewById(R.id.tvShowMore)).setText("查看更多");
                }
                AppStorageActivity.this.setDatas();
            }
        });
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tvClearOther);
        Intrinsics.checkNotNullExpressionValue(textView2, "tvClearOther");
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
                AppStorageViewModel appStorageViewModel2 = AppStorageActivity.this.viewModel;
                if (appStorageViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    appStorageViewModel2 = null;
                }
                appStorageViewModel2.clearUninstallAppFile();
            }
        });
        AppStorageViewModel appStorageViewModel2 = this.viewModel;
        AppStorageViewModel appStorageViewModel3 = null;
        if (appStorageViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appStorageViewModel2 = null;
        }
        appStorageViewModel2.loadStorageDetail();
        AppStorageViewModel appStorageViewModel4 = this.viewModel;
        if (appStorageViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            appStorageViewModel3 = appStorageViewModel4;
        }
        appStorageViewModel3.computerOtherFileSize();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onStorageEvent(StorageEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AppStorageViewModel appStorageViewModel = this.viewModel;
        if (appStorageViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appStorageViewModel = null;
        }
        appStorageViewModel.loadStorageDetail();
    }

    @Override
    protected int statusBarColor() {
        return R.color.transparent;
    }
}
