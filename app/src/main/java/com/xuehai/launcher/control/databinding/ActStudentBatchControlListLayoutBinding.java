package com.xuehai.launcher.control.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.viewmodel.StudentBatchControlViewModel;

public abstract class ActStudentBatchControlListLayoutBinding extends ViewDataBinding {
    public final SmartTabLayout appTab;
    public final LinearLayout llRoot;

    @Bindable
    protected StudentBatchControlViewModel mViewModel;
    public final Toolbar toolbar;
    public final ViewPager viewPager;

    protected ActStudentBatchControlListLayoutBinding(Object obj, View view, int i, SmartTabLayout smartTabLayout, LinearLayout linearLayout, Toolbar toolbar, ViewPager viewPager) {
        super(obj, view, i);
        this.appTab = smartTabLayout;
        this.llRoot = linearLayout;
        this.toolbar = toolbar;
        this.viewPager = viewPager;
    }

    public static ActStudentBatchControlListLayoutBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActStudentBatchControlListLayoutBinding bind(View view, Object obj) {
        return (ActStudentBatchControlListLayoutBinding) bind(obj, view, R.layout.act_student_batch_control_list_layout);
    }

    public static ActStudentBatchControlListLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActStudentBatchControlListLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActStudentBatchControlListLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActStudentBatchControlListLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.act_student_batch_control_list_layout, viewGroup, z, obj);
    }

    @Deprecated
    public static ActStudentBatchControlListLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActStudentBatchControlListLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.act_student_batch_control_list_layout, null, false, obj);
    }

    public StudentBatchControlViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(StudentBatchControlViewModel studentBatchControlViewModel);
}
