package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public abstract class UserLoginActBinding extends ViewDataBinding {
    public final LinearLayout llMoreAction;
    public final View loginAView;
    public final View loginBView;
    public final CardView loginContentLayout;
    public final TextView loginDebugBtn;
    public final View loginDivider3;
    public final View loginDivider4;
    public final FrameLayout loginInputLayout;
    public final ImageView loginLogoIv;
    public final TextView loginNetCheckTv;
    public final TextView loginSettingsTv;
    public final TextView loginSwitchLineBtn;
    public final TextView loginUserAgreementTv;
    public final TextView loginVersionTv;
    public final TextView loginWifiTv;

    protected UserLoginActBinding(Object obj, View view, int i, LinearLayout linearLayout, View view2, View view3, CardView cardView, TextView textView, View view4, View view5, FrameLayout frameLayout, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i);
        this.llMoreAction = linearLayout;
        this.loginAView = view2;
        this.loginBView = view3;
        this.loginContentLayout = cardView;
        this.loginDebugBtn = textView;
        this.loginDivider3 = view4;
        this.loginDivider4 = view5;
        this.loginInputLayout = frameLayout;
        this.loginLogoIv = imageView;
        this.loginNetCheckTv = textView2;
        this.loginSettingsTv = textView3;
        this.loginSwitchLineBtn = textView4;
        this.loginUserAgreementTv = textView5;
        this.loginVersionTv = textView6;
        this.loginWifiTv = textView7;
    }

    public static UserLoginActBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserLoginActBinding bind(View view, Object obj) {
        return (UserLoginActBinding) bind(obj, view, R.layout.user_login_act);
    }

    public static UserLoginActBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserLoginActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserLoginActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserLoginActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_login_act, viewGroup, z, obj);
    }

    @Deprecated
    public static UserLoginActBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserLoginActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_login_act, null, false, obj);
    }
}
