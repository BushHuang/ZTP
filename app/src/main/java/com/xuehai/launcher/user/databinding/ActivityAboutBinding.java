package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.user.R;

public abstract class ActivityAboutBinding extends ViewDataBinding {
    public final ImageView ivLogo;
    public final FrameLayout llNetworkError;
    public final Toolbar toolbar;
    public final TextView tvCompanyName;
    public final TextView tvDeviceInfo;
    public final TextView tvRefreshButton;
    public final TextView tvTitle;
    public final TextView tvVersionInfo;
    public final View viewParent;
    public final WebViewStub webViewStub;

    protected ActivityAboutBinding(Object obj, View view, int i, ImageView imageView, FrameLayout frameLayout, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view2, WebViewStub webViewStub) {
        super(obj, view, i);
        this.ivLogo = imageView;
        this.llNetworkError = frameLayout;
        this.toolbar = toolbar;
        this.tvCompanyName = textView;
        this.tvDeviceInfo = textView2;
        this.tvRefreshButton = textView3;
        this.tvTitle = textView4;
        this.tvVersionInfo = textView5;
        this.viewParent = view2;
        this.webViewStub = webViewStub;
    }

    public static ActivityAboutBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityAboutBinding bind(View view, Object obj) {
        return (ActivityAboutBinding) bind(obj, view, R.layout.activity_about);
    }

    public static ActivityAboutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityAboutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityAboutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityAboutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_about, viewGroup, z, obj);
    }

    @Deprecated
    public static ActivityAboutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityAboutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_about, null, false, obj);
    }
}
