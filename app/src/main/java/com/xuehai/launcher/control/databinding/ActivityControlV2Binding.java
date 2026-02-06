package com.xuehai.launcher.control.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.viewmodel.ControlV2ViewModel;

public abstract class ActivityControlV2Binding extends ViewDataBinding {
    public final SmartTabLayout appTab;
    public final ImageView icNav;
    public final ImageView ivMore;
    public final LinearLayout llRoot;

    @Bindable
    protected ControlV2ViewModel mViewModel;
    public final ViewPager viewPager;

    protected ActivityControlV2Binding(Object obj, View view, int i, SmartTabLayout smartTabLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, ViewPager viewPager) {
        super(obj, view, i);
        this.appTab = smartTabLayout;
        this.icNav = imageView;
        this.ivMore = imageView2;
        this.llRoot = linearLayout;
        this.viewPager = viewPager;
    }

    public static ActivityControlV2Binding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityControlV2Binding bind(View view, Object obj) {
        return (ActivityControlV2Binding) bind(obj, view, R.layout.activity_control_v2);
    }

    public static ActivityControlV2Binding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityControlV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityControlV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityControlV2Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_control_v2, viewGroup, z, obj);
    }

    @Deprecated
    public static ActivityControlV2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityControlV2Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_control_v2, null, false, obj);
    }

    public ControlV2ViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(ControlV2ViewModel controlV2ViewModel);
}
