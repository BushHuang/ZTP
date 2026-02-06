package com.xuehai.launcher.component.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.component.webview.WebViewState;
import com.xuehai.launcher.component.webview.js.JsCallback;
import com.xuehai.launcher.component.webview.js.LauncherJs;
import com.xuehai.launcher.data.util.RequestCode;
import com.yalantis.ucrop.UCrop;
import com.zaze.utils.DescriptionUtil;
import com.zaze.utils.FileUtil;
import java.io.FileInputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 E2\u00020\u0001:\u0001EB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\u001eJ\u0010\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u000200H\u0007J\u0006\u00101\u001a\u00020\fJ\u0010\u00102\u001a\u00020,2\b\u00103\u001a\u0004\u0018\u000104J<\u00105\u001a\u00020,2\n\b\u0002\u00106\u001a\u0004\u0018\u0001042\b\b\u0002\u00107\u001a\u0002042\b\b\u0002\u00108\u001a\u0002042\b\b\u0002\u00109\u001a\u0002042\n\b\u0002\u0010:\u001a\u0004\u0018\u000104J\u0010\u0010;\u001a\u00020,2\b\u0010<\u001a\u0004\u0018\u000104J \u0010=\u001a\u00020,2\u0006\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010@J\u0012\u0010A\u001a\u00020,2\b\u0010B\u001a\u0004\u0018\u00010CH\u0017J\u0010\u0010D\u001a\u00020,2\u0006\u00107\u001a\u00020@H\u0002R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006F"}, d2 = {"Lcom/xuehai/launcher/component/webview/WebViewStub;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "needProgressBar", "", "getNeedProgressBar", "()Z", "setNeedProgressBar", "(Z)V", "progressBar", "Landroid/widget/ProgressBar;", "settings", "Landroid/webkit/WebSettings;", "getSettings", "()Landroid/webkit/WebSettings;", "urlFilter", "Lcom/xuehai/launcher/component/webview/WebViewUrlFilter;", "getUrlFilter", "()Lcom/xuehai/launcher/component/webview/WebViewUrlFilter;", "setUrlFilter", "(Lcom/xuehai/launcher/component/webview/WebViewUrlFilter;)V", "webView", "Lcom/xuehai/launcher/component/webview/CompatWebView;", "webViewCallback", "Lcom/xuehai/launcher/component/webview/WebViewCallback;", "getWebViewCallback", "()Lcom/xuehai/launcher/component/webview/WebViewCallback;", "setWebViewCallback", "(Lcom/xuehai/launcher/component/webview/WebViewCallback;)V", "webViewState", "Lcom/xuehai/launcher/component/webview/WebViewState;", "getWebViewState", "()Lcom/xuehai/launcher/component/webview/WebViewState;", "setWebViewState", "(Lcom/xuehai/launcher/component/webview/WebViewState;)V", "destroy", "", "getWebView", "initJs", "jsCallback", "Lcom/xuehai/launcher/component/webview/js/JsCallback;", "isBottom", "jsConsole", "js", "", "loadDataWithBaseURL", "baseUrl", "data", "mimeType", "encoding", "failUrl", "loadUrl", "url", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "setOnScrollChangeListener", "l", "Landroid/view/View$OnScrollChangeListener;", "uploadPhoto", "Companion", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WebViewStub extends FrameLayout {
    public static final String LOCAL_EMPTY_URL = "file:///android_asset/html/empty.html";
    public static final String TAG = "[Lc]::WebViewStub";
    public Map<Integer, View> _$_findViewCache;
    private boolean needProgressBar;
    private final ProgressBar progressBar;
    private final WebSettings settings;
    private WebViewUrlFilter urlFilter;
    private final CompatWebView webView;
    private WebViewCallback webViewCallback;
    private WebViewState webViewState;

    public WebViewStub(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.needProgressBar = true;
        this.urlFilter = new WebViewUrlFilter();
        this.webViewState = WebViewState.UnLoad.INSTANCE;
        View viewInflate = View.inflate(getContext(), R.layout.web_view_layout, this);
        View viewFindViewById = viewInflate.findViewById(R.id.inner_web_view_progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.i…er_web_view_progress_bar)");
        this.progressBar = (ProgressBar) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.inner_web_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.inner_web_view)");
        CompatWebView compatWebView = (CompatWebView) viewFindViewById2;
        this.webView = compatWebView;
        WebViewSettings.initSettings(compatWebView);
        WebSettings settings = this.webView.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "webView.settings");
        this.settings = settings;
        this.webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                MyLog.i("[Lc]::WebViewStub", "onPageFinished: " + url);
                if (!(WebViewStub.this.getWebViewState() instanceof WebViewState.PageError)) {
                    WebViewStub.this.setWebViewState(new WebViewState.PageFinished(url));
                }
                WebViewCallback webViewCallback = WebViewStub.this.getWebViewCallback();
                if (webViewCallback != null) {
                    webViewCallback.onPageFinished(url);
                }
            }

            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                MyLog.i("[Lc]::WebViewStub", "onPageStarted: " + url);
                if (WebViewStub.this.getWebViewState() instanceof WebViewState.PageError) {
                    return;
                }
                WebViewStub.this.setWebViewState(new WebViewState.PageLoading(url, 0));
            }

            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                super.onReceivedError(view, errorCode, description, failingUrl);
                MyLog.w("[Lc]::WebViewStub", "onReceivedError：errorCode = " + errorCode + " , description = " + description + " ,failingUrl = " + failingUrl);
                WebViewStub.this.setWebViewState(new WebViewState.PageError(failingUrl, errorCode, description));
                if (view != null) {
                    view.loadDataWithBaseURL(null, "", "text/html", "UTF-8", null);
                }
                WebViewCallback webViewCallback = WebViewStub.this.getWebViewCallback();
                if (webViewCallback != null) {
                    webViewCallback.onReceivedError();
                }
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                Intrinsics.checkNotNull(error);
                int errorCode = error.getErrorCode();
                String string = error.getDescription().toString();
                Intrinsics.checkNotNull(request);
                onReceivedError(view, errorCode, string, request.getUrl().toString());
            }

            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                StringBuilder sb = new StringBuilder();
                sb.append("onReceivedSslError ");
                sb.append(view != null ? view.getUrl() : null);
                sb.append(": ");
                sb.append(error);
                MyLog.w("[Lc]::WebViewStub", sb.toString());
                if (handler != null) {
                    handler.proceed();
                }
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String strValueOf = String.valueOf(request != null ? request.getUrl() : null);
                if (strValueOf == null) {
                    strValueOf = "";
                }
                MyLog.i("[Lc]::WebViewStub", "shouldOverrideUrlLoading: " + strValueOf);
                if (WebViewStub.this.getUrlFilter().isUrlSupportingDomain(strValueOf)) {
                    return super.shouldOverrideUrlLoading(view, request);
                }
                WebViewStub.this.setWebViewState(new WebViewState.Forbidden(strValueOf));
                if (view == null) {
                    return true;
                }
                view.loadUrl("file:///android_asset/html/empty.html");
                return true;
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                MyLog.i("[Lc]::WebViewStub", "shouldOverrideUrlLoading: " + url);
                if (WebViewStub.this.getUrlFilter().isUrlSupportingDomain(url)) {
                    return super.shouldOverrideUrlLoading(view, url);
                }
                WebViewStub.this.setWebViewState(new WebViewState.Forbidden(url));
                if (view == null) {
                    return true;
                }
                view.loadUrl("file:///android_asset/html/empty.html");
                return true;
            }
        });
        this.webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                WebViewState webViewState = WebViewStub.this.getWebViewState();
                if (webViewState instanceof WebViewState.PageLoading) {
                    ((WebViewState.PageLoading) webViewState).setProgress(newProgress);
                }
                if (!WebViewStub.this.getNeedProgressBar()) {
                    WebViewStub.this.progressBar.setVisibility(8);
                    return;
                }
                if (newProgress == 100) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(500L);
                    final WebViewStub webViewStub = WebViewStub.this;
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener() {
                        @Override
                        public void onAnimationEnd(Animation animation) {
                            webViewStub.progressBar.setVisibility(8);
                        }

                        @Override
                        public void onAnimationRepeat(Animation animation) {
                        }

                        @Override
                        public void onAnimationStart(Animation animation) {
                        }
                    });
                    WebViewStub.this.progressBar.startAnimation(alphaAnimation);
                } else {
                    WebViewStub.this.progressBar.setVisibility(0);
                }
                WebViewStub.this.progressBar.setProgress(newProgress);
            }

            @Override
            public void onReceivedTitle(WebView view, String title) {
                super.onReceivedTitle(view, title);
                WebViewCallback webViewCallback = WebViewStub.this.getWebViewCallback();
                if (webViewCallback != null) {
                    webViewCallback.onReceivedTitle(title);
                }
            }
        });
    }

    public WebViewStub(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.needProgressBar = true;
        this.urlFilter = new WebViewUrlFilter();
        this.webViewState = WebViewState.UnLoad.INSTANCE;
        View viewInflate = View.inflate(getContext(), R.layout.web_view_layout, this);
        View viewFindViewById = viewInflate.findViewById(R.id.inner_web_view_progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.i…er_web_view_progress_bar)");
        this.progressBar = (ProgressBar) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.inner_web_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.inner_web_view)");
        CompatWebView compatWebView = (CompatWebView) viewFindViewById2;
        this.webView = compatWebView;
        WebViewSettings.initSettings(compatWebView);
        WebSettings settings = this.webView.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "webView.settings");
        this.settings = settings;
        this.webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                MyLog.i("[Lc]::WebViewStub", "onPageFinished: " + url);
                if (!(WebViewStub.this.getWebViewState() instanceof WebViewState.PageError)) {
                    WebViewStub.this.setWebViewState(new WebViewState.PageFinished(url));
                }
                WebViewCallback webViewCallback = WebViewStub.this.getWebViewCallback();
                if (webViewCallback != null) {
                    webViewCallback.onPageFinished(url);
                }
            }

            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                MyLog.i("[Lc]::WebViewStub", "onPageStarted: " + url);
                if (WebViewStub.this.getWebViewState() instanceof WebViewState.PageError) {
                    return;
                }
                WebViewStub.this.setWebViewState(new WebViewState.PageLoading(url, 0));
            }

            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                super.onReceivedError(view, errorCode, description, failingUrl);
                MyLog.w("[Lc]::WebViewStub", "onReceivedError：errorCode = " + errorCode + " , description = " + description + " ,failingUrl = " + failingUrl);
                WebViewStub.this.setWebViewState(new WebViewState.PageError(failingUrl, errorCode, description));
                if (view != null) {
                    view.loadDataWithBaseURL(null, "", "text/html", "UTF-8", null);
                }
                WebViewCallback webViewCallback = WebViewStub.this.getWebViewCallback();
                if (webViewCallback != null) {
                    webViewCallback.onReceivedError();
                }
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                Intrinsics.checkNotNull(error);
                int errorCode = error.getErrorCode();
                String string = error.getDescription().toString();
                Intrinsics.checkNotNull(request);
                onReceivedError(view, errorCode, string, request.getUrl().toString());
            }

            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                StringBuilder sb = new StringBuilder();
                sb.append("onReceivedSslError ");
                sb.append(view != null ? view.getUrl() : null);
                sb.append(": ");
                sb.append(error);
                MyLog.w("[Lc]::WebViewStub", sb.toString());
                if (handler != null) {
                    handler.proceed();
                }
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String strValueOf = String.valueOf(request != null ? request.getUrl() : null);
                if (strValueOf == null) {
                    strValueOf = "";
                }
                MyLog.i("[Lc]::WebViewStub", "shouldOverrideUrlLoading: " + strValueOf);
                if (WebViewStub.this.getUrlFilter().isUrlSupportingDomain(strValueOf)) {
                    return super.shouldOverrideUrlLoading(view, request);
                }
                WebViewStub.this.setWebViewState(new WebViewState.Forbidden(strValueOf));
                if (view == null) {
                    return true;
                }
                view.loadUrl("file:///android_asset/html/empty.html");
                return true;
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                MyLog.i("[Lc]::WebViewStub", "shouldOverrideUrlLoading: " + url);
                if (WebViewStub.this.getUrlFilter().isUrlSupportingDomain(url)) {
                    return super.shouldOverrideUrlLoading(view, url);
                }
                WebViewStub.this.setWebViewState(new WebViewState.Forbidden(url));
                if (view == null) {
                    return true;
                }
                view.loadUrl("file:///android_asset/html/empty.html");
                return true;
            }
        });
        this.webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                WebViewState webViewState = WebViewStub.this.getWebViewState();
                if (webViewState instanceof WebViewState.PageLoading) {
                    ((WebViewState.PageLoading) webViewState).setProgress(newProgress);
                }
                if (!WebViewStub.this.getNeedProgressBar()) {
                    WebViewStub.this.progressBar.setVisibility(8);
                    return;
                }
                if (newProgress == 100) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(500L);
                    final WebViewStub webViewStub = WebViewStub.this;
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener() {
                        @Override
                        public void onAnimationEnd(Animation animation) {
                            webViewStub.progressBar.setVisibility(8);
                        }

                        @Override
                        public void onAnimationRepeat(Animation animation) {
                        }

                        @Override
                        public void onAnimationStart(Animation animation) {
                        }
                    });
                    WebViewStub.this.progressBar.startAnimation(alphaAnimation);
                } else {
                    WebViewStub.this.progressBar.setVisibility(0);
                }
                WebViewStub.this.progressBar.setProgress(newProgress);
            }

            @Override
            public void onReceivedTitle(WebView view, String title) {
                super.onReceivedTitle(view, title);
                WebViewCallback webViewCallback = WebViewStub.this.getWebViewCallback();
                if (webViewCallback != null) {
                    webViewCallback.onReceivedTitle(title);
                }
            }
        });
    }

    public WebViewStub(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.needProgressBar = true;
        this.urlFilter = new WebViewUrlFilter();
        this.webViewState = WebViewState.UnLoad.INSTANCE;
        View viewInflate = View.inflate(getContext(), R.layout.web_view_layout, this);
        View viewFindViewById = viewInflate.findViewById(R.id.inner_web_view_progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.i…er_web_view_progress_bar)");
        this.progressBar = (ProgressBar) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.inner_web_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.inner_web_view)");
        CompatWebView compatWebView = (CompatWebView) viewFindViewById2;
        this.webView = compatWebView;
        WebViewSettings.initSettings(compatWebView);
        WebSettings settings = this.webView.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "webView.settings");
        this.settings = settings;
        this.webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                MyLog.i("[Lc]::WebViewStub", "onPageFinished: " + url);
                if (!(WebViewStub.this.getWebViewState() instanceof WebViewState.PageError)) {
                    WebViewStub.this.setWebViewState(new WebViewState.PageFinished(url));
                }
                WebViewCallback webViewCallback = WebViewStub.this.getWebViewCallback();
                if (webViewCallback != null) {
                    webViewCallback.onPageFinished(url);
                }
            }

            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                MyLog.i("[Lc]::WebViewStub", "onPageStarted: " + url);
                if (WebViewStub.this.getWebViewState() instanceof WebViewState.PageError) {
                    return;
                }
                WebViewStub.this.setWebViewState(new WebViewState.PageLoading(url, 0));
            }

            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                super.onReceivedError(view, errorCode, description, failingUrl);
                MyLog.w("[Lc]::WebViewStub", "onReceivedError：errorCode = " + errorCode + " , description = " + description + " ,failingUrl = " + failingUrl);
                WebViewStub.this.setWebViewState(new WebViewState.PageError(failingUrl, errorCode, description));
                if (view != null) {
                    view.loadDataWithBaseURL(null, "", "text/html", "UTF-8", null);
                }
                WebViewCallback webViewCallback = WebViewStub.this.getWebViewCallback();
                if (webViewCallback != null) {
                    webViewCallback.onReceivedError();
                }
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                Intrinsics.checkNotNull(error);
                int errorCode = error.getErrorCode();
                String string = error.getDescription().toString();
                Intrinsics.checkNotNull(request);
                onReceivedError(view, errorCode, string, request.getUrl().toString());
            }

            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                StringBuilder sb = new StringBuilder();
                sb.append("onReceivedSslError ");
                sb.append(view != null ? view.getUrl() : null);
                sb.append(": ");
                sb.append(error);
                MyLog.w("[Lc]::WebViewStub", sb.toString());
                if (handler != null) {
                    handler.proceed();
                }
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String strValueOf = String.valueOf(request != null ? request.getUrl() : null);
                if (strValueOf == null) {
                    strValueOf = "";
                }
                MyLog.i("[Lc]::WebViewStub", "shouldOverrideUrlLoading: " + strValueOf);
                if (WebViewStub.this.getUrlFilter().isUrlSupportingDomain(strValueOf)) {
                    return super.shouldOverrideUrlLoading(view, request);
                }
                WebViewStub.this.setWebViewState(new WebViewState.Forbidden(strValueOf));
                if (view == null) {
                    return true;
                }
                view.loadUrl("file:///android_asset/html/empty.html");
                return true;
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                MyLog.i("[Lc]::WebViewStub", "shouldOverrideUrlLoading: " + url);
                if (WebViewStub.this.getUrlFilter().isUrlSupportingDomain(url)) {
                    return super.shouldOverrideUrlLoading(view, url);
                }
                WebViewStub.this.setWebViewState(new WebViewState.Forbidden(url));
                if (view == null) {
                    return true;
                }
                view.loadUrl("file:///android_asset/html/empty.html");
                return true;
            }
        });
        this.webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                WebViewState webViewState = WebViewStub.this.getWebViewState();
                if (webViewState instanceof WebViewState.PageLoading) {
                    ((WebViewState.PageLoading) webViewState).setProgress(newProgress);
                }
                if (!WebViewStub.this.getNeedProgressBar()) {
                    WebViewStub.this.progressBar.setVisibility(8);
                    return;
                }
                if (newProgress == 100) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(500L);
                    final WebViewStub webViewStub = WebViewStub.this;
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener() {
                        @Override
                        public void onAnimationEnd(Animation animation) {
                            webViewStub.progressBar.setVisibility(8);
                        }

                        @Override
                        public void onAnimationRepeat(Animation animation) {
                        }

                        @Override
                        public void onAnimationStart(Animation animation) {
                        }
                    });
                    WebViewStub.this.progressBar.startAnimation(alphaAnimation);
                } else {
                    WebViewStub.this.progressBar.setVisibility(0);
                }
                WebViewStub.this.progressBar.setProgress(newProgress);
            }

            @Override
            public void onReceivedTitle(WebView view, String title) {
                super.onReceivedTitle(view, title);
                WebViewCallback webViewCallback = WebViewStub.this.getWebViewCallback();
                if (webViewCallback != null) {
                    webViewCallback.onReceivedTitle(title);
                }
            }
        });
    }

    public static void loadDataWithBaseURL$default(WebViewStub webViewStub, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "text/html";
        }
        if ((i & 8) != 0) {
            str4 = "UTF-8";
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        webViewStub.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    private final void uploadPhoto(Intent data) {
        String strEncodeToString;
        Uri output = UCrop.getOutput(data);
        StringBuilder sb = new StringBuilder();
        sb.append("CAMERA: ");
        sb.append(output != null ? output.getPath() : null);
        MyLog.i("[Lc]::", sb.toString());
        try {
            strEncodeToString = Base64.encodeToString(FileUtil.readBytes(new FileInputStream(output != null ? output.getPath() : null)), 0);
        } catch (Exception unused) {
            strEncodeToString = "";
        }
        MyLog.i("[Lc]::WebViewStub", "imgBase64 : " + DescriptionUtil.toByteUnit(strEncodeToString.length()));
        jsConsole("javascript:uploadPhoto('data:image/png;base64," + strEncodeToString + "');");
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void destroy() {
        this.webView.getSettings().setJavaScriptEnabled(false);
        this.webView.stopLoading();
        this.webView.clearHistory();
        this.webView.destroy();
    }

    public final boolean getNeedProgressBar() {
        return this.needProgressBar;
    }

    public final WebSettings getSettings() {
        return this.settings;
    }

    public final WebViewUrlFilter getUrlFilter() {
        return this.urlFilter;
    }

    public final CompatWebView getWebView() {
        return this.webView;
    }

    public final WebViewCallback getWebViewCallback() {
        return this.webViewCallback;
    }

    public final WebViewState getWebViewState() {
        return this.webViewState;
    }

    public final void initJs(JsCallback jsCallback) {
        Intrinsics.checkNotNullParameter(jsCallback, "jsCallback");
        this.webView.getSettings().setJavaScriptEnabled(true);
        this.webView.removeJavascriptInterface(LauncherJs.NAME);
        this.webView.addJavascriptInterface(new LauncherJs(jsCallback), LauncherJs.NAME);
    }

    public final boolean isBottom() {
        return ((float) this.webView.getContentHeight()) * this.webView.getScale() <= ((float) ((this.webView.getScrollY() + this.webView.getHeight()) + 10));
    }

    public final void jsConsole(String js) {
        MyLog.i("[Lc]::WebViewStub", "jsConsole: " + js);
        this.webView.loadUrl(js);
    }

    public final void loadDataWithBaseURL(String baseUrl, String data, String mimeType, String encoding, String failUrl) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        this.webViewState = WebViewState.UnLoad.INSTANCE;
        this.urlFilter.initBaseUrl(baseUrl);
        this.urlFilter.initBaseUrl(failUrl);
        this.webView.loadDataWithBaseURL(baseUrl, data, mimeType, encoding, failUrl);
    }

    public final void loadUrl(String url) {
        MyLog.i("[Lc]::WebViewStub", "loadUrl: " + url);
        this.urlFilter.addSourceWhiteList(this.urlFilter.getDomainFromUrl(url));
        this.webViewState = WebViewState.UnLoad.INSTANCE;
        this.urlFilter.initBaseUrl(url);
        this.webView.loadUrl(url);
    }

    public final void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (data == null) {
            return;
        }
        if (resultCode == -1 && requestCode == RequestCode.INSTANCE.getCAMERA()) {
            uploadPhoto(data);
            return;
        }
        if (resultCode == 96) {
            Throwable error = UCrop.getError(data);
            StringBuilder sb = new StringBuilder();
            sb.append("编辑图片发生错误: ");
            sb.append(error != null ? error.getMessage() : null);
            MyLog.w("[Lc]::WebViewStub", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("编辑图片发生错误: ");
            sb2.append(error != null ? error.getMessage() : null);
            CustomToast.showToast(sb2.toString());
        }
    }

    public final void setNeedProgressBar(boolean z) {
        this.needProgressBar = z;
    }

    @Override
    public void setOnScrollChangeListener(View.OnScrollChangeListener l) {
        this.webView.setOnScrollChangeListener(l);
    }

    public final void setUrlFilter(WebViewUrlFilter webViewUrlFilter) {
        Intrinsics.checkNotNullParameter(webViewUrlFilter, "<set-?>");
        this.urlFilter = webViewUrlFilter;
    }

    public final void setWebViewCallback(WebViewCallback webViewCallback) {
        this.webViewCallback = webViewCallback;
    }

    public final void setWebViewState(WebViewState webViewState) {
        Intrinsics.checkNotNullParameter(webViewState, "<set-?>");
        this.webViewState = webViewState;
    }
}
