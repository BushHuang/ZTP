package com.xh.module.taskrewardstu.modules.webview;

import android.util.Log;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.xh.module.taskrewardstu.modules.RouterManager;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.xhcore.common.http.strategy.LogUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/DailyRecommendDetailAct;", "Lcom/xh/module/taskrewardstu/modules/webview/BaseWebViewActivity;", "Lcom/xh/module/taskrewardstu/modules/webview/TreasureViewModel;", "()V", "TAG", "", "callJsRefreshPage", "", "getCacheMode", "", "initCookie", "cookieManager", "Landroid/webkit/CookieManager;", "url", "initJavascriptInterface", "webView", "Landroid/webkit/WebView;", "initView", "onJsCallBack", "", "openH5Immersive", "LauncherJsInterface", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DailyRecommendDetailAct extends BaseWebViewActivity<TreasureViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final String TAG = "DailyRecommendDetailAct";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u001c\u0010\b\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/DailyRecommendDetailAct$LauncherJsInterface;", "", "(Lcom/xh/module/taskrewardstu/modules/webview/DailyRecommendDetailAct;)V", "doFinish", "", "openUrl", "path", "", "openUrlV2", "id", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private final class LauncherJsInterface {
        final DailyRecommendDetailAct this$0;

        public LauncherJsInterface(DailyRecommendDetailAct dailyRecommendDetailAct) {
            Intrinsics.checkNotNullParameter(dailyRecommendDetailAct, "this$0");
            this.this$0 = dailyRecommendDetailAct;
        }

        @JavascriptInterface
        public final void doFinish() {
            this.this$0.finish();
        }

        @JavascriptInterface
        public final void openUrl(String path) {
        }

        @JavascriptInterface
        public final void openUrlV2(String path, String id) {
            Log.i(this.this$0.TAG, "openUrlV2() : path = " + ((Object) path) + ", id = " + ((Object) id));
            String str = path;
            if (str == null || str.length() == 0) {
                ToastExtendKt.toast$default("地址为空，无法打开", false, 1, (Object) null);
            } else {
                RouterManager.INSTANCE.openDailyRecommendLinkDetail(path, id);
            }
        }
    }

    private final void callJsRefreshPage() {
        LogUtils.INSTANCE.i("收到 名师精选-刷新界面-调用 js refreshPage()");
        WebView webView = getWebView();
        if (webView == null) {
            return;
        }
        webView.loadUrl("javascript:window.refreshPage()");
    }

    private static final void m231onJsCallBack$lambda1(String str) {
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
    public int getCacheMode() {
        return -1;
    }

    @Override
    public void initCookie(CookieManager cookieManager, String url) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(url, "url");
        super.initCookie(cookieManager, url);
        cookieManager.setCookie(url, Intrinsics.stringPlus("studentId=", getUserId()));
    }

    @Override
    public void initJavascriptInterface(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        webView.addJavascriptInterface(new LauncherJsInterface(this), "LauncherJs");
    }

    @Override
    public void initView() {
        this.needTitleBarAndProgress = false;
        super.initView();
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new DailyRecommendDetailAct$initView$$inlined$onSubscribeEvent$default$1(1000L, null, this));
    }

    @Override
    public boolean onJsCallBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        WebView webView2 = getWebView();
        if (webView2 == null) {
            return true;
        }
        webView2.evaluateJavascript("window.$$back()", new ValueCallback() {
            @Override
            public final void onReceiveValue(Object obj) {
                DailyRecommendDetailAct.m231onJsCallBack$lambda1((String) obj);
            }
        });
        return true;
    }

    @Override
    public boolean openH5Immersive() {
        return true;
    }
}
