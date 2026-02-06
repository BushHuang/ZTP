package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.user.R;

public abstract class ActivityRegisterByWebBinding extends ViewDataBinding {
    public final TextView registerCloseTv;
    public final TextView registerErrorDescTv;
    public final ImageView registerErrorIv;
    public final ConstraintLayout registerErrorLayout;
    public final TextView registerRefreshTv;
    public final WebViewStub registerWebView;

    protected ActivityRegisterByWebBinding(Object obj, View view, int i, TextView textView, TextView textView2, ImageView imageView, ConstraintLayout constraintLayout, TextView textView3, WebViewStub webViewStub) {
        super(obj, view, i);
        this.registerCloseTv = textView;
        this.registerErrorDescTv = textView2;
        this.registerErrorIv = imageView;
        this.registerErrorLayout = constraintLayout;
        this.registerRefreshTv = textView3;
        this.registerWebView = webViewStub;
    }

    public static ActivityRegisterByWebBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityRegisterByWebBinding bind(View view, Object obj) {
        return (ActivityRegisterByWebBinding) bind(obj, view, R.layout.activity_register_by_web);
    }

    public static ActivityRegisterByWebBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityRegisterByWebBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityRegisterByWebBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityRegisterByWebBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_register_by_web, viewGroup, z, obj);
    }

    @Deprecated
    public static ActivityRegisterByWebBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityRegisterByWebBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_register_by_web, null, false, obj);
    }
}
