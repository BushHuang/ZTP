package com.xuehai.launcher.generated;

import com.xuehai.launcher.router.ServiceLoader;

public class ModelAnnotationInit_appplatform {
    public static void init() {
        ServiceLoader.putModel("com.xuehai.launcher.common.model.BannerModel", "com.xuehai.launcher.banner.data.BannerModelImpl", "BannerModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.ViewPageModel", "com.xuehai.launcher.data.ViewPageModelImpl", "ViewPageModelDefault", true);
    }
}
