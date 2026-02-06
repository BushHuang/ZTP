package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public abstract class ProtocolTabLayoutBinding extends ViewDataBinding {
    public final TextView text;

    protected ProtocolTabLayoutBinding(Object obj, View view, int i, TextView textView) {
        super(obj, view, i);
        this.text = textView;
    }

    public static ProtocolTabLayoutBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ProtocolTabLayoutBinding bind(View view, Object obj) {
        return (ProtocolTabLayoutBinding) bind(obj, view, R.layout.protocol_tab_layout);
    }

    public static ProtocolTabLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ProtocolTabLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ProtocolTabLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ProtocolTabLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.protocol_tab_layout, viewGroup, z, obj);
    }

    @Deprecated
    public static ProtocolTabLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ProtocolTabLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.protocol_tab_layout, null, false, obj);
    }
}
