package com.xuehai.launcher.platform.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.home.zhizi.ZhiZiHomeTopViewModel;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.theme.widgets.TintImageView;
import com.xuehai.launcher.theme.widgets.TintTextView;

public abstract class ZhiziHomeTopFragBinding extends ViewDataBinding {
    public final TintImageView homeBatteryStatusIv;
    public final TintTextView homeClockTv;
    public final TintTextView homeDateTimeTv;
    public final TintTextView homeDebugBtn;
    public final TintTextView homeLogoTv;
    public final TintImageView homeLogoutIv;
    public final TintImageView homeNetStatusIv;
    public final TintTextView homePlatformEditionTv;
    public final Group homeUserInfoGroup;
    public final TintTextView homeUserInfoTv;
    public final ImageView ivRedPoint;

    @Bindable
    protected ZhiZiHomeTopViewModel mViewModel;

    protected ZhiziHomeTopFragBinding(Object obj, View view, int i, TintImageView tintImageView, TintTextView tintTextView, TintTextView tintTextView2, TintTextView tintTextView3, TintTextView tintTextView4, TintImageView tintImageView2, TintImageView tintImageView3, TintTextView tintTextView5, Group group, TintTextView tintTextView6, ImageView imageView) {
        super(obj, view, i);
        this.homeBatteryStatusIv = tintImageView;
        this.homeClockTv = tintTextView;
        this.homeDateTimeTv = tintTextView2;
        this.homeDebugBtn = tintTextView3;
        this.homeLogoTv = tintTextView4;
        this.homeLogoutIv = tintImageView2;
        this.homeNetStatusIv = tintImageView3;
        this.homePlatformEditionTv = tintTextView5;
        this.homeUserInfoGroup = group;
        this.homeUserInfoTv = tintTextView6;
        this.ivRedPoint = imageView;
    }

    public static ZhiziHomeTopFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ZhiziHomeTopFragBinding bind(View view, Object obj) {
        return (ZhiziHomeTopFragBinding) bind(obj, view, R.layout.zhizi_home_top_frag);
    }

    public static ZhiziHomeTopFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ZhiziHomeTopFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ZhiziHomeTopFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ZhiziHomeTopFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.zhizi_home_top_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static ZhiziHomeTopFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ZhiziHomeTopFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.zhizi_home_top_frag, null, false, obj);
    }

    public ZhiZiHomeTopViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(ZhiZiHomeTopViewModel zhiZiHomeTopViewModel);
}
