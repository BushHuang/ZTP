package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import com.xuehai.launcher.user.R;

public abstract class SignatureActBinding extends ViewDataBinding {
    public final FragmentContainerView navHost;
    public final TextView signatureIgnoreTv;
    public final TextView signatureTitle;
    public final Toolbar toolbar;

    protected SignatureActBinding(Object obj, View view, int i, FragmentContainerView fragmentContainerView, TextView textView, TextView textView2, Toolbar toolbar) {
        super(obj, view, i);
        this.navHost = fragmentContainerView;
        this.signatureIgnoreTv = textView;
        this.signatureTitle = textView2;
        this.toolbar = toolbar;
    }

    public static SignatureActBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SignatureActBinding bind(View view, Object obj) {
        return (SignatureActBinding) bind(obj, view, R.layout.signature_act);
    }

    public static SignatureActBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static SignatureActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SignatureActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (SignatureActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.signature_act, viewGroup, z, obj);
    }

    @Deprecated
    public static SignatureActBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SignatureActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.signature_act, null, false, obj);
    }
}
