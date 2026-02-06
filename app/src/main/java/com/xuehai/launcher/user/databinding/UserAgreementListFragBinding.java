package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.xuehai.launcher.user.R;

public abstract class UserAgreementListFragBinding extends ViewDataBinding {
    public final TabLayout tabs;
    public final ViewPager2 viewPager;

    protected UserAgreementListFragBinding(Object obj, View view, int i, TabLayout tabLayout, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.tabs = tabLayout;
        this.viewPager = viewPager2;
    }

    public static UserAgreementListFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserAgreementListFragBinding bind(View view, Object obj) {
        return (UserAgreementListFragBinding) bind(obj, view, R.layout.user_agreement_list_frag);
    }

    public static UserAgreementListFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserAgreementListFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserAgreementListFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserAgreementListFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_agreement_list_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static UserAgreementListFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserAgreementListFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_agreement_list_frag, null, false, obj);
    }
}
