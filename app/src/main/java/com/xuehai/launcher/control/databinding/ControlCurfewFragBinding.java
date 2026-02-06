package com.xuehai.launcher.control.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.control.ControlViewModel;
import com.xuehai.launcher.control.R;

public abstract class ControlCurfewFragBinding extends ViewDataBinding {
    public final TextView controlCurfewTimeTag;
    public final TextView controlCurfewTimeTv;

    @Bindable
    protected ControlViewModel mViewModel;

    protected ControlCurfewFragBinding(Object obj, View view, int i, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.controlCurfewTimeTag = textView;
        this.controlCurfewTimeTv = textView2;
    }

    public static ControlCurfewFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlCurfewFragBinding bind(View view, Object obj) {
        return (ControlCurfewFragBinding) bind(obj, view, R.layout.control_curfew_frag);
    }

    public static ControlCurfewFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ControlCurfewFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ControlCurfewFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ControlCurfewFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_curfew_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static ControlCurfewFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ControlCurfewFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.control_curfew_frag, null, false, obj);
    }

    public ControlViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(ControlViewModel controlViewModel);
}
