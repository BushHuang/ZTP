package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public abstract class UserCenterItemBinding extends ViewDataBinding {
    public final ImageView ivHelp;
    public final ImageView ivSwitch;
    public final TextView userCenterItemArrowTv;
    public final ImageView userCenterItemIconIv;
    public final TextView userCenterItemNameTv;

    protected UserCenterItemBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, TextView textView, ImageView imageView3, TextView textView2) {
        super(obj, view, i);
        this.ivHelp = imageView;
        this.ivSwitch = imageView2;
        this.userCenterItemArrowTv = textView;
        this.userCenterItemIconIv = imageView3;
        this.userCenterItemNameTv = textView2;
    }

    public static UserCenterItemBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserCenterItemBinding bind(View view, Object obj) {
        return (UserCenterItemBinding) bind(obj, view, R.layout.user_center_item);
    }

    public static UserCenterItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserCenterItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserCenterItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserCenterItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_center_item, viewGroup, z, obj);
    }

    @Deprecated
    public static UserCenterItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserCenterItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_center_item, null, false, obj);
    }
}
