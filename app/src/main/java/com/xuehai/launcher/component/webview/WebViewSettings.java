package com.xuehai.launcher.component.webview;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.xuehai.launcher.component.webview.js.JsCallback;
import com.xuehai.launcher.component.webview.js.LauncherJs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/component/webview/WebViewSettings;", "", "()V", "initJs", "", "webView", "Landroid/webkit/WebView;", "callback", "Lcom/xuehai/launcher/component/webview/js/JsCallback;", "initSettings", "recycler", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WebViewSettings {
    public static final WebViewSettings INSTANCE = new WebViewSettings();

    private WebViewSettings() {
    }

    @JvmStatic
    public static final void initJs(WebView webView, JsCallback callback) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        webView.getSettings().setJavaScriptEnabled(true);
        webView.addJavascriptInterface(new LauncherJs(callback), LauncherJs.NAME);
    }

    @JvmStatic
    public static final void initSettings(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        WebSettings settings = webView.getSettings();
        settings.setSavePassword(false);
        settings.setDomStorageEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setCacheMode(2);
        if (Build.VERSION.SDK_INT >= 17) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        webView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                return WebViewSettings.m586initSettings$lambda0(view);
            }
        });
        settings.setTextZoom(100);
    }

    private static final boolean m586initSettings$lambda0(View view) {
        return true;
    }

    @JvmStatic
    public static final void recycler(WebView webView) {
        if (webView == null) {
            return;
        }
        if (webView.getParent() instanceof ViewGroup) {
            ViewParent parent = webView.getParent();
            if (parent == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) parent).removeView(webView);
        }
        webView.setWebViewClient(null);
        webView.setWebChromeClient(null);
        webView.stopLoading();
        webView.clearHistory();
        webView.getSettings().setJavaScriptEnabled(false);
        webView.removeAllViews();
        webView.destroy();
    }
}
