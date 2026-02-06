package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.theme.widgets.TintImageView;
import com.xuehai.launcher.theme.widgets.TintTextView;
import com.xuehai.launcher.theme.widgets.TintView;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.center.UserCenterViewModel;

public abstract class UserCenterActBinding extends ViewDataBinding {

    @Bindable
    protected UserCenterViewModel mViewModel;
    public final View userCenterAccountView;
    public final TintView userCenterAvatarFrameIv;
    public final TintImageView userCenterAvatarIv;
    public final TintImageView userCenterBackIv;
    public final LinearLayout userCenterContentLl;
    public final TextView userCenterLogoutTv;
    public final TextView userCenterMessageCountTv;
    public final FrameLayout userCenterMessageView;
    public final TintTextView userCenterNickNameTv;
    public final TintTextView userCenterSchoolNameTv;
    public final TintTextView userCenterTitle;
    public final Toolbar userCenterToolbar;

    protected UserCenterActBinding(Object obj, View view, int i, View view2, TintView tintView, TintImageView tintImageView, TintImageView tintImageView2, LinearLayout linearLayout, TextView textView, TextView textView2, FrameLayout frameLayout, TintTextView tintTextView, TintTextView tintTextView2, TintTextView tintTextView3, Toolbar toolbar) {
        super(obj, view, i);
        this.userCenterAccountView = view2;
        this.userCenterAvatarFrameIv = tintView;
        this.userCenterAvatarIv = tintImageView;
        this.userCenterBackIv = tintImageView2;
        this.userCenterContentLl = linearLayout;
        this.userCenterLogoutTv = textView;
        this.userCenterMessageCountTv = textView2;
        this.userCenterMessageView = frameLayout;
        this.userCenterNickNameTv = tintTextView;
        this.userCenterSchoolNameTv = tintTextView2;
        this.userCenterTitle = tintTextView3;
        this.userCenterToolbar = toolbar;
    }

    public static UserCenterActBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserCenterActBinding bind(View view, Object obj) {
        return (UserCenterActBinding) bind(obj, view, R.layout.user_center_act);
    }

    public static UserCenterActBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserCenterActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserCenterActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserCenterActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_center_act, viewGroup, z, obj);
    }

    @Deprecated
    public static UserCenterActBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserCenterActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_center_act, null, false, obj);
    }

    public UserCenterViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(UserCenterViewModel userCenterViewModel);
}
