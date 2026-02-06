package com.xuehai.launcher.generated;

import com.xuehai.launcher.router.ServiceLoader;

public class ModelAnnotationInit_app {
    public static void init() {
        ServiceLoader.putModel("com.xuehai.launcher.common.model.ResourceUpdateModel", "com.xuehai.launcher.data.ResourceUpdateModelImpl", "ResourceUpdateModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.SystemModel", "com.xuehai.launcher.data.SystemModelImpl", "SystemModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.LoginSdkModel", "com.xuehai.launcher.loginsdk.LoginSdkModelImpl", "loginSdkDefault", true);
    }
}
