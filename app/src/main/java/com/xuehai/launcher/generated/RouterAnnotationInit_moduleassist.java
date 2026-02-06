package com.xuehai.launcher.generated;

import com.xuehai.launcher.assist.RemoteAssistActivity;
import com.xuehai.launcher.router.ServiceLoader;

public class RouterAnnotationInit_moduleassist {
    public static void init() {
        ServiceLoader.putPage("/app/assist", RemoteAssistActivity.class, 1);
    }
}
