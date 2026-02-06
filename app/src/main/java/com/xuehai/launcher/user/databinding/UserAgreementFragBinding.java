package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.user.R;

public abstract class UserAgreementFragBinding extends ViewDataBinding {
    public final WebViewStub webViewStub;

    protected UserAgreementFragBinding(Object obj, View view, int i, WebViewStub webViewStub) {
        super(obj, view, i);
        this.webViewStub = webViewStub;
    }

    public static UserAgreementFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserAgreementFragBinding bind(View view, Object obj) {
        return (UserAgreementFragBinding) bind(obj, view, R.layout.user_agreement_frag);
    }

    public static UserAgreementFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserAgreementFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserAgreementFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserAgreementFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_agreement_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static UserAgreementFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserAgreementFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_agreement_frag, null, false, obj);
    }
}
