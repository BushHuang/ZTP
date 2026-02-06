package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public abstract class IncludeToolbarWhiteBinding extends ViewDataBinding {
    public final Toolbar toolbar;
    public final TextView tvTitle;

    protected IncludeToolbarWhiteBinding(Object obj, View view, int i, Toolbar toolbar, TextView textView) {
        super(obj, view, i);
        this.toolbar = toolbar;
        this.tvTitle = textView;
    }

    public static IncludeToolbarWhiteBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static IncludeToolbarWhiteBinding bind(View view, Object obj) {
        return (IncludeToolbarWhiteBinding) bind(obj, view, R.layout.include_toolbar_white);
    }

    public static IncludeToolbarWhiteBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static IncludeToolbarWhiteBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static IncludeToolbarWhiteBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (IncludeToolbarWhiteBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.include_toolbar_white, viewGroup, z, obj);
    }

    @Deprecated
    public static IncludeToolbarWhiteBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (IncludeToolbarWhiteBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.include_toolbar_white, null, false, obj);
    }
}
