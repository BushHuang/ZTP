package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public abstract class UserFragmentInputAccountBinding extends ViewDataBinding {
    public final Guideline guideLeft;
    public final Guideline guideRight;
    public final EditText userEtAccount;
    public final TextView userInputAccountHint;
    public final TextView userInputAccountNext;
    public final TextView userViewAccount;
    public final View viewParent;

    protected UserFragmentInputAccountBinding(Object obj, View view, int i, Guideline guideline, Guideline guideline2, EditText editText, TextView textView, TextView textView2, TextView textView3, View view2) {
        super(obj, view, i);
        this.guideLeft = guideline;
        this.guideRight = guideline2;
        this.userEtAccount = editText;
        this.userInputAccountHint = textView;
        this.userInputAccountNext = textView2;
        this.userViewAccount = textView3;
        this.viewParent = view2;
    }

    public static UserFragmentInputAccountBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserFragmentInputAccountBinding bind(View view, Object obj) {
        return (UserFragmentInputAccountBinding) bind(obj, view, R.layout.user_fragment_input_account);
    }

    public static UserFragmentInputAccountBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserFragmentInputAccountBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserFragmentInputAccountBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserFragmentInputAccountBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_fragment_input_account, viewGroup, z, obj);
    }

    @Deprecated
    public static UserFragmentInputAccountBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserFragmentInputAccountBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_fragment_input_account, null, false, obj);
    }
}
