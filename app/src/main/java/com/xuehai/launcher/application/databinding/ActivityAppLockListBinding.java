package com.xuehai.launcher.application.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.application.applock.locklist.AppLockListViewModel;
import com.xuehai.launcher.common.widget.refresh.PullToRefreshView;

public abstract class ActivityAppLockListBinding extends ViewDataBinding {
    public final FrameLayout flChangePassword;
    public final FrameLayout flCloseAppLock;
    public final LinearLayout llEmpty;
    public final LinearLayout llNetworkError;

    @Bindable
    protected AppLockListViewModel mViewmodel;
    public final PullToRefreshView refreshlayout;
    public final RecyclerView rvCanLockAppList;
    public final Toolbar toolbar;
    public final TextView tvAppLockHint;
    public final TextView tvHintCloseAppLock;
    public final TextView tvRefreshButton;
    public final TextView tvTitle;

    protected ActivityAppLockListBinding(Object obj, View view, int i, FrameLayout frameLayout, FrameLayout frameLayout2, LinearLayout linearLayout, LinearLayout linearLayout2, PullToRefreshView pullToRefreshView, RecyclerView recyclerView, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.flChangePassword = frameLayout;
        this.flCloseAppLock = frameLayout2;
        this.llEmpty = linearLayout;
        this.llNetworkError = linearLayout2;
        this.refreshlayout = pullToRefreshView;
        this.rvCanLockAppList = recyclerView;
        this.toolbar = toolbar;
        this.tvAppLockHint = textView;
        this.tvHintCloseAppLock = textView2;
        this.tvRefreshButton = textView3;
        this.tvTitle = textView4;
    }

    public static ActivityAppLockListBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityAppLockListBinding bind(View view, Object obj) {
        return (ActivityAppLockListBinding) bind(obj, view, R.layout.activity_app_lock_list);
    }

    public static ActivityAppLockListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityAppLockListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityAppLockListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityAppLockListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_app_lock_list, viewGroup, z, obj);
    }

    @Deprecated
    public static ActivityAppLockListBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityAppLockListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_app_lock_list, null, false, obj);
    }

    public AppLockListViewModel getViewmodel() {
        return this.mViewmodel;
    }

    public abstract void setViewmodel(AppLockListViewModel appLockListViewModel);
}
