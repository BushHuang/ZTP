package com.xuehai.launcher.control.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.widget.refresh.PullToRefreshView;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.period.AppPeriodViewModel;

public abstract class ControlAppPeriodSettingActBinding extends ViewDataBinding {
    public final RecyclerView controlAppPeriodSettingRecyclerView;
    public final PullToRefreshView controlAppPeriodSettingRefreshLayout;
    public final Toolbar controlAppPeriodSettingToolbar;
    public final TextView controlAppPeriodTip;
    public final TextView controlAppPeriodTipOne;
    public final FrameLayout controlFlFindNothing;

    @Bindable
    protected AppPeriodViewModel mViewModel;

    protected ControlAppPeriodSettingActBinding(Object obj, View view, int i, RecyclerView recyclerView, PullToRefreshView pullToRefreshView, Toolbar toolbar, TextView textView, TextView textView2, FrameLayout frameLayout) {
        super(obj, view, i);
        this.controlAppPeriodSettingRecyclerView = recyclerView;
        this.controlAppPeriodSettingRefreshLayout = pullToRefreshView;
        this.controlAppPeriodSettingToolbar = toolbar;
        this.controlAppPeriodTip = textView;
        this.controlAppPeriodTipOne = textView2;
        this.controlFlFindNothing = frameLayout;
    }

    public static ControlAppPeriodSettingActBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlAppPeriodSettingActBinding bind(View view, Object obj) {
        return (ControlAppPeriodSettingActBinding) bind(obj, view, R.layout.control_app_period_setting_act);
    }

    public static ControlAppPeriodSettingActBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ControlAppPeriodSettingActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlAppPeriodSettingActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ControlAppPeriodSettingActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_app_period_setting_act, viewGroup, z, obj);
    }

    @Deprecated
    public static ControlAppPeriodSettingActBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ControlAppPeriodSettingActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_app_period_setting_act, null, false, obj);
    }

    public AppPeriodViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(AppPeriodViewModel appPeriodViewModel);
}
