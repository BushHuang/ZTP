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

public abstract class ZhiziHomeTopPersonFragBinding extends ViewDataBinding {
    public final TintImageView homeBatteryStatusIv;
    public final TintTextView homeClockTv;
    public final TintTextView homeDateTimeTv;
    public final ImageView homeLogoIv;
    public final TintImageView homeLogoutIv;
    public final TintImageView homeNetStatusIv;
    public final TintTextView homePlatformEditionTv;
    public final ImageView homeUserAvatarIv;
    public final Group homeUserInfoGroup;
    public final TintTextView homeUserNameTv;

    @Bindable
    protected ZhiZiHomeTopViewModel mViewModel;

    protected ZhiziHomeTopPersonFragBinding(Object obj, View view, int i, TintImageView tintImageView, TintTextView tintTextView, TintTextView tintTextView2, ImageView imageView, TintImageView tintImageView2, TintImageView tintImageView3, TintTextView tintTextView3, ImageView imageView2, Group group, TintTextView tintTextView4) {
        super(obj, view, i);
        this.homeBatteryStatusIv = tintImageView;
        this.homeClockTv = tintTextView;
        this.homeDateTimeTv = tintTextView2;
        this.homeLogoIv = imageView;
        this.homeLogoutIv = tintImageView2;
        this.homeNetStatusIv = tintImageView3;
        this.homePlatformEditionTv = tintTextView3;
        this.homeUserAvatarIv = imageView2;
        this.homeUserInfoGroup = group;
        this.homeUserNameTv = tintTextView4;
    }

    public static ZhiziHomeTopPersonFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ZhiziHomeTopPersonFragBinding bind(View view, Object obj) {
        return (ZhiziHomeTopPersonFragBinding) bind(obj, view, R.layout.zhizi_home_top_person_frag);
    }

    public static ZhiziHomeTopPersonFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ZhiziHomeTopPersonFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ZhiziHomeTopPersonFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ZhiziHomeTopPersonFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.zhizi_home_top_person_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static ZhiziHomeTopPersonFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ZhiziHomeTopPersonFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.zhizi_home_top_person_frag, null, false, obj);
    }

    public ZhiZiHomeTopViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(ZhiZiHomeTopViewModel zhiZiHomeTopViewModel);
}
