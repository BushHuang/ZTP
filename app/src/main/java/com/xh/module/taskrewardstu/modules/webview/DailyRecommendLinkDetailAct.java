package com.xh.module.taskrewardstu.modules.webview;

import android.content.res.Configuration;
import android.view.View;
import android.view.Window;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.xh.module.taskrewardstu.R;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.xhcore.common.http.strategy.LogUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0012\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0018\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0018\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u001e\u001a\u00020\u0007H\u0016J\u0010\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u0005H\u0002J\b\u0010!\u001a\u00020\fH\u0014J\u0010\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/DailyRecommendLinkDetailAct;", "Lcom/xh/module/taskrewardstu/modules/webview/BaseWebViewActivity;", "Lcom/xh/module/taskrewardstu/modules/webview/TreasureViewModel;", "()V", "TAG", "", "keepRunJS", "", "linkId", "getCacheMode", "", "hide", "", "initCookie", "url", "initSetting", "settings", "Landroid/webkit/WebSettings;", "initView", "loadFailedShowTitleBar", "view", "Landroid/webkit/WebView;", "loadUrl", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onPageFinishedBindTitle", "title", "onPageFinishedVal", "onShouldOverrideUrlLoading", "openVideoFull", "runJs", "js", "setXHContentView", "updateLoading", "loading", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DailyRecommendLinkDetailAct extends BaseWebViewActivity<TreasureViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final String TAG = "DailyRecommendLinkDetailAct";
    public String linkId = "";
    private boolean keepRunJS = true;

    private final void hide() {
        runJs("\nfunction XHBilibili() {\n    // 关闭弹幕\n    const danmakuSwitchDOM1 = document.querySelector('.bui-danmaku-switch-input')\n    if (danmakuSwitchDOM1 && danmakuSwitchDOM1.checked) {\n        document.querySelector('.bui-danmaku-switch-input').click()\n    }\n    const danmakuSwitchDOM2 = document.querySelector('.bui-switch-input')\n    if (danmakuSwitchDOM2 && danmakuSwitchDOM2.checked) {\n        document.querySelector('.bui-switch-input').click()\n    }\n    //关闭自动联播\n    localStorage.setItem('recommend_auto_play', 'close')\n    localStorage.setItem('squirtleAutoChange', '0')\n    // const auto = document.querySelector('.switch-button.on')\n    // if(auto){\n    //     auto.click()\n    // }\n    // 解除默认静音\n    // const jyICon = document.querySelector('.bpx-player-ctrl-muted-icon')\n    // if(jyICon){\n    //     if(jyICon.style.display !== 'none'){\n    //         jyICon.click()\n    //\n    //     }\n    // }\n    // const epjyIcon = document.querySelector('.squirtle-volume-mute-state')\n    // if(epjyIcon){\n    //     epjyIcon.click()\n    //\n    // }\n\n\n\n    // 隐藏元素\n    const videoXH = document.querySelector('.bpx-player-video-area') || document.querySelector('.bilibili-player-video')\n    const showNodeXH = []\n// getShowChildrenNode(video.children)\n    getShowParentNode(videoXH)\n\n    // function getShowChildrenNode(children){\n    //     for(dom of children){\n    //         showNodeXH.push(dom)\n    //         getShowChildrenNode(dom.children)\n    //     }\n    // }\n    function getShowParentNode(dom) {\n        showNodeXH.push(dom)\n        if (dom.parentElement) {\n            getShowParentNode(dom.parentElement)\n        }\n    }\n\n\n    removeMustEle()\n\n    const appXH = document.querySelector('#app')\n    hideAllDoc(appXH.children)\n\n    function hideAllDoc(children) {\n        for (dom of children) {\n            if (dom === videoXH) {\n                continue\n            }\n            if (!showNodeXH.includes(dom)) {\n                dom.style.display = 'none'\n            } else {\n                hideAllDoc(dom.children)\n            }\n        }\n    }\n\n    //网页全屏\n    const bvwebScreen = document.querySelector('.bpx-player-ctrl-web')\n    if(bvwebScreen){\n        if(!bvwebScreen.classList.contains('bpx-state-entered')){\n            bvwebScreen.children[0].click()\n            // setTimeout(() => {\n            //     if(document.querySelector('.bpx-player-ctrl-play'))\n            //         document.querySelector('.bpx-player-ctrl-play').click()\n            // },100)\n        }\n    }\n    const webScreen = document.querySelector('.squirtle-video-pagefullscreen')\n    if(webScreen ){\n        if(!webScreen.classList.contains('active')){\n            document.querySelector('.squirtle-video-pagefullscreen').click()\n            // setTimeout(() => {\n            //     if(document.querySelector('.squirtle-iconfont-start'))\n            //         document.querySelector('.squirtle-iconfont-start').click()\n            // },100)\n        }\n    }\n    // 移除顽固元素\n    function removeMustEle() {\n        if(document.getElementById('XHStyle')){\n            return\n        }\n        const XHstyle = document.createElement('style')\n        XHstyle.id = 'XHStyle'\n        XHstyle.innerHTML = `\n    .squirtle-next-wrap,.bpx-player-ctrl-next,.bpx-player-ctrl-prev,.unlogin-popover-avatar,.lt-row,#ogvVideoHeader,.bpx-player-ctrl-quality,.bpx-player-ctrl-setting,.bpx-player-ctrl-pip,.bpx-player-ctrl-wide,.bpx-player-top-issue,.bpx-player-top-left,.bpx-player-control-bottom-center,.plp-r, .bpx-player-dm-root, .squirtle-widescreen-wrap, .squirtle-pip-wrap,.squirtle-setting-wrap,.squirtle-speed-wrap,.squirtle-quality-wrap,.bpx-player-ctrl-eplist{\n        display: none!important;\n    }\n   .bpx-player-ending-wrap,.bpx-player-sending-area,.bpx-player-toast-wrap,.bpx-player-ctrl-subtitle,.bpx-player-ctrl-playbackrate,.squirtle-pagelist-wrap,.squirtle-widescreen-wrap,.bpx-player-top-follow,.bpx-player-top-title,.bpx-player-top-left {\n     display: none!important;\n   }\n   .twp-mask.twp-float{\n     display: none!important;\n   }\n    `\n        document.head.append(XHstyle)\n\n    }\n}\n\nXHBilibili()\n\n");
    }

    private static final void m232initView$lambda0(DailyRecommendLinkDetailAct dailyRecommendLinkDetailAct, View view) {
        Intrinsics.checkNotNullParameter(dailyRecommendLinkDetailAct, "this$0");
        LogUtils.Companion.i$default(LogUtils.INSTANCE, dailyRecommendLinkDetailAct.TAG, "内容加载中，请稍后", null, 4, null);
    }

    private static final void m234onConfigurationChanged$lambda3(DailyRecommendLinkDetailAct dailyRecommendLinkDetailAct) {
        Intrinsics.checkNotNullParameter(dailyRecommendLinkDetailAct, "this$0");
        dailyRecommendLinkDetailAct.hide();
    }

    private static final void m235onConfigurationChanged$lambda4(DailyRecommendLinkDetailAct dailyRecommendLinkDetailAct) {
        Intrinsics.checkNotNullParameter(dailyRecommendLinkDetailAct, "this$0");
        dailyRecommendLinkDetailAct.hide();
    }

    private static final void m236onPageFinishedVal$lambda2(DailyRecommendLinkDetailAct dailyRecommendLinkDetailAct) {
        Intrinsics.checkNotNullParameter(dailyRecommendLinkDetailAct, "this$0");
        dailyRecommendLinkDetailAct.keepRunJS = false;
    }

    private final void runJs(String js) {
        WebView webView = getWebView();
        if (webView == null) {
            return;
        }
        webView.evaluateJavascript(js, new ValueCallback() {
            @Override
            public final void onReceiveValue(Object obj) {
                DailyRecommendLinkDetailAct.m237runJs$lambda5(this.f$0, (String) obj);
            }
        });
    }

    private static final void m237runJs$lambda5(DailyRecommendLinkDetailAct dailyRecommendLinkDetailAct, String str) {
        Intrinsics.checkNotNullParameter(dailyRecommendLinkDetailAct, "this$0");
        if (dailyRecommendLinkDetailAct.keepRunJS) {
            dailyRecommendLinkDetailAct.hide();
        }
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
    public void initCookie(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override
    public void initSetting(WebSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        super.initSetting(settings);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/103.0.0.0 Safari/537.36");
    }

    @Override
    public void initView() {
        this.needTitleBarAndProgress = true;
        super.initView();
        _$_findCachedViewById(R.id.v_loading).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DailyRecommendLinkDetailAct.m232initView$lambda0(this.f$0, view);
            }
        });
        ViewExtendKt.show(_$_findCachedViewById(R.id.v_loading), true);
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new DailyRecommendLinkDetailAct$initView$$inlined$onSubscribeEvent$1(0L, null, this));
    }

    @Override
    public void loadFailedShowTitleBar(WebView view) {
        setLoadWebFailed(true);
    }

    @Override
    public void loadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        super.loadUrl(url);
        hide();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == 1) {
            ((WebView) _$_findCachedViewById(R.id.web_view)).postDelayed(new Runnable() {
                @Override
                public final void run() {
                    DailyRecommendLinkDetailAct.m234onConfigurationChanged$lambda3(this.f$0);
                }
            }, 500L);
            ((WebView) _$_findCachedViewById(R.id.web_view)).postDelayed(new Runnable() {
                @Override
                public final void run() {
                    DailyRecommendLinkDetailAct.m235onConfigurationChanged$lambda4(this.f$0);
                }
            }, 1000L);
        }
    }

    @Override
    public void onPageFinishedBindTitle(String title) {
        super.onPageFinishedBindTitle("");
    }

    @Override
    public void onPageFinishedVal(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        super.onPageFinishedVal(view, url);
        ((WebView) _$_findCachedViewById(R.id.web_view)).postDelayed(new Runnable() {
            @Override
            public final void run() {
                DailyRecommendLinkDetailAct.m236onPageFinishedVal$lambda2(this.f$0);
            }
        }, 10000L);
        ViewExtendKt.show(_$_findCachedViewById(R.id.v_loading), false);
    }

    @Override
    public boolean onShouldOverrideUrlLoading(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        return (StringsKt.startsWith$default(url, "http", false, 2, (Object) null) && getIsLoading()) ? false : true;
    }

    @Override
    public boolean openVideoFull() {
        return true;
    }

    @Override
    protected void setXHContentView() {
        super.setXHContentView();
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.addFlags(128);
    }

    @Override
    public void updateLoading(boolean loading) {
        super.updateLoading(loading);
        ViewExtendKt.show(_$_findCachedViewById(R.id.v_loading), true);
    }
}
