package com.xuehai.launcher.component.webview.js;

import android.webkit.JavascriptInterface;
import com.xuehai.launcher.component.MyLog;

public class LauncherJs implements JsCallback {
    public static final String NAME = LauncherJs.class.getSimpleName();
    private final JsCallback callback;

    public LauncherJs(JsCallback jsCallback) {
        this.callback = jsCallback;
    }

    @JavascriptInterface
    public void console(String str) {
        MyLog.i("[Lc]::", "LauncherJs: " + str);
    }

    @Override
    @JavascriptInterface
    public void finish() {
        this.callback.finish();
    }

    @Override
    @JavascriptInterface
    public void openCamera(int i) {
        this.callback.openCamera(i);
    }

    @Override
    @JavascriptInterface
    public void toLogin(String str, String str2) {
        this.callback.toLogin(str, str2);
    }
}
