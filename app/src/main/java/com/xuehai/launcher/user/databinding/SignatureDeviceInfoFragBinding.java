package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.user.R;

public abstract class SignatureDeviceInfoFragBinding extends ViewDataBinding {
    public final CheckBox checkbox;
    public final RecyclerView deviceInfoRv;

    @Bindable
    protected String mTitle;
    public final TextView submitTv;

    protected SignatureDeviceInfoFragBinding(Object obj, View view, int i, CheckBox checkBox, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i);
        this.checkbox = checkBox;
        this.deviceInfoRv = recyclerView;
        this.submitTv = textView;
    }

    public static SignatureDeviceInfoFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SignatureDeviceInfoFragBinding bind(View view, Object obj) {
        return (SignatureDeviceInfoFragBinding) bind(obj, view, R.layout.signature_device_info_frag);
    }

    public static SignatureDeviceInfoFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static SignatureDeviceInfoFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SignatureDeviceInfoFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (SignatureDeviceInfoFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.signature_device_info_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static SignatureDeviceInfoFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SignatureDeviceInfoFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.signature_device_info_frag, null, false, obj);
    }

    public String getTitle() {
        return this.mTitle;
    }

    public abstract void setTitle(String str);
}
