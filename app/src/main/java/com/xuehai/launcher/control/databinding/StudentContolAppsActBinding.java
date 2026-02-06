package com.xuehai.launcher.control.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.viewmodel.StudentControlAppsViewModel;

public abstract class StudentContolAppsActBinding extends ViewDataBinding {
    public final FrameLayout flCurfew;
    public final FrameLayout flSchoolControl;
    public final View line1;

    @Bindable
    protected StudentControlAppsViewModel mViewModel;
    public final SwipeRefreshLayout refreshLayout;
    public final TextView schoolControlPersion;
    public final RecyclerView studentControlAppsRecyclerView;
    public final Toolbar toolbar;
    public final TextView tvCurfewTime;
    public final TextView tvTitle;
    public final TextView tvViewOperationRecords;

    protected StudentContolAppsActBinding(Object obj, View view, int i, FrameLayout frameLayout, FrameLayout frameLayout2, View view2, SwipeRefreshLayout swipeRefreshLayout, TextView textView, RecyclerView recyclerView, Toolbar toolbar, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.flCurfew = frameLayout;
        this.flSchoolControl = frameLayout2;
        this.line1 = view2;
        this.refreshLayout = swipeRefreshLayout;
        this.schoolControlPersion = textView;
        this.studentControlAppsRecyclerView = recyclerView;
        this.toolbar = toolbar;
        this.tvCurfewTime = textView2;
        this.tvTitle = textView3;
        this.tvViewOperationRecords = textView4;
    }

    public static StudentContolAppsActBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static StudentContolAppsActBinding bind(View view, Object obj) {
        return (StudentContolAppsActBinding) bind(obj, view, R.layout.student_contol_apps_act);
    }

    public static StudentContolAppsActBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static StudentContolAppsActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static StudentContolAppsActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (StudentContolAppsActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.student_contol_apps_act, viewGroup, z, obj);
    }

    @Deprecated
    public static StudentContolAppsActBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (StudentContolAppsActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.student_contol_apps_act, null, false, obj);
    }

    public StudentControlAppsViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(StudentControlAppsViewModel studentControlAppsViewModel);
}
