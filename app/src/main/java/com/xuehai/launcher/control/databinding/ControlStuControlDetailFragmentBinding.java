package com.xuehai.launcher.control.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.conflict.ConflictViewModel;

public abstract class ControlStuControlDetailFragmentBinding extends ViewDataBinding {
    public final ImageView controlStuDetailForceToggleIv;
    public final TextView controlStuDetailTv;

    @Bindable
    protected ConflictViewModel mViewModel;
    public final RecyclerView rvApplication;
    public final RecyclerView rvDetailList;
    public final RecyclerView rvEffectiveList;
    public final TextView tvEffectiveShowAll;
    public final TextView tvEffectiveTimeExplain;
    public final TextView tvListShowAll;
    public final TextView tvTimeListExplain;

    protected ControlStuControlDetailFragmentBinding(Object obj, View view, int i, ImageView imageView, TextView textView, RecyclerView recyclerView, RecyclerView recyclerView2, RecyclerView recyclerView3, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i);
        this.controlStuDetailForceToggleIv = imageView;
        this.controlStuDetailTv = textView;
        this.rvApplication = recyclerView;
        this.rvDetailList = recyclerView2;
        this.rvEffectiveList = recyclerView3;
        this.tvEffectiveShowAll = textView2;
        this.tvEffectiveTimeExplain = textView3;
        this.tvListShowAll = textView4;
        this.tvTimeListExplain = textView5;
    }

    public static ControlStuControlDetailFragmentBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlStuControlDetailFragmentBinding bind(View view, Object obj) {
        return (ControlStuControlDetailFragmentBinding) bind(obj, view, R.layout.control_stu_control_detail_fragment);
    }

    public static ControlStuControlDetailFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ControlStuControlDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlStuControlDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ControlStuControlDetailFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_stu_control_detail_fragment, viewGroup, z, obj);
    }

    @Deprecated
    public static ControlStuControlDetailFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ControlStuControlDetailFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_stu_control_detail_fragment, null, false, obj);
    }

    public ConflictViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(ConflictViewModel conflictViewModel);
}
