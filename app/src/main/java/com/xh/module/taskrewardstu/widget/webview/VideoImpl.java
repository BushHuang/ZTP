package com.xh.module.taskrewardstu.widget.webview;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;

public class VideoImpl implements IVideo {
    private FullScreenHelper fullScreenHelper;
    private Activity mActivity;
    private WebChromeClient.CustomViewCallback mCallback;
    private WebView mWebView;
    private View mMoiveView = null;
    private ViewGroup mMoiveParentView = null;

    public VideoImpl(Activity activity, WebView webView) {
        this.mActivity = activity;
        this.mWebView = webView;
        this.fullScreenHelper = new FullScreenHelper(activity);
    }

    @Override
    public boolean isVideoState() {
        return this.mMoiveView != null;
    }

    @Override
    public boolean onBack() {
        if (!isVideoState() || !this.fullScreenHelper.onBack()) {
            return false;
        }
        onHideCustomView();
        return true;
    }

    @Override
    public void onHideCustomView() {
        View view;
        if (this.mMoiveView == null) {
            return;
        }
        this.fullScreenHelper.exitFullScreen();
        this.mMoiveView.setVisibility(8);
        ViewGroup viewGroup = this.mMoiveParentView;
        if (viewGroup != null && (view = this.mMoiveView) != null) {
            viewGroup.removeView(view);
        }
        ViewGroup viewGroup2 = this.mMoiveParentView;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.mCallback;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
        this.mMoiveView = null;
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.setVisibility(0);
        }
    }

    @Override
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.fullScreenHelper.fullScreen();
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.setVisibility(8);
        }
        if (this.mMoiveParentView == null) {
            FrameLayout frameLayout = (FrameLayout) activity.findViewById(16908290);
            FrameLayout frameLayout2 = new FrameLayout(activity);
            this.mMoiveParentView = frameLayout2;
            frameLayout2.setBackgroundColor(-16777216);
            frameLayout.addView(this.mMoiveParentView);
        }
        this.mCallback = customViewCallback;
        ViewGroup viewGroup = this.mMoiveParentView;
        this.mMoiveView = view;
        viewGroup.addView(view);
        this.mMoiveParentView.setVisibility(0);
    }
}
