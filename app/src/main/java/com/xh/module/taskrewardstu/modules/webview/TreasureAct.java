package com.xh.module.taskrewardstu.modules.webview;

import android.view.View;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleOwnerKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0013B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016¨\u0006\u0014"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/TreasureAct;", "Lcom/xh/module/taskrewardstu/modules/webview/BaseWebViewActivity;", "Lcom/xh/module/taskrewardstu/modules/webview/TreasureViewModel;", "()V", "initCookie", "", "cookieManager", "Landroid/webkit/CookieManager;", "url", "", "initJavascriptInterface", "webView", "Landroid/webkit/WebView;", "initView", "onEvent", "onJsCallBack", "", "openH5Immersive", "Companion", "LetterJsInterface", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TreasureAct extends BaseWebViewActivity<TreasureViewModel> {
    private static final String TAG = "TreasureAct";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/TreasureAct$LetterJsInterface;", "", "(Lcom/xh/module/taskrewardstu/modules/webview/TreasureAct;)V", "doFinish", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private final class LetterJsInterface {
        final TreasureAct this$0;

        public LetterJsInterface(TreasureAct treasureAct) {
            Intrinsics.checkNotNullParameter(treasureAct, "this$0");
            this.this$0 = treasureAct;
        }

        @JavascriptInterface
        public final void doFinish() {
            this.this$0.finish();
        }
    }

    private final void onEvent() {
        TreasureAct treasureAct = this;
        LifecycleOwnerKt.getLifecycleScope(treasureAct).launchWhenResumed(new TreasureAct$onEvent$$inlined$onSubscribeEvent$default$1(1000L, null, this));
        LifecycleOwnerKt.getLifecycleScope(treasureAct).launchWhenResumed(new TreasureAct$onEvent$$inlined$onSubscribeEvent$default$2(1000L, null, this));
    }

    private static final void m238onJsCallBack$lambda2(String str) {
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
    public void initCookie(CookieManager cookieManager, String url) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(url, "url");
        super.initCookie(cookieManager, url);
        cookieManager.setCookie(url, Intrinsics.stringPlus("userId=", getUserId()));
        cookieManager.setCookie(url, Intrinsics.stringPlus("studentID=", getUserId()));
    }

    @Override
    public void initJavascriptInterface(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        webView.addJavascriptInterface(new LetterJsInterface(this), "LauncherJs");
    }

    @Override
    public void initView() {
        this.needTitleBarAndProgress = false;
        super.initView();
        onEvent();
    }

    @Override
    public boolean onJsCallBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        WebView webView2 = getWebView();
        if (webView2 == null) {
            return true;
        }
        webView2.evaluateJavascript("window.back()", new ValueCallback() {
            @Override
            public final void onReceiveValue(Object obj) {
                TreasureAct.m238onJsCallBack$lambda2((String) obj);
            }
        });
        return true;
    }

    @Override
    public boolean openH5Immersive() {
        return true;
    }
}
