package com.xuehai.launcher.control.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.viewmodel.ControlAppStudentsViewModel;

public abstract class ControlAppStudentsFragmentBinding extends ViewDataBinding {
    public final LinearLayout llSearch;

    @Bindable
    protected ControlAppStudentsViewModel mViewModel;
    public final SwipeRefreshLayout refreshLayout;
    public final RecyclerView rvStudent;

    protected ControlAppStudentsFragmentBinding(Object obj, View view, int i, LinearLayout linearLayout, SwipeRefreshLayout swipeRefreshLayout, RecyclerView recyclerView) {
        super(obj, view, i);
        this.llSearch = linearLayout;
        this.refreshLayout = swipeRefreshLayout;
        this.rvStudent = recyclerView;
    }

    public static ControlAppStudentsFragmentBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlAppStudentsFragmentBinding bind(View view, Object obj) {
        return (ControlAppStudentsFragmentBinding) bind(obj, view, R.layout.control_app_students_fragment);
    }

    public static ControlAppStudentsFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ControlAppStudentsFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlAppStudentsFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ControlAppStudentsFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_app_students_fragment, viewGroup, z, obj);
    }

    @Deprecated
    public static ControlAppStudentsFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ControlAppStudentsFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_app_students_fragment, null, false, obj);
    }

    public ControlAppStudentsViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(ControlAppStudentsViewModel controlAppStudentsViewModel);
}
