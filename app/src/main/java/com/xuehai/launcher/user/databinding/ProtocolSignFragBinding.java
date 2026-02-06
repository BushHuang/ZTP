package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.wwengine.hw.SelfAbsoluteLayout;
import com.xuehai.launcher.user.R;

public abstract class ProtocolSignFragBinding extends ViewDataBinding {
    public final SelfAbsoluteLayout handwriting;
    public final Button submitBtn;
    public final TextView tipContentTv;
    public final TextView tipTitleTv;

    protected ProtocolSignFragBinding(Object obj, View view, int i, SelfAbsoluteLayout selfAbsoluteLayout, Button button, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.handwriting = selfAbsoluteLayout;
        this.submitBtn = button;
        this.tipContentTv = textView;
        this.tipTitleTv = textView2;
    }

    public static ProtocolSignFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ProtocolSignFragBinding bind(View view, Object obj) {
        return (ProtocolSignFragBinding) bind(obj, view, R.layout.protocol_sign_frag);
    }

    public static ProtocolSignFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ProtocolSignFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ProtocolSignFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ProtocolSignFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.protocol_sign_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static ProtocolSignFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ProtocolSignFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.protocol_sign_frag, null, false, obj);
    }
}
