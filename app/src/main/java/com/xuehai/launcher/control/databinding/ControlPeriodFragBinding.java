package com.xuehai.launcher.control.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.control.ControlViewModel;
import com.xuehai.launcher.control.R;

public abstract class ControlPeriodFragBinding extends ViewDataBinding {
    public final TextView controlPeriodHintTv;
    public final TextView controlPeriodModeTv;
    public final RecyclerView controlPeriodRecyclerView;
    public final View controlPeriodSplitLine;
    public final ImageView controlPeriodStatusIv;
    public final TextView controlTvRefreshTime;

    @Bindable
    protected ControlViewModel mViewModel;

    protected ControlPeriodFragBinding(Object obj, View view, int i, TextView textView, TextView textView2, RecyclerView recyclerView, View view2, ImageView imageView, TextView textView3) {
        super(obj, view, i);
        this.controlPeriodHintTv = textView;
        this.controlPeriodModeTv = textView2;
        this.controlPeriodRecyclerView = recyclerView;
        this.controlPeriodSplitLine = view2;
        this.controlPeriodStatusIv = imageView;
        this.controlTvRefreshTime = textView3;
    }

    public static ControlPeriodFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlPeriodFragBinding bind(View view, Object obj) {
        return (ControlPeriodFragBinding) bind(obj, view, R.layout.control_period_frag);
    }

    public static ControlPeriodFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ControlPeriodFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlPeriodFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ControlPeriodFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_period_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static ControlPeriodFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ControlPeriodFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_period_frag, null, false, obj);
    }

    public ControlViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(ControlViewModel controlViewModel);
}
