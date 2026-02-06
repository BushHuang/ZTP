package com.xuehai.launcher.generated;

import com.xuehai.launcher.control.ControlActivity;
import com.xuehai.launcher.control.v2.ui.ControlV2Activity;
import com.xuehai.launcher.router.ServiceLoader;

public class RouterAnnotationInit_modulecontrol {
    public static void init() {
        ServiceLoader.putPage("/control/v2/main", ControlV2Activity.class, 1);
        ServiceLoader.putPage("/control/main", ControlActivity.class, 1);
    }
}
