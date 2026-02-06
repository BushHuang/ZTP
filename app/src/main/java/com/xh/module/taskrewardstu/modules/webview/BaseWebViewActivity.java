package com.xh.module.taskrewardstu.modules.webview;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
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
import com.gyf.immersionbar.ImmersionBar;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.widget.webview.IVideo;
import com.xh.module.taskrewardstu.widget.webview.VideoImpl;
import com.xh.response.libcommon.extension.StringExtendKt;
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

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0003PQRB\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016J\b\u0010%\u001a\u00020#H\u0002J\b\u0010&\u001a\u0004\u0018\u00010!J\u0018\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0006H\u0016J\u0010\u0010'\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u0006H\u0016J\u0010\u0010+\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020\u001fH\u0016J\b\u00100\u001a\u00020\u001fH\u0017J\b\u00101\u001a\u00020\u001fH\u0002J\u0012\u00102\u001a\u00020\u001f2\b\u00103\u001a\u0004\u0018\u00010!H\u0016J\u0012\u00104\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u00105\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u0006H\u0016J-\u00105\u001a\u00020\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0014\u00106\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u001f07H\u0010¢\u0006\u0002\b8J\b\u00109\u001a\u00020\u001fH\u0016J\b\u0010:\u001a\u00020\u001fH\u0014J\u0010\u0010;\u001a\u00020\n2\u0006\u0010 \u001a\u00020!H\u0016J\u0012\u0010<\u001a\u00020\u001f2\b\u0010=\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010>\u001a\u00020\u001f2\u0006\u00103\u001a\u00020!2\u0006\u0010*\u001a\u00020\u0006H\u0016J\u001a\u0010?\u001a\u0004\u0018\u00010@2\u0006\u00103\u001a\u00020!2\u0006\u0010A\u001a\u00020BH\u0016J\u0018\u0010C\u001a\u00020\n2\u0006\u00103\u001a\u00020!2\u0006\u0010*\u001a\u00020\u0006H\u0016J\b\u0010D\u001a\u00020\nH\u0016J\b\u0010E\u001a\u00020\nH\u0016J\b\u0010F\u001a\u00020\u001fH\u0002J\u0010\u0010G\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020#H\u0016J\u0012\u0010I\u001a\u00020\u001f2\b\u0010J\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010K\u001a\u00020\u001fH\u0016J\u0019\u0010L\u001a\u00020\u001f2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\bMJ\u0010\u0010N\u001a\u00020\u001f2\u0006\u0010O\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u0012\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0019\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001c\u0010\u0015¨\u0006S"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/BaseWebViewActivity;", "ViewModel", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "()V", "TAG", "", "iVideo", "Lcom/xh/module/taskrewardstu/widget/webview/IVideo;", "isLoadWebFailed", "", "()Z", "setLoadWebFailed", "(Z)V", "isLoading", "setLoading", "needTitleBarAndProgress", "pageTitle", "pageUrl", "studentID", "getStudentID", "()Ljava/lang/String;", "studentID$delegate", "Lkotlin/Lazy;", "token", "getToken", "token$delegate", "userId", "getUserId", "userId$delegate", "destroyWebView", "", "webView", "Landroid/webkit/WebView;", "getCacheMode", "", "getLayoutResId", "getStatusBarFitHeight", "getWebView", "initCookie", "cookieManager", "Landroid/webkit/CookieManager;", "url", "initJavascriptInterface", "initSetting", "settings", "Landroid/webkit/WebSettings;", "initStatusBar", "initView", "initWebView", "loadFailedShowTitleBar", "view", "loadPageUrl", "loadUrl", "action", "Lkotlin/Function1;", "loadUrl$module_task_reward_stu_release", "onBackPressed", "onDestroy", "onJsCallBack", "onPageFinishedBindTitle", "title", "onPageFinishedVal", "onShouldInterceptRequest", "Landroid/webkit/WebResourceResponse;", "request", "Landroid/webkit/WebResourceRequest;", "onShouldOverrideUrlLoading", "openH5Immersive", "openVideoFull", "reload", "setContentView", "layoutResID", "setTitleText", "titleText", "showErrorRetryView", "showTitleBar", "showTitleBar$module_task_reward_stu_release", "updateLoading", "loading", "MyWebChromeClient", "MyWebViewClient", "WebJsInterface", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseWebViewActivity<ViewModel extends BaseViewModel> extends BaseActivity<ViewModel> {
    private IVideo iVideo;
    private boolean isLoadWebFailed;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final String TAG = "WebViewActivity";
    public String pageTitle = "";
    public String pageUrl = "";
    public boolean needTitleBarAndProgress = true;
    private boolean isLoading = true;

    private final Lazy token = LazyKt.lazy(new Function0<String>(this) {
        final BaseWebViewActivity<ViewModel> this$0;

        {
            super(0);
            this.this$0 = this;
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

    private final Lazy studentID = LazyKt.lazy(new Function0<String>() {
        @Override
        public final String invoke() {
            String string;
            Long childUserId = LibUserManager.INSTANCE.get().getChildUserId();
            return (childUserId == null || (string = childUserId.toString()) == null) ? "" : string;
        }
    });

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001c\u0010\u000e\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J$\u0010\u000e\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¨\u0006\u0013"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/BaseWebViewActivity$MyWebChromeClient;", "Landroid/webkit/WebChromeClient;", "(Lcom/xh/module/taskrewardstu/modules/webview/BaseWebViewActivity;)V", "onHideCustomView", "", "onProgressChanged", "webView", "Landroid/webkit/WebView;", "newProgress", "", "onReceivedTitle", "view", "title", "", "onShowCustomView", "Landroid/view/View;", "callback", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "requestedOrientation", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private final class MyWebChromeClient extends WebChromeClient {
        final BaseWebViewActivity<ViewModel> this$0;

        public MyWebChromeClient(BaseWebViewActivity baseWebViewActivity) {
            Intrinsics.checkNotNullParameter(baseWebViewActivity, "this$0");
            this.this$0 = baseWebViewActivity;
        }

        @Override
        public void onHideCustomView() {
            IVideo iVideo = ((BaseWebViewActivity) this.this$0).iVideo;
            if (iVideo == null) {
                super.onHideCustomView();
            } else {
                iVideo.onHideCustomView();
            }
        }

        @Override
        public void onProgressChanged(WebView webView, int newProgress) {
            ProgressBar progressBar;
            Intrinsics.checkNotNullParameter(webView, "webView");
            super.onProgressChanged(webView, newProgress);
            LogUtils.Companion.i$default(LogUtils.INSTANCE, ((BaseWebViewActivity) this.this$0).TAG, "onProgressChanged(" + newProgress + ')', null, 4, null);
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
            BaseWebViewActivity<ViewModel> baseWebViewActivity = this.this$0;
            String str = title;
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) "404", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "500", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "Error", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "找不到网页", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "网页无法打开", false, 2, (Object) null)) {
                baseWebViewActivity.loadFailedShowTitleBar(view);
            }
        }

        @Override
        public void onShowCustomView(View view, int requestedOrientation, WebChromeClient.CustomViewCallback callback) {
            IVideo iVideo = ((BaseWebViewActivity) this.this$0).iVideo;
            if (iVideo == null || view == null || callback == null) {
                super.onShowCustomView(view, requestedOrientation, callback);
            } else {
                iVideo.onShowCustomView(view, callback);
            }
        }

        @Override
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            IVideo iVideo = ((BaseWebViewActivity) this.this$0).iVideo;
            if (iVideo == null || view == null || callback == null) {
                super.onShowCustomView(view, callback);
            } else {
                iVideo.onShowCustomView(view, callback);
            }
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J&\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0017J*\u0010\f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0016J&\u0010\u0015\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J \u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u001bH\u0016J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\u001f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/BaseWebViewActivity$MyWebViewClient;", "Landroid/webkit/WebViewClient;", "(Lcom/xh/module/taskrewardstu/modules/webview/BaseWebViewActivity;)V", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedError", "request", "Landroid/webkit/WebResourceRequest;", "error", "Landroid/webkit/WebResourceError;", "errorCode", "", "description", "failingUrl", "onReceivedHttpError", "errorResponse", "Landroid/webkit/WebResourceResponse;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "shouldInterceptRequest", "shouldOverrideUrlLoading", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class MyWebViewClient extends WebViewClient {
        final BaseWebViewActivity<ViewModel> this$0;

        public MyWebViewClient(BaseWebViewActivity baseWebViewActivity) {
            Intrinsics.checkNotNullParameter(baseWebViewActivity, "this$0");
            this.this$0 = baseWebViewActivity;
        }

        @Override
        public void onPageFinished(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(view, url);
            this.this$0.updateLoading(false);
            if (!view.getSettings().getLoadsImagesAutomatically()) {
                view.getSettings().setLoadsImagesAutomatically(true);
            }
            this.this$0.onPageFinishedBindTitle(view.getTitle());
            this.this$0.onPageFinishedVal(view, url);
            LogUtils.Companion.i$default(LogUtils.INSTANCE, ((BaseWebViewActivity) this.this$0).TAG, "onPageFinished", null, 4, null);
        }

        @Override
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            this.this$0.updateLoading(true);
            LogUtils.Companion.i$default(LogUtils.INSTANCE, ((BaseWebViewActivity) this.this$0).TAG, "onPageStarted", null, 4, null);
        }

        @Override
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
            super.onReceivedError(view, errorCode, description, failingUrl);
            LogUtils.Companion.e$default(LogUtils.INSTANCE, ((BaseWebViewActivity) this.this$0).TAG, "onReceivedError, failingUrl = " + failingUrl + ", errorCode = " + errorCode + ", description = " + description, null, 4, null);
            this.this$0.loadFailedShowTitleBar(view);
        }

        @Override
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            String string;
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(error, "error");
            LogUtils.Companion.e$default(LogUtils.INSTANCE, ((BaseWebViewActivity) this.this$0).TAG, "onReceivedError(23), url = " + request.getUrl() + ", errorCode = " + error.getErrorCode() + ", description = " + ((Object) error.getDescription()), null, 4, null);
            if (!request.isForMainFrame()) {
                Uri url = request.getUrl();
                if (!((url == null || (string = url.toString()) == null || !StringsKt.endsWith$default(string, ".js", false, 2, (Object) null)) ? false : true)) {
                    return;
                }
            }
            this.this$0.loadFailedShowTitleBar(view);
        }

        @Override
        public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
            LogUtils.Companion companion = LogUtils.INSTANCE;
            String str = ((BaseWebViewActivity) this.this$0).TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("onReceivedHttpError, failingUrl = ");
            sb.append(request == null ? null : request.getUrl());
            sb.append(", errorCode = ");
            sb.append(errorResponse != null ? Integer.valueOf(errorResponse.getStatusCode()) : null);
            LogUtils.Companion.e$default(companion, str, sb.toString(), null, 4, null);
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
            LogUtils.Companion.e$default(LogUtils.INSTANCE, ((BaseWebViewActivity) this.this$0).TAG, Intrinsics.stringPlus("onReceivedSslError error=", error), null, 4, null);
            handler.proceed();
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            return this.this$0.onShouldInterceptRequest(view, request);
        }

        @Override
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            String string = request.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
            return this.this$0.onShouldOverrideUrlLoading(view, string);
        }

        @Override
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            return this.this$0.onShouldOverrideUrlLoading(view, url);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0007J\b\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/BaseWebViewActivity$WebJsInterface;", "", "(Lcom/xh/module/taskrewardstu/modules/webview/BaseWebViewActivity;)V", "addRestfulVerifyData", "", "method", "url", "requestBody", "finishView", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private final class WebJsInterface {
        final BaseWebViewActivity<ViewModel> this$0;

        public WebJsInterface(BaseWebViewActivity baseWebViewActivity) {
            Intrinsics.checkNotNullParameter(baseWebViewActivity, "this$0");
            this.this$0 = baseWebViewActivity;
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

    private final int getStatusBarFitHeight() {
        if (Build.VERSION.SDK_INT >= 19) {
            return ImmersionBar.getStatusBarHeight(this);
        }
        return 0;
    }

    private final String getToken() {
        return (String) this.token.getValue();
    }

    private final void initWebView() {
        WebView webView;
        WebSettings settings;
        WebView webView2;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebView webView3 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView3 != null && (settings = webView3.getSettings()) != null) {
                initSetting(settings);
            }
            WebView webView4 = null;
            if (Build.VERSION.SDK_INT >= 19 && (webView2 = (WebView) _$_findCachedViewById(R.id.web_view)) != null) {
                webView2.setLayerType(1, null);
            }
            WebView webView5 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView5 != null) {
                webView5.setWebViewClient(new MyWebViewClient(this));
            }
            WebView webView6 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView6 != null) {
                webView6.setWebChromeClient(new MyWebChromeClient(this));
            }
            WebView webView7 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView7 != null) {
                webView7.setLayerType(2, null);
            }
            WebView webView8 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView8 != null) {
                webView8.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override
                    public final boolean onLongClick(View view) {
                        return BaseWebViewActivity.m229initWebView$lambda4$lambda2(view);
                    }
                });
            }
            WebView webView9 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView9 != null) {
                webView9.addJavascriptInterface(new WebJsInterface(this), "xuehai");
            }
            WebView webView10 = (WebView) _$_findCachedViewById(R.id.web_view);
            if (webView10 != null) {
                initJavascriptInterface(webView10);
                webView4 = webView10;
            }
            Result.m1512constructorimpl(webView4);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (!openVideoFull() || (webView = getWebView()) == null) {
            return;
        }
        this.iVideo = new VideoImpl(this, webView);
    }

    private static final boolean m229initWebView$lambda4$lambda2(View view) {
        return true;
    }

    private final void loadPageUrl(String url) {
        this.pageUrl = url;
        String str = url;
        if (str == null || str.length() == 0) {
            ToastExtendKt.toast$default("无效参数", false, 1, (Object) null);
            finish();
        } else {
            initCookie(url);
            loadUrl(url);
        }
    }

    private final void reload() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.v_error);
        if (linearLayout != null) {
            ViewExtendKt.show(linearLayout, false);
        }
        loadUrl$module_task_reward_stu_release(this.pageUrl, new Function1<String, Unit>(this) {
            final BaseWebViewActivity<ViewModel> this$0;

            {
                super(1);
                this.this$0 = this;
            }

            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                this.this$0.loadPageUrl(str);
            }
        });
    }

    private final void setTitleText(String titleText) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvTitleText);
        if (textView == null) {
            return;
        }
        textView.setText(titleText);
    }

    public static void showTitleBar$module_task_reward_stu_release$default(BaseWebViewActivity baseWebViewActivity, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showTitleBar");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        baseWebViewActivity.showTitleBar$module_task_reward_stu_release(str);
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

    public void destroyWebView(WebView webView) {
        if (webView == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            webView.clearHistory();
            ViewParent parent = webView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
            webView.destroy();
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    public int getCacheMode() {
        return 2;
    }

    @Override
    public int getLayoutResId() {
        return R.layout.taskrewardstu_act_web_view;
    }

    public final String getStudentID() {
        return (String) this.studentID.getValue();
    }

    public final String getUserId() {
        return (String) this.userId.getValue();
    }

    public final WebView getWebView() {
        return (WebView) _$_findCachedViewById(R.id.web_view);
    }

    public void initCookie(CookieManager cookieManager, String url) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(url, "url");
        int statusBarFitHeight = getStatusBarFitHeight();
        if (openH5Immersive()) {
            cookieManager.setCookie(url, Intrinsics.stringPlus("statusBarHeight=", Integer.valueOf(statusBarFitHeight)));
        }
    }

    public void initCookie(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            CookieSyncManager.createInstance(this);
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            cookieManager.removeSessionCookie();
            cookieManager.removeAllCookie();
            cookieManager.setCookie(url, Intrinsics.stringPlus("token=", getToken()));
            Intrinsics.checkNotNullExpressionValue(cookieManager, "cookieManager");
            initCookie(cookieManager, url);
            if (Build.VERSION.SDK_INT >= 21) {
                cookieManager.flush();
            } else {
                CookieSyncManager.getInstance().sync();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void initJavascriptInterface(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
    }

    public void initSetting(WebSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        settings.setTextZoom(100);
        settings.setLoadsImagesAutomatically(true);
        settings.setMixedContentMode(0);
        settings.setCacheMode(getCacheMode());
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
    }

    @Override
    public void initStatusBar() {
        if (openH5Immersive()) {
            ImmersionBar.with(this).statusBarDarkFont(isDark()).transparentStatusBar().titleBarMarginTop(R.id.llTitleBar).init();
        } else {
            super.initStatusBar();
        }
    }

    @Override
    public void initView() {
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivLeftImage);
        if (imageView != null) {
            ViewExtendKt.shakeClickNoMsg(imageView, new Function1<View, Unit>(this) {
                final BaseWebViewActivity<ViewModel> this$0;

                {
                    super(1);
                    this.this$0 = this;
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    this.this$0.onBackPressed();
                }
            });
        }
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.iv_close);
        if (imageView2 != null) {
            ViewExtendKt.shakeClickNoMsg(imageView2, new Function1<View, Unit>(this) {
                final BaseWebViewActivity<ViewModel> this$0;

                {
                    super(1);
                    this.this$0 = this;
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    this.this$0.finish();
                }
            });
        }
        initWebView();
        showTitleBar$module_task_reward_stu_release$default(this, null, 1, null);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_error_retry);
        if (textView != null) {
            textView.setText(StringExtendKt.fromHtml("加载异常，<font color=\"#3091F2\">点击重试</font>"));
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.v_error);
        if (linearLayout != null) {
            ViewExtendKt.shakeClickNoMsg(linearLayout, new Function1<View, Unit>(this) {
                final BaseWebViewActivity<ViewModel> this$0;

                {
                    super(1);
                    this.this$0 = this;
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    this.this$0.reload();
                }
            });
        }
        loadUrl$module_task_reward_stu_release(this.pageUrl, new Function1<String, Unit>(this) {
            final BaseWebViewActivity<ViewModel> this$0;

            {
                super(1);
                this.this$0 = this;
            }

            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                this.this$0.loadPageUrl(str);
            }
        });
    }

    public final boolean getIsLoadWebFailed() {
        return this.isLoadWebFailed;
    }

    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public void loadFailedShowTitleBar(WebView view) {
        this.isLoadWebFailed = true;
        if (view != null) {
            view.loadUrl("about:blank");
        }
        if (this.needTitleBarAndProgress) {
            showTitleBar$module_task_reward_stu_release("");
        }
        showErrorRetryView();
    }

    public void loadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        WebView webView = (WebView) _$_findCachedViewById(R.id.web_view);
        if (webView == null) {
            return;
        }
        webView.loadUrl(url);
    }

    public void loadUrl$module_task_reward_stu_release(String pageUrl, Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.invoke(pageUrl);
    }

    @Override
    public void onBackPressed() {
        WebView webView = (WebView) _$_findCachedViewById(R.id.web_view);
        if (this.isLoadWebFailed || webView == null) {
            super.onBackPressed();
            return;
        }
        IVideo iVideo = this.iVideo;
        if (iVideo == null || !iVideo.onBack()) {
            if (this.needTitleBarAndProgress || this.isLoading || !onJsCallBack(webView)) {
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
    }

    @Override
    protected void onDestroy() {
        destroyWebView((WebView) _$_findCachedViewById(R.id.web_view));
        super.onDestroy();
    }

    public boolean onJsCallBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        return false;
    }

    public void onPageFinishedBindTitle(String title) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvTitleText);
        if (textView == null) {
            return;
        }
        String str = title;
        if (str == null || StringsKt.isBlank(str)) {
            str = this.pageTitle;
        }
        textView.setText(str);
    }

    public void onPageFinishedVal(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public WebResourceResponse onShouldInterceptRequest(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        return null;
    }

    public boolean onShouldOverrideUrlLoading(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        if (Build.VERSION.SDK_INT >= 26) {
            return false;
        }
        view.loadUrl(url);
        return true;
    }

    public boolean openH5Immersive() {
        return false;
    }

    public boolean openVideoFull() {
        return false;
    }

    @Override
    public void setContentView(int layoutResID) {
        super.setContentView(layoutResID);
        if (openH5Immersive()) {
            ImmersionBar.with(this).statusBarDarkFont(isDark()).transparentStatusBar().navigationBarColorInt(statusBarColor()).init();
        }
    }

    public final void setLoadWebFailed(boolean z) {
        this.isLoadWebFailed = z;
    }

    public final void setLoading(boolean z) {
        this.isLoading = z;
    }

    public void showErrorRetryView() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.v_error);
        if (linearLayout == null) {
            return;
        }
        ViewExtendKt.show(linearLayout, true);
    }

    public final void showTitleBar$module_task_reward_stu_release(String titleText) {
        setTitleText(titleText);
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

    public void updateLoading(boolean loading) {
        this.isLoading = loading;
    }
}
