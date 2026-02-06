package com.xuehai.launcher.generated;

import com.xuehai.launcher.router.ServiceLoader;

public class ModelAnnotationInit_moduleapplication {
    public static void init() {
        ServiceLoader.putModel("com.xuehai.launcher.common.model.VersionModel", "com.xuehai.launcher.common.data.VersionModelImpl", "VersionModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.AppLockModel", "com.xuehai.launcher.application.applock.locklist.AppLockModelImpl", "AppLockModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.AppModel", "com.xuehai.launcher.application.data.AppModelImpl", "AppModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.AppUpdateModel", "com.xuehai.launcher.application.data.AppUpdateModelImpl", "AppUpdateModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.AutoLogReportModel", "com.xuehai.launcher.application.data.AutoLogReportModelImpl", "AutoLogReportingModelDefault", true);
    }
}
