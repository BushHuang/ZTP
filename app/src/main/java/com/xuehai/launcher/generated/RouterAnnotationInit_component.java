package com.xuehai.launcher.generated;

import com.xuehai.launcher.component.webview.TYWebViewActivity;
import com.xuehai.launcher.developer.DeveloperActivity;
import com.xuehai.launcher.router.ServiceLoader;

public class RouterAnnotationInit_component {
    public static void init() {
        ServiceLoader.putPage("/app/developer", DeveloperActivity.class, 1);
        ServiceLoader.putPage("/ty/webview", TYWebViewActivity.class, 1);
    }
}
