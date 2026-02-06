package com.xuehai.launcher.component.webview;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/component/webview/WebViewCallback;", "", "onPageFinished", "", "uri", "", "onReceivedError", "onReceivedTitle", "title", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface WebViewCallback {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onPageFinished(WebViewCallback webViewCallback, String str) {
        }

        public static void onReceivedTitle(WebViewCallback webViewCallback, String str) {
        }
    }

    void onPageFinished(String uri);

    void onReceivedError();

    void onReceivedTitle(String title);
}
