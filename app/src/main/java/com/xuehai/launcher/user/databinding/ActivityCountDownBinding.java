package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.user.R;

public abstract class ActivityCountDownBinding extends ViewDataBinding {
    public final RecyclerView rvCountDown;
    public final Toolbar toolbar;
    public final TextView tvTitle;

    protected ActivityCountDownBinding(Object obj, View view, int i, RecyclerView recyclerView, Toolbar toolbar, TextView textView) {
        super(obj, view, i);
        this.rvCountDown = recyclerView;
        this.toolbar = toolbar;
        this.tvTitle = textView;
    }

    public static ActivityCountDownBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityCountDownBinding bind(View view, Object obj) {
        return (ActivityCountDownBinding) bind(obj, view, R.layout.activity_count_down);
    }

    public static ActivityCountDownBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityCountDownBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityCountDownBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityCountDownBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_count_down, viewGroup, z, obj);
    }

    @Deprecated
    public static ActivityCountDownBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityCountDownBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_count_down, null, false, obj);
    }
}
