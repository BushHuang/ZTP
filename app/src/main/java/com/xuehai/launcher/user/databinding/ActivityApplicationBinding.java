package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.user.R;

public abstract class ActivityApplicationBinding extends ViewDataBinding {
    public final RecyclerView applicationRv;
    public final IncludeToolbarWhiteBinding applicationToolbarInclude;

    protected ActivityApplicationBinding(Object obj, View view, int i, RecyclerView recyclerView, IncludeToolbarWhiteBinding includeToolbarWhiteBinding) {
        super(obj, view, i);
        this.applicationRv = recyclerView;
        this.applicationToolbarInclude = includeToolbarWhiteBinding;
        setContainedBinding(includeToolbarWhiteBinding);
    }

    public static ActivityApplicationBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityApplicationBinding bind(View view, Object obj) {
        return (ActivityApplicationBinding) bind(obj, view, R.layout.activity_application);
    }

    public static ActivityApplicationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityApplicationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityApplicationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityApplicationBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_application, viewGroup, z, obj);
    }

    @Deprecated
    public static ActivityApplicationBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityApplicationBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_application, null, false, obj);
    }
}
