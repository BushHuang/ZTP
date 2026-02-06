package com.xuehai.launcher.control.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.control.R;

public abstract class ControlAppItemBinding extends ViewDataBinding {
    public final ImageView ivAppIcon;
    public final ImageView ivSkipList;
    public final TextView tvAppName;
    public final TextView tvForceAll;
    public final View viewLine;
    public final View viewLineChart;

    protected ControlAppItemBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, View view2, View view3) {
        super(obj, view, i);
        this.ivAppIcon = imageView;
        this.ivSkipList = imageView2;
        this.tvAppName = textView;
        this.tvForceAll = textView2;
        this.viewLine = view2;
        this.viewLineChart = view3;
    }

    public static ControlAppItemBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlAppItemBinding bind(View view, Object obj) {
        return (ControlAppItemBinding) bind(obj, view, R.layout.control_app_item);
    }

    public static ControlAppItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ControlAppItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlAppItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ControlAppItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_app_item, viewGroup, z, obj);
    }

    @Deprecated
    public static ControlAppItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ControlAppItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_app_item, null, false, obj);
    }
}
