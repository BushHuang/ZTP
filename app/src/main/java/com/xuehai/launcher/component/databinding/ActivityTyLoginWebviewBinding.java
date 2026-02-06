package com.xuehai.launcher.component.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.component.webview.WebViewStub;

public abstract class ActivityTyLoginWebviewBinding extends ViewDataBinding {
    public final Toolbar toolbar;
    public final TextView tvTitle;
    public final WebViewStub webViewStub;

    protected ActivityTyLoginWebviewBinding(Object obj, View view, int i, Toolbar toolbar, TextView textView, WebViewStub webViewStub) {
        super(obj, view, i);
        this.toolbar = toolbar;
        this.tvTitle = textView;
        this.webViewStub = webViewStub;
    }

    public static ActivityTyLoginWebviewBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityTyLoginWebviewBinding bind(View view, Object obj) {
        return (ActivityTyLoginWebviewBinding) bind(obj, view, R.layout.activity_ty_login_webview);
    }

    public static ActivityTyLoginWebviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityTyLoginWebviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityTyLoginWebviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityTyLoginWebviewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_ty_login_webview, viewGroup, z, obj);
    }

    @Deprecated
    public static ActivityTyLoginWebviewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityTyLoginWebviewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_ty_login_webview, null, false, obj);
    }
}
