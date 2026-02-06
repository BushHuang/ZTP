package com.xuehai.launcher.generated;

import com.xuehai.launcher.router.ServiceLoader;

public class ModelAnnotationInit_moduleuser {
    public static void init() {
        ServiceLoader.putModel("com.xuehai.launcher.common.model.AccountModel", "com.xuehai.launcher.user.data.model.AccountModelImpl", "AccountModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.ClassModel", "com.xuehai.launcher.user.data.model.ClassModelImpl", "ClassModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.PersonalAppModel", "com.xuehai.launcher.user.data.model.PersonalAppModelImpl", "personalAppModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.SignatureModel", "com.xuehai.launcher.user.data.model.SignatureModelImpl", "SignatureModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.TestModel", "com.xuehai.launcher.user.data.model.TestModelImpl", "TestModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.ThemeModel", "com.xuehai.launcher.user.data.model.ThemeModelImpl", "ThemeModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.UserModel", "com.xuehai.launcher.user.data.model.UserModelImpl", "UserModelDefault", true);
    }
}
