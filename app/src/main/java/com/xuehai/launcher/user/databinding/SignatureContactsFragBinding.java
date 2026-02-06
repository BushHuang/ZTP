package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.user.R;

public abstract class SignatureContactsFragBinding extends ViewDataBinding {
    public final RecyclerView chooseWhoRv;

    @Bindable
    protected String mTitle;
    public final TextView phoneErrorTv;
    public final EditText phoneInputEt;
    public final TextView phoneTipTv;
    public final TextView submitTv;
    public final TextView whoIsHeTv;

    protected SignatureContactsFragBinding(Object obj, View view, int i, RecyclerView recyclerView, TextView textView, EditText editText, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.chooseWhoRv = recyclerView;
        this.phoneErrorTv = textView;
        this.phoneInputEt = editText;
        this.phoneTipTv = textView2;
        this.submitTv = textView3;
        this.whoIsHeTv = textView4;
    }

    public static SignatureContactsFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SignatureContactsFragBinding bind(View view, Object obj) {
        return (SignatureContactsFragBinding) bind(obj, view, R.layout.signature_contacts_frag);
    }

    public static SignatureContactsFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static SignatureContactsFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SignatureContactsFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (SignatureContactsFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.signature_contacts_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static SignatureContactsFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SignatureContactsFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.signature_contacts_frag, null, false, obj);
    }

    public String getTitle() {
        return this.mTitle;
    }

    public abstract void setTitle(String str);
}
