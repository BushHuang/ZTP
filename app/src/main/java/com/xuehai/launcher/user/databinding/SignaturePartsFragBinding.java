package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.user.R;

public abstract class SignaturePartsFragBinding extends ViewDataBinding {
    public final CheckBox checkbox;

    @Bindable
    protected String mTitle;
    public final LinearLayout offlineLayout;
    public final RecyclerView rvFittings;
    public final TextView submitTv;
    public final TextView tvBaseOfflineRefresh;

    protected SignaturePartsFragBinding(Object obj, View view, int i, CheckBox checkBox, LinearLayout linearLayout, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.checkbox = checkBox;
        this.offlineLayout = linearLayout;
        this.rvFittings = recyclerView;
        this.submitTv = textView;
        this.tvBaseOfflineRefresh = textView2;
    }

    public static SignaturePartsFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SignaturePartsFragBinding bind(View view, Object obj) {
        return (SignaturePartsFragBinding) bind(obj, view, R.layout.signature_parts_frag);
    }

    public static SignaturePartsFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static SignaturePartsFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SignaturePartsFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (SignaturePartsFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.signature_parts_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static SignaturePartsFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SignaturePartsFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.signature_parts_frag, null, false, obj);
    }

    public String getTitle() {
        return this.mTitle;
    }

    public abstract void setTitle(String str);
}
