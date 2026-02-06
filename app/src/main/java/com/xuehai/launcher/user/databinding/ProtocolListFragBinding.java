package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.xuehai.launcher.user.R;

public abstract class ProtocolListFragBinding extends ViewDataBinding {
    public final ConstraintLayout protocolSignLayout;
    public final CheckBox selfCheckbox;
    public final Button signBtn;
    public final Button signFinishBtn;
    public final TabLayout tabs;
    public final ViewPager2 viewPager;

    protected ProtocolListFragBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, CheckBox checkBox, Button button, Button button2, TabLayout tabLayout, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.protocolSignLayout = constraintLayout;
        this.selfCheckbox = checkBox;
        this.signBtn = button;
        this.signFinishBtn = button2;
        this.tabs = tabLayout;
        this.viewPager = viewPager2;
    }

    public static ProtocolListFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ProtocolListFragBinding bind(View view, Object obj) {
        return (ProtocolListFragBinding) bind(obj, view, R.layout.protocol_list_frag);
    }

    public static ProtocolListFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ProtocolListFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ProtocolListFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ProtocolListFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.protocol_list_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static ProtocolListFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ProtocolListFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.protocol_list_frag, null, false, obj);
    }
}
