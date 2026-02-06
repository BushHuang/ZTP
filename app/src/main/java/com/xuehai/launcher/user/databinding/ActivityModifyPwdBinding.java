package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public abstract class ActivityModifyPwdBinding extends ViewDataBinding {
    public final EditText etNewPassword;
    public final EditText etNewPasswordAgain;
    public final EditText etOldPassword;
    public final Guideline guideLeft;
    public final Guideline guideRight;
    public final ScrollView scrollView;
    public final ImageView showNewPasswordIv;
    public final ImageView showNewRePasswordIv;
    public final ImageView showOldPasswordIv;
    public final Toolbar toolbar;
    public final TextView tvFinish;
    public final TextView tvTitle;
    public final TextView userNewPasswordAgainErrTv;
    public final TextView userNewPasswordErrTv;
    public final TextView userOldPasswordErrTv;
    public final TextView viewHint;
    public final TextView viewNewPassword;
    public final TextView viewNewPasswordAgain;
    public final TextView viewOldPassword;
    public final View viewParent;

    protected ActivityModifyPwdBinding(Object obj, View view, int i, EditText editText, EditText editText2, EditText editText3, Guideline guideline, Guideline guideline2, ScrollView scrollView, ImageView imageView, ImageView imageView2, ImageView imageView3, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, View view2) {
        super(obj, view, i);
        this.etNewPassword = editText;
        this.etNewPasswordAgain = editText2;
        this.etOldPassword = editText3;
        this.guideLeft = guideline;
        this.guideRight = guideline2;
        this.scrollView = scrollView;
        this.showNewPasswordIv = imageView;
        this.showNewRePasswordIv = imageView2;
        this.showOldPasswordIv = imageView3;
        this.toolbar = toolbar;
        this.tvFinish = textView;
        this.tvTitle = textView2;
        this.userNewPasswordAgainErrTv = textView3;
        this.userNewPasswordErrTv = textView4;
        this.userOldPasswordErrTv = textView5;
        this.viewHint = textView6;
        this.viewNewPassword = textView7;
        this.viewNewPasswordAgain = textView8;
        this.viewOldPassword = textView9;
        this.viewParent = view2;
    }

    public static ActivityModifyPwdBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityModifyPwdBinding bind(View view, Object obj) {
        return (ActivityModifyPwdBinding) bind(obj, view, R.layout.activity_modify_pwd);
    }

    public static ActivityModifyPwdBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityModifyPwdBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityModifyPwdBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityModifyPwdBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_modify_pwd, viewGroup, z, obj);
    }

    @Deprecated
    public static ActivityModifyPwdBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityModifyPwdBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_modify_pwd, null, false, obj);
    }
}
