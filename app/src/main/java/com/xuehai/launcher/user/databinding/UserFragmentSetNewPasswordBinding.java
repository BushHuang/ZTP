package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public abstract class UserFragmentSetNewPasswordBinding extends ViewDataBinding {
    public final Guideline guideLeft;
    public final Guideline guideRight;
    public final Toolbar passwordSetToolbar;
    public final EditText userEtPassword;
    public final EditText userEtPasswordAgain;
    public final TextView userForgotPasswordFinish;
    public final TextView userViewPassword;
    public final TextView userViewPasswordAgain;
    public final TextView viewHint;
    public final View viewParent;

    protected UserFragmentSetNewPasswordBinding(Object obj, View view, int i, Guideline guideline, Guideline guideline2, Toolbar toolbar, EditText editText, EditText editText2, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view2) {
        super(obj, view, i);
        this.guideLeft = guideline;
        this.guideRight = guideline2;
        this.passwordSetToolbar = toolbar;
        this.userEtPassword = editText;
        this.userEtPasswordAgain = editText2;
        this.userForgotPasswordFinish = textView;
        this.userViewPassword = textView2;
        this.userViewPasswordAgain = textView3;
        this.viewHint = textView4;
        this.viewParent = view2;
    }

    public static UserFragmentSetNewPasswordBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserFragmentSetNewPasswordBinding bind(View view, Object obj) {
        return (UserFragmentSetNewPasswordBinding) bind(obj, view, R.layout.user_fragment_set_new_password);
    }

    public static UserFragmentSetNewPasswordBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserFragmentSetNewPasswordBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserFragmentSetNewPasswordBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserFragmentSetNewPasswordBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_fragment_set_new_password, viewGroup, z, obj);
    }

    @Deprecated
    public static UserFragmentSetNewPasswordBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserFragmentSetNewPasswordBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_fragment_set_new_password, null, false, obj);
    }
}
