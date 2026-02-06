package com.xuehai.launcher.control.v2.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.xh.view.ToastUtil;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.ClassInfoEntity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.databinding.ActivityControlV2Binding;
import com.xuehai.launcher.control.v2.adapter.ControlClassTabAdapter;
import com.xuehai.launcher.control.v2.utils.ClassTabItemClick;
import com.xuehai.launcher.control.v2.utils.OtherUtils;
import com.xuehai.launcher.control.v2.viewmodel.ControlV2ViewModel;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0015J\u0014\u0010\u000f\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\b\u0010\u0013\u001a\u00020\u0014H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/ControlV2Activity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "dataBinding", "Lcom/xuehai/launcher/control/databinding/ActivityControlV2Binding;", "tabAdapter", "Lcom/xuehai/launcher/control/v2/adapter/ControlClassTabAdapter;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "initEvent", "initObserve", "onSaveInstanceState", "outState", "showTab", "list", "", "Lcom/xuehai/launcher/common/data/entity/ClassInfoEntity;", "statusBarColor", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlV2Activity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ActivityControlV2Binding dataBinding;
    private ControlClassTabAdapter tabAdapter;

    private final void initEvent() {
        ActivityControlV2Binding activityControlV2Binding = this.dataBinding;
        if (activityControlV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            activityControlV2Binding = null;
        }
        ImageView imageView = activityControlV2Binding.ivMore;
        Intrinsics.checkNotNullExpressionValue(imageView, "dataBinding.ivMore");
        ViewExtKt.onClick(imageView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                MutableLiveData<List<ClassInfoEntity>> tabList;
                Intrinsics.checkNotNullParameter(view, "it");
                OtherUtils otherUtils = OtherUtils.INSTANCE;
                ControlV2Activity controlV2Activity = ControlV2Activity.this;
                ControlV2Activity controlV2Activity2 = controlV2Activity;
                ActivityControlV2Binding activityControlV2Binding2 = controlV2Activity.dataBinding;
                ActivityControlV2Binding activityControlV2Binding3 = null;
                if (activityControlV2Binding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                    activityControlV2Binding2 = null;
                }
                ControlV2ViewModel viewModel = activityControlV2Binding2.getViewModel();
                List<ClassInfoEntity> list = (viewModel == null || (tabList = viewModel.getTabList()) == null) ? null : (List) LiveDataExtKt.get(tabList);
                ActivityControlV2Binding activityControlV2Binding4 = ControlV2Activity.this.dataBinding;
                if (activityControlV2Binding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                    activityControlV2Binding4 = null;
                }
                int currentItem = activityControlV2Binding4.viewPager.getCurrentItem();
                ActivityControlV2Binding activityControlV2Binding5 = ControlV2Activity.this.dataBinding;
                if (activityControlV2Binding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                } else {
                    activityControlV2Binding3 = activityControlV2Binding5;
                }
                LinearLayout linearLayout = activityControlV2Binding3.llRoot;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "dataBinding.llRoot");
                final ControlV2Activity controlV2Activity3 = ControlV2Activity.this;
                otherUtils.showTabMorePopWindow(controlV2Activity2, list, currentItem, linearLayout, new ClassTabItemClick() {
                    @Override
                    public void itemClick(int position) throws Resources.NotFoundException {
                        ActivityControlV2Binding activityControlV2Binding6 = controlV2Activity3.dataBinding;
                        if (activityControlV2Binding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                            activityControlV2Binding6 = null;
                        }
                        activityControlV2Binding6.viewPager.setCurrentItem(position, true);
                    }
                });
            }
        });
    }

    private final void initObserve() {
        ActivityControlV2Binding activityControlV2Binding = this.dataBinding;
        if (activityControlV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            activityControlV2Binding = null;
        }
        ControlV2ViewModel controlV2ViewModel = (ControlV2ViewModel) ViewModelFactoryKt.obtainViewModel(this, ControlV2ViewModel.class);
        ControlV2Activity controlV2Activity = this;
        controlV2ViewModel.getTabList().observe(controlV2Activity, new Observer() {
            @Override
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                ControlV2Activity.m776initObserve$lambda3$lambda1(this.f$0, (List) obj);
            }
        });
        controlV2ViewModel.isShowMore().observe(controlV2Activity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlV2Activity.m777initObserve$lambda3$lambda2(this.f$0, (Boolean) obj);
            }
        });
        controlV2ViewModel.initTabInfo();
        activityControlV2Binding.setViewModel(controlV2ViewModel);
    }

    private static final void m776initObserve$lambda3$lambda1(ControlV2Activity controlV2Activity, List list) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(controlV2Activity, "this$0");
        if (list.isEmpty()) {
            ToastUtil.showLong(controlV2Activity, "您还未加入班级，请联系学校运营！");
            return;
        }
        FragmentManager supportFragmentManager = controlV2Activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        Intrinsics.checkNotNullExpressionValue(list, "list");
        ControlClassTabAdapter controlClassTabAdapter = new ControlClassTabAdapter(supportFragmentManager, list);
        ActivityControlV2Binding activityControlV2Binding = controlV2Activity.dataBinding;
        ActivityControlV2Binding activityControlV2Binding2 = null;
        if (activityControlV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            activityControlV2Binding = null;
        }
        activityControlV2Binding.viewPager.setOverScrollMode(2);
        ActivityControlV2Binding activityControlV2Binding3 = controlV2Activity.dataBinding;
        if (activityControlV2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            activityControlV2Binding3 = null;
        }
        activityControlV2Binding3.viewPager.setOffscreenPageLimit(1);
        ActivityControlV2Binding activityControlV2Binding4 = controlV2Activity.dataBinding;
        if (activityControlV2Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            activityControlV2Binding2 = activityControlV2Binding4;
        }
        activityControlV2Binding2.viewPager.setAdapter(controlClassTabAdapter);
        controlV2Activity.showTab(list);
        controlV2Activity.tabAdapter = controlClassTabAdapter;
    }

    private static final void m777initObserve$lambda3$lambda2(ControlV2Activity controlV2Activity, Boolean bool) {
        Intrinsics.checkNotNullParameter(controlV2Activity, "this$0");
        Intrinsics.checkNotNullExpressionValue(bool, "it");
        ActivityControlV2Binding activityControlV2Binding = null;
        if (bool.booleanValue()) {
            ActivityControlV2Binding activityControlV2Binding2 = controlV2Activity.dataBinding;
            if (activityControlV2Binding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                activityControlV2Binding2 = null;
            }
            activityControlV2Binding2.ivMore.setVisibility(0);
            ActivityControlV2Binding activityControlV2Binding3 = controlV2Activity.dataBinding;
            if (activityControlV2Binding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            } else {
                activityControlV2Binding = activityControlV2Binding3;
            }
            activityControlV2Binding.icNav.setVisibility(0);
            return;
        }
        ActivityControlV2Binding activityControlV2Binding4 = controlV2Activity.dataBinding;
        if (activityControlV2Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            activityControlV2Binding4 = null;
        }
        activityControlV2Binding4.ivMore.setVisibility(8);
        ActivityControlV2Binding activityControlV2Binding5 = controlV2Activity.dataBinding;
        if (activityControlV2Binding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            activityControlV2Binding = activityControlV2Binding5;
        }
        activityControlV2Binding.icNav.setVisibility(8);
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
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_control_v2);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(this, R.layout.activity_control_v2)");
        ActivityControlV2Binding activityControlV2Binding = (ActivityControlV2Binding) contentView;
        this.dataBinding = activityControlV2Binding;
        if (activityControlV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            activityControlV2Binding = null;
        }
        activityControlV2Binding.setLifecycleOwner(this);
        initEvent();
        initObserve();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    public final void showTab(List<ClassInfoEntity> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ActivityControlV2Binding activityControlV2Binding = this.dataBinding;
        ActivityControlV2Binding activityControlV2Binding2 = null;
        if (activityControlV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            activityControlV2Binding = null;
        }
        SmartTabLayout smartTabLayout = activityControlV2Binding.appTab;
        ActivityControlV2Binding activityControlV2Binding3 = this.dataBinding;
        if (activityControlV2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            activityControlV2Binding2 = activityControlV2Binding3;
        }
        smartTabLayout.setViewPager(activityControlV2Binding2.viewPager);
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
