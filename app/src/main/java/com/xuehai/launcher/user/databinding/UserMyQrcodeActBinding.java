package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public abstract class UserMyQrcodeActBinding extends ViewDataBinding {
    public final TextView accountNameTv;
    public final View bgView;
    public final Toolbar toolbar;
    public final TextView toolbarTitle;
    public final ImageView userAvatarIv;
    public final ImageView userQrcodeIv;

    protected UserMyQrcodeActBinding(Object obj, View view, int i, TextView textView, View view2, Toolbar toolbar, TextView textView2, ImageView imageView, ImageView imageView2) {
        super(obj, view, i);
        this.accountNameTv = textView;
        this.bgView = view2;
        this.toolbar = toolbar;
        this.toolbarTitle = textView2;
        this.userAvatarIv = imageView;
        this.userQrcodeIv = imageView2;
    }

    public static UserMyQrcodeActBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserMyQrcodeActBinding bind(View view, Object obj) {
        return (UserMyQrcodeActBinding) bind(obj, view, R.layout.user_my_qrcode_act);
    }

    public static UserMyQrcodeActBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserMyQrcodeActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserMyQrcodeActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserMyQrcodeActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_my_qrcode_act, viewGroup, z, obj);
    }

    @Deprecated
    public static UserMyQrcodeActBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserMyQrcodeActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_my_qrcode_act, null, false, obj);
    }
}
