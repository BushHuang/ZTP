package com.xuehai.launcher.platform.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.platform.R;

public abstract class AppFragBinding extends ViewDataBinding {
    public final RecyclerView appRecyclerView;

    protected AppFragBinding(Object obj, View view, int i, RecyclerView recyclerView) {
        super(obj, view, i);
        this.appRecyclerView = recyclerView;
    }

    public static AppFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static AppFragBinding bind(View view, Object obj) {
        return (AppFragBinding) bind(obj, view, R.layout.app_frag);
    }

    public static AppFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static AppFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static AppFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AppFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.app_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static AppFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (AppFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.app_frag, null, false, obj);
    }
}
