package com.xuehai.launcher.platform.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.platform.R;

public abstract class NetworkAuthActBinding extends ViewDataBinding {
    public final Toolbar toolbar;
    public final TextView toolbarRightTv;
    public final WebViewStub webViewStub;

    protected NetworkAuthActBinding(Object obj, View view, int i, Toolbar toolbar, TextView textView, WebViewStub webViewStub) {
        super(obj, view, i);
        this.toolbar = toolbar;
        this.toolbarRightTv = textView;
        this.webViewStub = webViewStub;
    }

    public static NetworkAuthActBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static NetworkAuthActBinding bind(View view, Object obj) {
        return (NetworkAuthActBinding) bind(obj, view, R.layout.network_auth_act);
    }

    public static NetworkAuthActBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static NetworkAuthActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static NetworkAuthActBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (NetworkAuthActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.network_auth_act, viewGroup, z, obj);
    }

    @Deprecated
    public static NetworkAuthActBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NetworkAuthActBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.network_auth_act, null, false, obj);
    }
}
