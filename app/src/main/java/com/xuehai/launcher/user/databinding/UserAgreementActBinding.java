package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import com.xuehai.launcher.user.R;

public abstract class UserAgreementActBinding extends ViewDataBinding {
    public final FragmentContainerView navHost;
    public final View splitLine;
    public final TextView sureTv;
    public final Toolbar toolbar;

    protected UserAgreementActBinding(Object obj, View view, int i, FragmentContainerView fragmentContainerView, View view2, TextView textView, Toolbar toolbar) {
        super(obj, view, i);
        this.navHost = fragmentContainerView;
        this.splitLine = view2;
        this.sureTv = textView;
        this.toolbar = toolbar;
    }

    public static UserAgreementActBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserAgreementActBinding bind(View view, Object obj) {
        return (UserAgreementActBinding) bind(obj, view, R.layout.user_agreement_act);
    }

    public static UserAgreementActBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserAgreementActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserAgreementActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserAgreementActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_agreement_act, viewGroup, z, obj);
    }

    @Deprecated
    public static UserAgreementActBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserAgreementActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_agreement_act, null, false, obj);
    }
}
