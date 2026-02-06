package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public abstract class UserActivityForgotPasswordBinding extends ViewDataBinding {
    public final FrameLayout userForgotPasswordFragment;
    public final Toolbar userForgotPasswordToolbar;

    protected UserActivityForgotPasswordBinding(Object obj, View view, int i, FrameLayout frameLayout, Toolbar toolbar) {
        super(obj, view, i);
        this.userForgotPasswordFragment = frameLayout;
        this.userForgotPasswordToolbar = toolbar;
    }

    public static UserActivityForgotPasswordBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserActivityForgotPasswordBinding bind(View view, Object obj) {
        return (UserActivityForgotPasswordBinding) bind(obj, view, R.layout.user_activity_forgot_password);
    }

    public static UserActivityForgotPasswordBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserActivityForgotPasswordBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserActivityForgotPasswordBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserActivityForgotPasswordBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_activity_forgot_password, viewGroup, z, obj);
    }

    @Deprecated
    public static UserActivityForgotPasswordBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserActivityForgotPasswordBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_activity_forgot_password, null, false, obj);
    }
}
