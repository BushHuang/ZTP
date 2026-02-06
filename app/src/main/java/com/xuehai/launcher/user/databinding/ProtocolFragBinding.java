package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.user.R;

public abstract class ProtocolFragBinding extends ViewDataBinding {
    public final TextView moveToBottom;
    public final ImageView signedIconIv;
    public final WebViewStub webViewStub;

    protected ProtocolFragBinding(Object obj, View view, int i, TextView textView, ImageView imageView, WebViewStub webViewStub) {
        super(obj, view, i);
        this.moveToBottom = textView;
        this.signedIconIv = imageView;
        this.webViewStub = webViewStub;
    }

    public static ProtocolFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ProtocolFragBinding bind(View view, Object obj) {
        return (ProtocolFragBinding) bind(obj, view, R.layout.protocol_frag);
    }

    public static ProtocolFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ProtocolFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ProtocolFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ProtocolFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.protocol_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static ProtocolFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ProtocolFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.protocol_frag, null, false, obj);
    }
}
