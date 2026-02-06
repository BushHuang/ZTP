package com.xuehai.launcher.generated;

import com.xuehai.launcher.message.MessageActivity;
import com.xuehai.launcher.message.MessageDetailActivity;
import com.xuehai.launcher.router.ServiceLoader;

public class RouterAnnotationInit_modulemessage {
    public static void init() {
        ServiceLoader.putPage("/message", MessageActivity.class, 1);
        ServiceLoader.putPage("/message/detail", MessageDetailActivity.class, 1);
    }
}
