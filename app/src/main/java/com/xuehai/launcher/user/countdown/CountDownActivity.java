package com.xuehai.launcher.user.countdown;

import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.data.CountDown;
import com.xuehai.launcher.data.CountDownConfig;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.databinding.ActivityCountDownBindingImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/user/countdown/CountDownActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/ActivityCountDownBindingImpl;", "listAdapter", "Lcom/xuehai/launcher/user/countdown/CountDownAdapter;", "getListAdapter", "()Lcom/xuehai/launcher/user/countdown/CountDownAdapter;", "listAdapter$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/xuehai/launcher/user/countdown/CountDownViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/countdown/CountDownViewModel;", "viewModel$delegate", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "statusBarColor", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CountDownActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ActivityCountDownBindingImpl binding;

    private final Lazy listAdapter;

    private final Lazy viewModel;

    public CountDownActivity() {
        final CountDownActivity countDownActivity = this;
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
                return countDownActivity;
            }
        }, Reflection.getOrCreateKotlinClass(CountDownViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = countDownActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = countDownActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
        this.listAdapter = LazyKt.lazy(new Function0<CountDownAdapter>() {
            @Override
            public final CountDownAdapter invoke() {
                return new CountDownAdapter();
            }
        });
    }

    private final CountDownAdapter getListAdapter() {
        return (CountDownAdapter) this.listAdapter.getValue();
    }

    private final CountDownViewModel getViewModel() {
        return (CountDownViewModel) this.viewModel.getValue();
    }

    private static final void m1258init$lambda0(CountDownActivity countDownActivity, View view) {
        Intrinsics.checkNotNullParameter(countDownActivity, "this$0");
        countDownActivity.onBackPressed();
    }

    private static final void m1259init$lambda1(CountDownActivity countDownActivity, BaseQuickAdapter baseQuickAdapter, final View view, int i) {
        Intrinsics.checkNotNullParameter(countDownActivity, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        CountDown countDown = (CountDown) baseQuickAdapter.getItem(i);
        if (countDown != null && view.getId() == R.id.ivSwitch) {
            countDownActivity.getViewModel().requestSwitchCountDown(countDown.getId(), !view.isSelected(), new Function1<Boolean, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    view.setSelected(z);
                }
            });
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
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_count_down);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(this, R.layout.activity_count_down)");
        ActivityCountDownBindingImpl activityCountDownBindingImpl = (ActivityCountDownBindingImpl) contentView;
        this.binding = activityCountDownBindingImpl;
        CountDownActivity countDownActivity = this;
        ActivityCountDownBindingImpl activityCountDownBindingImpl2 = null;
        if (activityCountDownBindingImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCountDownBindingImpl = null;
        }
        Toolbar toolbar = activityCountDownBindingImpl.toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "binding.toolbar");
        AppCompatActivityExtKt.setupActionBar(countDownActivity, toolbar, new Function1<ActionBar, Unit>() {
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
        ActivityCountDownBindingImpl activityCountDownBindingImpl3 = this.binding;
        if (activityCountDownBindingImpl3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCountDownBindingImpl3 = null;
        }
        activityCountDownBindingImpl3.toolbar.setNavigationIcon(R.drawable.nav_back_grey_selector);
        ActivityCountDownBindingImpl activityCountDownBindingImpl4 = this.binding;
        if (activityCountDownBindingImpl4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCountDownBindingImpl4 = null;
        }
        activityCountDownBindingImpl4.toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CountDownActivity.m1258init$lambda0(this.f$0, view);
            }
        });
        ActivityCountDownBindingImpl activityCountDownBindingImpl5 = this.binding;
        if (activityCountDownBindingImpl5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCountDownBindingImpl2 = activityCountDownBindingImpl5;
        }
        activityCountDownBindingImpl2.rvCountDown.setAdapter(getListAdapter());
        getListAdapter().addChildClickViewIds(R.id.ivSwitch);
        getListAdapter().setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CountDownActivity.m1259init$lambda1(this.f$0, baseQuickAdapter, view, i);
            }
        });
        List<CountDown> countDowns = CountDownConfig.getInstance().getCountDowns();
        Intrinsics.checkNotNullExpressionValue(countDowns, "getInstance().countDowns");
        ArrayList arrayList = new ArrayList();
        for (Object obj : countDowns) {
            if (((CountDown) obj).isEnabled()) {
                arrayList.add(obj);
            }
        }
        getListAdapter().setNewInstance(CollectionsKt.toMutableList((Collection) arrayList));
    }

    @Override
    protected int statusBarColor() {
        return R.color.background_grey;
    }
}
