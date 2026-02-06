package com.xh.module.taskrewardstu.modules.webview;

import android.net.http.SslError;
import android.os.Build;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.manager.LibUserManager;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xh.xhcore.common.http.strategy.okhttp.interceptors.RequestSignUtil;
import com.xh.xhcore.jni.XHCoreJniCache;
import com.xuehai.provider.core.db.CPVDUserData;
import com.xuehai.provider.core.dto.CPVDUser;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u001e\u001f !B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bH\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\u0012\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0015H\u0016J\b\u0010\u001d\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0010\u0010\f¨\u0006\""}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/WebViewActivity;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "isLoadWebFailed", "", "needTitleBarAndProgress", "pageTitle", "", "pageUrl", "token", "getToken", "()Ljava/lang/String;", "token$delegate", "Lkotlin/Lazy;", "userId", "getUserId", "userId$delegate", "getLayoutResId", "", "initCookie", "", "url", "initView", "initWebView", "loadFailedShowTitleBar", "view", "Landroid/webkit/WebView;", "onBackPressed", "showTitleBar", "LetterJsInterface", "MyWebChromeClient", "MyWebViewClient", "WebJsInterface", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WebViewActivity extends BaseActivity<BaseViewModel> {
    private boolean isLoadWebFailed;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String pageTitle = "";
    public String pageUrl = "";
    public boolean needTitleBarAndProgress = true;

    private final Lazy token = LazyKt.lazy(new Function0<String>() {
        {
            super(0);
        }

        @Override
        public final String invoke() {
            String accessToken;
            CPVDUser user = CPVDUserData.getUser(this.this$0);
            return (user == null || (accessToken = user.getAccessToken()) == null) ? "" : accessToken;
        }
    });

    private final Lazy userId = LazyKt.lazy(new Function0<String>() {
        @Override
        public final String invoke() {
            String string;
            Long userId = LibUserManager.INSTANCE.get().getUserId();
            return (userId == null || (string = userId.toString()) == null) ? "" : string;
        }
    });

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/WebViewActivity$LetterJsInterface;", "", "(Lcom/xh/module/taskrewardstu/modules/webview/WebViewActivity;)V", "doFinish", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private final class LetterJsInterface {
        final WebViewActivity this$0;

        public LetterJsInterface(WebViewActivity webViewActivity) {
            Intrinsics.checkNotNullParameter(webViewActivity, "this$0");
            this.this$0 = webViewActivity;
        }

        @JavascriptInterface
        public final void doFinish() {
            this.this$0.finish();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/WebViewActivity$MyWebChromeClient;", "Landroid/webkit/WebChromeClient;", "(Lcom/xh/module/taskrewardstu/modules/webview/WebViewActivity;)V", "onProgressChanged", "", "webView", "Landroid/webkit/WebView;", "newProgress", "", "onReceivedTitle", "view", "title", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private final class MyWebChromeClient extends WebChromeClient {
        final WebViewActivity this$0;

        public MyWebChromeClient(WebViewActivity webViewActivity) {
            Intrinsics.checkNotNullParameter(webViewActivity, "this$0");
            this.this$0 = webViewActivity;
        }

        @Override
        public void onProgressChanged(WebView webView, int newProgress) {
            ProgressBar progressBar;
            Intrinsics.checkNotNullParameter(webView, "webView");
            super.onProgressChanged(webView, newProgress);
            if (newProgress >= 100) {
                ProgressBar progressBar2 = (ProgressBar) this.this$0._$_findCachedViewById(R.id.myProgressBar);
                if (progressBar2 == null) {
                    return;
                }
                ViewExtendKt.gone(progressBar2);
                return;
            }
            ProgressBar progressBar3 = (ProgressBar) this.this$0._$_findCachedViewById(R.id.myProgressBar);
            boolean z = false;
            if (progressBar3 != null && 8 == progressBar3.getVisibility()) {
                z = true;
            }
            if (z && (progressBar = (ProgressBar) this.this$0._$_findCachedViewById(R.id.myProgressBar)) != null) {
                ViewExtendKt.visible(progressBar);
            }
            ProgressBar progressBar4 = (ProgressBar) this.this$0._$_findCachedViewById(R.id.myProgressBar);
            if (progressBar4 == null) {
                return;
            }
            progressBar4.setProgress(newProgress);
        }

        @Override
        public void onReceivedTitle(WebView view, String title) {
            super.onReceivedTitle(view, title);
            if (Build.VERSION.SDK_INT >= 23 || title == null) {
                return;
            }
            WebViewActivity webViewActivity = this.this$0;
            String str = title;
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) "404", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "500", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "Error", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "找不到网页", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "网页无法打开", false, 2, (Object) null)) {
                webViewActivity.loadFailedShowTitleBar(view);
            }
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\"\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0017J*\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0016J&\u0010\u0012\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J \u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/WebViewActivity$MyWebViewClient;", "Landroid/webkit/WebViewClient;", "(Lcom/xh/module/taskrewardstu/modules/webview/WebViewActivity;)V", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "onReceivedError", "request", "Landroid/webkit/WebResourceRequest;", "error", "Landroid/webkit/WebResourceError;", "errorCode", "", "description", "failingUrl", "onReceivedHttpError", "errorResponse", "Landroid/webkit/WebResourceResponse;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "shouldOverrideUrlLoading", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class MyWebViewClient extends WebViewClient {
        final WebViewActivity this$0;

        public MyWebViewClient(WebViewActivity webViewActivity) {
            Intrinsics.checkNotNullParameter(webViewActivity, "this$0");
            this.this$0 = webViewActivity;
        }

        @Override
        public void onPageFinished(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(view, url);
            boolean z = true;
            if (!view.getSettings().getLoadsImagesAutomatically()) {
                view.getSettings().setLoadsImagesAutomatically(true);
            }
            CookieManager.getInstance().getCookie(url);
            String title = view.getTitle();
            String str = title;
            if (str != null && !StringsKt.isBlank(str)) {
                z = false;
            }
            if (z) {
                title = this.this$0.pageTitle;
            }
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tvTitleText);
            if (textView == null) {
                return;
            }
            textView.setText(title);
        }

        @Override
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
            super.onReceivedError(view, errorCode, description, failingUrl);
            LogUtils.INSTANCE.e("onReceivedError, failingUrl = " + failingUrl + ", errorCode = " + errorCode + ", description = " + description);
            ToastExtendKt.toast$default(description, false, 1, (Object) null);
            if (Build.VERSION.SDK_INT >= 23) {
                return;
            }
            this.this$0.loadFailedShowTitleBar(view);
        }

        @Override
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(error, "error");
            super.onReceivedError(view, request, error);
            LogUtils.INSTANCE.e("onReceivedError, url = " + request.getUrl() + ", errorCode = " + error.getErrorCode() + ", description = " + ((Object) error.getDescription()));
            if (request.isForMainFrame()) {
                this.this$0.loadFailedShowTitleBar(view);
            }
        }

        @Override
        public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
            super.onReceivedHttpError(view, request, errorResponse);
            int statusCode = errorResponse == null ? 0 : errorResponse.getStatusCode();
            if (404 == statusCode || 500 == statusCode) {
                this.this$0.loadFailedShowTitleBar(view);
            }
        }

        @Override
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(error, "error");
            handler.proceed();
        }

        @Override
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            if (Build.VERSION.SDK_INT >= 26) {
                return false;
            }
            if (request == null || view == null) {
                return true;
            }
            view.loadUrl(request.getUrl().toString());
            return true;
        }

        @Override
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            if (Build.VERSION.SDK_INT >= 26) {
                return false;
            }
            view.loadUrl(url);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0007J\b\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/WebViewActivity$WebJsInterface;", "", "(Lcom/xh/module/taskrewardstu/modules/webview/WebViewActivity;)V", "addRestfulVerifyData", "", "method", "url", "requestBody", "finishView", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private final class WebJsInterface {
        final WebViewActivity this$0;

        public WebJsInterface(WebViewActivity webViewActivity) {
            Intrinsics.checkNotNullParameter(webViewActivity, "this$0");
            this.this$0 = webViewActivity;
        }

        @JavascriptInterface
        public final String addRestfulVerifyData(String method, String url, String requestBody) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(requestBody, "requestBody");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), "Bearer %s", Arrays.copyOf(new Object[]{this.this$0.getToken()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
            String strAddRestfulVerifyData = RequestSignUtil.addRestfulVerifyData(method, url, XHCoreJniCache.getXhSignatureKey(), requestBody, str, null);
            Intrinsics.checkNotNullExpressionValue(strAddRestfulVerifyData, "addRestfulVerifyData(\n  … auth, null\n            )");
            return strAddRestfulVerifyData;
        }

        @JavascriptInterface
        public final void finishView() {
            this.this$0.finish();
        }
    }

    private final String getToken() {
        return (String) this.token.getValue();
    }

    private final String getUserId() {
        return (String) this.userId.getValue();
    }

    private final void initCookie(String url) {
        try {
            CookieSyncManager.createInstance(this);
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            cookieManager.removeSessionCookie();
            cookieManager.removeAllCookie();
            cookieManager.setCookie(url, Intrinsics.stringPlus("token=", getToken()));
            cookieManager.setCookie(url, Intrinsics.stringPlus("userId=", getUserId()));
            cookieManager.setCookie(url, Intrinsics.stringPlus("studentID=", getUserId()));
            if (Build.VERSION.SDK_INT >= 21) {
                cookieManager.flush();
            } else {
                CookieSyncManager.getInstance().sync();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void initWebView() {
        WebView webView;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebView webView2 = (WebView) _$_findCachedViewById(R.id.web_view);
            Unit unit = null;
            WebSettings settings = webView2 == null ? null : webView2.getSettings();
            if (settings != null) {
                settings.setTextZoom(100);
            }
            if (settings != null) {
                settings.setLoadsImagesAutomatically(Build.VERSION.SDK_INT >= 19);
            }
            if (Build.VERSION.SDK_INT >= 21 && settings != null) {
                settings.setMixedContentMode(0);
            }
            if (Build.VERSION.SDK_INT >= 19 && (webView = (WebView) _$_findCachedViewById(R.id.web_view)) != null) {
                webView.setLayerType(1, null);
            }
            if (settings != null) {
                settings.setCacheMode(2);
            }
            if (settings != null) {
                settings.setDomStorageEnabled(true);
            }
            if (settings != null) {
                settings.setJavaScriptEnabled(true);
            }
            if (settings != null) {
                settings.setDefaultTextEncodingName("UTF-8");
            }
            if (settings != null) {
                settings.setJavaScriptCanOpenWindowsAutomatically(true);
            }
            WebView webView3 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView3 != null) {
                webView3.setWebViewClient(new MyWebViewClient(this));
            }
            WebView webView4 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView4 != null) {
                webView4.setWebChromeClient(new MyWebChromeClient(this));
            }
            WebView webView5 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView5 != null) {
                webView5.setLayerType(2, null);
            }
            WebView webView6 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView6 != null) {
                webView6.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override
                    public final boolean onLongClick(View view) {
                        return WebViewActivity.m239initWebView$lambda2$lambda1(view);
                    }
                });
            }
            WebView webView7 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView7 != null) {
                webView7.addJavascriptInterface(new WebJsInterface(this), "xuehai");
            }
            WebView webView8 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView8 != null) {
                webView8.addJavascriptInterface(new LetterJsInterface(this), "LauncherJs");
                unit = Unit.INSTANCE;
            }
            Result.m1512constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    private static final boolean m239initWebView$lambda2$lambda1(View view) {
        return true;
    }

    private final void loadFailedShowTitleBar(WebView view) {
        this.isLoadWebFailed = true;
        if (view != null) {
            view.loadUrl("about:blank");
        }
        if (this.needTitleBarAndProgress) {
            return;
        }
        this.needTitleBarAndProgress = true;
        showTitleBar();
    }

    private final void showTitleBar() {
        if (this.needTitleBarAndProgress) {
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llTitleBar);
            if (linearLayout == null) {
                return;
            }
            ViewExtendKt.visible(linearLayout);
            return;
        }
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.llTitleBar);
        if (linearLayout2 != null) {
            ViewExtendKt.gone(linearLayout2);
        }
        ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(R.id.myProgressBar);
        if (progressBar == null) {
            return;
        }
        ViewExtendKt.gone(progressBar);
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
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

    @Override
    public int getLayoutResId() {
        return R.layout.taskrewardstu_act_web_view;
    }

    @Override
    public void initView() {
        this.pageUrl = getIntent().getStringExtra("PARAMS_URL");
        this.pageTitle = getIntent().getStringExtra("PARAMS_TITLE");
        this.needTitleBarAndProgress = getIntent().getBooleanExtra("PARAMS_NEED_TITLEBAR", false);
        String str = this.pageUrl;
        if (str == null || str.length() == 0) {
            ToastExtendKt.toast$default("无效参数", false, 1, (Object) null);
            finish();
            return;
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivLeftImage);
        if (imageView != null) {
            ViewExtendKt.shakeClickNoMsg(imageView, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    WebViewActivity.this.onBackPressed();
                }
            });
        }
        String str2 = this.pageUrl;
        initWebView();
        if (str2 != null) {
            initCookie(str2);
            WebView webView = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView != null) {
                webView.loadUrl(str2);
            }
        }
        showTitleBar();
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvTitleText);
        if (textView == null) {
            return;
        }
        textView.setText("加载中");
    }

    @Override
    public void onBackPressed() {
        WebView webView = (WebView) _$_findCachedViewById(R.id.web_view);
        if (this.isLoadWebFailed || webView == null) {
            super.onBackPressed();
            return;
        }
        if (!this.needTitleBarAndProgress) {
            webView.loadUrl("javascript:window.back()");
            return;
        }
        WebView webView2 = (WebView) _$_findCachedViewById(R.id.web_view);
        boolean z = false;
        if (webView2 != null && webView2.canGoBack()) {
            z = true;
        }
        if (!z) {
            super.onBackPressed();
            return;
        }
        WebView webView3 = (WebView) _$_findCachedViewById(R.id.web_view);
        if (webView3 == null) {
            return;
        }
        webView3.goBack();
    }
}
