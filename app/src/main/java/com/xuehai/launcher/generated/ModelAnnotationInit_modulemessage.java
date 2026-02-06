package com.xuehai.launcher.generated;

import com.xuehai.launcher.router.ServiceLoader;

public class ModelAnnotationInit_modulemessage {
    public static void init() {
        ServiceLoader.putModel("com.xuehai.launcher.common.model.NotificationModel", "com.xuehai.launcher.data.NotificationModelImpl", "NotificationModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.MessageModel", "com.xuehai.launcher.message.data.MessageModelImpl", "MessageModelDefault", true);
    }
}
