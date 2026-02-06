package com.xuehai.launcher.platform.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.platform.R;

public abstract class AppFragQwBinding extends ViewDataBinding {
    public final RecyclerView appRecyclerView;

    protected AppFragQwBinding(Object obj, View view, int i, RecyclerView recyclerView) {
        super(obj, view, i);
        this.appRecyclerView = recyclerView;
    }

    public static AppFragQwBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static AppFragQwBinding bind(View view, Object obj) {
        return (AppFragQwBinding) bind(obj, view, R.layout.app_frag_qw);
    }

    public static AppFragQwBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static AppFragQwBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static AppFragQwBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AppFragQwBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.app_frag_qw, viewGroup, z, obj);
    }

    @Deprecated
    public static AppFragQwBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (AppFragQwBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.app_frag_qw, null, false, obj);
    }
}
