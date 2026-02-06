package com.xuehai.service.webview;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.HashSet;

public class BoxPicWebViewClient extends WebViewClient {
    private HashSet<String> extraSuffix;
    private WebViewClient webViewClient;

    public BoxPicWebViewClient() {
        this(null);
    }

    public BoxPicWebViewClient(WebViewClient webViewClient) {
        this.extraSuffix = new HashSet<>();
        this.webViewClient = webViewClient;
    }

    public void setExtraSuffix(HashSet<String> hashSet) {
        this.extraSuffix = hashSet;
    }

    @Override
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest.getUrl() == null) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        WebResourceResponse picSourceFromBox = InterceptRequestUtil.getPicSourceFromBox(webResourceRequest.getUrl().toString(), this.extraSuffix);
        if (picSourceFromBox != null) {
            return picSourceFromBox;
        }
        WebViewClient webViewClient = this.webViewClient;
        return webViewClient != null ? webViewClient.shouldInterceptRequest(webView, webResourceRequest) : super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse picSourceFromBox = InterceptRequestUtil.getPicSourceFromBox(str, this.extraSuffix);
        if (picSourceFromBox != null) {
            return picSourceFromBox;
        }
        WebViewClient webViewClient = this.webViewClient;
        return webViewClient != null ? webViewClient.shouldInterceptRequest(webView, str) : super.shouldInterceptRequest(webView, str);
    }
}
