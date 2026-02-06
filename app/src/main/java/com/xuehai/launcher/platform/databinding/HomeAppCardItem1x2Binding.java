package com.xuehai.launcher.platform.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.home.AppUpdateHost;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.theme.widgets.TintTextView;

public abstract class HomeAppCardItem1x2Binding extends ViewDataBinding {
    public final ImageView appCardLockIv;
    public final ImageView appCardLogoIv;
    public final TextView appCardMessageTv;
    public final TintTextView appCardNameTv;
    public final TintTextView appCardTypeTv;
    public final AppUpdateHost appCardUpdateHost;

    protected HomeAppCardItem1x2Binding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, TextView textView, TintTextView tintTextView, TintTextView tintTextView2, AppUpdateHost appUpdateHost) {
        super(obj, view, i);
        this.appCardLockIv = imageView;
        this.appCardLogoIv = imageView2;
        this.appCardMessageTv = textView;
        this.appCardNameTv = tintTextView;
        this.appCardTypeTv = tintTextView2;
        this.appCardUpdateHost = appUpdateHost;
    }

    public static HomeAppCardItem1x2Binding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static HomeAppCardItem1x2Binding bind(View view, Object obj) {
        return (HomeAppCardItem1x2Binding) bind(obj, view, R.layout.home_app_card_item_1x2);
    }

    public static HomeAppCardItem1x2Binding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static HomeAppCardItem1x2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static HomeAppCardItem1x2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (HomeAppCardItem1x2Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.home_app_card_item_1x2, viewGroup, z, obj);
    }

    @Deprecated
    public static HomeAppCardItem1x2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (HomeAppCardItem1x2Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.home_app_card_item_1x2, null, false, obj);
    }
}
