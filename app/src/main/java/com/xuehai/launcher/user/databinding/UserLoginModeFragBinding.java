package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.login.NoScrollRecyclerView;

public abstract class UserLoginModeFragBinding extends ViewDataBinding {
    public final FrameLayout loginModeContentLayout;
    public final NoScrollRecyclerView loginModeSwitchView;

    protected UserLoginModeFragBinding(Object obj, View view, int i, FrameLayout frameLayout, NoScrollRecyclerView noScrollRecyclerView) {
        super(obj, view, i);
        this.loginModeContentLayout = frameLayout;
        this.loginModeSwitchView = noScrollRecyclerView;
    }

    public static UserLoginModeFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserLoginModeFragBinding bind(View view, Object obj) {
        return (UserLoginModeFragBinding) bind(obj, view, R.layout.user_login_mode_frag);
    }

    public static UserLoginModeFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserLoginModeFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserLoginModeFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserLoginModeFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_login_mode_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static UserLoginModeFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserLoginModeFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_login_mode_frag, null, false, obj);
    }
}
