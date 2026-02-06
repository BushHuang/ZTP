package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.user.R;

public abstract class SignatureSignFragBinding extends ViewDataBinding {
    public final ImageView ivTips;

    @Bindable
    protected String mTitle;
    public final RecyclerView rvHandWriting;
    public final RecyclerView rvPreview;
    public final RecyclerView rvSelect;
    public final TextView signErrorTv;
    public final TextView signatureStuName;
    public final TextView tvFinish;

    protected SignatureSignFragBinding(Object obj, View view, int i, ImageView imageView, RecyclerView recyclerView, RecyclerView recyclerView2, RecyclerView recyclerView3, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.ivTips = imageView;
        this.rvHandWriting = recyclerView;
        this.rvPreview = recyclerView2;
        this.rvSelect = recyclerView3;
        this.signErrorTv = textView;
        this.signatureStuName = textView2;
        this.tvFinish = textView3;
    }

    public static SignatureSignFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SignatureSignFragBinding bind(View view, Object obj) {
        return (SignatureSignFragBinding) bind(obj, view, R.layout.signature_sign_frag);
    }

    public static SignatureSignFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static SignatureSignFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SignatureSignFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (SignatureSignFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.signature_sign_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static SignatureSignFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SignatureSignFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.signature_sign_frag, null, false, obj);
    }

    public String getTitle() {
        return this.mTitle;
    }

    public abstract void setTitle(String str);
}
