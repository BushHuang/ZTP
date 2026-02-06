package com.xuehai.launcher.control.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.common.widget.refresh.PullToRefreshView;
import com.xuehai.launcher.control.ControlViewModel;
import com.xuehai.launcher.control.R;

public abstract class ControlActBinding extends ViewDataBinding {
    public final FrameLayout controlFlFindNothing;
    public final PullToRefreshView controlRefreshLayout;
    public final Toolbar controlToolbar;
    public final ImageView controlToolbarClass;
    public final TextView controlToolbarTitle;

    @Bindable
    protected ControlViewModel mViewModel;

    protected ControlActBinding(Object obj, View view, int i, FrameLayout frameLayout, PullToRefreshView pullToRefreshView, Toolbar toolbar, ImageView imageView, TextView textView) {
        super(obj, view, i);
        this.controlFlFindNothing = frameLayout;
        this.controlRefreshLayout = pullToRefreshView;
        this.controlToolbar = toolbar;
        this.controlToolbarClass = imageView;
        this.controlToolbarTitle = textView;
    }

    public static ControlActBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlActBinding bind(View view, Object obj) {
        return (ControlActBinding) bind(obj, view, R.layout.control_act);
    }

    public static ControlActBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ControlActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ControlActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_act, viewGroup, z, obj);
    }

    @Deprecated
    public static ControlActBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ControlActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_act, null, false, obj);
    }

    public ControlViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(ControlViewModel controlViewModel);
}
