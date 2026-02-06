package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import com.xuehai.launcher.user.R;

public abstract class ProtocolActBinding extends ViewDataBinding {
    public final FragmentContainerView navHost;
    public final View splitLine;
    public final Toolbar toolbar;

    protected ProtocolActBinding(Object obj, View view, int i, FragmentContainerView fragmentContainerView, View view2, Toolbar toolbar) {
        super(obj, view, i);
        this.navHost = fragmentContainerView;
        this.splitLine = view2;
        this.toolbar = toolbar;
    }

    public static ProtocolActBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ProtocolActBinding bind(View view, Object obj) {
        return (ProtocolActBinding) bind(obj, view, R.layout.protocol_act);
    }

    public static ProtocolActBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ProtocolActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ProtocolActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ProtocolActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.protocol_act, viewGroup, z, obj);
    }

    @Deprecated
    public static ProtocolActBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ProtocolActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.protocol_act, null, false, obj);
    }
}
