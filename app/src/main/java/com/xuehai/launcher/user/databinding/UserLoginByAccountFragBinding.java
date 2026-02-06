package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.login.LoginByAccountViewModel;

public abstract class UserLoginByAccountFragBinding extends ViewDataBinding {
    public final EditText loginAccountEdt;
    public final TextView loginAccountTv;
    public final TextView loginByAccountBtn;
    public final TextView loginForgetPwdTv;
    public final ConstraintLayout loginInputTopLayout;
    public final EditText loginPasswordEdt;
    public final TextView loginPasswordTv;
    public final ImageView loginPointIv;
    public final ImageView loginQrScannerIv;
    public final TextView loginRememberPwdTv;
    public final ImageView loginShowPasswordIv;
    public final TextView loginTipTv;
    public final TextView loginTv;

    @Bindable
    protected LoginByAccountViewModel mViewModel;

    protected UserLoginByAccountFragBinding(Object obj, View view, int i, EditText editText, TextView textView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout, EditText editText2, TextView textView4, ImageView imageView, ImageView imageView2, TextView textView5, ImageView imageView3, TextView textView6, TextView textView7) {
        super(obj, view, i);
        this.loginAccountEdt = editText;
        this.loginAccountTv = textView;
        this.loginByAccountBtn = textView2;
        this.loginForgetPwdTv = textView3;
        this.loginInputTopLayout = constraintLayout;
        this.loginPasswordEdt = editText2;
        this.loginPasswordTv = textView4;
        this.loginPointIv = imageView;
        this.loginQrScannerIv = imageView2;
        this.loginRememberPwdTv = textView5;
        this.loginShowPasswordIv = imageView3;
        this.loginTipTv = textView6;
        this.loginTv = textView7;
    }

    public static UserLoginByAccountFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserLoginByAccountFragBinding bind(View view, Object obj) {
        return (UserLoginByAccountFragBinding) bind(obj, view, R.layout.user_login_by_account_frag);
    }

    public static UserLoginByAccountFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserLoginByAccountFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserLoginByAccountFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserLoginByAccountFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_login_by_account_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static UserLoginByAccountFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserLoginByAccountFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_login_by_account_frag, null, false, obj);
    }

    public LoginByAccountViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(LoginByAccountViewModel loginByAccountViewModel);
}
