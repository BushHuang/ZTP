package com.xuehai.launcher.platform.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.theme.widgets.TintImageView;
import com.xuehai.launcher.theme.widgets.TintTextView;

public abstract class HomeTopFragBinding extends ViewDataBinding {
    public final TintTextView homeBatteryPercentTv;
    public final TintImageView homeBatteryStatusIv;
    public final TintTextView homeClockTv;
    public final TintTextView homeDateTimeTv;
    public final TintTextView homeDebugBtn;
    public final TintImageView homeLogoIv;
    public final TintImageView homeNetStatusIv;
    public final TintTextView homePlatformEditionTv;
    public final ImageView homeRedPoint;
    public final Group homeUserInfoGroup;
    public final TintTextView homeUserInfoTv;

    protected HomeTopFragBinding(Object obj, View view, int i, TintTextView tintTextView, TintImageView tintImageView, TintTextView tintTextView2, TintTextView tintTextView3, TintTextView tintTextView4, TintImageView tintImageView2, TintImageView tintImageView3, TintTextView tintTextView5, ImageView imageView, Group group, TintTextView tintTextView6) {
        super(obj, view, i);
        this.homeBatteryPercentTv = tintTextView;
        this.homeBatteryStatusIv = tintImageView;
        this.homeClockTv = tintTextView2;
        this.homeDateTimeTv = tintTextView3;
        this.homeDebugBtn = tintTextView4;
        this.homeLogoIv = tintImageView2;
        this.homeNetStatusIv = tintImageView3;
        this.homePlatformEditionTv = tintTextView5;
        this.homeRedPoint = imageView;
        this.homeUserInfoGroup = group;
        this.homeUserInfoTv = tintTextView6;
    }

    public static HomeTopFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static HomeTopFragBinding bind(View view, Object obj) {
        return (HomeTopFragBinding) bind(obj, view, R.layout.home_top_frag);
    }

    public static HomeTopFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static HomeTopFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static HomeTopFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (HomeTopFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.home_top_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static HomeTopFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (HomeTopFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.home_top_frag, null, false, obj);
    }
}
