package com.xuehai.launcher.generated;

import com.xuehai.launcher.config.ConfigActivity;
import com.xuehai.launcher.config.NetworkLineActivity;
import com.xuehai.launcher.debug.DebugActivity;
import com.xuehai.launcher.router.ServiceLoader;

public class RouterAnnotationInit_app {
    public static void init() {
        ServiceLoader.putPage("/app/config", ConfigActivity.class, 1);
        ServiceLoader.putPage("/app/network/lines", NetworkLineActivity.class, 1);
        ServiceLoader.putPage("app/debug", DebugActivity.class, 1);
    }
}
