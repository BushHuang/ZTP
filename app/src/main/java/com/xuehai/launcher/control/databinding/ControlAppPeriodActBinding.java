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

public abstract class ControlAppPeriodActBinding extends ViewDataBinding {
    public final RecyclerView controlAppPeriodRecyclerView;
    public final PullToRefreshView controlAppPeriodRefreshLayout;
    public final TextView controlAppPeriodTip;
    public final TextView controlAppPeriodTipOne;
    public final Toolbar controlAppPeriodToolbar;
    public final TextView controlAppPeriodToolbarTitle;
    public final FrameLayout controlFlFindNothing;

    @Bindable
    protected AppPeriodViewModel mViewModel;

    protected ControlAppPeriodActBinding(Object obj, View view, int i, RecyclerView recyclerView, PullToRefreshView pullToRefreshView, TextView textView, TextView textView2, Toolbar toolbar, TextView textView3, FrameLayout frameLayout) {
        super(obj, view, i);
        this.controlAppPeriodRecyclerView = recyclerView;
        this.controlAppPeriodRefreshLayout = pullToRefreshView;
        this.controlAppPeriodTip = textView;
        this.controlAppPeriodTipOne = textView2;
        this.controlAppPeriodToolbar = toolbar;
        this.controlAppPeriodToolbarTitle = textView3;
        this.controlFlFindNothing = frameLayout;
    }

    public static ControlAppPeriodActBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlAppPeriodActBinding bind(View view, Object obj) {
        return (ControlAppPeriodActBinding) bind(obj, view, R.layout.control_app_period_act);
    }

    public static ControlAppPeriodActBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ControlAppPeriodActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlAppPeriodActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ControlAppPeriodActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_app_period_act, viewGroup, z, obj);
    }

    @Deprecated
    public static ControlAppPeriodActBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ControlAppPeriodActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_app_period_act, null, false, obj);
    }

    public AppPeriodViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(AppPeriodViewModel appPeriodViewModel);
}
