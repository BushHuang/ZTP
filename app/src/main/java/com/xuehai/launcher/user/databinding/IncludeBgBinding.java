package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public abstract class IncludeBgBinding extends ViewDataBinding {

    @Bindable
    protected String mTitle;
    public final TextView signatureTitle;

    protected IncludeBgBinding(Object obj, View view, int i, TextView textView) {
        super(obj, view, i);
        this.signatureTitle = textView;
    }

    public static IncludeBgBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static IncludeBgBinding bind(View view, Object obj) {
        return (IncludeBgBinding) bind(obj, view, R.layout.include_bg);
    }

    public static IncludeBgBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static IncludeBgBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static IncludeBgBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (IncludeBgBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.include_bg, viewGroup, z, obj);
    }

    @Deprecated
    public static IncludeBgBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (IncludeBgBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.include_bg, null, false, obj);
    }

    public String getTitle() {
        return this.mTitle;
    }

    public abstract void setTitle(String str);
}
